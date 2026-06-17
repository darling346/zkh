package com.fk.reim.common.constant;

public interface BillStatusConstant {
    int DRAFT = 0;      // 草稿
    int PENDING = 1;    // 待审核（原"已完成"改为此含义）
    int CANCELLED = 2;  // 已作废
    int APPROVED = 3;   // 审核通过
    int REJECTED = 4;   // 审核未通过
}
