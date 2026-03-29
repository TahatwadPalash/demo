package com.Api.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Api.entity.Share;

public interface ShareRepo extends JpaRepository<Share, Integer> {

}
