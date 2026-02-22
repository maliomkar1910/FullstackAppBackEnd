package com.Practice.FullstackApp.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.Practice.FullstackApp.Entity.Message;

public interface MessageRepository extends JpaRepository<Message,Long> {
    
}