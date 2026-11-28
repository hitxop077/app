package Yg;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.passbook.caching.db.uthListing.relation.OfflineTxnStatusModel;
import p289jd.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class MY3jR {
    public static final Bv3FS eszJ2B0a(OfflineTxnStatusModel offlineTxnStatusModel) {
        Intrinsics.checkNotNullParameter(offlineTxnStatusModel, "<this>");
        String status = offlineTxnStatusModel.getStatus();
        if (status != null) {
            if (status.length() == 0) {
                status = null;
            }
            if (status != null) {
                if (StringsKt.equals(status, "SUCCESS", true)) {
                    return Bv3FS.SUCCESS;
                }
                return StringsKt.equals(status, "FAILURE", true) ? Bv3FS.FAILURE : Bv3FS.PENDING;
            }
        }
        return null;
    }
}
