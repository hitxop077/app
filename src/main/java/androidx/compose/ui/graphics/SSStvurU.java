package androidx.compose.ui.graphics;

import android.graphics.Shader;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SSStvurU {
    public static /* synthetic */ Shader aXYSYCVY(long j10, long j11, List list, List list2, int i10, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            list2 = null;
        }
        List list3 = list2;
        if ((i11 & 16) != 0) {
            i10 = RVhqXS.eszJ2B0a.eszJ2B0a();
        }
        return eszJ2B0a(j10, j11, list, list3, i10);
    }

    public static final Shader eLbhX59K(long j10, float f10, List list, List list2, int i10) {
        return ZnYtB8l.aXYSYCVY(j10, f10, list, list2, i10);
    }

    public static final Shader eszJ2B0a(long j10, long j11, List list, List list2, int i10) {
        return ZnYtB8l.eszJ2B0a(j10, j11, list, list2, i10);
    }

    public static final Shader zDWsfFRp(long j10, List list, List list2) {
        return ZnYtB8l.eLbhX59K(j10, list, list2);
    }
}
