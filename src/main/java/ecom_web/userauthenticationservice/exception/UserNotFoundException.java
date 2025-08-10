package ecom_web.userauthenticationservice.exception;

public class UserNotFoundException extends Exception {
    private String email;
    public UserNotFoundException(String email,String message) {
        super(message);
    }
}
