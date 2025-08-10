package com.ycfyz.dormitory.entity;

import java.util.Date;

public class OperationLog {
    private Integer id_ycf_yz;
    private Integer operator_id_ycf_yz;
    private String operation_type_ycf_yz;
    private String operation_content_ycf_yz;
    private String ip_address_ycf_yz;
    private Date created_at_ycf_yz;

    // getter/setter
    public Integer getId_ycf_yz() {
        return id_ycf_yz;
    }

    public void setId_ycf_yz(Integer id_ycf_yz) {
        this.id_ycf_yz = id_ycf_yz;
    }

    public Integer getOperator_id_ycf_yz() {
        return operator_id_ycf_yz;
    }

    public void setOperator_id_ycf_yz(Integer operator_id_ycf_yz) {
        this.operator_id_ycf_yz = operator_id_ycf_yz;
    }

    public String getOperation_type_ycf_yz() {
        return operation_type_ycf_yz;
    }

    public void setOperation_type_ycf_yz(String operation_type_ycf_yz) {
        this.operation_type_ycf_yz = operation_type_ycf_yz;
    }

    public String getOperation_content_ycf_yz() {
        return operation_content_ycf_yz;
    }

    public void setOperation_content_ycf_yz(String operation_content_ycf_yz) {
        this.operation_content_ycf_yz = operation_content_ycf_yz;
    }

    public String getIp_address_ycf_yz() {
        return ip_address_ycf_yz;
    }

    public void setIp_address_ycf_yz(String ip_address_ycf_yz) {
        this.ip_address_ycf_yz = ip_address_ycf_yz;
    }

    public Date getCreated_at_ycf_yz() {
        return created_at_ycf_yz;
    }

    public void setCreated_at_ycf_yz(Date created_at_ycf_yz) {
        this.created_at_ycf_yz = created_at_ycf_yz;
    }
}