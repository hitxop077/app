package Ch;

import Ac.RFQ3AA8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.AAnYcst;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements Eh.MY3jR {
    @Override // Eh.MY3jR
    public Pair aXYSYCVY(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        try {
            String strR5PETn = GTMLoader.eszJ2B0a.r5PETn(featureName);
            if (!StringsKt.contains$default((CharSequence) strR5PETn, (CharSequence) RFQ3AA8.GTM_CONSTANTS_SEPERATER, false, 2, (Object) null)) {
                return null;
            }
            List listSplit$default = StringsKt.split$default((CharSequence) strR5PETn, new char[]{'-'}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
            }
            return new Pair(Integer.valueOf(((Number) arrayList.get(0)).intValue()), Integer.valueOf(((Number) arrayList.get(1)).intValue()));
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    @Override // Eh.MY3jR
    public int eLbhX59K(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return GTMLoader.eszJ2B0a.jwHWK(featureName);
    }

    @Override // Eh.MY3jR
    public List eszJ2B0a(String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        try {
            String strNTsRtF9 = GTMLoader.eszJ2B0a.nTsRtF9(featureName);
            return strNTsRtF9.length() == 0 ? CollectionsKt.emptyList() : StringsKt.split$default((CharSequence) strNTsRtF9, new String[]{","}, false, 0, 6, (Object) null);
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    @Override // Eh.MY3jR
    public String getUserId() {
        return NUIvmoc.uTIfLNK0(AAnYcst.aXYSYCVY().getApplicationContext());
    }
}
