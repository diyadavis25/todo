package com.ty.Repository;

import org.apache.catalina.User;
import org.hibernate.cache.spi.support.AbstractReadWriteAccess.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ty.Model.TodoItem;

import java.io.Serializable;
import java.util.List;

public interface TodoItemRepository extends JpaRepository<Item, Long> {
 
	void save(TodoItem todoItem);

	List<TodoItem> findByUser(com.ty.Model.User user);

	
}
