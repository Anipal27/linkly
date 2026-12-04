package com.myorg.linkly.repository;

import com.myorg.linkly.dto.reponse.UserResponseDto;
import com.myorg.linkly.entity.UserMetaData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserMetaDataRepository extends JpaRepository<UserMetaData, UUID> {
}
