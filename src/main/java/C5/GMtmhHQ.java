package C5;

import android.content.Context;
import com.google.gson.Gson;
import com.paytm.integrity.model.IntegrityResultPayload;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import p585t5.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class GMtmhHQ {
    public static void aXYSYCVY(Context context, String response) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(response, "response");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).wtGiK9b("last_saved_integrity_response", response, false);
    }

    public static boolean eLbhX59K(Context context, CJRCommonNetworkCall.VerticalId verticalId, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        long jRtsRj = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).rtsRj("last_time_integrity_success_time_stamp", 0L, false);
        if (jRtsRj == 0) {
            return true;
        }
        if (i10 == -1) {
            return (System.currentTimeMillis() - jRtsRj) / ((long) 86400000) >= ((long) i11);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jRtsRj;
        Objects.toString(verticalId);
        return jRtsRj == 0 || jCurrentTimeMillis > ((long) (RangesKt.coerceAtLeast(i10, i12) * 60000));
    }

    public static Pair eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        CJRCommonNetworkCall.VerticalId verticalId = CJRCommonNetworkCall.VerticalId.HOME;
        p497q7.U080F u080f = p497q7.U080F.LAUNCH;
        IntegrityResultPayload integrityResultPayload = (IntegrityResultPayload) new Gson().fromJson(C6.AAnYcst.sMxPLer(mY3jR.dUI84(applicationContext, verticalId, u080f), "last_saved_integrity_response", "", false, 4, null), IntegrityResultPayload.class);
        if (integrityResultPayload == null) {
            IntegrityResultPayload integrityResultPayload2 = new IntegrityResultPayload(null, null, null, null, null, 0L, false, false, 255, null);
            EY5bX[] eY5bXArr = EY5bX.zzzipaaa;
            return new Pair(integrityResultPayload2, Long.valueOf(-1));
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        return new Pair(integrityResultPayload, Long.valueOf(mY3jR.dUI84(applicationContext2, verticalId, u080f).rtsRj("last_time_integrity_success_time_stamp", 0L, false)));
    }

    public static void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstDUI84 = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH);
        System.currentTimeMillis();
        aAnYcstDUI84.nyeBEo("last_time_integrity_success_time_stamp", System.currentTimeMillis(), false);
    }
}
