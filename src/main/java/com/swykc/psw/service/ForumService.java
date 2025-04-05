package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.constant.S3Constants;
import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.dto.Request.ForumRequest;
import com.swykc.psw.entity.Forum;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.ForumRepository;
import com.swykc.psw.storage.S3Service;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ForumService {

    private final ForumRepository forumRepository;

    private final UserSupport userSupport;

    private final Snowflake snowflake;

    private final S3Service s3Service;

    public Forum createForum(ForumRequest forumRequest) {
        Optional.ofNullable(forumRepository.findByForumTitle(forumRequest.getForumTitle()))
                .ifPresent(f -> { throw new ConditionException("当前论坛已存在");});
        Forum newForum = new Forum();
        newForum.setForumId(snowflake.nextId());
        newForum.setForumTitle(forumRequest.getForumTitle());
        newForum.setForumContent(forumRequest.getForumContent());
        newForum.setForumImage("");
        newForum.setCreateBy(userSupport.getCurrentUser());
        forumRepository.save(newForum);
        return forumRepository.findByForumTitle(newForum.getForumTitle());
    }

    public Forum updateForum(Long id, ForumRequest forumRequest) {
        Forum dbForum = forumRepository.findById(id)
                .orElseThrow(() -> new ConditionException("论坛不存在"));
        Optional.ofNullable(forumRepository.findByForumTitle(forumRequest.getForumTitle()))
                .ifPresent(f -> { throw new ConditionException("当前论坛已存在");});
        dbForum.setForumTitle(forumRequest.getForumTitle());
        dbForum.setForumContent(forumRequest.getForumContent());
        forumRepository.save(dbForum);
        return dbForum;
    }
    @SneakyThrows
    public Forum uploadForumImage(Long id, MultipartFile file) {
        Optional.ofNullable(file)
                .filter(f -> !f.isEmpty())
                .orElseThrow(() -> new ConditionException("上传文件不能为空"));
        Forum dbForum = forumRepository.findById(id)
                .orElseThrow(() -> new ConditionException("论坛不存在"));
        dbForum.setForumImage(s3Service.uploadFile(file, S3Constants.FORUMS_IMAGE_PATH));
        forumRepository.save(dbForum);
        return dbForum;
    }
}
