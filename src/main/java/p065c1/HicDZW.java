package p065c1;

import com.google.zxing.VI3TfJlk;
import java.util.Map;
import java.util.regex.Pattern;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW extends JmXmcSi {
    public static final Pattern ivfTYNl = Pattern.compile(",");

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public GU39Hcg rjljd6i(VI3TfJlk vI3TfJlk) {
        String[] strArr;
        String[] strArr2;
        String str;
        String str2;
        String str3;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.startsWith(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT) && !strELbhX59K.startsWith("MAILTO:")) {
            if (JQAVH.rJCQt16(strELbhX59K)) {
                return new GU39Hcg(strELbhX59K);
            }
            return null;
        }
        String strSubstring = strELbhX59K.substring(7);
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        try {
            String strUYRSwDm = JmXmcSi.uYRSwDm(strSubstring);
            String[] strArrSplit = !strUYRSwDm.isEmpty() ? ivfTYNl.split(strUYRSwDm) : null;
            Map mapQLLw0g = JmXmcSi.qLLw0g(strELbhX59K);
            if (mapQLLw0g != null) {
                if (strArrSplit == null && (str3 = (String) mapQLLw0g.get("to")) != null) {
                    strArrSplit = ivfTYNl.split(str3);
                }
                String str4 = (String) mapQLLw0g.get("cc");
                String[] strArrSplit2 = str4 != null ? ivfTYNl.split(str4) : null;
                String str5 = (String) mapQLLw0g.get("bcc");
                String[] strArrSplit3 = str5 != null ? ivfTYNl.split(str5) : null;
                String str6 = (String) mapQLLw0g.get("subject");
                str2 = (String) mapQLLw0g.get(ScanNPayPaymentsConstants.BODY);
                strArr2 = strArrSplit3;
                strArr = strArrSplit2;
                str = str6;
            } else {
                strArr = null;
                strArr2 = null;
                str = null;
                str2 = null;
            }
            return new GU39Hcg(strArrSplit, strArr, strArr2, str, str2);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
