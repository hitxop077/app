package androidx.compose.material.ripple;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface VI3TfJlk {
    public static final MY3jR eszJ2B0a = MY3jR.eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final /* synthetic */ MY3jR eszJ2B0a = new MY3jR();

        public final long aXYSYCVY(long j10, boolean z10) {
            return (z10 || ((double) IvVqPzQ.zPJpxWz(j10)) >= 0.5d) ? j10 : ANa7XE.aXYSYCVY.dUI84();
        }

        public final W7Cnq5 eszJ2B0a(long j10, boolean z10) {
            if (z10) {
                return ((double) IvVqPzQ.zPJpxWz(j10)) > 0.5d ? Gyx10a.aXYSYCVY : Gyx10a.eLbhX59K;
            }
            return Gyx10a.zDWsfFRp;
        }
    }

    W7Cnq5 aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10);

    long eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10);
}
