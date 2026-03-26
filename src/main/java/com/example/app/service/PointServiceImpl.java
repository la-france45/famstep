package com.example.app.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.app.domain.Point;
import com.example.app.mapper.PointMapper;

@Service
public class PointServiceImpl implements PointService {

	private final PointMapper pointMapper;

	public PointServiceImpl(PointMapper pointMapper) {
		this.pointMapper = pointMapper;
	}

	@Override
	public Point getPointInfo(int childId) {
		return pointMapper.findByChildId(childId);
	}

	@Override
	@Transactional
	public void addPoint(int childId, Integer point) {
		pointMapper.updateTotalPoint(childId, point);

	}

	@Override
	@Transactional
	public void updateTarget(int childId, Integer targetPoint) {
		pointMapper.updateTargetPoint(childId, targetPoint);

	}

	@Override
	public void resetTotal(int childId) {
		
		 int updatedCount = pointMapper.overwriteTotalPoint(childId, 0);
		 
		 if (updatedCount == 0) {
			 throw new IllegalStateException("ポイントリセット対象が存在しません");
		 }
	}

	@Override
	public void updateTotal(int childId, Integer totalPoint) {
		pointMapper.overwriteTotalPoint(childId, totalPoint);
	}

}
