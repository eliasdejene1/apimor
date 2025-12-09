package com.ecc.apimor.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.security.Timestamp;
import java.util.Date;


@Entity
@Table(name = "RIMM_CMP")   // Your Oracle table name
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RimmCmp {

    @Id
    @Column(name = "COD")
    private String cod;

    @Column(name = "NAM")
    private String nam;

    @Column(name = "NAM_AR")
    private String namAr;

    @Column(name = "ADR")
    private String adr;

    @Column(name = "ADR_AR")
    private String adrAr;

    @Column(name = "AD2")
    private String ad2;

    @Column(name = "AD2_AR")
    private String ad2Ar;

    @Column(name = "CITY")
    private String city;

    @Column(name = "AD3")
    private String ad3;

    @Column(name = "AD3_AR")
    private String ad3Ar;

    @Column(name = "AD4")
    private String ad4;

    @Column(name = "AD4_AR")
    private String ad4Ar;

    @Column(name = "TEL")
    private String tel;

    @Column(name = "FAX")
    private String fax;

    @Column(name = "URL")
    private String url;

    @Column(name = "EML")
    private String eml;

    @Column(name = "RSN")
    private String rsn;

    @Column(name = "STA")
    private Integer sta;

    @Column(name = "DOV")
    private Date dov;

    @Column(name = "EOV")
    private Timestamp eov;

    @Column(name = "CUO_COD")
    private String cuoCod;

    @Column(name = "CUO_NAM")
    private String cuoNam;

    @Column(name = "LST_RMK")
    private String lstRmk;

    @Column(name = "MOB")
    private String mob;

    @Column(name = "DLU")
    private Timestamp dlu;

    @Column(name = "MOIC_STA")
    private Integer moicSta;

    @Column(name = "LATA_AGT")
    private Integer lataAgt;

}
