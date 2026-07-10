package SystemITR.JosueGuinea1A.Departamentos.Controller;

import SystemITR.JosueGuinea1A.Departamentos.DTO.DepartamentosDTO;
import SystemITR.JosueGuinea1A.Departamentos.Service.DepartamentosService;
import SystemITR.JosueGuinea1A.Response.ApiResponse;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/departamento")
public class DepartamentosController {


    public DepartamentosController(DepartamentosService service) {
        this.service = service;
    }

    private final DepartamentosService service;

    @PostMapping
    public ResponseEntity<ApiResponse<DepartamentosDTO>> nuevoDepartamento(@Valid @RequestBody DepartamentosDTO json) {
        try {
            //Creamos un objeto DTO porque el service.insertarDatos retornará un objeto de tipo DepartamentosDTO
            DepartamentosDTO objDTO = service.insertarDatos(json);
            if (objDTO == null) {
                log.warn("intento de inserción fallido: " + json);
                ApiResponse respuesta = new ApiResponse(false, "No se pudo completar el proceso de inserción", json);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
            }
            log.info("Nuevos datos de departamento ingresados: " + objDTO);
            ApiResponse respuesta = new ApiResponse(true, "Dato ingresado exitosamente", objDTO);
            return ResponseEntity.ok(respuesta);
        } catch (Exception e) {
            log.error("Error cirtico consulte con el administrador");
            e.printStackTrace();
            ApiResponse<DepartamentosDTO> respuesta = new ApiResponse<>(false, "Error critico" + e.getMessage(), null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DepartamentosDTO>>> obtenerDepartamentos() {
        try {
            List<DepartamentosDTO> listaDTO = service.listarTodos();
            if (listaDTO == null || listaDTO.isEmpty()) {
               ApiResponse<List<DepartamentosDTO>> respuestaExitosa = new ApiResponse<>(true,"Proceso completado",listaDTO);
               return ResponseEntity.ok(respuestaExitosa);
            }
            ApiResponse<List<DepartamentosDTO>> respuestaNoData = new ApiResponse<>(true,"No hay datos para mostrar",null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respuestaNoData);
        } catch (Exception e) {
            log.info("No hay departamentos registrados");
            e.printStackTrace();
            ApiResponse<List<DepartamentosDTO>> respuestaError = new ApiResponse<>(false,"No se pudo obtener los datos" , null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuestaError);
        }

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartamentosDTO>> obtenerDepartamentosPorId(@PathVariable Long id) {
        try {
            DepartamentosDTO dto = service.buscarDepartamento(id);
            if (dto != null) {
            //Armar la respuesta utilizando ApiResponse
                ApiResponse<DepartamentosDTO> respuestaExitosa = new ApiResponse<>(true,"Dato encontrado Exitosamente",dto);
                return ResponseEntity.ok(respuestaExitosa);
            }
            ApiResponse<DepartamentosDTO> noEncontrado = new ApiResponse<>(false,"Datos no encontrados",null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(noEncontrado);
        } catch (Exception e) {
            log.info("No hay departamentos registrados");
            e.printStackTrace();
            ApiResponse<DepartamentosDTO> respuestaError = new ApiResponse<>(false,"No se pudo tener informacion con el id" + id , null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuestaError);
        }
    }
    @DeleteMapping("/{id}")
    public  ResponseEntity<ApiResponse<DepartamentosDTO>> eliminarDepartamentos (@PathVariable Long id) {
        try {
            boolean respuesta = service.eliminarInfo(id);
            if (respuesta) {
                ApiResponse<DepartamentosDTO> respuestaExitosa = new ApiResponse<>(true,"Dato con ID"+id+" eliminado exitosamente " , null);
                return ResponseEntity.status(HttpStatus.NO_CONTENT).body(respuestaExitosa);

            }
            //Las siguientes lineas se ejecutaran solo si la eliminacion no se pudo completar
            ApiResponse<DepartamentosDTO> respuestaNoRealizado = new ApiResponse<>(false,"El proceso de eliminación no se pudo completar" , null);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestaNoRealizado);

        } catch (Exception e) {
            //log es un mensaje que queda registrado en el historial del servidor
            log.error("Error critico, consulte con el administrador");
            e.printStackTrace();
            ApiResponse<DepartamentosDTO> respuestaError = new ApiResponse<>(false,"Error inesperado, consulte con el administrador para solucionar el problema" , null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuestaError);

        }

    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DepartamentosDTO>> actualizarDepartamento(@PathVariable Long id, @Valid @RequestBody DepartamentosDTO dto
    )
    {
        try {
            DepartamentosDTO objdto = service.actualizarInfo(id,dto);
            if (objdto == null) {
                ApiResponse<DepartamentosDTO> respuestanoRealizada = new ApiResponse<>(false, "No se pudo completar el proceso de acutlizacion", null);
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuestanoRealizada);
            }
        }
        catch (Exception e) {
            //log es un mensaje que queda registrado en el historial del servidor
            log.error("Error critico, consulte con el administrador");
            e.printStackTrace();
            ApiResponse<DepartamentosDTO> respuestaError = new ApiResponse<>(false,"Error inesperado, consulte con el administrador para solucionar el problema" , null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuestaError);
        }
    }
}
