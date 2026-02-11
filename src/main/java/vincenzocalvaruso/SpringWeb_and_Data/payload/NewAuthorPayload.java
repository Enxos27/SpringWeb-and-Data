package vincenzocalvaruso.SpringWeb_and_Data.payload;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@ToString
public class NewAuthorPayload {
    private LocalDate birthDate;
    private String name;
    private String surname;
    private String email;
}