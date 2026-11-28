package p016ad;

import Kc.XbU7b;
import android.content.Context;
import android.graphics.Typeface;
import z6zhp7pd.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p016ad.MY3jR.values().length];
            try {
                iArr[p016ad.MY3jR.INTER_REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p016ad.MY3jR.INTER_MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p016ad.MY3jR.INTER_SEMI_BOLD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p016ad.MY3jR.INTER_BOLD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final Typeface eszJ2B0a(Context context, p016ad.MY3jR mY3jR) {
        if (context == null) {
            return Typeface.DEFAULT;
        }
        int i10 = mY3jR == null ? -1 : MY3jR.eszJ2B0a[mY3jR.ordinal()];
        if (i10 == 1) {
            return GU39Hcg.oZ7qYn(context, XbU7b.inter_regular);
        }
        if (i10 == 2) {
            return GU39Hcg.oZ7qYn(context, XbU7b.inter_medium);
        }
        if (i10 != 3) {
            return i10 != 4 ? Typeface.DEFAULT : GU39Hcg.oZ7qYn(context, XbU7b.inter_bold);
        }
        return GU39Hcg.oZ7qYn(context, XbU7b.inter_semi_bold);
    }
}
