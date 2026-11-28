package p217h2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public enum CuakH3s9 {
    CHAT_HOME(1),
    MLP_HEADER(2);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int screenCode;

    CuakH3s9(int i10) {
        this.screenCode = i10;
    }

    public static EnumEntries<CuakH3s9> getEntries() {
        return $ENTRIES;
    }

    public final int getScreenCode() {
        return this.screenCode;
    }
}
