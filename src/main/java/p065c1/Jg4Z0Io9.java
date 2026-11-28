package p065c1;

import com.google.zxing.VI3TfJlk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 extends JmXmcSi {
    public static void yxejkub(Collection collection, Collection collection2, String str) {
        int iIndexOf = str.indexOf(59);
        if (iIndexOf < 0) {
            collection.add(str);
            collection2.add(null);
        } else {
            collection.add(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            collection2.add(strSubstring.startsWith("via=") ? strSubstring.substring(4) : null);
        }
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public XR9Xco rjljd6i(VI3TfJlk vI3TfJlk) {
        boolean z10;
        String str;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        String str2 = null;
        if (!strELbhX59K.startsWith("sms:") && !strELbhX59K.startsWith("SMS:") && !strELbhX59K.startsWith("mms:") && !strELbhX59K.startsWith("MMS:")) {
            return null;
        }
        Map mapQLLw0g = JmXmcSi.qLLw0g(strELbhX59K);
        if (mapQLLw0g == null || mapQLLw0g.isEmpty()) {
            z10 = false;
            str = null;
        } else {
            str2 = (String) mapQLLw0g.get("subject");
            str = (String) mapQLLw0g.get(ScanNPayPaymentsConstants.BODY);
            z10 = true;
        }
        int iIndexOf = strELbhX59K.indexOf(63, 4);
        String strSubstring = (iIndexOf < 0 || !z10) ? strELbhX59K.substring(4) : strELbhX59K.substring(4, iIndexOf);
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        int i10 = -1;
        while (true) {
            int i11 = i10 + 1;
            int iIndexOf2 = strSubstring.indexOf(44, i11);
            if (iIndexOf2 <= i10) {
                yxejkub(arrayList, arrayList2, strSubstring.substring(i11));
                return new XR9Xco((String[]) arrayList.toArray(new String[arrayList.size()]), (String[]) arrayList2.toArray(new String[arrayList2.size()]), str2, str);
            }
            yxejkub(arrayList, arrayList2, strSubstring.substring(i11, iIndexOf2));
            i10 = iIndexOf2;
        }
    }
}
