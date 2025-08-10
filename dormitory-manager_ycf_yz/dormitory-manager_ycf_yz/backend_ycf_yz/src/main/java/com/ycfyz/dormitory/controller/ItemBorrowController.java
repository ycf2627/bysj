package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.common.response.Result;
import com.ycfyz.dormitory.entity.ItemBorrow_ycf_yz;
import com.ycfyz.dormitory.service.ItemBorrowService_ycf_yz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/item_borrows_ycf_yz")
public class ItemBorrowController {
    @Autowired
    private ItemBorrowService_ycf_yz service;

    @PostMapping
    public Result<Boolean> create_ycf_yz(@RequestBody ItemBorrow_ycf_yz itemBorrow) {
        if (itemBorrow.getStudent_id_ycf_yz() == null ||
                itemBorrow.getItem_id_ycf_yz() == null ||
                itemBorrow.getBorrow_time_ycf_yz() == null ||
                itemBorrow.getExpected_return_time_ycf_yz() == null) {
            return Result.error("借用信息不完整");
        }
        return Result.success(service.save_ycf_yz(itemBorrow));
    }

    @GetMapping("/student/{studentId_ycf_yz}")
    public Result<List<ItemBorrow_ycf_yz>> getByStudentId_ycf_yz(@PathVariable String studentId_ycf_yz) {
        return Result.success(service.getBorrowHistoryByStudentId(studentId_ycf_yz));
    }

    @GetMapping("/dorm/{dormId_ycf_yz}")
    public Result<List<ItemBorrow_ycf_yz>> getByDormId_ycf_yz(@PathVariable Integer dormId_ycf_yz) {
        return Result.success(service.getBorrowHistoryByDormId(dormId_ycf_yz));
    }

    @GetMapping("/{id_ycf_yz}")
    public Result<ItemBorrow_ycf_yz> getById_ycf_yz(@PathVariable Long id_ycf_yz) {
        return Result.success(service.getBorrowById(id_ycf_yz));
    }

    @PutMapping("/{id_ycf_yz}/return")
    public Result<Boolean> returnItem_ycf_yz(@PathVariable Long id_ycf_yz) {
        ItemBorrow_ycf_yz borrow = service.getBorrowById(id_ycf_yz);
        if (borrow == null) {
            return Result.error("借用记录不存在");
        }
        if ("已归还".equals(borrow.getStatus_ycf_yz())) {
            return Result.error("物品已归还");
        }
        borrow.setStatus_ycf_yz("已归还");
        borrow.setActual_return_time_ycf_yz(new java.util.Date().toString());
        return Result.success(service.update_ycf_yz(borrow));
    }

    @PutMapping("/{id_ycf_yz}")
    public Result<Boolean> update_ycf_yz(@PathVariable Long id_ycf_yz, @RequestBody ItemBorrow_ycf_yz itemBorrow) {
        if (itemBorrow == null) {
            return Result.error("参数不能为空");
        }
        itemBorrow.setId_ycf_yz(id_ycf_yz);
        return Result.success(service.update_ycf_yz(itemBorrow));
    }

    @DeleteMapping("/{id_ycf_yz}")
    public Result<Boolean> deleteById_ycf_yz(@PathVariable Long id_ycf_yz) {
        return Result.success(service.deleteById_ycf_yz(id_ycf_yz));
    }

    @PostMapping("/borrow")
    public Result<ItemBorrow_ycf_yz> borrowItem(@RequestParam Long item_id_ycf_yz,
            @RequestParam Long student_id_ycf_yz) {
        return Result.success(service.borrowItem(item_id_ycf_yz, student_id_ycf_yz));
    }

    @PostMapping("/return")
    public Result<ItemBorrow_ycf_yz> returnItem(@RequestParam Long item_id_ycf_yz,
            @RequestParam Long student_id_ycf_yz) {
        return Result.success(service.returnItem(item_id_ycf_yz, student_id_ycf_yz));
    }
}