package p135ec;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.JQAVH;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd implements JQAVH {
    public static final N1vNRFSd njNibPNp = new N1vNRFSd();

    public final void eszJ2B0a(EventType eventType, GU39Hcg model) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(model, "model");
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        n1vNRFSd.yxejkub(this, CollectionsKt.listOf(eventType));
        n1vNRFSd.uTIfLNK0(this, eventType, model);
        n1vNRFSd.bsO5Vo(this);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return CJRCommonNetworkCall.VerticalId.AUTH.toString();
    }
}
