package com.example.app.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.app.domain.Point;

@Mapper
public interface PointMapper {

	// 子ユーザーのポイント情報取得
	Point findByChildId(@Param("childId") int childId);
	
	// 累計ポイントを加算（TODO完了時）
	int updateTotalPoint(@Param("childId") int childId,
						 @Param("point") int point);
	
	// 目標ポイントを更新(親ユーザー用) 
	int updateTargetPoint(@Param("childId") int childId,
						  @Param("targetPoint") int targetPoint);
	
	// 対系ポイント上書き（親ユーザー用）
	int overwriteTotalPoint(@Param("childId")int childId,
							@Param("totalPoint") int totalPoint);
	
	
}
