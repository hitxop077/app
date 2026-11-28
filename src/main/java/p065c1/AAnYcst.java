package p065c1;

import com.google.zxing.VI3TfJlk;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends JmXmcSi {
    public static String[] yxejkub(String str, int i10, String str2, boolean z10) {
        ArrayList arrayList = null;
        for (int i11 = 1; i11 <= i10; i11++) {
            String strDUI84 = JmXmcSi.dUI84(str + i11 + ':', str2, '\r', z10);
            if (strDUI84 == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList(i10);
            }
            arrayList.add(strDUI84);
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: mTWLV, reason: merged with bridge method [inline-methods] */
    public LNd998w rjljd6i(VI3TfJlk vI3TfJlk) {
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.contains("MEMORY") || !strELbhX59K.contains("\r\n")) {
            return null;
        }
        String strDUI84 = JmXmcSi.dUI84("NAME1:", strELbhX59K, '\r', true);
        String strDUI85 = JmXmcSi.dUI84("NAME2:", strELbhX59K, '\r', true);
        String[] strArrYxejkub = yxejkub("TEL", 3, strELbhX59K, true);
        String[] strArrYxejkub2 = yxejkub("MAIL", 3, strELbhX59K, true);
        String strDUI86 = JmXmcSi.dUI84("MEMORY:", strELbhX59K, '\r', false);
        String strDUI87 = JmXmcSi.dUI84("ADD:", strELbhX59K, '\r', true);
        return new LNd998w(JmXmcSi.oZ7qYn(strDUI84), null, strDUI85, strArrYxejkub, null, strArrYxejkub2, null, null, strDUI86, strDUI87 != null ? new String[]{strDUI87} : null, null, null, null, null, null, null);
    }
}
