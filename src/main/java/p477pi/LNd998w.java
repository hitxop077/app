package p477pi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public enum LNd998w {
    PB_HOME("pb_home"),
    UPI_PB("upi_pb"),
    UPI_CC_PB("upi_cc_pb"),
    UTH_WIDGET("uth_widget");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String source;

    LNd998w(String str) {
        this.source = str;
    }

    public static EnumEntries<LNd998w> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }
}
