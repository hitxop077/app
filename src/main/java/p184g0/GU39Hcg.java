package p184g0;

import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.apache.http.Header;
import org.apache.http.HttpMessage;
import org.apache.http.HttpResponse;
import p094d0.MY3jR;
import p123e0.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static final Pattern eszJ2B0a = Pattern.compile("(^|.*\\s)datatransport/\\S+ android/($|\\s.*)");

    public static String aXYSYCVY(HttpResponse httpResponse) {
        String value;
        Header firstHeader = httpResponse.getFirstHeader(SDKConstants.content_type);
        if (firstHeader == null || (value = firstHeader.getValue()) == null) {
            return null;
        }
        return value;
    }

    public static boolean eLbhX59K(String str) {
        return str == null || !eszJ2B0a.matcher(str).matches();
    }

    public static Long eszJ2B0a(HttpMessage httpMessage) {
        try {
            Header firstHeader = httpMessage.getFirstHeader("content-length");
            if (firstHeader != null) {
                return Long.valueOf(Long.parseLong(firstHeader.getValue()));
            }
            return null;
        } catch (NumberFormatException unused) {
            MY3jR.ivfTYNl().eszJ2B0a("The content-length value is not a valid number");
            return null;
        }
    }

    public static void zDWsfFRp(W7Cnq5 w7Cnq5) {
        if (!w7Cnq5.osx7Pl0E()) {
            w7Cnq5.q1ORKN();
        }
        w7Cnq5.aXYSYCVY();
    }
}
