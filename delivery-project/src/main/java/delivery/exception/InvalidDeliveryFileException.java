package delivery.exception;

public final class InvalidDeliveryFileException extends Exception {
    public InvalidDeliveryFileException(long row, Throwable cause) {
        super("Некорректная запись в deliveries.csv, строка " + row + ": " + cause.getMessage(), cause);
    }
}
