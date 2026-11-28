package com.paytm.utility.pds.eventflux;

import com.paytm.eventflux.sdk.JQAVH;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.eventflux.EventType;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements JQAVH {
    public static final MY3jR njNibPNp = new MY3jR();

    public final void eszJ2B0a(EventType eventType, com.paytm.eventflux.sdk.GU39Hcg model) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(model, "model");
        com.paytm.eventflux.sdk.N1vNRFSd n1vNRFSd = com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a;
        n1vNRFSd.yxejkub(this, CollectionsKt.listOf(eventType));
        n1vNRFSd.uTIfLNK0(this, eventType, model);
        n1vNRFSd.bsO5Vo(this);
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return "PDS";
    }
}
