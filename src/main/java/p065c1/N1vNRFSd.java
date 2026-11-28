package p065c1;

import com.google.zxing.VI3TfJlk;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends MY3jR {
    public static String[] jAM6dcNA(String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList(3);
        if (str != null) {
            arrayList.add(str);
        }
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (str3 != null) {
            arrayList.add(str3);
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[size]);
    }

    public static String rJCQt16(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        return str + ' ' + str2;
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public LNd998w rjljd6i(VI3TfJlk vI3TfJlk) {
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.startsWith("BIZCARD:")) {
            return null;
        }
        String strRJCQt16 = rJCQt16(MY3jR.mTWLV("N:", strELbhX59K, true), MY3jR.mTWLV("X:", strELbhX59K, true));
        String strMTWLV = MY3jR.mTWLV("T:", strELbhX59K, true);
        String strMTWLV2 = MY3jR.mTWLV("C:", strELbhX59K, true);
        return new LNd998w(JmXmcSi.oZ7qYn(strRJCQt16), null, null, jAM6dcNA(MY3jR.mTWLV("B:", strELbhX59K, true), MY3jR.mTWLV("M:", strELbhX59K, true), MY3jR.mTWLV("F:", strELbhX59K, true)), null, JmXmcSi.oZ7qYn(MY3jR.mTWLV("E:", strELbhX59K, true)), null, null, null, MY3jR.yxejkub("A:", strELbhX59K, true), null, strMTWLV2, null, strMTWLV, null, null);
    }
}
