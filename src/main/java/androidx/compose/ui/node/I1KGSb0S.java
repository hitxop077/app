package androidx.compose.ui.node;

import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class I1KGSb0S {
    public static final fxz8mb.LNd998w eszJ2B0a = fxz8mb.XbU7b.aXYSYCVY(1.0f, 0.0f, 2, null);

    public static final PNhZ1c aXYSYCVY(EY5bX eY5bX) {
        PNhZ1c pNhZ1cIQPti = eY5bX.iQPti();
        if (pNhZ1cIQPti != null) {
            return pNhZ1cIQPti;
        }
        hery3p.MY3jR.eLbhX59K("LayoutNode should be attached to an owner");
        throw new KotlinNothingValueException();
    }
}
