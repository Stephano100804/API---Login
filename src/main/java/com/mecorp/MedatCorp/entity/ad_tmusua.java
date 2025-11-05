package com.mecorp.MedatCorp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "ad_tmusua")
public class ad_tmusua {

    @Id
    @Column(name = "co_usua", length = 15, nullable = false)
    private String co_usua;

    @Column(name = "co_grup", length = 8, nullable = false)
    private String co_grup;

    @Column(name = "co_perf", length = 3, nullable = false)
    private String co_perf;

    @Column(name = "no_usua", length = 50, nullable = false)
    private String no_usua;

    @Column(name = "no_clav", length = 50, nullable = false)
    private String no_clav;

    @Column(name = "nu_telef1", length = 50)
    private String nu_telef1;

    @Column(name = "nu_telef2", length = 10)
    private String nu_telef2;

    @Column(name = "de_correo1", length = 50)
    private String de_correo1;

    @Column(name = "de_correo2", length = 50)
    private String de_correo2;

    @Column(name = "co_sucu_usuario", length = 2, nullable = false)
    private String co_sucu_usuario;

    @Column(name = "no_iniciales_usu", length = 3)
    private String no_iniciales_usu;

    @Column(name = "st_usua", length = 1, nullable = false)
    private String st_usua;

    @Column(name = "st_registro", nullable = false)
    private boolean st_registro;

    @Column(name = "co_usua_crea", length = 15)
    private String co_usua_crea;

    @Column(name = "fe_usua_crea")
    private java.time.LocalDateTime fe_usua_crea;

    @Column(name = "co_usua_modi", length = 15)
    private String co_usua_modi;

    @Column(name = "fe_usua_modi")
    private java.time.LocalDateTime fe_usua_modi;
}
