package com.hammasshahid.shorteer.auth;

public class UserAlreadyExistsException extends RuntimeException {
    UserAlreadyExistsException() {
        super();
    }

    UserAlreadyExistsException(String message) {
        super(message);
    }
}
