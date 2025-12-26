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
	public void addPoint(int childId, int point) {
		pointMapper.updateTotalPoint(childId, point);

	}

	@Override
	@Transactional
	public void updateTarget(int childId, int targetPoint) {
		pointMapper.updateTargetPoint(childId, targetPoint);

	}

}
