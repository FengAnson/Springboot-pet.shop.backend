package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.constant.S3Constants;
import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.dto.Request.CommentRequest;
import com.swykc.psw.dto.Request.PetRequest;
import com.swykc.psw.entity.Comment;
import com.swykc.psw.entity.Pet;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.CommentRepository;
import com.swykc.psw.repositories.PetRepository;
import com.swykc.psw.repositories.TypeRepository;
import com.swykc.psw.storage.S3Service;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PetService {

    private final PetRepository petRepository;

    private final TypeRepository typeRepository;

    private final CommentRepository commentRepository;

    private final Snowflake snowflake;

    private final S3Service s3Service;
    private final UserSupport userSupport;

    public Pet createPet(PetRequest petRequest) {
        Optional.ofNullable(petRepository.findByPetName(petRequest.getPetName()))
                .ifPresent(p -> { throw new ConditionException("当前宠物已存在");});
        Pet newPet = new Pet();
        newPet.setPetId(snowflake.nextId());
        newPet.setPetName(petRequest.getPetName());
        newPet.setDescription(petRequest.getDescription());
        newPet.setImage("");
        newPet.setColor(petRequest.getColor());
        newPet.setSex(petRequest.getSex());
        newPet.setWeight(petRequest.getWeight());
        newPet.setBirthDate(petRequest.getBirthDate());
        newPet.setSaleStatus(false);
        newPet.setType(typeRepository.findById(petRequest.getTypeId()).orElseThrow(() -> new ConditionException("当前类型不存在")));
        petRepository.save(newPet);
        return newPet;
    }

    public Pet updatePet(Long id, PetRequest petRequest) {
        Pet dbPet = petRepository.findById(id)
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        Optional.ofNullable(petRepository.findByPetName(petRequest.getPetName()))
                .ifPresent(p -> { throw new ConditionException("当前宠物已存在");});
        dbPet.setPetName(petRequest.getPetName());
        dbPet.setDescription(petRequest.getDescription());
        dbPet.setColor(petRequest.getColor());
        dbPet.setSex(petRequest.getSex());
        dbPet.setWeight(petRequest.getWeight());
        dbPet.setBirthDate(petRequest.getBirthDate());
        dbPet.setType(typeRepository.findById(petRequest.getTypeId()).orElseThrow(() -> new ConditionException("当前类型不存在")));
        petRepository.save(dbPet);
        return dbPet;
    }

    @SneakyThrows
    public Pet uploadPetImage(Long id, MultipartFile file) {
        Optional.ofNullable(file)
                .filter(f -> !f.isEmpty())
                .orElseThrow(() -> new ConditionException("上传文件不能为空"));
        Pet dbPet = petRepository.findById(id)
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        dbPet.setImage(s3Service.uploadFile(file, S3Constants.PETS_IMAGE_PATH));
        petRepository.save(dbPet);
        return dbPet;
    }

    public Pet createComment(Long id, CommentRequest commentRequest) {
        Pet dbPet = petRepository.findById(id)
                .orElseThrow(() -> new ConditionException("宠物不存在"));
        Comment newComment = new Comment();
        newComment.setCommentId(snowflake.nextId());
        newComment.setComment(commentRequest.getComment());
        newComment.setPet(dbPet);
        newComment.setUser(userSupport.getCurrentUser());
        commentRepository.save(newComment);
        dbPet.getComments().add(newComment);
        petRepository.save(dbPet);
        return dbPet;
    }

}
