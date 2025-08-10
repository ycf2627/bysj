package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.Student;
import com.ycfyz.dormitory.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/{id_ycf_yz}")
    public Result<Student> getById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(studentService.getById_ycf_yz(id_ycf_yz));
    }

    @GetMapping("/studentId/{studentId_ycf_yz}")
    public Result<Student> getByStudentId_ycf_yz(@PathVariable("studentId_ycf_yz") String studentId_ycf_yz) {
        Student stu = studentService.getByStudentId_ycf_yz(studentId_ycf_yz);
        if (stu == null) {
            return Result.error("未找到该学号学生");
        }
        return Result.success(stu);
    }

    @GetMapping
    public Result<List<Student>> getAll_ycf_yz() {
        return Result.success(studentService.getAll_ycf_yz());
    }

    @GetMapping("/dorm/{dormId_ycf_yz}")
    public Result<List<Student>> getByDormId_ycf_yz(@PathVariable Integer dormId_ycf_yz) {
        return Result.success(studentService.getByDormId_ycf_yz(dormId_ycf_yz));
    }

    @GetMapping("/college/{college}")
    public Result<List<Student>> getByCollege_ycf_yz(@PathVariable String college) {
        return Result.success(studentService.getByCollege_ycf_yz(college));
    }

    @GetMapping("/major/{major}")
    public Result<List<Student>> getByMajor_ycf_yz(@PathVariable String major) {
        return Result.success(studentService.getByMajor_ycf_yz(major));
    }

    @GetMapping("/grade/{grade}")
    public Result<List<Student>> getByGrade_ycf_yz(@PathVariable String grade) {
        return Result.success(studentService.getByGrade_ycf_yz(grade));
    }

    @PostMapping
    public Result<Boolean> save_ycf_yz(@RequestBody Student student) {
        if (student == null) {
            return Result.error("参数不能为空");
        }
        return Result.success(studentService.save_ycf_yz(student));
    }

    @PutMapping("/{id_ycf_yz}")
    public Result<Boolean> update_ycf_yz(@PathVariable Integer id_ycf_yz, @RequestBody Student student) {
        if (student == null) {
            return Result.error("参数不能为空");
        }
        student.setId_ycf_yz(id_ycf_yz);
        return Result.success(studentService.update_ycf_yz(student));
    }

    @DeleteMapping("/{id_ycf_yz}")
    public Result<Boolean> deleteById_ycf_yz(@PathVariable Integer id_ycf_yz) {
        return Result.success(studentService.deleteById_ycf_yz(id_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}/status")
    public Result<Boolean> updateStatus_ycf_yz(@PathVariable Integer id_ycf_yz,
            @RequestParam String status) {
        return Result.success(studentService.updateStatus_ycf_yz(id_ycf_yz, status));
    }

    @PutMapping("/{id_ycf_yz}/dorm")
    public Result<Boolean> updateDormId_ycf_yz(@PathVariable Integer id_ycf_yz,
            @RequestParam Integer dorm_id_ycf_yz) {
        return Result.success(studentService.updateDormId_ycf_yz(id_ycf_yz, dorm_id_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}/password")
    public Result<Boolean> updatePassword_ycf_yz(@PathVariable Integer id_ycf_yz,
            @RequestParam String oldPassword_ycf_yz,
            @RequestParam String newPassword_ycf_yz) {
        Student student = studentService.getById_ycf_yz(id_ycf_yz);
        if (student == null) {
            return Result.error("学生不存在");
        }

        // 明文密码比对
        if (!oldPassword_ycf_yz.equals(student.getPassword_ycf_yz())) {
            return Result.error("旧密码错误");
        }

        // 直接保存新密码
        student.setPassword_ycf_yz(newPassword_ycf_yz);
        return Result.success(studentService.update_ycf_yz(student));
    }

    @PutMapping("/{student_id_ycf_yz}/avatar_ycf_yz")
    public Result<Boolean> updateAvatar_ycf_yz(@PathVariable String student_id_ycf_yz,
            @RequestParam String avatar_ycf_yz) {
        Student student = studentService.getByStudentId_ycf_yz(student_id_ycf_yz);
        if (student == null) {
            return Result.error("学生不存在");
        }
        // 保留原有密码
        String oldPassword = student.getPassword_ycf_yz();
        student.setAvatar_ycf_yz(avatar_ycf_yz);
        student.setPassword_ycf_yz(oldPassword);
        return Result.success(studentService.update_ycf_yz(student));
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Student student) {
        if (student.getStudent_id_ycf_yz() == null || student.getPassword_ycf_yz() == null) {
            return Result.error("学号和密码不能为空");
        }
        Map<String, Object> result = studentService.login_ycf_yz(student.getStudent_id_ycf_yz(),
                student.getPassword_ycf_yz());
        if ((Integer) result.get("code_ycf_yz") == 200) {
            return Result.success(result);
        } else {
            return Result.error((String) result.get("msg_ycf_yz"));
        }
    }

    @PostMapping("/fullscreen")
    public Result<Boolean> handleFullscreen(@RequestBody Map<String, Object> params) {
        try {
            // 这里可以添加全屏相关的业务逻辑
            // 例如：记录全屏状态、更新用户偏好等
            return Result.success(true);
        } catch (Exception e) {
            return Result.error("处理全屏请求失败：" + e.getMessage());
        }
    }
}