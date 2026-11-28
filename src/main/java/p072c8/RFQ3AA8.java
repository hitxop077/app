package p072c8;

import com.paytmbank.walletnew.utilitycommon.common.model.ContactRecentResponse;
import com.paytmbank.walletnew.utilitycommon.common.model.ResponseItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    public final List aXYSYCVY(List list) {
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ArqY6z arqY6z = (ArqY6z) it2.next();
            String strC = arqY6z.c();
            if (strC == null) {
                strC = "";
            }
            String strE = arqY6z.e();
            if (strE == null) {
                strE = "";
            }
            String strD = arqY6z.d();
            if (strD == null) {
                strD = "";
            }
            String strC2 = arqY6z.c();
            if (strC2 == null) {
                strC2 = "";
            }
            arrayList.add(new XbU7b(strC, strE, null, strD, strC2, arqY6z.a(), arqY6z.f(), 4, null));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (hashSet.add(((XbU7b) obj).zDWsfFRp())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final List eszJ2B0a(ContactRecentResponse contactRecentResponse) {
        List<ResponseItem> responseItems;
        String phoneNumber;
        String name;
        String imageUrl;
        if (contactRecentResponse == null || (responseItems = contactRecentResponse.getResponseItems()) == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(responseItems, 10));
        for (ResponseItem responseItem : responseItems) {
            String str = (responseItem == null || (imageUrl = responseItem.getImageUrl()) == null) ? "" : imageUrl;
            String str2 = (responseItem == null || (name = responseItem.getName()) == null) ? "" : name;
            String str3 = (responseItem == null || (phoneNumber = responseItem.getPhoneNumber()) == null) ? "" : phoneNumber;
            String timestamp = null;
            String strValueOf = String.valueOf(responseItem != null ? responseItem.getAmount() : null);
            if (responseItem != null) {
                timestamp = responseItem.getTimestamp();
            }
            arrayList.add(new ArqY6z(0L, str2, str3, str, strValueOf, timestamp, 1, null));
        }
        return arrayList;
    }
}
