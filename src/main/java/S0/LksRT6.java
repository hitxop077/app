package S0;

import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LksRT6 {
    public final boolean aXYSYCVY;
    public final String eszJ2B0a;
    public static final CharSequence eLbhX59K = "{CODE}";
    public static final CharSequence zDWsfFRp = "{RAWCODE}";
    public static final CharSequence ivfTYNl = "{META}";
    public static final CharSequence osx7Pl0E = "{FORMAT}";
    public static final CharSequence dUI84 = "{TYPE}";

    public LksRT6(Uri uri) {
        this.eszJ2B0a = uri.getQueryParameter("ret");
        this.aXYSYCVY = uri.getQueryParameter("raw") != null;
    }
}
