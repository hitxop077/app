package yowbxd6;

import android.text.method.PasswordTransformationMethod;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import kotlin.text.CharsKt;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public static final boolean dUI84(View view) {
        if (btgy23u.MY3jR.zDWsfFRp(LNd998w.class)) {
            return false;
        }
        try {
            if (!(view instanceof TextView)) {
                return false;
            }
            LNd998w lNd998w = eszJ2B0a;
            return lNd998w.eLbhX59K((TextView) view) || lNd998w.eszJ2B0a((TextView) view) || lNd998w.zDWsfFRp((TextView) view) || lNd998w.osx7Pl0E((TextView) view) || lNd998w.ivfTYNl((TextView) view) || lNd998w.aXYSYCVY((TextView) view);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, LNd998w.class);
            return false;
        }
    }

    public final boolean aXYSYCVY(TextView textView) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 32) {
                return true;
            }
            String strQLLw0g = XbU7b.qLLw0g(textView);
            if (strQLLw0g != null && strQLLw0g.length() != 0) {
                return Patterns.EMAIL_ADDRESS.matcher(strQLLw0g).matches();
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean eLbhX59K(TextView textView) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            if (textView.getInputType() == 128) {
                return true;
            }
            return textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean eszJ2B0a(TextView textView) {
        int i10;
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            String strReplace = new Regex("\\s").replace(XbU7b.qLLw0g(textView), "");
            int length = strReplace.length();
            if (length >= 12 && length <= 19) {
                int i11 = length - 1;
                if (i11 >= 0) {
                    boolean z10 = false;
                    i10 = 0;
                    while (true) {
                        int i12 = i11 - 1;
                        char cCharAt = strReplace.charAt(i11);
                        if (!Character.isDigit(cCharAt)) {
                            return false;
                        }
                        int iDigitToInt = CharsKt.digitToInt(cCharAt);
                        if (z10 && (iDigitToInt = iDigitToInt * 2) > 9) {
                            iDigitToInt = (iDigitToInt % 10) + 1;
                        }
                        i10 += iDigitToInt;
                        z10 = !z10;
                        if (i12 < 0) {
                            break;
                        }
                        i11 = i12;
                    }
                } else {
                    i10 = 0;
                }
                if (i10 % 10 == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean ivfTYNl(TextView textView) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 3;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean osx7Pl0E(TextView textView) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 112;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }

    public final boolean zDWsfFRp(TextView textView) {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return false;
        }
        try {
            return textView.getInputType() == 96;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
            return false;
        }
    }
}
