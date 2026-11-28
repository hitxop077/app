package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final GJpNs6 aXYSYCVY(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(394957799, i10, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:196)");
        }
        GJpNs6 gJpNs6D3penA = sFMiYa.d3penA();
        if (gJpNs6D3penA == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        sFMiYa.uTIfLNK0(gJpNs6D3penA);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return gJpNs6D3penA;
    }

    public static final void eLbhX59K() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final int eszJ2B0a(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(524444915, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:228)");
        }
        int iYiLiUsMh = sFMiYa.yiLiUsMh();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return iYiLiUsMh;
    }

    public static final O5Z56VT6 zDWsfFRp(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1165786124, i10, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:484)");
        }
        O5Z56VT6 o5z56vt6Yxejkub = sFMiYa.yxejkub();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return o5z56vt6Yxejkub;
    }
}
