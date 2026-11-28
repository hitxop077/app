package androidx.compose.ui.node;

import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd implements androidx.compose.ui.focus.NUIvmoc {
    public static Boolean aXYSYCVY;
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();

    @Override // androidx.compose.ui.focus.NUIvmoc
    public boolean c1pvtY() {
        Boolean bool = aXYSYCVY;
        if (bool != null) {
            return bool.booleanValue();
        }
        hery3p.MY3jR.eLbhX59K("canFocus is read before it is written");
        throw new KotlinNothingValueException();
    }

    public final boolean eLbhX59K() {
        return aXYSYCVY != null;
    }

    @Override // androidx.compose.ui.focus.NUIvmoc
    public void rtsRj(boolean z10) {
        aXYSYCVY = Boolean.valueOf(z10);
    }

    public final void zDWsfFRp() {
        aXYSYCVY = null;
    }
}
