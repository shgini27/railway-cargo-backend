package com.turkmentranzit.demiryol.service;

import com.turkmentranzit.demiryol.data.UserEntity;
import com.turkmentranzit.demiryol.data.repository.UsersRepository;
import com.turkmentranzit.demiryol.shared.UserDto;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

@Service
public class UsersServiceImpl implements UsersService{
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private final Environment environment;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final UsersRepository usersRepository;

    @Autowired
    public UsersServiceImpl(
            Environment environment,
            ModelMapper modelMapper,
            PasswordEncoder passwordEncoder,
            UsersRepository usersRepository){
        this.environment = environment;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDto create(UserDto userDto) {
        userDto.setUserId(UUID.randomUUID().toString());
        userDto.setActive(false);
        userDto.setActivationCode(UUID.randomUUID().toString());
        userDto.setCreatedAt(LocalDateTime.now());
        userDto.setUpdatedAt(LocalDateTime.now());

        modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        UserEntity userEntity = modelMapper.map(userDto, UserEntity.class);
        userEntity.setEncryptedPassword(passwordEncoder.encode(userDto.getPassword()));

        usersRepository.save(userEntity);

        logger.info("CREATE USER::: " + userEntity.getEmail() + " is created!");
        return modelMapper.map(userEntity, UserDto.class);
    }

    @Override
    public UserDto update(String userId, UserDto userDto) {
        UserEntity userEntity = usersRepository.findByUserId(userId);
        if(userEntity == null) throw new UsernameNotFoundException("User not found");

        if(!userEntity.getFirstName().equals(userDto.getFirstName())){
            userEntity.setFirstName(userDto.getFirstName());
        }

        if(!userEntity.getLastName().equals(userDto.getLastName())){
            userEntity.setLastName(userDto.getLastName());
        }

        if(userDto.getEmail() != null && !userEntity.getEmail().equals(userDto.getEmail())){
            userEntity.setEmail(userDto.getEmail());
        }

        if(userDto.getPassword() != null && !userDto.getPassword().isEmpty()){
            userEntity.setEncryptedPassword(passwordEncoder.encode(userDto.getPassword()));
        }

        userEntity.setActivationCode(UUID.randomUUID().toString());
        userEntity.setActive(false);
        userEntity.setUpdatedAt(LocalDateTime.now());
        usersRepository.save(userEntity);

        logger.info("UPDATE USER::: " + userEntity.getEmail() + " is updated!");
        return modelMapper.map(userEntity, UserDto.class);
    }

    @Override
    public boolean activateUser(String code) {
        UserEntity userEntity = usersRepository.findByActivationCode(code);

        if(userEntity == null){
            logger.info("ACTIVATE USER::: User with CODE: " + code + " NOT found!");
            return false;
        }

        userEntity.setActivationCode(null);
        userEntity.setActive(true);
        userEntity.setUpdatedAt(LocalDateTime.now());
        usersRepository.save(userEntity);
        logger.info("ACTIVATE USER::: " + userEntity.getEmail() + " is activated!");

        return true;
    }

    @Override
    public UserDto getUserDetailsByEmail(String email) {
        UserEntity userEntity = usersRepository.findByEmail(email);

        if (userEntity == null) {
            throw new UsernameNotFoundException(email + " is not found!");
        }

        return modelMapper.map(userEntity, UserDto.class);
    }

    @Override
    public UserDto getUserByUserId(String userId) {
        UserEntity userEntity = usersRepository.findByUserId(userId);
        if(userEntity == null) throw new UsernameNotFoundException(userId);

        return modelMapper.map(userEntity, UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<UserEntity> users = usersRepository.findAll();
        // List<UserResponseModel> responseValue = Arrays.asList(modelMapper.map(userEntityList, UserResponseModel[].class));
        return Arrays.asList(modelMapper.map(users, UserDto[].class));
    }

    @Override
    public boolean isUserEmailExist(String email) {
        UserEntity userEntity = usersRepository.findByEmail(email);

        return userEntity != null;
    }

    @Override
    public void save(UserEntity user) {
        usersRepository.save(user);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity userEntity = usersRepository.findByEmail(email);

        if (userEntity == null) {
            throw new UsernameNotFoundException(email + " is not found!");
        }

        return userEntity;
    }
}
