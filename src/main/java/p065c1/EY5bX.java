package p065c1;

import com.google.zxing.VI3TfJlk;
import java.util.List;
import net.one97.paytm.common.entity.wallet.CJRQRScanResultModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class EY5bX extends JmXmcSi {
    public static String jAM6dcNA(String str) {
        if (str != null) {
            return (str.startsWith(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT) || str.startsWith("MAILTO:")) ? str.substring(7) : str;
        }
        return str;
    }

    public static String[] mTWLV(CharSequence charSequence, String str, boolean z10) {
        List listRtsRj = ZKBAd.rtsRj(charSequence, str, z10, false);
        if (listRtsRj == null || listRtsRj.isEmpty()) {
            return null;
        }
        int size = listRtsRj.size();
        String[] strArr = new String[size];
        for (int i10 = 0; i10 < size; i10++) {
            strArr[i10] = (String) ((List) listRtsRj.get(i10)).get(0);
        }
        return strArr;
    }

    public static String yxejkub(CharSequence charSequence, String str, boolean z10) {
        List listJAM6dcNA = ZKBAd.jAM6dcNA(charSequence, str, z10, false);
        if (listJAM6dcNA == null || listJAM6dcNA.isEmpty()) {
            return null;
        }
        return (String) listJAM6dcNA.get(0);
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 rjljd6i(VI3TfJlk vI3TfJlk) {
        double d10;
        double d11;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (strELbhX59K.indexOf("BEGIN:VEVENT") < 0) {
            return null;
        }
        String strYxejkub = yxejkub("SUMMARY", strELbhX59K, true);
        String strYxejkub2 = yxejkub("DTSTART", strELbhX59K, true);
        if (strYxejkub2 == null) {
            return null;
        }
        String strYxejkub3 = yxejkub("DTEND", strELbhX59K, true);
        String strYxejkub4 = yxejkub("DURATION", strELbhX59K, true);
        String strYxejkub5 = yxejkub("LOCATION", strELbhX59K, true);
        String strJAM6dcNA = jAM6dcNA(yxejkub("ORGANIZER", strELbhX59K, true));
        String[] strArrMTWLV = mTWLV("ATTENDEE", strELbhX59K, true);
        if (strArrMTWLV != null) {
            for (int i10 = 0; i10 < strArrMTWLV.length; i10++) {
                strArrMTWLV[i10] = jAM6dcNA(strArrMTWLV[i10]);
            }
        }
        String strYxejkub6 = yxejkub(CJRQRScanResultModel.DESCRIPTION, strELbhX59K, true);
        String strYxejkub7 = yxejkub("GEO", strELbhX59K, true);
        if (strYxejkub7 == null) {
            d10 = Double.NaN;
            d11 = Double.NaN;
        } else {
            int iIndexOf = strYxejkub7.indexOf(59);
            if (iIndexOf < 0) {
                return null;
            }
            try {
                d10 = Double.parseDouble(strYxejkub7.substring(0, iIndexOf));
                d11 = Double.parseDouble(strYxejkub7.substring(iIndexOf + 1));
            } catch (NumberFormatException | IllegalArgumentException unused) {
                return null;
            }
        }
        return new W7Cnq5(strYxejkub, strYxejkub2, strYxejkub3, strYxejkub4, strYxejkub5, strJAM6dcNA, strArrMTWLV, strYxejkub6, d10, d11);
    }
}
