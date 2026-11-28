package p065c1;

import com.google.zxing.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends MY3jR {
    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public AliKj1I rjljd6i(VI3TfJlk vI3TfJlk) {
        String strOsx7Pl0E = vI3TfJlk.osx7Pl0E();
        if (!strOsx7Pl0E.startsWith("MEBKM:")) {
            return null;
        }
        String strMTWLV = MY3jR.mTWLV("TITLE:", strOsx7Pl0E, true);
        String[] strArrYxejkub = MY3jR.yxejkub("URL:", strOsx7Pl0E, true);
        if (strArrYxejkub == null) {
            return null;
        }
        String str = strArrYxejkub[0];
        if (ItX6BnZf.yxejkub(str)) {
            return new AliKj1I(str, strMTWLV);
        }
        return null;
    }
}
