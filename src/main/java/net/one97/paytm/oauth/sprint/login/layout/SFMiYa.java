package net.one97.paytm.oauth.sprint.login.layout;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum SFMiYa {
    NETWORK("network"),
    CACHE(p497q7.SFMiYa.ORDER_SUMMARY_IS_FROM_CACHE);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    SFMiYa(String str) {
        this.label = str;
    }

    public static EnumEntries<SFMiYa> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }
}
