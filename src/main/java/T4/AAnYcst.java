package T4;

import android.app.Activity;
import android.content.Context;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.VI3TfJlk;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static boolean aXYSYCVY;
    public static boolean eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();
    public static boolean ivfTYNl;
    public static RFQ3AA8 zDWsfFRp;

    public static final void aXYSYCVY(AAnYcst aAnYcst, String str) {
        aAnYcst.getClass();
        HashMap map = new HashMap();
        map.put("event_label", str);
        aAnYcst.oZ7qYn().osx7Pl0E(aAnYcst.oZ7qYn().rJCQt16(), "clone_app_popup", map, true);
    }

    public static final /* synthetic */ Object eszJ2B0a(AAnYcst aAnYcst, Continuation continuation) {
        aAnYcst.getClass();
        return rJCQt16(continuation);
    }

    public static /* synthetic */ void osx7Pl0E(AAnYcst aAnYcst, Context context, S5.MY3jR mY3jR, String str, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "NA";
        }
        aAnYcst.ivfTYNl(context, mY3jR, str);
    }

    public static Object rJCQt16(Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        AAnYcst aAnYcst = eszJ2B0a;
        List listUTIfLNK0 = aAnYcst.oZ7qYn().uTIfLNK0();
        boolean zZPJpxWz = aAnYcst.oZ7qYn().zPJpxWz();
        if (!zZPJpxWz || listUTIfLNK0.isEmpty()) {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(Boxing.boxBoolean(false)));
            aAnYcst.dUI84();
            aAnYcst.oZ7qYn().aXYSYCVY("Key List is null and temp status : " + zZPJpxWz);
        } else {
            p130e7.MY3jR.C1342MY3jR c1342MY3jR = new p130e7.MY3jR.C1342MY3jR(null, null, null, 7, null);
            c1342MY3jR.aXYSYCVY(new HicDZW(vI3TfJlk));
            c1342MY3jR.zDWsfFRp(aAnYcst.oZ7qYn().rJCQt16()).eLbhX59K(listUTIfLNK0).eszJ2B0a().aXYSYCVY();
            aAnYcst.yxejkub(true);
        }
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    public final String dUI84() {
        return "IntegrityChecks";
    }

    public final void ivfTYNl(Context context, S5.MY3jR mY3jR, String pbid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pbid, "pbid");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new U080F(mY3jR, context, pbid, null), 3, null);
    }

    public final void mTWLV(RFQ3AA8 baseCommunicator, Context context, Activity activity) {
        Intrinsics.checkNotNullParameter(baseCommunicator, "baseCommunicator");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        eszJ2B0a.q1ORKN(baseCommunicator);
        if (!aXYSYCVY) {
            zDWsfFRp(context);
        }
        if (ivfTYNl) {
            return;
        }
        kotlinx.coroutines.Lx1jI.zDWsfFRp(oZ7qYn().jAM6dcNA(), Q5YIo.aXYSYCVY(), null, new SFMiYa(activity, null), 2, null);
    }

    public final RFQ3AA8 oZ7qYn() {
        RFQ3AA8 rfq3aa8 = zDWsfFRp;
        if (rfq3aa8 != null) {
            return rfq3aa8;
        }
        Intrinsics.throwUninitializedPropertyAccessException("baseCommunicator");
        return null;
    }

    public final void q1ORKN(RFQ3AA8 rfq3aa8) {
        Intrinsics.checkNotNullParameter(rfq3aa8, "<set-?>");
        zDWsfFRp = rfq3aa8;
    }

    public final void qLLw0g() {
        aXYSYCVY = false;
        ivfTYNl = false;
        eLbhX59K = false;
    }

    public final String rjljd6i() {
        return "RootTestCases";
    }

    public final void uTIfLNK0(boolean z10) {
        eLbhX59K = z10;
    }

    public final void uYRSwDm(boolean z10) {
        aXYSYCVY = z10;
    }

    public final void yxejkub(boolean z10) {
        ivfTYNl = z10;
    }

    public final void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (eLbhX59K || !oZ7qYn().uYRSwDm()) {
            aXYSYCVY = true;
        } else {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(oZ7qYn().jAM6dcNA(), Q5YIo.aXYSYCVY(), null, new Bv3FS(context, null), 2, null);
        }
    }

    public final void zPJpxWz(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        N1vNRFSd.eszJ2B0a(activity);
    }

    public static final /* synthetic */ void eLbhX59K(boolean z10) {
    }
}
