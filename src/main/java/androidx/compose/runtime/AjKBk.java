package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AjKBk extends AL02fFI, FjjWA4N {
    void dUI84(int i10);

    default void rjljd6i(int i10) {
        dUI84(i10);
    }

    @Override // androidx.compose.runtime.FjjWA4N
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        rjljd6i(((Number) obj).intValue());
    }

    @Override // androidx.compose.runtime.AL02fFI
    int zDWsfFRp();

    @Override // androidx.compose.runtime.QwG7ExJ
    default Integer getValue() {
        return Integer.valueOf(zDWsfFRp());
    }
}
