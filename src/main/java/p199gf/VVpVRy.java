package p199gf;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum VVpVRy {
    SUGGESTED("suggested"),
    GENERIC(SFMiYa.URL_TYPE_GENERIC),
    AMOUNT_BASED("amount based"),
    TYPED(SFMiYa.DG_ENTRY_METHOD_TYPED),
    PREFILLED("prefilled");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    VVpVRy(String str) {
        this.value = str;
    }

    public static EnumEntries<VVpVRy> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
