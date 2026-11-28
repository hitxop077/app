package net.one97.paytm.moneytransfer.sprint.bioauth;

import Mj.UpiCredsAllowed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.transaction.common.models.payment.MTCredsAllowed;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class SFMiYa {
    public static final ArrayList eszJ2B0a(ArrayList arrayList) {
        List listEmptyList;
        if (arrayList != null) {
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                MTCredsAllowed mTCredsAllowed = (MTCredsAllowed) it2.next();
                listEmptyList.add(new UpiCredsAllowed(mTCredsAllowed.getCredsAllowedType(), StringsKt.equals$default(mTCredsAllowed.getCredsAllowedType(), "BIOAUTH", false, 2, null) ? "INITIAL" : mTCredsAllowed.getCredsAllowedSubType(), mTCredsAllowed.getCredsAllowedDType(), mTCredsAllowed.getCredsAllowedDLength(), null, 16, null));
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new ArrayList(listEmptyList);
    }
}
