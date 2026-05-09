package com.school.study.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.school.common.Result;
import com.school.common.ResultCodeEnum;
import com.school.study.entity.StudyResource;
import com.school.study.service.StudyResourceService;
import com.school.user.entity.User;
import com.school.user.service.UserService;
import com.school.service.MinioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/study-resource")
public class StudyResourceController {

    @Autowired
    private StudyResourceService studyResourceService;

    @Autowired
    private UserService userService;

    @Autowired
    private MinioService minioService;

    @GetMapping("/list")
    public Result<?> list(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String schoolId,
            @RequestParam(required = false) Integer status) {
        
        QueryWrapper<StudyResource> queryWrapper = new QueryWrapper<>();
        
        if (keyword != null && !keyword.isEmpty()) {
            queryWrapper.like("title", keyword);
        }
        if (category != null && !category.isEmpty()) {
            queryWrapper.eq("category", category);
        }
        if (schoolId != null && !schoolId.isEmpty()) {
            queryWrapper.eq("school_id", schoolId);
        }
        if (status != null) {
            queryWrapper.eq("status", status);
        }
        
        queryWrapper.orderByDesc("create_time");
        
        IPage<StudyResource> pageResult = studyResourceService.page(
            new Page<>(page, size), queryWrapper);
        
        List<StudyResource> records = pageResult.getRecords();
        for (StudyResource resource : records) {
            if (resource.getUserId() != null) {
                User user = userService.getById(resource.getUserId());
                if (user != null) {
                    resource.setSchoolId(user.getSchoolId());
                }
            }
        }
        
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        StudyResource resource = studyResourceService.getById(id);
        if (resource == null) {
            return Result.error(ResultCodeEnum.NOT_FOUND);
        }
        
        if (resource.getUserId() != null) {
            User user = userService.getById(resource.getUserId());
            if (user != null) {
                resource.setSchoolId(user.getSchoolId());
            }
        }
        
        return Result.success(resource);
    }

    @PostMapping
    public Result<?> add(@RequestBody StudyResource resource) {
        resource.setViewCount(0);
        resource.setDownloadCount(0);
        studyResourceService.save(resource);
        return Result.success();
    }

    @PutMapping
    public Result<?> update(@RequestBody StudyResource resource) {
        studyResourceService.updateById(resource);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        studyResourceService.removeById(id);
        return Result.success();
    }

    @PostMapping("/upload")
    public Result<?> upload(@RequestParam("file") MultipartFile file) {
        try {
            String fileUrl = minioService.uploadFile(file, "images/study-resource");
            return Result.success(fileUrl);
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error(ResultCodeEnum.ERROR);
        }
    }

    @GetMapping("/categories")
    public Result<?> getCategories() {
        List<String> categories = List.of(
            "notes", "exam", "textbook", "course", "software", "other"
        );
        return Result.success(categories);
    }
}
