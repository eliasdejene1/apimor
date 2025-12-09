package com.ecc.apimor.dto;

import lombok.*;

import java.sql.Timestamp;
import java.util.Date;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RimmCmpDTO {
    private String cod;
    private String nam;
    private String namAr;
    private String adr;
    private String adrAr;
    private String ad2;
    private String ad2Ar;
    private String city;
    private String ad3;
    private String ad3Ar;
    private String ad4;
    private String ad4Ar;
    private String tel;
    private String fax;
    private String url;
    private String eml;
    private String rsn;
    private Integer sta;
    private Date dov;
    private Timestamp eov;
    private String cuoCod;
    private String cuoNam;
    private String lstRmk;
    private String mob;
    private Timestamp dlu;
    private Integer moicSta;
    private Integer lataAgt;

}

