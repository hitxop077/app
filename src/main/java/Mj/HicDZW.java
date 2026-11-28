package Mj;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public enum HicDZW {
    MOBILE(Ac.RFQ3AA8.GTM_KEY_MOBILE),
    NUMERICID("NUMERICID");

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
