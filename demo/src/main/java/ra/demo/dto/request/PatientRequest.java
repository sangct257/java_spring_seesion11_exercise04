package ra.demo.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PatientRequest {
    @NotBlank(message = "Ten khong duoc de trong")
    private String name;
    @NotBlank(message = "Email khong duoc de trong")
    private String email;
    @Max(value = 120,message = "Tuoi lon hon 120")
    @NotNull(message = "Tuoi khong duoc de trong")
    private Integer age;
}
