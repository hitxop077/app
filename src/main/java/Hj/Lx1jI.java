package Hj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum Lx1jI {
    PAUSE("PAUSE"),
    RESUME("UNPAUSE"),
    CANCEL("REVOKE"),
    UPDATE("UPDATE"),
    CREATE(PostPaymentConstants.MANDATE_SUBTYPE_CREATE);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    Lx1jI(String str) {
        this.value = str;
    }

    public static EnumEntries<Lx1jI> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
