package co.istad.spring14restapii;

public record ProductRequest(
        String name,
        String description,
        Double price,
        Integer quantity
) {
}