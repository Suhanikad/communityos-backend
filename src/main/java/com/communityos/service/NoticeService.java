package com.communityos.service;

import com.communityos.dto.NoticeRequestDTO;
import com.communityos.dto.NoticeResponseDTO;
import com.communityos.entity.Notice;
import com.communityos.repository.NoticeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeService(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    // CREATE NOTICE
    public String createNotice(NoticeRequestDTO request) {

        Notice notice = new Notice();

        notice.setTitle(request.getTitle());
        notice.setDescription(request.getDescription());
        notice.setPublishDate(request.getPublishDate());
        notice.setExpiryDate(request.getExpiryDate());
        notice.setCreatedBy(request.getCreatedBy());
        notice.setSocietyId(request.getSocietyId());

        noticeRepository.save(notice);

        return "Notice Created Successfully";
    }

    // GET ALL NOTICES
    public List<NoticeResponseDTO> getAllNotices() {

        return noticeRepository.findAll()
                .stream()
                .map(notice -> NoticeResponseDTO.builder()
                        .id(notice.getId())
                        .title(notice.getTitle())
                        .description(notice.getDescription())
                        .publishDate(notice.getPublishDate())
                        .expiryDate(notice.getExpiryDate())
                        .createdBy(notice.getCreatedBy())
                        .societyId(notice.getSocietyId())
                        .build())
                .collect(Collectors.toList());
    }

    // GET NOTICE BY ID
    public NoticeResponseDTO getNoticeById(Long id) {

        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found"));

        return NoticeResponseDTO.builder()
                .id(notice.getId())
                .title(notice.getTitle())
                .description(notice.getDescription())
                .publishDate(notice.getPublishDate())
                .expiryDate(notice.getExpiryDate())
                .createdBy(notice.getCreatedBy())
                .societyId(notice.getSocietyId())
                .build();
    }

    // UPDATE NOTICE
    public String updateNotice(Long id, NoticeRequestDTO request) {

        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found"));

        notice.setTitle(request.getTitle());
        notice.setDescription(request.getDescription());
        notice.setPublishDate(request.getPublishDate());
        notice.setExpiryDate(request.getExpiryDate());
        notice.setCreatedBy(request.getCreatedBy());
        notice.setSocietyId(request.getSocietyId());

        noticeRepository.save(notice);

        return "Notice Updated Successfully";
    }

    // DELETE NOTICE
    public String deleteNotice(Long id) {

        Notice notice = noticeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notice not found"));

        noticeRepository.delete(notice);

        return "Notice Deleted Successfully";
    }
}