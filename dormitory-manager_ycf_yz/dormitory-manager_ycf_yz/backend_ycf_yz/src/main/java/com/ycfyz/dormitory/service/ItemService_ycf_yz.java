package com.ycfyz.dormitory.service;

import com.ycfyz.dormitory.entity.Item_ycf_yz;
import java.util.List;

public interface ItemService_ycf_yz {
    Item_ycf_yz registerItem(Item_ycf_yz item_ycf_yz);

    List<Item_ycf_yz> getItemsByDormId(Long dorm_id_ycf_yz);

    Item_ycf_yz getItemById(Long id_ycf_yz);

    boolean updateItemStatus(Long id_ycf_yz, String status_ycf_yz);
}