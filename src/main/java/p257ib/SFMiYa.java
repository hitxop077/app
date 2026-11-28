package p257ib;

import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class SFMiYa {
    public static final UjGBKKw aXYSYCVY(UjGBKKw ujGBKKw, String str) {
        return str != null ? new LksRT6(ujGBKKw, str) : ujGBKKw;
    }

    public static final void eszJ2B0a(int i10) {
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i10).toString());
    }
}
