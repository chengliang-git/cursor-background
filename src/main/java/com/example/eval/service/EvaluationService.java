package com.example.eval.service;

import com.example.eval.domain.*;
import com.example.eval.dto.EvaluationDtos;
import com.example.eval.repository.*;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class EvaluationService {

	private final EvaluationPeriodRepository periodRepository;
	private final EvaluationRecordRepository recordRepository;
	private final EvaluationItemScoreRepository itemScoreRepository;
	private final EmployeeRepository employeeRepository;
	private final StandardItemRepository standardItemRepository;

	public EvaluationService(EvaluationPeriodRepository periodRepository,
							 EvaluationRecordRepository recordRepository,
							 EvaluationItemScoreRepository itemScoreRepository,
							 EmployeeRepository employeeRepository,
							 StandardItemRepository standardItemRepository) {
		this.periodRepository = periodRepository;
		this.recordRepository = recordRepository;
		this.itemScoreRepository = itemScoreRepository;
		this.employeeRepository = employeeRepository;
		this.standardItemRepository = standardItemRepository;
	}

	public EvaluationPeriod ensurePeriod(Integer year, Integer month) {
		return periodRepository.findByYearAndMonth(year, month)
				.orElseGet(() -> periodRepository.save(new EvaluationPeriod(year, month)));
	}

	@Transactional(readOnly = true)
	public List<EvaluationPeriod> listPeriods() {
		return periodRepository.findAll();
	}

	@Transactional(readOnly = true)
	public EvaluationDtos.RecordViewDTO getRecordView(Long recordId) {
		EvaluationRecord record = recordRepository.findById(recordId)
				.orElseThrow(() -> new IllegalArgumentException("Record not found"));
		return buildRecordView(record);
	}

	public EvaluationDtos.RecordViewDTO upsertRecord(EvaluationDtos.RecordUpsertDTO dto) {
		EvaluationPeriod period = periodRepository.findById(dto.getPeriodId())
				.orElseThrow(() -> new IllegalArgumentException("Period not found"));
		if (period.isLocked()) {
			throw new IllegalStateException("Period is locked");
		}
		Employee employee = employeeRepository.findById(dto.getEmployeeId())
				.orElseThrow(() -> new IllegalArgumentException("Employee not found"));
		EvaluationRecord record = recordRepository.findByPeriodAndEmployee(period, employee)
				.orElseGet(() -> {
					EvaluationRecord r = new EvaluationRecord();
					r.setPeriod(period);
					r.setEmployee(employee);
					return r;
				});

		// delete existing items if any
		if (record.getId() != null) {
			itemScoreRepository.findByRecord(record).forEach(itemScoreRepository::delete);
		}

		double total = 0.0;
		List<EvaluationItemScore> newItems = new ArrayList<>();
		for (EvaluationDtos.ItemScoreDTO itemDto : dto.getItems()) {
			StandardItem item = standardItemRepository.findById(itemDto.getStandardItemId())
					.orElseThrow(() -> new IllegalArgumentException("Standard item not found"));
			EvaluationItemScore s = new EvaluationItemScore();
			s.setRecord(record);
			s.setStandardItem(item);
			s.setScore(itemDto.getScore());
			s.setRemark(itemDto.getRemark());
			newItems.add(s);
			total += itemDto.getScore();
		}

		record.setTotalScore(total);
		record = recordRepository.save(record);
		for (EvaluationItemScore s : newItems) {
			s.setRecord(record);
		}
		itemScoreRepository.saveAll(newItems);
		return buildRecordView(record);
	}

	@Transactional(readOnly = true)
	public List<EvaluationDtos.RecordViewDTO> listRecordsByPeriod(Long periodId) {
		EvaluationPeriod period = periodRepository.findById(periodId)
				.orElseThrow(() -> new IllegalArgumentException("Period not found"));
		List<EvaluationRecord> records = recordRepository.findByPeriod(period);
		return records.stream().map(this::buildRecordView).toList();
	}

	public EvaluationPeriod lockPeriod(Long periodId) {
		EvaluationPeriod period = periodRepository.findById(periodId)
				.orElseThrow(() -> new IllegalArgumentException("Period not found"));
		period.setLocked(true);
		return periodRepository.save(period);
	}

	@Transactional(readOnly = true)
	public String exportEmployeeCsv(Long periodId, Long employeeId) {
		EvaluationPeriod period = periodRepository.findById(periodId)
				.orElseThrow(() -> new IllegalArgumentException("Period not found"));
		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new IllegalArgumentException("Employee not found"));
		EvaluationRecord record = recordRepository.findByPeriodAndEmployee(period, employee)
				.orElseThrow(() -> new IllegalArgumentException("Record not found"));
		List<EvaluationItemScore> items = itemScoreRepository.findByRecord(record);

		String[] headers = {"Category", "Content", "ReferenceValue", "Score", "Remark"};
		StringWriter out = new StringWriter();
		try (CSVPrinter printer = new CSVPrinter(out, CSVFormat.DEFAULT.withHeader(headers))) {
			for (EvaluationItemScore s : items) {
				StandardItem item = s.getStandardItem();
				String categoryName = item.getCategory() != null ? item.getCategory().getName() : "";
				printer.printRecord(categoryName, item.getContent(), item.getReferenceValue(), s.getScore(), s.getRemark());
			}
			printer.printComment("TotalScore:" + record.getTotalScore());
		} catch (IOException e) {
			throw new RuntimeException("CSV export failed", e);
		}
		return out.toString();
	}

	private EvaluationDtos.RecordViewDTO buildRecordView(EvaluationRecord record) {
		List<EvaluationItemScore> items = itemScoreRepository.findByRecord(record);
		EvaluationDtos.RecordViewDTO view = new EvaluationDtos.RecordViewDTO();
		view.setRecordId(record.getId());
		view.setEmployeeId(record.getEmployee().getId());
		view.setEmployeeName(record.getEmployee().getName());
		view.setPeriodId(record.getPeriod().getId());
		view.setYear(record.getPeriod().getYear());
		view.setMonth(record.getPeriod().getMonth());
		view.setTotalScore(record.getTotalScore());
		List<EvaluationDtos.ItemScoreDetailDTO> details = new ArrayList<>();
		for (EvaluationItemScore s : items) {
			EvaluationDtos.ItemScoreDetailDTO d = new EvaluationDtos.ItemScoreDetailDTO();
			StandardItem item = s.getStandardItem();
			d.setStandardItemId(item.getId());
			d.setCategoryName(item.getCategory() != null ? item.getCategory().getName() : null);
			d.setContent(item.getContent());
			d.setReferenceValue(item.getReferenceValue());
			d.setScore(s.getScore());
			d.setRemark(s.getRemark());
			details.add(d);
		}
		view.setItems(details);
		return view;
	}
}

