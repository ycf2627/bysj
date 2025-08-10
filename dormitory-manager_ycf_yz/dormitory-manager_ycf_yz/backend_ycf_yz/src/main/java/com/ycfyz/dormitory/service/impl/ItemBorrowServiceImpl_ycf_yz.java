package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.entity.ItemBorrow_ycf_yz;
import com.ycfyz.dormitory.entity.Item_ycf_yz;
import com.ycfyz.dormitory.mapper.ItemBorrowMapper_ycf_yz;
import com.ycfyz.dormitory.service.ItemBorrowService_ycf_yz;
import com.ycfyz.dormitory.service.ItemService_ycf_yz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ItemBorrowServiceImpl_ycf_yz implements ItemBorrowService_ycf_yz {
    @Autowired
    private ItemBorrowMapper_ycf_yz itemBorrowMapper_ycf_yz;

    @Autowired
    private ItemService_ycf_yz itemService_ycf_yz;

    @Override
    @Transactional
    public ItemBorrow_ycf_yz borrowItem(Long item_id_ycf_yz, Long student_id_ycf_yz) {
        Item_ycf_yz item = itemService_ycf_yz.getItemById(item_id_ycf_yz);
        if (item == null || !"available".equals(item.getStatus_ycf_yz())) {
            throw new RuntimeException("物品不存在或已被借用");
        }

        ItemBorrow_ycf_yz borrow = new ItemBorrow_ycf_yz();
        borrow.setItem_id_ycf_yz(item_id_ycf_yz);
        borrow.setStudent_id_ycf_yz(String.valueOf(student_id_ycf_yz));
        itemBorrowMapper_ycf_yz.insert(borrow);

        itemService_ycf_yz.updateItemStatus(item_id_ycf_yz, "borrowed");
        return borrow;
    }

    @Override
    @Transactional
    public ItemBorrow_ycf_yz returnItem(Long item_id_ycf_yz, Long student_id_ycf_yz) {
        ItemBorrow_ycf_yz borrow = itemBorrowMapper_ycf_yz.selectById(item_id_ycf_yz);
        if (borrow == null || !borrow.getStudent_id_ycf_yz().equals(String.valueOf(student_id_ycf_yz))) {
            throw new RuntimeException("借用记录不存在或不属于该学生");
        }

        itemBorrowMapper_ycf_yz.updateStatus(borrow.getId_ycf_yz(), "returned", LocalDateTime.now());
        itemService_ycf_yz.updateItemStatus(item_id_ycf_yz, "available");
        return borrow;
    }

    @Override
    public List<ItemBorrow_ycf_yz> getBorrowHistoryByStudentId(String student_id_ycf_yz) {
        return itemBorrowMapper_ycf_yz.selectByStudentId(student_id_ycf_yz);
    }

    @Override
    public ItemBorrow_ycf_yz getBorrowById(Long id_ycf_yz) {
        return itemBorrowMapper_ycf_yz.selectById(id_ycf_yz);
    }

    @Override
    public List<ItemBorrow_ycf_yz> getBorrowHistoryByDormId(Integer dorm_id_ycf_yz) {
        return itemBorrowMapper_ycf_yz.selectByDormId(dorm_id_ycf_yz);
    }

    @Override
    public boolean save_ycf_yz(ItemBorrow_ycf_yz itemBorrow_ycf_yz) {
        return itemBorrowMapper_ycf_yz.insert(itemBorrow_ycf_yz) > 0;
    }

    @Override
    public boolean update_ycf_yz(ItemBorrow_ycf_yz itemBorrow_ycf_yz) {
        return itemBorrowMapper_ycf_yz.update(itemBorrow_ycf_yz) > 0;
    }

    @Override
    public boolean deleteById_ycf_yz(Long id_ycf_yz) {
        return itemBorrowMapper_ycf_yz.deleteById(id_ycf_yz) > 0;
    }
}