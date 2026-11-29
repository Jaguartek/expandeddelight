package ianm1647.expandeddelight.common.event;

public class EDEvents {

    public static void register() {
        StripLogEvent.init();
        MilkGoatEvent.init();
        EDLootEvents.init();
        FruitPlaceEvent.init();
        MelonJuiceEvent.init();
    }

}
