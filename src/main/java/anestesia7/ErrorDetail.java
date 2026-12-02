package anestesia7;

public record ErrorDetail(String type, int line, int column, String message) {}