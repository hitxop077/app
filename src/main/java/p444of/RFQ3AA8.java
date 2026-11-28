package p444of;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.model.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final List eszJ2B0a(List instruments) {
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        List list = instruments;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            XbU7b xbU7b = (XbU7b) obj;
            xbU7b.setPaymentIdentifier("S" + i11);
            arrayList.add(xbU7b);
            i10 = i11;
        }
        return arrayList;
    }
}
