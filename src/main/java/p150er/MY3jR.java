package p150er;

import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.JQAVH;
import com.paytm.eventflux.sdk.N1vNRFSd;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR implements JQAVH {
    public static final MY3jR njNibPNp = new MY3jR();
    public static String vo5p9AUA = "";
    public static final int gmzPK = 8;

    public final void aXYSYCVY(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        vo5p9AUA = name;
    }

    public final synchronized void eszJ2B0a(HicDZW hicDZW, String jsonString) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        if (hicDZW == null) {
            return;
        }
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        n1vNRFSd.yxejkub(this, CollectionsKt.listOf(hicDZW));
        n1vNRFSd.uYRSwDm(this, jsonString);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return vo5p9AUA;
    }
}
