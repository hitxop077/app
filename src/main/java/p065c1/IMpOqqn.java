package p065c1;

import com.google.zxing.VI3TfJlk;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends JmXmcSi {
    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public RkdvoZ rjljd6i(VI3TfJlk vI3TfJlk) {
        String str;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.startsWith(SFMiYa.CALL_URI_CONSTANT_PREFIX) && !strELbhX59K.startsWith("TEL:")) {
            return null;
        }
        if (strELbhX59K.startsWith("TEL:")) {
            str = SFMiYa.CALL_URI_CONSTANT_PREFIX + strELbhX59K.substring(4);
        } else {
            str = strELbhX59K;
        }
        int iIndexOf = strELbhX59K.indexOf(63, 4);
        return new RkdvoZ(iIndexOf < 0 ? strELbhX59K.substring(4) : strELbhX59K.substring(4, iIndexOf), str, null);
    }
}
