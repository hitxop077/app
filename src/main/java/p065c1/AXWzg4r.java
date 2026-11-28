package p065c1;

import com.google.zxing.MY3jR;
import com.google.zxing.VI3TfJlk;
import p432o1.IMpOqqn;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r extends JmXmcSi {
    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public O5Z56VT6 rjljd6i(VI3TfJlk vI3TfJlk) {
        MY3jR mY3jRAXYSYCVY = vI3TfJlk.aXYSYCVY();
        if (mY3jRAXYSYCVY != MY3jR.UPC_A && mY3jRAXYSYCVY != MY3jR.UPC_E && mY3jRAXYSYCVY != MY3jR.EAN_8 && mY3jRAXYSYCVY != MY3jR.EAN_13) {
            return null;
        }
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (JmXmcSi.zDWsfFRp(strELbhX59K, strELbhX59K.length())) {
            return new O5Z56VT6(strELbhX59K, (mY3jRAXYSYCVY == MY3jR.UPC_E && strELbhX59K.length() == 8) ? IMpOqqn.jAM6dcNA(strELbhX59K) : strELbhX59K);
        }
        return null;
    }
}
