package p444of;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.XbU7b;
import p291jf.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    public final N1vNRFSd eszJ2B0a(List instruments, String str) {
        Intrinsics.checkNotNullParameter(instruments, "instruments");
        Object obj = null;
        if (str == null || StringsKt.isBlank(str)) {
            return new N1vNRFSd(instruments, null, 2, null);
        }
        List list = instruments;
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((XbU7b) obj2).getPrefferedAccRefId(), str)) {
                obj = obj2;
                break;
            }
        }
        XbU7b xbU7b = (XbU7b) obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : list) {
            if (!Intrinsics.areEqual(((XbU7b) obj3).getPrefferedAccRefId(), str)) {
                arrayList.add(obj3);
            }
        }
        return new N1vNRFSd(arrayList, xbU7b);
    }
}
