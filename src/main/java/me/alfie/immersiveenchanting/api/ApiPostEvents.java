package me.alfie.immersiveenchanting.api;

import me.alfie.immersiveenchanting.api.description.RegisterDescriptionLayoutEvent;
import me.alfie.immersiveenchanting.api.description.TooltipDescriptionExtensions;
public class ApiPostEvents {
    public static void postRegisterTooltipDescriptionsEvent() {
        RegisterDescriptionLayoutEvent.EVENT.invoker().register(
                new RegisterDescriptionLayoutEvent(TooltipDescriptionExtensions::register)
        );
    }
}
