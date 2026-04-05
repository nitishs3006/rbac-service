package in.myapp.rbac.exception;

public class InsufficientPermissionException extends RuntimeException {
    private static final long serialVersionUID = 1L;

	public InsufficientPermissionException(String message) { super(message); }
}
