package vincenzocalvaruso.SpringWeb_and_Data.exceptions;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
