package androidx.compose.ui.graphics;

import android.graphics.Path;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VX4rr {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[FjpcyPCD.AAnYcst.values().length];
            try {
                iArr[FjpcyPCD.AAnYcst.CounterClockwise.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FjpcyPCD.AAnYcst.Clockwise.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final FjpcyPCD eLbhX59K(Path path) {
        return new Kuh1mAB7(path);
    }

    public static final FjpcyPCD eszJ2B0a() {
        return new Kuh1mAB7(null, 1, 0 == true ? 1 : 0);
    }

    public static final Path.Direction ivfTYNl(FjpcyPCD.AAnYcst aAnYcst) {
        int i10 = MY3jR.eszJ2B0a[aAnYcst.ordinal()];
        if (i10 == 1) {
            return Path.Direction.CCW;
        }
        if (i10 == 2) {
            return Path.Direction.CW;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void zDWsfFRp(String str) {
        throw new IllegalStateException(str);
    }
}
