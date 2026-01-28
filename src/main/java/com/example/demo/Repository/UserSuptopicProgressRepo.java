package com.example.demo.Repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.UserSubtopicProgress;

@Repository
public interface UserSuptopicProgressRepo extends JpaRepository<UserSubtopicProgress, Integer>{
    

	Optional<UserSubtopicProgress> findByUser_IdAndSubTopic_Id(int id, String subTopicId);
	
	List<UserSubtopicProgress> findByUser_Id(int id);
}
