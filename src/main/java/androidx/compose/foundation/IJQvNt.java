package androidx.compose.foundation;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface IJQvNt {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final IJQvNt eszJ2B0a() {
            if (ZTkvew3.zDWsfFRp(0, 1, null)) {
                return Build.VERSION.SDK_INT == 28 ? D4KLUvX.aXYSYCVY : KpPYc30.aXYSYCVY;
            }
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }

    boolean aXYSYCVY();

    CuakH3s9 eszJ2B0a(View view, boolean z10, long j10, float f10, float f11, boolean z11, fxz8mb.LNd998w lNd998w, float f12);
}
