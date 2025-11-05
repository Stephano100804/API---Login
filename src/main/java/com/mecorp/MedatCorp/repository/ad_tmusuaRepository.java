package com.mecorp.MedatCorp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.mecorp.MedatCorp.entity.*;

/*COMUNICACIÓN CON LA BASE DE DATOS */
public interface ad_tmusuaRepository extends JpaRepository<ad_tmusua, String> {

    @Query("select c from ad_tmusua c where c.co_usua = ?1 and c.no_clav=?2")
	public abstract List<ad_tmusua> listaUsuario(String co_usua,String no_clav);
}
