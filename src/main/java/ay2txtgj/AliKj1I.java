package ay2txtgj;

import android.text.TextUtils;
import com.google.android.exoplayer2.WRf.SMGb;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AliKj1I {
    public static final Pattern eszJ2B0a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
    public static final Pattern aXYSYCVY = Pattern.compile(SMGb.ZMMkSDVva);

    public static long aXYSYCVY(String str, String str2) {
        long j10;
        if (TextUtils.isEmpty(str)) {
            j10 = -1;
        } else {
            try {
                j10 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 28);
                sb2.append("Unexpected Content-Length [");
                sb2.append(str);
                sb2.append("]");
                t3jmd7k.O5Z56VT6.eLbhX59K("HttpUtil", sb2.toString());
                j10 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j10;
        }
        Matcher matcher = eszJ2B0a.matcher(str2);
        if (!matcher.matches()) {
            return j10;
        }
        try {
            long j11 = (Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(2))) - Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1)))) + 1;
            if (j10 < 0) {
                return j11;
            }
            if (j10 == j11) {
                return j10;
            }
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(str2).length());
            sb3.append("Inconsistent headers [");
            sb3.append(str);
            sb3.append("] [");
            sb3.append(str2);
            sb3.append("]");
            t3jmd7k.O5Z56VT6.rjljd6i("HttpUtil", sb3.toString());
            return Math.max(j10, j11);
        } catch (NumberFormatException unused2) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(str2).length() + 27);
            sb4.append("Unexpected Content-Range [");
            sb4.append(str2);
            sb4.append("]");
            t3jmd7k.O5Z56VT6.eLbhX59K("HttpUtil", sb4.toString());
            return j10;
        }
    }

    public static long eLbhX59K(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = aXYSYCVY.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) t3jmd7k.MY3jR.ivfTYNl(matcher.group(1)));
        }
        return -1L;
    }

    public static String eszJ2B0a(long j10, long j11) {
        if (j10 == 0 && j11 == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("bytes=");
        sb2.append(j10);
        sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
        if (j11 != -1) {
            sb2.append((j10 + j11) - 1);
        }
        return sb2.toString();
    }
}
