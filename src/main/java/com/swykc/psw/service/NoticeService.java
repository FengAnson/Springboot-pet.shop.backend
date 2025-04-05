package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.controller.support.UserSupport;
import com.swykc.psw.dto.Request.NoticeRequest;
import com.swykc.psw.entity.Notice;
import com.swykc.psw.exception.ConditionException;
import com.swykc.psw.repositories.NoticeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NoticeService {

    private final NoticeRepository noticeRepository;

    private final UserSupport userSupport;

    private final Snowflake snowflake;

    public Notice createNotice(NoticeRequest noticeRequest) {
        Optional.ofNullable(noticeRepository.findByNoticeTitle(noticeRequest.getNoticeTitle()))
                .ifPresent(n -> { throw new ConditionException("当前公告已存在");});
        Notice newNotice = new Notice();
        newNotice.setNoticeId(snowflake.nextId());
        newNotice.setNoticeTitle(noticeRequest.getNoticeTitle());
        newNotice.setNoticeContent(noticeRequest.getNoticeContent());
        newNotice.setCreateBy(userSupport.getCurrentUser());
        noticeRepository.save(newNotice);
        return noticeRepository.findByNoticeTitle(newNotice.getNoticeTitle());
    }

    public Notice updateNotice(Long id, NoticeRequest noticeRequest) {
        Notice dbNotice = noticeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("公告不存在"));
        Optional.ofNullable(noticeRepository.findByNoticeTitle(noticeRequest.getNoticeTitle()))
                .ifPresent(n -> { throw new ConditionException("当前公告已存在");});
        dbNotice.setNoticeTitle(noticeRequest.getNoticeTitle());
        dbNotice.setNoticeContent(noticeRequest.getNoticeContent());
        noticeRepository.save(dbNotice);
        return dbNotice;
    }

}
