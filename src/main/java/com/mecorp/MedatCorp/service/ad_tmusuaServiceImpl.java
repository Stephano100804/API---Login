package com.mecorp.MedatCorp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mecorp.MedatCorp.entity.ad_tmusua;
import com.mecorp.MedatCorp.repository.ad_tmusuaRepository;

@Service /*CONTIENE LOGICA DEL NEGOCIO*/
public class ad_tmusuaServiceImpl implements ad_tmusuaService {
    
    @Autowired /*INYECCIÓN DE DEPENDENCIAS -- A METODOS PARA USAR, COMO EL ENT EN C#*/ 
    private ad_tmusuaRepository repository;

    @Override /* ES UN COMPILADOR/METODO GENERAL, COMO UN VOID EN C# */
     public List<ad_tmusua> listaUsuario(String co_usua,String no_clav){
        return repository.listaUsuario( co_usua, no_clav);
     }
}
