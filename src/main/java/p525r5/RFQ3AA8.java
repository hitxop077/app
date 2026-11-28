package p525r5;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum RFQ3AA8 {
    PUBLISHER_REGISTRATION("publisherRegistration"),
    SUBSCRIBER_REGISTRATION("subscriberRegistration"),
    PARSING_ERROR("parsingError"),
    INVALID_EVENT("invalidEvent"),
    CYCLE_DETECTION("cycleDetection"),
    HANDLE_EVENT("handleEvent"),
    POST_EVENT("postEvent");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    RFQ3AA8(String str) {
        this.value = str;
    }

    public static EnumEntries<RFQ3AA8> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
