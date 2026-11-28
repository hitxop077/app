package p574sp;

import android.content.Context;
import android.text.TextUtils;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class MY3jR {
    public static String aXYSYCVY(String str, String str2) {
        if (TextUtils.isEmpty(str) || str.trim().length() <= 0) {
            return (TextUtils.isEmpty(str2) || str2.trim().length() <= 0) ? "" : str2;
        }
        if (TextUtils.isEmpty(str2) || str2.trim().length() <= 0) {
            return str;
        }
        return str + " " + str2;
    }

    public static String eszJ2B0a(Context context) {
        String strAXYSYCVY = aXYSYCVY(Lx1jI.bJd1xA(context), Lx1jI.rD35B(context));
        return TextUtils.isEmpty(strAXYSYCVY) ? "" : strAXYSYCVY;
    }
}
