package dev.harrish.Splitwise.mapper;

import dev.harrish.Splitwise.dto.GroupResponseDTO;
import dev.harrish.Splitwise.dto.UserFriendResponseDTO;
import dev.harrish.Splitwise.dto.UserLoginResponseDTO;
import dev.harrish.Splitwise.entity.Group;
import dev.harrish.Splitwise.entity.User;
import java.util.ArrayList;
import java.util.List;

public class EntityDTOMapper //convert Entity to DTO
{
    public static UserLoginResponseDTO toUserDTO(User user)
    {
        UserLoginResponseDTO userLoginResponseDTO = new UserLoginResponseDTO();
        userLoginResponseDTO.setId(user.getId());
        userLoginResponseDTO.setName(user.getName());
        userLoginResponseDTO.setEmail(user.getEmail());
        //commmenting to avoid nullpointer exception
        List <UserFriendResponseDTO> friendList = new ArrayList<>();
        for(User friend : user.getFriends())
        {
            friendList.add(toFriendDTO(friend));
        }
        userLoginResponseDTO.setFriendList(friendList);
        //commmenting to avoid nullpointer exception
        //todo: conversion of group to groupResponseDTO->done
        List <GroupResponseDTO> groups = new ArrayList<>();
        for(Group group: user.getGroups())
        {
            groups.add(toGroupDTO(group));
        }
        userLoginResponseDTO.setGroups(groups);
        return userLoginResponseDTO;
    }

    public static UserFriendResponseDTO toFriendDTO(User user)
    {
        UserFriendResponseDTO userFriendResponseDTO = new UserFriendResponseDTO();
        userFriendResponseDTO.setId(user.getId());
        userFriendResponseDTO.setName(user.getName());
        return userFriendResponseDTO;
    }

    public static GroupResponseDTO toGroupDTO(Group group)
    {
        GroupResponseDTO groupResponseDTO = new GroupResponseDTO();
        groupResponseDTO.setId(group.getId());
        groupResponseDTO.setName(group.getName());
        return groupResponseDTO;
    }
}