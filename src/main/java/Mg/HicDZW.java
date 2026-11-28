package Mg;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public enum HicDZW {
    AUTOMATIC("automatic"),
    FLOATING_CTA("CTA clicked"),
    RETRY_CTA("retry");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String label;

    HicDZW(String str) {
        this.label = str;
    }

    public static EnumEntries<HicDZW> getEntries() {
        return $ENTRIES;
    }

    public final String getLabel() {
        return this.label;
    }
}
