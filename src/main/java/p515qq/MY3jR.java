package p515qq;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public enum MY3jR {
    QR("profile_qr"),
    SCAN("scan_qr"),
    SCAN_LARGE("scan_qr_large"),
    PAY_GRID("pay_grid");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String type;

    MY3jR(String str) {
        this.type = str;
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
