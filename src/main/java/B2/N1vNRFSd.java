package B2;

import com.paytm.android.chat.utils.GU39Hcg;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public static final N1vNRFSd eszJ2B0a = new N1vNRFSd();
    public static List aXYSYCVY = CollectionsKt.emptyList();
    public static final int eLbhX59K = 8;

    public final void aXYSYCVY(List members) {
        Intrinsics.checkNotNullParameter(members, "members");
        List<com.paytm.android.chat.contact.XbU7b> list = members;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (com.paytm.android.chat.contact.XbU7b xbU7b : list) {
            String phnNo = xbU7b.getPhnNo();
            Intrinsics.checkNotNullExpressionValue(phnNo, "getPhnNo(...)");
            String name = xbU7b.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String phnNo2 = xbU7b.getPhnNo();
            Intrinsics.checkNotNullExpressionValue(phnNo2, "getPhnNo(...)");
            String strOsx7Pl0E = GU39Hcg.osx7Pl0E(null, xbU7b.getPhnNo());
            String photoUri = xbU7b.getPhotoUri();
            if (photoUri == null) {
                photoUri = "";
            }
            arrayList.add(new XbU7b(phnNo, null, name, phnNo2, strOsx7Pl0E, photoUri, 0.0d, null, false, false, false, false, false, false, false, null, false, false, null, false, null, 1572802, null));
        }
        aXYSYCVY = arrayList;
    }

    public final List eszJ2B0a() {
        return aXYSYCVY;
    }
}
