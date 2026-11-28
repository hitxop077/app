package mn8uqm;

import android.net.Uri;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.text.Typography;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public HashMap eszJ2B0a = new HashMap();

    public static AAnYcst dUI84(String str) {
        String strDecode;
        String strSubstring;
        HicDZW.dUI84(str);
        if (!osx7Pl0E(str)) {
            throw new RFQ3AA8("Not a mailto scheme");
        }
        int iIndexOf = str.indexOf(35);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str.indexOf(63);
        if (iIndexOf2 == -1) {
            strDecode = Uri.decode(str.substring(7));
            strSubstring = null;
        } else {
            strDecode = Uri.decode(str.substring(7, iIndexOf2));
            strSubstring = str.substring(iIndexOf2 + 1);
        }
        AAnYcst aAnYcst = new AAnYcst();
        if (strSubstring != null) {
            for (String str2 : strSubstring.split("&")) {
                String[] strArrSplit = str2.split(SFMiYa.EQUAL_TO, 2);
                if (strArrSplit.length != 0) {
                    aAnYcst.eszJ2B0a.put(Uri.decode(strArrSplit[0]).toLowerCase(Locale.ROOT), strArrSplit.length > 1 ? Uri.decode(strArrSplit[1]) : null);
                }
            }
        }
        String strIvfTYNl = aAnYcst.ivfTYNl();
        if (strIvfTYNl != null) {
            strDecode = strDecode + ", " + strIvfTYNl;
        }
        aAnYcst.eszJ2B0a.put("to", strDecode);
        return aAnYcst;
    }

    public static boolean osx7Pl0E(String str) {
        return str != null && str.startsWith(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT);
    }

    public String aXYSYCVY() {
        return (String) this.eszJ2B0a.get(ScanNPayPaymentsConstants.BODY);
    }

    public String eLbhX59K() {
        return (String) this.eszJ2B0a.get("cc");
    }

    public String eszJ2B0a() {
        return (String) this.eszJ2B0a.get("bcc");
    }

    public String ivfTYNl() {
        return (String) this.eszJ2B0a.get("to");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT);
        sb2.append('?');
        for (Map.Entry entry : this.eszJ2B0a.entrySet()) {
            sb2.append(Uri.encode((String) entry.getKey()));
            sb2.append('=');
            sb2.append(Uri.encode((String) entry.getValue()));
            sb2.append(Typography.amp);
        }
        return sb2.toString();
    }

    public String zDWsfFRp() {
        return (String) this.eszJ2B0a.get("subject");
    }
}
