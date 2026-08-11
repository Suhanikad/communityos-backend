package com.communityos.controller;

import com.communityos.dto.NoticeRequestDTO;
import com.communityos.dto.NoticeResponseDTO;
import com.communityos.service.NoticeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notices")
public class NoticeController {

    private final NoticeService noticeService;

    public NoticeController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    // CREATE NOTICE
    @PostMapping
    public String createNotice(@RequestBody NoticeRequestDTO request) {
        return noticeService.createNotice(request);
    }

    // GET ALL NOTICES
    @GetMapping
    public List<NoticeResponseDTO> getAllNotices() {
        return noticeService.getAllNotices();
    }

    // GET NOTICE BY ID
    @GetMapping("/{id}")
    public NoticeResponseDTO getNoticeById(@PathVariable Long id) {
        return noticeService.getNoticeById(id);
    }

    // UPDATE NOTICE
    @PutMapping("/{id}")
    public String updateNotice(@PathVariable Long id,
                               @RequestBody NoticeRequestDTO request) {
        return noticeService.updateNotice(id, request);
    }

    // DELETE NOTICE
    @DeleteMapping("/{id}")
    public String deleteNotice(@PathVariable Long id) {
        return noticeService.deleteNotice(id);
    }
}