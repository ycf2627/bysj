package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.ItemBorrow_ycf_yz;
import java.util.List;

public interface ItemBorrowService_ycf_yz {
    ItemBorrow_ycf_yz borrowItem(Long item_id_ycf_yz, Long student_id_ycf_yz);

    ItemBorrow_ycf_yz returnItem(Long item_id_ycf_yz, Long student_id_ycf_yz);

    List<ItemBorrow_ycf_yz> getBorrowHistoryByStudentId(String studentId);

    ItemBorrow_ycf_yz getBorrowById(Long id);

    // 新增：按宿舍ID查询所有借用记录
    List<ItemBorrow_ycf_yz> getBorrowHistoryByDormId(Integer dormId);

    // 新增：保存借用记录
    boolean save_ycf_yz(ItemBorrow_ycf_yz itemBorrow);

    // 新增：更新借用记录
    boolean update_ycf_yz(ItemBorrow_ycf_yz itemBorrow);

    // 新增：删除借用记录
    boolean deleteById_ycf_yz(Long id_ycf_yz);
}