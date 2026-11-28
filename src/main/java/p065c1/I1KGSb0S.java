package p065c1;

import com.google.zxing.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S extends JmXmcSi {
    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public RNKsLmd rjljd6i(VI3TfJlk vI3TfJlk) {
        String strSubstring;
        String strDUI84;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.startsWith("WIFI:") || (strDUI84 = JmXmcSi.dUI84("S:", (strSubstring = strELbhX59K.substring(5)), ';', false)) == null || strDUI84.isEmpty()) {
            return null;
        }
        String strDUI85 = JmXmcSi.dUI84("P:", strSubstring, ';', false);
        String strDUI86 = JmXmcSi.dUI84("T:", strSubstring, ';', false);
        if (strDUI86 == null) {
            strDUI86 = "nopass";
        }
        return new RNKsLmd(strDUI86, strDUI84, strDUI85, Boolean.parseBoolean(JmXmcSi.dUI84("H:", strSubstring, ';', false)), JmXmcSi.dUI84("I:", strSubstring, ';', false), JmXmcSi.dUI84("A:", strSubstring, ';', false), JmXmcSi.dUI84("E:", strSubstring, ';', false), JmXmcSi.dUI84("H:", strSubstring, ';', false));
    }
}
