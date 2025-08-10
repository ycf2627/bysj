package com.ycfyz.dormitory.service.impl;

import com.ycfyz.dormitory.entity.Item_ycf_yz;
import com.ycfyz.dormitory.mapper.ItemMapper_ycf_yz;
import com.ycfyz.dormitory.service.ItemService_ycf_yz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ItemServiceImpl_ycf_yz implements ItemService_ycf_yz {
    @Autowired
    private ItemMapper_ycf_yz itemMapper_ycf_yz;

    @Override
    @Transactional
    public Item_ycf_yz registerItem(Item_ycf_yz item_ycf_yz) {
        itemMapper_ycf_yz.insert(item_ycf_yz);
        return item_ycf_yz;
    }

    @Override
    public List<Item_ycf_yz> getItemsByDormId(Long dorm_id_ycf_yz) {
        return itemMapper_ycf_yz.selectByDormId(dorm_id_ycf_yz);
    }

    @Override
    public Item_ycf_yz getItemById(Long id_ycf_yz) {
        return itemMapper_ycf_yz.selectById(id_ycf_yz);
    }

    @Override
    @Transactional
    public boolean updateItemStatus(Long id_ycf_yz, String status_ycf_yz) {
        return itemMapper_ycf_yz.updateStatus(id_ycf_yz, status_ycf_yz) > 0;
    }
}