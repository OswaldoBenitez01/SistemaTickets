package OBenitez.SistemaTickets.DTO;

import java.util.List;

public class Result <T> {
    public boolean Correct;
    public String ErrorMessage;
    public Exception ex;
    public T Object;
    public List<T> Objects;
    public int StatusCode;
}