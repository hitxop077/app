package p465p5;

import com.paytm.eventflux.sdk.GU39Hcg;
import com.paytm.eventflux.sdk.JQAVH;
import com.paytm.eventflux.sdk.N1vNRFSd;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements JQAVH {
    public static final MY3jR njNibPNp = new MY3jR();

    public final void aXYSYCVY(EventType eventType, GU39Hcg eventModel) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventModel, "eventModel");
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        n1vNRFSd.yxejkub(this, CollectionsKt.listOf(eventType));
        n1vNRFSd.uTIfLNK0(this, eventType, eventModel);
        n1vNRFSd.bsO5Vo(this);
    }

    public final void eszJ2B0a(AAnYcst sqlConnection, String pragma) {
        Intrinsics.checkNotNullParameter(sqlConnection, "sqlConnection");
        Intrinsics.checkNotNullParameter(pragma, "pragma");
        subv8.MY3jR.eszJ2B0a(sqlConnection, pragma);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return CJRCommonNetworkCall.VerticalId.ERROR_SDK.toString();
    }
}
