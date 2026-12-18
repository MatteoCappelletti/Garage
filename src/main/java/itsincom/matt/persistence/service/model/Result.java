package itsincom.matt.persistence.service.model;

import lombok.Getter;

@Getter
public class Result {

    private final boolean ok;

    private final String errorMessage;

    private final Object object;

    private Result (boolean ok, String errorMessage, Object object) {
        this.ok = ok;
        this.errorMessage = errorMessage;
        this.object = object;
    }

    public static Result success() {
        return new Result(true, null, null);
    }

    public static Result error(String message) {
        return new Result(false, message, null);
    }

    public static Result successWithObject(Object obj) { return new Result(true, null, obj); }
}
