package net.one97.paytm.network;

import android.content.Context;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.network.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AAnYcst.zDWsfFRp();
        }
    });
    public static final int eLbhX59K = 8;

    public static final LNd998w zDWsfFRp() {
        return new LNd998w();
    }

    public final void aXYSYCVY(String id2, Map data) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(data, "data");
        ivfTYNl().ivfTYNl(new RFQ3AA8(id2, data, 0L, 4, null));
    }

    public final void eLbhX59K(PI2oT3rO.N1vNRFSd payload, String eventType, Context context) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(context, "context");
        String xAppRid = payload.yiLiUsMh;
        Intrinsics.checkNotNullExpressionValue(xAppRid, "xAppRid");
        ivfTYNl().osx7Pl0E(new N1vNRFSd(xAppRid, 0L, payload, context, eventType, 2, null));
    }

    public final LNd998w ivfTYNl() {
        return (LNd998w) aXYSYCVY.getValue();
    }
}
