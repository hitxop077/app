package Zg;

import Mg.LksRT6;
import Mg.PaymentHistoryTransactionItems;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.caching.db.uthListing.UthInstrumentEntity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final UthInstrumentEntity aXYSYCVY(LksRT6 instrument, String sourceTxnId) {
        Intrinsics.checkNotNullParameter(instrument, "instrument");
        Intrinsics.checkNotNullParameter(sourceTxnId, "sourceTxnId");
        Integer instrumentType = instrument.getInstrumentType();
        Integer subInstrumentType = instrument.getSubInstrumentType();
        String identifier = instrument.getIdentifier();
        String accountType = instrument.getAccountType();
        return new UthInstrumentEntity(sourceTxnId, instrumentType, subInstrumentType, identifier, (accountType == null || accountType.length() <= 0) ? null : accountType, instrument.getLogoUrl(), instrument.getInstrumentName());
    }

    public final List eszJ2B0a(PaymentHistoryTransactionItems uthListingEntity) {
        Intrinsics.checkNotNullParameter(uthListingEntity, "uthListingEntity");
        List<LksRT6> userInstrumentInfo = uthListingEntity.getUserInstrumentInfo();
        if (userInstrumentInfo == null) {
            return CollectionsKt.emptyList();
        }
        List<LksRT6> list = userInstrumentInfo;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(eszJ2B0a.aXYSYCVY((LksRT6) it2.next(), uthListingEntity.getSourceTxnId()));
        }
        return arrayList;
    }
}
