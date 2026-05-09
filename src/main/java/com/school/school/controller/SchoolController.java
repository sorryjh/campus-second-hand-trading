package com.school.school.controller;

import com.school.common.Result;
import com.school.school.entity.School;
import com.school.school.service.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/school")
public class SchoolController {

    @Autowired
    private SchoolService schoolService;

    @GetMapping("/list")
    public Result<List<School>> list() {
        List<School> schools = schoolService.list();
        return Result.success(schools);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody School school) {
        schoolService.save(school);
        return Result.success();
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody School school) {
        schoolService.updateById(school);
        return Result.success();
    }

    @DeleteMapping("/delete/{id}")
    public Result<Void> delete(@PathVariable String id) {
        schoolService.removeById(id);
        return Result.success();
    }
}
