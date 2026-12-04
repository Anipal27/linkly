package com.myorg.linkly.service;


import com.myorg.linkly.dto.reponse.GenericResponseDto;
import com.myorg.linkly.dto.reponse.UserResponseDto;
import com.myorg.linkly.dto.request.UserRequestDto;
import com.myorg.linkly.entity.User;
import com.myorg.linkly.entity.UserMetaData;
import com.myorg.linkly.repository.UserMetaDataRepository;
import com.myorg.linkly.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository ;
    private final UserMetaDataRepository userMetaDataRepository ;

    UserServiceImpl(UserRepository userRepository, UserMetaDataRepository userMetaDataRepository) {
        this.userRepository = userRepository;
        this.userMetaDataRepository = userMetaDataRepository;
    }

    @Override
    @Transactional
    public UserResponseDto registerUser(UserRequestDto userRequestDto) {
        User user = mapUserRequestDtoToUser(userRequestDto,new User());
        userRepository.save(user);
        UserMetaData userMetaData = new UserMetaData();
        userMetaData.setUserId(user.getId());
        userMetaData.setInterest(null);
        userMetaDataRepository.save(userMetaData);
        return  mapUserToUserResponseDto(user);
    }

    @Override
    public List<UserResponseDto> getAllUser() {
//        List<User> userList = userRepository.findAll();
        List<User> userList = userRepository.getAllUsers();
        List<UserResponseDto> userResponseDtoList = new ArrayList<>();
        for (User user : userList) {
            userResponseDtoList.add(mapUserToUserResponseDto(user));
        }
        return userResponseDtoList;
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException());
        return mapUserToUserResponseDto(user);
    }

    @Override
    public UserResponseDto updateUser(UserRequestDto userRequestDto, Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("user id: " + id + " doesn't exist!"));
        user = userRepository.save(mapUserRequestDtoToUser(userRequestDto,user));
        return mapUserToUserResponseDto(user);
    }

    @Override
    public GenericResponseDto removeUser(Long id) {
        GenericResponseDto genericResponseDto = new GenericResponseDto();
        User user = userRepository.findById(id).orElse(null);
        if(user == null){
            genericResponseDto.setMessage("User not found");
            genericResponseDto.setSuccess(false);
            return genericResponseDto;
        }
        genericResponseDto.setMessage("user removed successfully");
        genericResponseDto.setSuccess(true);
        userRepository.deleteById(id);

        return genericResponseDto;
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
//        User user = userRepository.findByEmail(email).orElse(null);
        User user = userRepository.searchByEmail(email).orElse(null);
        return (user != null)?mapUserToUserResponseDto(user):null;
    }

    @Override
    public List<UserResponseDto> getUserByFirstname(String firstname) {
        List<User> userList = userRepository.findByFirstname(firstname);
        List<UserResponseDto> userResponseDtoList= new ArrayList<>();
        for(User user: userList){
            userResponseDtoList.add(mapUserToUserResponseDto(user));
        }

        return userResponseDtoList;
    }

    @Override
    public List<UserResponseDto> getUserByFirstnameAndLastname(String firstname, String lastname){
        List<User> userList = userRepository.findByFirstnameContainingAndLastnameContaining(firstname, lastname);
        List<UserResponseDto> userResponseDtoList = new ArrayList<>();
        for(User user : userList){
            userResponseDtoList.add(mapUserToUserResponseDto(user));
        }

        return userResponseDtoList;
    }

    @Override
    public Page<UserResponseDto> getUserPage(int pageIndex, int pageSize, String sortBy, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("ASC")? Sort.by(Sort.Direction.ASC, sortBy) : Sort.by(Sort.Direction.DESC, sortBy);
        Pageable pageable = PageRequest.of(pageIndex, pageSize, sort);
        return userRepository.findAll(pageable).map(this :: mapUserToUserResponseDto);
    }


    // Helper Methods

    public User mapUserRequestDtoToUser(UserRequestDto userRequestDto, User user){

        user.setFirstname(userRequestDto.getFirstname());
        user.setLastname(userRequestDto.getLastname());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(userRequestDto.getPassword());
        return user;
    }

    public UserResponseDto mapUserToUserResponseDto(User user){

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setId(user.getId());
        userResponseDto.setFirstname(user.getFirstname());
        userResponseDto.setLastname(user.getLastname());
        userResponseDto.setEmail(user.getEmail());

        return userResponseDto;
    }
}
