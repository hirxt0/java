package delivery.exception;

public final class DeliveryCostException extends RuntimeException {
    public DeliveryCostException() {
        super("Стоимость слишком велика. Введите меньшие параметры.");
    }
}
