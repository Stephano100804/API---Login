package com.mecorp.MedatCorp.service;

import java.util.List;

import com.mecorp.MedatCorp.entity.ad_tmusua;

/*DEFINIMOS METODOS QUE TENDRA NUESTRO SERVICIO HACIENDO EL TRABAJO POR CAPAS*/
public interface ad_tmusuaService {
    
    public abstract List<ad_tmusua> listaUsuario(String co_usua,String no_clav);

}
