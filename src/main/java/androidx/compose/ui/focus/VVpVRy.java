package androidx.compose.ui.focus;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface VVpVRy {
    static /* synthetic */ void osx7Pl0E(VVpVRy vVpVRy, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearFocus");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        vVpVRy.jAM6dcNA(z10);
    }

    void jAM6dcNA(boolean z10);

    boolean rjljd6i(int i10);
}
