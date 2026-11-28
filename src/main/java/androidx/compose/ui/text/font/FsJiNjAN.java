package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FsJiNjAN {
    public static final String aXYSYCVY(String str, ZKBAd zKBAd) {
        int iN84TFkA9 = zKBAd.n84TFkA9() / 100;
        if (iN84TFkA9 >= 0 && iN84TFkA9 < 2) {
            return str + "-thin";
        }
        if (2 <= iN84TFkA9 && iN84TFkA9 < 4) {
            return str + "-light";
        }
        if (iN84TFkA9 == 4) {
            return str;
        }
        if (iN84TFkA9 == 5) {
            return str + "-medium";
        }
        if ((6 <= iN84TFkA9 && iN84TFkA9 < 8) || 8 > iN84TFkA9 || iN84TFkA9 >= 11) {
            return str;
        }
        return str + "-black";
    }

    public static final Typeface eLbhX59K(Typeface typeface, GMtmhHQ gMtmhHQ, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? AL02fFI.eszJ2B0a.eszJ2B0a(typeface, gMtmhHQ, context) : typeface;
    }

    public static final QLaNltKD eszJ2B0a() {
        return Build.VERSION.SDK_INT >= 28 ? new CWlPQz9u() : new BgOcqi();
    }
}
