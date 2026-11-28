package androidx.compose.ui.graphics;

import android.graphics.ColorFilter;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CpUzy {
    public static final MY3jR aXYSYCVY = new MY3jR(null);
    public final ColorFilter eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CpUzy aXYSYCVY(MY3jR mY3jR, long j10, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                i10 = CuakH3s9.eszJ2B0a.mK94T();
            }
            return mY3jR.eszJ2B0a(j10, i10);
        }

        public final CpUzy eszJ2B0a(long j10, int i10) {
            return new IJQvNt(j10, i10, (DefaultConstructorMarker) null);
        }

        public MY3jR() {
        }
    }

    public CpUzy(ColorFilter colorFilter) {
        this.eszJ2B0a = colorFilter;
    }

    public final ColorFilter eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
