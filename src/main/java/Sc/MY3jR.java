package Sc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum MY3jR {
    CLICK(SFConstants.CLICK),
    BACK_CLICK("back"),
    LONGCLICK("name");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String eventName;

    MY3jR(String str) {
        this.eventName = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getEventName() {
        return this.eventName;
    }
}
