package Z0;

import S0.XR9Xco;
import android.app.Activity;
import java.util.Locale;
import p065c1.AliKj1I;
import p065c1.Gyx10a;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends W7Cnq5 {
    public static final String[] qLLw0g = {"otpauth:"};
    public static final int[] q1ORKN = {XR9Xco.button_open_browser, XR9Xco.button_share_by_email, XR9Xco.button_share_by_sms, XR9Xco.button_search_book_contents};

    public Bv3FS(Activity activity, Gyx10a gyx10a) {
        super(activity, gyx10a);
    }

    @Override // Z0.W7Cnq5
    public boolean aXYSYCVY() {
        String lowerCase = ((AliKj1I) osx7Pl0E()).ivfTYNl().toLowerCase(Locale.ENGLISH);
        for (String str : qLLw0g) {
            if (lowerCase.startsWith(str)) {
                return true;
            }
        }
        return false;
    }
}
