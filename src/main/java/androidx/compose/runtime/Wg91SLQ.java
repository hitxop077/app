package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface Wg91SLQ extends IJQvNt, FjjWA4N {
    @Override // androidx.compose.runtime.IJQvNt
    long ivfTYNl();

    void nyeBEo(long j10);

    default void oZ7qYn(long j10) {
        nyeBEo(j10);
    }

    @Override // androidx.compose.runtime.FjjWA4N
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        oZ7qYn(((Number) obj).longValue());
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    default Long getValue() {
        return Long.valueOf(ivfTYNl());
    }
}
