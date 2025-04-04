package com.swykc.psw.service;

import cn.hutool.core.lang.Snowflake;
import com.swykc.psw.controller.support.UserSupport;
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

    private final Snowflake snowflake;

    private final UserSupport userSupport;

    public Notice createNotice(Notice notice) {
        Optional.ofNullable(noticeRepository.findByNoticeTitle(notice.getNoticeTitle()))
                .ifPresent(t -> { throw new ConditionException("当前公告已存在");});
        Notice newNotice = new Notice();
        newNotice.setNoticeId(snowflake.nextId());
        newNotice.setNoticeTitle(notice.getNoticeTitle());
        newNotice.setNoticeContent(notice.getNoticeContent());
        newNotice.setCreateBy(userSupport.getCurrentUser());
        noticeRepository.save(newNotice);
        return noticeRepository.findByNoticeTitle(newNotice.getNoticeTitle());
    }

    public Notice updateNotice(Long id, Notice notice) {
        Notice dbNotice = noticeRepository.findById(id)
                .orElseThrow(() -> new ConditionException("公告不存在"));
        Optional.ofNullable(noticeRepository.findByNoticeTitle(notice.getNoticeTitle()))
                .ifPresent(t -> { throw new ConditionException("当前公告已存在");});
        dbNotice.setNoticeTitle(notice.getNoticeTitle());
        dbNotice.setNoticeContent(notice.getNoticeContent());
        noticeRepository.save(dbNotice);
        return dbNotice;
    }
}
