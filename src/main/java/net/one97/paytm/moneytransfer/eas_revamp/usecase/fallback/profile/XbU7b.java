package net.one97.paytm.moneytransfer.eas_revamp.usecase.fallback.profile;

import Vn.PYiNAdIe;
import android.content.Context;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.moneytransfer.eas.helper.HicDZW;
import net.one97.paytm.pluginupi.common.utils.GMtmhHQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public final Context aXYSYCVY;
    public final net.one97.paytm.pluginupi.RFQ3AA8 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function1 {
        public final /* synthetic */ SFMiYa gmzPK;
        public final /* synthetic */ long njNibPNp;
        public final /* synthetic */ p138ef.LNd998w vo5p9AUA;

        public MY3jR(long j10, p138ef.LNd998w lNd998w, SFMiYa sFMiYa) {
            this.njNibPNp = j10;
            this.vo5p9AUA = lNd998w;
            this.gmzPK = sFMiYa;
        }

        public final void eszJ2B0a(GMtmhHQ it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            HicDZW hicDZW = HicDZW.eszJ2B0a;
            hicDZW.n84TFkA9(System.currentTimeMillis() - this.njNibPNp);
            if (!(it2 instanceof GMtmhHQ.AAnYcst)) {
                if (!(it2 instanceof GMtmhHQ.MY3jR)) {
                    throw new NoWhenBranchMatchedException();
                }
                p138ef.LNd998w lNd998w = this.vo5p9AUA;
                if (lNd998w != null) {
                    lNd998w.sVizei(PYiNAdIe.eszJ2B0a.vf9EUwQM(), ((net.one97.paytm.pluginupi.common.network.N1vNRFSd) ((GMtmhHQ.MY3jR) it2).eLbhX59K()).getmErrorCode(), hicDZW.zDWsfFRp());
                }
                SFMiYa sFMiYa = this.gmzPK;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new net.one97.paytm.pluginupi.common.network.N1vNRFSd("-100", "Availability Failure"))));
                return;
            }
            GMtmhHQ.AAnYcst aAnYcst = (GMtmhHQ.AAnYcst) it2;
            if (((p023ak.MY3jR) aAnYcst.eLbhX59K()).qLLw0g() || ((p023ak.MY3jR) aAnYcst.eLbhX59K()).rjljd6i()) {
                p138ef.LNd998w lNd998w2 = this.vo5p9AUA;
                if (lNd998w2 != null) {
                    lNd998w2.sVizei(PYiNAdIe.eszJ2B0a.tgls5xml(), "UPI_USER", hicDZW.zDWsfFRp());
                }
                SFMiYa sFMiYa2 = this.gmzPK;
                Result.Companion companion2 = Result.INSTANCE;
                sFMiYa2.resumeWith(Result.m429constructorimpl(W7Cnq5.UPI_USER));
                return;
            }
            p138ef.LNd998w lNd998w3 = this.vo5p9AUA;
            if (lNd998w3 != null) {
                lNd998w3.sVizei(PYiNAdIe.eszJ2B0a.tgls5xml(), "NOT_UPI_USER", hicDZW.zDWsfFRp());
            }
            SFMiYa sFMiYa3 = this.gmzPK;
            Result.Companion companion3 = Result.INSTANCE;
            sFMiYa3.resumeWith(Result.m429constructorimpl(W7Cnq5.NOT_UPI_USER));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            eszJ2B0a((GMtmhHQ) obj);
            return Unit.INSTANCE;
        }
    }

    public XbU7b(net.one97.paytm.pluginupi.RFQ3AA8 sdk, Context context) {
        Intrinsics.checkNotNullParameter(sdk, "sdk");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = sdk;
        this.aXYSYCVY = context;
    }

    public final Object eLbhX59K(net.one97.paytm.pluginupi.AAnYcst aAnYcst, p138ef.LNd998w lNd998w, Continuation continuation) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HicDZW.eszJ2B0a.n84TFkA9(0L);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY, aAnYcst, false, new MY3jR(jCurrentTimeMillis, lNd998w, vI3TfJlk));
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
