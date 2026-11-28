package B7;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public enum Lx1jI {
    IM_WIDTH("imwidth"),
    IM_POLICY("impolicy"),
    IM_FORMAT("imformat");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String param;

    Lx1jI(String str) {
        this.param = str;
    }

    public static EnumEntries<Lx1jI> getEntries() {
        return $ENTRIES;
    }

    public final String getParam() {
        return this.param;
    }
}
