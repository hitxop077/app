package p065c1;

import com.google.zxing.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends MY3jR {
    public static String jAM6dcNA(String str) {
        int iIndexOf = str.indexOf(44);
        if (iIndexOf < 0) {
            return str;
        }
        return str.substring(iIndexOf + 1) + ' ' + str.substring(0, iIndexOf);
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public LNd998w rjljd6i(VI3TfJlk vI3TfJlk) {
        String[] strArrYxejkub;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.startsWith("MECARD:") || (strArrYxejkub = MY3jR.yxejkub("N:", strELbhX59K, true)) == null) {
            return null;
        }
        String strJAM6dcNA = jAM6dcNA(strArrYxejkub[0]);
        String strMTWLV = MY3jR.mTWLV("SOUND:", strELbhX59K, true);
        String[] strArrYxejkub2 = MY3jR.yxejkub("TEL:", strELbhX59K, true);
        String[] strArrYxejkub3 = MY3jR.yxejkub("EMAIL:", strELbhX59K, true);
        String strMTWLV2 = MY3jR.mTWLV("NOTE:", strELbhX59K, false);
        String[] strArrYxejkub4 = MY3jR.yxejkub("ADR:", strELbhX59K, true);
        String strMTWLV3 = MY3jR.mTWLV("BDAY:", strELbhX59K, true);
        return new LNd998w(JmXmcSi.oZ7qYn(strJAM6dcNA), null, strMTWLV, strArrYxejkub2, null, strArrYxejkub3, null, null, strMTWLV2, strArrYxejkub4, null, MY3jR.mTWLV("ORG:", strELbhX59K, true), !JmXmcSi.zDWsfFRp(strMTWLV3, 8) ? null : strMTWLV3, null, MY3jR.yxejkub("URL:", strELbhX59K, true), null);
    }
}
