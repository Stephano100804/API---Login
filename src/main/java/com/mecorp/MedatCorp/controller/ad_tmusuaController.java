package com.mecorp.MedatCorp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mecorp.MedatCorp.entity.JwtUtil;
import com.mecorp.MedatCorp.entity.ad_tmusua;
import com.mecorp.MedatCorp.service.ad_tmusuaService;
import java.util.HashMap;
import java.util.Map;

@RestController /*NO DEVUELVE VISTAS HTML, EL FORMATO A DEVOLVER SERA UN FORMATO JSON*/
@RequestMapping("/usuario") /*RUTA PARA HACER LAS CONSULTAS */
public class ad_tmusuaController {
    
    @Autowired
	private ad_tmusuaService usuaService;

   @GetMapping("/login")
    public ResponseEntity<?> login(
        @RequestParam("co_usua") String co_usua,
        @RequestParam("no_clav") String no_clav) {

    List<ad_tmusua> lstSalida = usuaService.listaUsuario(co_usua, no_clav);

    if (lstSalida != null && !lstSalida.isEmpty()) {
        String token = JwtUtil.generarToken(co_usua);

        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Login accepted");
        response.put("token", token);
        return ResponseEntity.ok(response);
    } else {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "error");
        response.put("message", "Login denied");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}
}
