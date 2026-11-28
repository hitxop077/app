package net.one97.paytm.eventflux;

import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.XbU7b;
import kotlin.jvm.internal.Intrinsics;
import p259id.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR implements XbU7b {
    public static final MY3jR eszJ2B0a = new MY3jR();

    @Override // com.paytm.eventflux.sdk.XbU7b
    public HicDZW aXYSYCVY(int i10) {
        return EventType.INSTANCE.fromValue(i10);
    }

    @Override // com.paytm.eventflux.sdk.XbU7b
    public Class eszJ2B0a(HicDZW id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return (Class) RFQ3AA8.eszJ2B0a().get(id2);
    }
}
