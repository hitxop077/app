package W3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum Bv3FS {
    BORDER_ONLY("borderOnly"),
    BORDER_AND_FALLBACK("borderAndFallback"),
    BORDER_AND_BOUNDARY_AND_FALLBACK("borderAndBoundaryAndFallback"),
    BORDER_AND_BOUNDARY_AND_FALLBACK_FOR_PAYTM_ONLY("borderAndBoundaryAndFallbackPaytmOnlyQR_v2"),
    DIFFERENT_ANIMATION_FOR_3PQR("differentAnimForPaytmAnd3PQR_v2"),
    PAYTM_BORDER_AND_BOUNDARY_AND_FALLBACK("paytmBorderAndBoundaryAndFallback");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    Bv3FS(String str) {
        this.value = str;
    }

    public static EnumEntries<Bv3FS> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
