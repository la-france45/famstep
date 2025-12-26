package com.example.app.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.app.domain.Todo;

@Mapper 
public interface TodoMapper {

	// 子ユーザーIDを指定してTODO一覧を取得
    List<Todo> findByChildId(@Param("childId") int childId);

    // TODOをIDで取得（編集・完了処理前チェック用）
    Todo findById(@Param("todoId") int todoId);

    // TODOを新規登録
    int insertTodo(Todo todo);

    // TODO内容を更新（編集）
    int updateTodo(Todo todo);

    // TODOを完了ステータスに更新
    int updateStatus(@Param("todoId") int todoId,
                     @Param("status") boolean status);

    // TODO削除
    int deleteTodo(@Param("todoId") int todoId);
}
