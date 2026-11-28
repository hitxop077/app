package p073ca;

import com.paytm.network.CellularNetworkHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static HicDZW eszJ2B0a(String raw) {
        Intrinsics.checkNotNullParameter(raw, "raw");
        ArrayList arrayList = new ArrayList();
        boolean zAreEqual = false;
        boolean zAreEqual2 = false;
        boolean zAreEqual3 = false;
        boolean zAreEqual4 = false;
        boolean zAreEqual5 = false;
        for (String str : SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(raw), AAnYcst.ihueSqAL), N1vNRFSd.ihueSqAL)) {
            if (StringsKt.startsWith$default(str, "FINDING=", false, 2, (Object) null)) {
                List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.removePrefix(str, (CharSequence) "FINDING="), new char[]{'\t'}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 4) {
                    arrayList.add(new MY3jR((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) listSplit$default.get(3)));
                }
            } else if (StringsKt.contains$default((CharSequence) str, '=', false, 2, (Object) null)) {
                String strSubstringBefore$default = StringsKt.substringBefore$default(str, '=', (String) null, 2, (Object) null);
                String strSubstringAfter$default = StringsKt.substringAfter$default(str, '=', (String) null, 2, (Object) null);
                switch (strSubstringBefore$default.hashCode()) {
                    case -733902135:
                        if (strSubstringBefore$default.equals(CellularNetworkHelper.OUTCOME_AVAILABLE)) {
                            zAreEqual = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 959921933:
                        if (strSubstringBefore$default.equals("exec_ashmem")) {
                            zAreEqual4 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 1400780273:
                        if (strSubstringBefore$default.equals("suspicious_memfd")) {
                            zAreEqual3 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 1765056578:
                        if (strSubstringBefore$default.equals("deleted_so")) {
                            zAreEqual2 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                    case 1925088286:
                        if (strSubstringBefore$default.equals("dev_zero_exec")) {
                            zAreEqual5 = Intrinsics.areEqual(strSubstringAfter$default, "true");
                        }
                        break;
                }
            }
        }
        return new HicDZW(zAreEqual, zAreEqual2, zAreEqual3, zAreEqual4, zAreEqual5, arrayList);
    }
}
