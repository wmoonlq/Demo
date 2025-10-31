package com.doc.entity.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class EquipmentReservation implements Serializable {
    private Integer id;
    private Integer userId;
    private Integer equipmentId;
    private String applyTime;
    private String useDate;
    private String useReason;
    private String reserveStatus;
    private Integer approveAdmin;
    private String approveTime;
    private String rejectReason;

}