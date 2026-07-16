package com.billing.billingapp.productcatalogservice;

import com.billing.billingapp.commonlibrary.BaseEntity;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
public class TariffPlan extends BaseEntity {

    private String code;

    private String name;

    private BigDecimal voiceRate;

    private BigDecimal smsRate;

    private BigDecimal dataRate;
}