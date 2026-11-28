package p065c1;

import com.google.zxing.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk extends JmXmcSi {
    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: yxejkub, reason: merged with bridge method [inline-methods] */
    public U080F rjljd6i(com.google.zxing.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk.aXYSYCVY() != MY3jR.EAN_13) {
            return null;
        }
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (strELbhX59K.length() != 13) {
            return null;
        }
        if (strELbhX59K.startsWith("978") || strELbhX59K.startsWith("979")) {
            return new U080F(strELbhX59K);
        }
        return null;
    }
}
