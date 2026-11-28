package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.JyjRhy;
import androidx.compose.ui.graphics.ZwLPSrZ;
import fxz8mb.O5Z56VT6;
import fxz8mb.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static /* synthetic */ MY3jR aXYSYCVY(ZwLPSrZ zwLPSrZ, long j10, long j11, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            j10 = SFMiYa.aXYSYCVY.eszJ2B0a();
        }
        long j12 = j10;
        if ((i11 & 4) != 0) {
            j11 = O5Z56VT6.eszJ2B0a(zwLPSrZ.getWidth(), zwLPSrZ.getHeight());
        }
        long j13 = j11;
        if ((i11 & 8) != 0) {
            i10 = JyjRhy.eszJ2B0a.eszJ2B0a();
        }
        return eszJ2B0a(zwLPSrZ, j12, j13, i10);
    }

    public static final MY3jR eszJ2B0a(ZwLPSrZ zwLPSrZ, long j10, long j11, int i10) {
        MY3jR mY3jR = new MY3jR(zwLPSrZ, j10, j11, null);
        mY3jR.qLLw0g(i10);
        return mY3jR;
    }
}
