package p056bn;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.JQAVH;
import com.paytm.eventflux.sdk.N1vNRFSd;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements JQAVH {
    public static final RFQ3AA8 njNibPNp = new RFQ3AA8();

    public final void aXYSYCVY() {
        N1vNRFSd.eszJ2B0a.yxejkub(this, CollectionsKt.listOf((Object[]) new EventType[]{EventType.SMS_CONSENT_DISMISS, EventType.SMS_FRAUD_SCAN_COMPLETE}));
    }

    public final void eszJ2B0a(EventType eventType, GU39Hcg payload) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(payload, "payload");
        aXYSYCVY();
        N1vNRFSd.eszJ2B0a.uTIfLNK0(this, eventType, payload);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "sms-sdk";
    }
}
