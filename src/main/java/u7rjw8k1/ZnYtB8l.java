package u7rjw8k1;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ZnYtB8l {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final Uri eszJ2B0a;

    public ZnYtB8l(Uri uri, String str, String str2) {
        this.eszJ2B0a = uri;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
    }

    public String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public Uri eLbhX59K() {
        return this.eszJ2B0a;
    }

    public String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("NavDeepLinkRequest");
        sb2.append("{");
        if (eLbhX59K() != null) {
            sb2.append(" uri=");
            sb2.append(String.valueOf(eLbhX59K()));
        }
        if (eszJ2B0a() != null) {
            sb2.append(" action=");
            sb2.append(eszJ2B0a());
        }
        if (aXYSYCVY() != null) {
            sb2.append(" mimetype=");
            sb2.append(aXYSYCVY());
        }
        sb2.append(" }");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
