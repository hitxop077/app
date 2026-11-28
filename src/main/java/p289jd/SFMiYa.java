package p289jd;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum SFMiYa {
    DEFAULT(0),
    NFC_MODE(1);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int mode;

    SFMiYa(int i10) {
        this.mode = i10;
    }

    public static EnumEntries<SFMiYa> getEntries() {
        return $ENTRIES;
    }

    public final int getMode() {
        return this.mode;
    }
}
