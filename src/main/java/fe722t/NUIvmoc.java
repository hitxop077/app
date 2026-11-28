package fe722t;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc {
    public static final NUIvmoc O010OlO1O1;
    public static final NUIvmoc OI0Ol00lIIll;

    static {
        NUIvmoc nUIvmoc = new NUIvmoc("SESSION", 0);
        OI0Ol00lIIll = nUIvmoc;
        NUIvmoc nUIvmoc2 = new NUIvmoc("CRYPTO", 1);
        O010OlO1O1 = nUIvmoc2;
        EnumEntriesKt.enumEntries(new NUIvmoc[]{nUIvmoc, nUIvmoc2});
    }

    public NUIvmoc(String str, int i10) {
        super(str, i10);
    }
}
