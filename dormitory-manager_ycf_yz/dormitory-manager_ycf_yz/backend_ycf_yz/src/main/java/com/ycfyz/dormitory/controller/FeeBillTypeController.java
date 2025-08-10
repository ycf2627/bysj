package com.ycfyz.dormitory.controller;

import com.ycfyz.dormitory.entity.FeeBillType;
import com.ycfyz.dormitory.service.FeeBillTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/fee_bill_types_ycf_yz")
public class FeeBillTypeController {
    @Autowired
    private FeeBillTypeService service;

    @GetMapping
    public Map<String, Object> list() {
        Map<String, Object> res = new HashMap<>();
        res.put("code_ycf_yz", 200);
        res.put("data_ycf_yz", service.findAll_ycf_yz());
        return res;
    }

    @PostMapping
    public Map<String, Object> add(@RequestBody FeeBillType type) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.insert_ycf_yz(type);
        res.put("code_ycf_yz", ok ? 200 : 400);
        res.put("msg_ycf_yz", ok ? "添加成功" : "添加失败");
        return res;
    }

    @PutMapping
    public Map<String, Object> update(@RequestBody FeeBillType type) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.update_ycf_yz(type);
        res.put("code_ycf_yz", ok ? 200 : 400);
        res.put("msg_ycf_yz", ok ? "修改成功" : "修改失败");
        return res;
    }

    @DeleteMapping("/{id_ycf_yz}")
    public Map<String, Object> delete(@PathVariable Integer id_ycf_yz) {
        Map<String, Object> res = new HashMap<>();
        boolean ok = service.deleteById_ycf_yz(id_ycf_yz);
        res.put("code_ycf_yz", ok ? 200 : 400);
        res.put("msg_ycf_yz", ok ? "删除成功" : "删除失败");
        return res;
    }
}