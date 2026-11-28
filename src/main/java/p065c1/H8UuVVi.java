package p065c1;

import com.google.zxing.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi extends JmXmcSi {
    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public XR9Xco rjljd6i(VI3TfJlk vI3TfJlk) {
        String strSubstring;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.startsWith("smsto:") && !strELbhX59K.startsWith("SMSTO:") && !strELbhX59K.startsWith("mmsto:") && !strELbhX59K.startsWith("MMSTO:")) {
            return null;
        }
        String strSubstring2 = strELbhX59K.substring(6);
        int iIndexOf = strSubstring2.indexOf(58);
        if (iIndexOf >= 0) {
            strSubstring = strSubstring2.substring(iIndexOf + 1);
            strSubstring2 = strSubstring2.substring(0, iIndexOf);
        } else {
            strSubstring = null;
        }
        return new XR9Xco(strSubstring2, (String) null, (String) null, strSubstring);
    }
}
