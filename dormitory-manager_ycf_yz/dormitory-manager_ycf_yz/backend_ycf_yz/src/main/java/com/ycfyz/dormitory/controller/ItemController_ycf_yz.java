package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.entity.ItemBorrow_ycf_yz;
import com.ycfyz.dormitory.entity.Item_ycf_yz;
import com.ycfyz.dormitory.service.ItemService_ycf_yz;
import com.ycfyz.dormitory.service.ItemBorrowService_ycf_yz;
import com.ycfyz.dormitory.common.Result_ycf_yz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items_ycf_yz")
public class ItemController_ycf_yz {
    @Autowired
    private ItemService_ycf_yz itemService_ycf_yz;

    @Autowired
    private ItemBorrowService_ycf_yz itemBorrowService_ycf_yz;

    @PostMapping
    public Result_ycf_yz<Item_ycf_yz> registerItem(@RequestBody Item_ycf_yz item_ycf_yz) {
        try {
            Item_ycf_yz result = itemService_ycf_yz.registerItem(item_ycf_yz);
            return Result_ycf_yz.success(result);
        } catch (Exception e) {
            return Result_ycf_yz.error(e.getMessage());
        }
    }

    @GetMapping("/dorm/{dorm_id_ycf_yz}")
    public Result_ycf_yz<List<Item_ycf_yz>> getItemsByDormId(@PathVariable Long dorm_id_ycf_yz) {
        try {
            List<Item_ycf_yz> items = itemService_ycf_yz.getItemsByDormId(dorm_id_ycf_yz);
            return Result_ycf_yz.success(items);
        } catch (Exception e) {
            return Result_ycf_yz.error(e.getMessage());
        }
    }

    @PostMapping("/borrow")
    public Result_ycf_yz<Item_ycf_yz> borrowItem(@RequestParam Long item_id_ycf_yz,
            @RequestParam Long student_id_ycf_yz) {
        try {
            ItemBorrow_ycf_yz borrow = itemBorrowService_ycf_yz.borrowItem(item_id_ycf_yz, student_id_ycf_yz);
            return Result_ycf_yz.success(itemService_ycf_yz.getItemById(item_id_ycf_yz));
        } catch (Exception e) {
            return Result_ycf_yz.error(e.getMessage());
        }
    }

    @PostMapping("/return")
    public Result_ycf_yz<Item_ycf_yz> returnItem(@RequestParam Long item_id_ycf_yz,
            @RequestParam Long student_id_ycf_yz) {
        try {
            ItemBorrow_ycf_yz borrow = itemBorrowService_ycf_yz.returnItem(item_id_ycf_yz, student_id_ycf_yz);
            return Result_ycf_yz.success(itemService_ycf_yz.getItemById(item_id_ycf_yz));
        } catch (Exception e) {
            return Result_ycf_yz.error(e.getMessage());
        }
    }

    @GetMapping("/borrow/history/{student_id_ycf_yz}")
    public Result_ycf_yz<List<ItemBorrow_ycf_yz>> getBorrowHistory(@PathVariable String student_id_ycf_yz) {
        try {
            List<ItemBorrow_ycf_yz> history = itemBorrowService_ycf_yz.getBorrowHistoryByStudentId(student_id_ycf_yz);
            return Result_ycf_yz.success(history);
        } catch (Exception e) {
            return Result_ycf_yz.error(e.getMessage());
        }
    }
}