package com.example.app.service;

import com.example.app.domain.Point;

public interface PointService {
	
	Point getPointInfo(int childId);

    void addPoint(int childId, Integer point);

    void updateTarget(int childId, Integer targetPoint);
    
    void resetTotal(int childId);
    
    void updateTotal(int childId, Integer totalPoint);
}
