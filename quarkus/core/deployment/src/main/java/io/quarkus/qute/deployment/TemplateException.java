package io.quarkus.qute.deployment;

import java.io.Serial;

public class TemplateException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1336799943548973690L;

    public TemplateException(String message) {
        super(message);
    }

}
