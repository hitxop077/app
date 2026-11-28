package p065c1;

import com.google.zxing.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GMtmhHQ extends JmXmcSi {
    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public AliKj1I rjljd6i(VI3TfJlk vI3TfJlk) {
        int iIndexOf;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if ((strELbhX59K.startsWith("urlto:") || strELbhX59K.startsWith("URLTO:")) && (iIndexOf = strELbhX59K.indexOf(58, 6)) >= 0) {
            return new AliKj1I(strELbhX59K.substring(iIndexOf + 1), iIndexOf > 6 ? strELbhX59K.substring(6, iIndexOf) : null);
        }
        return null;
    }
}
