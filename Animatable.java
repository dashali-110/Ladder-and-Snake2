public interface Animatable {
    default void animate() {
        System.out.println("Default animation...");
    }
}