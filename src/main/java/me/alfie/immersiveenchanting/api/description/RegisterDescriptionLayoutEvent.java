package me.alfie.immersiveenchanting.api.description;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

import java.util.function.Consumer;

/**
 * Fired after the client has started to allow other mods to register additional
 * {@link DescriptionLayoutExtension} instances for tooltip rendering.
 *
 * <p>This event is intended as a public extension point for the tooltip description system.
 * Mods should use {@link #register(DescriptionLayoutExtension)} to add their custom extensions.</p>
 */
public class RegisterDescriptionLayoutEvent {
    public static final Event<Listener> EVENT = EventFactory.createArrayBacked(
            Listener.class,
            listeners -> event -> {
                for (Listener listener : listeners) {
                    listener.register(event);
                }
            }
    );

    private final Consumer<DescriptionLayoutExtension> registrar;

    public RegisterDescriptionLayoutEvent(Consumer<DescriptionLayoutExtension> registrar) {
        this.registrar = registrar;
    }

    public void register(DescriptionLayoutExtension extension) {
        registrar.accept(extension);
    }

    @FunctionalInterface
    public interface Listener {
        void register(RegisterDescriptionLayoutEvent event);
    }
}
