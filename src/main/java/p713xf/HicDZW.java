package p713xf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum HicDZW {
    P2M(SDKConstants.P2M),
    P2P("P2P");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    HicDZW(String str) {
        this.value = str;
    }

    public static EnumEntries<HicDZW> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
