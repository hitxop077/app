package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface CPitRVD extends QwG7ExJ, FjjWA4N {
    double c1pvtY();

    void n84TFkA9(double d10);

    default void qLLw0g(double d10) {
        n84TFkA9(d10);
    }

    @Override // androidx.compose.runtime.FjjWA4N
    /* bridge */ /* synthetic */ default void setValue(Object obj) {
        qLLw0g(((Number) obj).doubleValue());
    }

    @Override // androidx.compose.runtime.QwG7ExJ
    default Double getValue() {
        return Double.valueOf(c1pvtY());
    }
}
