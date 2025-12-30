public class UserValidateException extends RuntimeException {
    public UserValidateException(String message) throws UserValidateException {
        super(message);
    }
}
