package p065c1;

import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.zxing.VI3TfJlk;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH extends MY3jR {
    public static final Pattern ivfTYNl = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    public static boolean rJCQt16(String str) {
        return str != null && ivfTYNl.matcher(str).matches() && str.indexOf(64) >= 0;
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public GU39Hcg rjljd6i(VI3TfJlk vI3TfJlk) {
        String[] strArrYxejkub;
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        if (!strELbhX59K.startsWith("MATMSG:") || (strArrYxejkub = MY3jR.yxejkub("TO:", strELbhX59K, true)) == null) {
            return null;
        }
        for (String str : strArrYxejkub) {
            if (!rJCQt16(str)) {
                return null;
            }
        }
        return new GU39Hcg(strArrYxejkub, null, null, MY3jR.mTWLV("SUB:", strELbhX59K, false), MY3jR.mTWLV(DxFIWmn.sMzqLzotH, strELbhX59K, false));
    }
}
