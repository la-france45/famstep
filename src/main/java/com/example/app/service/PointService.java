package com.example.app.service;

import com.example.app.domain.Point;

public interface PointService {
	
	Point getPointInfo(int childId);

    void addPoint(int childId, int point);

    void updateTarget(int childId, int targetPoint);
}
