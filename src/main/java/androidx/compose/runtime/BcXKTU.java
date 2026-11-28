package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface BcXKTU extends BgOcqi, FjjWA4N {
    @Override // androidx.compose.runtime.BgOcqi
    float eszJ2B0a();

    void mTWLV(float f10);

    @Override // androidx.compose.runtime.FjjWA4N
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        zPJpxWz(((Number) obj).floatValue());
    }

    default void zPJpxWz(float f10) {
        mTWLV(f10);
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    default Float getValue() {
        return Float.valueOf(eszJ2B0a());
    }
}
