package androidx.work.impl.workers;

import androidx.work.H8UuVVi;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import weea2.HicDZW;
import weea2.JQAVH;
import weea2.JmXmcSi;
import weea2.PGzD6265;
import weea2.RkdvoZ;
import weea2.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final String eszJ2B0a;

    static {
        String strRjljd6i = H8UuVVi.rjljd6i("DiagnosticsWrkr");
        Intrinsics.checkNotNullExpressionValue(strRjljd6i, "tagWithPrefix(\"DiagnosticsWrkr\")");
        eszJ2B0a = strRjljd6i;
    }

    public static final String eLbhX59K(JmXmcSi jmXmcSi, String str, Integer num, String str2) {
        return '\n' + jmXmcSi.eszJ2B0a + "\t " + jmXmcSi.eLbhX59K + "\t " + num + "\t " + jmXmcSi.aXYSYCVY.name() + "\t " + str + "\t " + str2 + '\t';
    }

    public static final String zDWsfFRp(U080F u080f, PGzD6265 pGzD6265, JQAVH jqavh, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            JmXmcSi jmXmcSi = (JmXmcSi) it2.next();
            HicDZW hicDZWELbhX59K = jqavh.eLbhX59K(RkdvoZ.eszJ2B0a(jmXmcSi));
            sb2.append(eLbhX59K(jmXmcSi, CollectionsKt.joinToString$default(u080f.eszJ2B0a(jmXmcSi.eszJ2B0a), ",", null, null, 0, null, null, 62, null), hicDZWELbhX59K != null ? Integer.valueOf(hicDZWELbhX59K.eLbhX59K) : null, CollectionsKt.joinToString$default(pGzD6265.eLbhX59K(jmXmcSi.eszJ2B0a), ",", null, null, 0, null, null, 62, null)));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
