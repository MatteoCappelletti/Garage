package itsincom.matt.service.model;

import lombok.Getter;

@Getter
public class Result {

    private final boolean ok;

    private final String errorMessage;

    private final Integer id;

    private Result (boolean ok, String errorMessage, Integer id) {
        this.ok = ok;
        this.errorMessage = errorMessage;
        this.id = id;
    }

    public static Result success() {
        return new Result(true, null, null);
    }

    public static Result error(String message) {
        return new Result(false, message, null);
    }

    public static Result successWithId(int id) {
        return new Result(true, null, id);
    }
}
