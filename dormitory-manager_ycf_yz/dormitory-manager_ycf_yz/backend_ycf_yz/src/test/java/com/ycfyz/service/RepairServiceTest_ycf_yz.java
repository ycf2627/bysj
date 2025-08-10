package com.ycfyz.service;

import com.ycfyz.dormitory.entity.Repair;
import com.ycfyz.dormitory.service.RepairService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class RepairServiceTest_ycf_yz {

    @Autowired
    private RepairService repairService;

    @Test
    @Transactional
    public void testCreateRepair_ycf_yz() {
        Repair repair = new Repair();
        repair.setDescription_ycf_yz("水管漏水");
        repair.setStudent_id_ycf_yz(20230001); // 修改为 Integer 类型，与实体类一致
        repair.setStatus_ycf_yz("pending");

        boolean result = repairService.save_ycf_yz(repair);
        assertTrue(result);
        assertNotNull(repair.getId_ycf_yz());
        assertEquals("pending", repair.getStatus_ycf_yz());
    }
}