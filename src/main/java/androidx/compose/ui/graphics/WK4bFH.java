package androidx.compose.ui.graphics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface WK4bFH {
    static /* synthetic */ boolean aXYSYCVY(WK4bFH wK4bFH, float f10, float f11, FjpcyPCD fjpcyPCD, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSegment");
        }
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return wK4bFH.eszJ2B0a(f10, f11, fjpcyPCD, z10);
    }

    void eLbhX59K(FjpcyPCD fjpcyPCD, boolean z10);

    boolean eszJ2B0a(float f10, float f11, FjpcyPCD fjpcyPCD, boolean z10);

    float getLength();
}
