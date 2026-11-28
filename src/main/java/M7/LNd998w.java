package M7;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum LNd998w {
    PUSH_NOTIFICATION(1),
    MANDATORY_SECURITY_SHIELD(2),
    AUTH_SET_PASSWORD(3),
    SMS_CONSENT_NUDGE(4),
    AUTH_SIM_CHANGE(5),
    AUTH_SECURITY_SHIELD(6),
    SF_POWERED_INTERSTITIAL_WIDGET(7),
    AUTH_SIGNUP_REMINDER(8),
    DEFAULT(100);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    LNd998w(int i10) {
        this.value = i10;
    }

    public static EnumEntries<LNd998w> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
