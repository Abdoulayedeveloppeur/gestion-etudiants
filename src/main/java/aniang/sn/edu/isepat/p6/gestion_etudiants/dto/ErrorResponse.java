package aniang.sn.edu.isepat.p6.gestion_etudiants.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {

    private int code;
    private String msg;

}
