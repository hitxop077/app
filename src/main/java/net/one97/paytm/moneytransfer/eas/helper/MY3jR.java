package net.one97.paytm.moneytransfer.eas.helper;

import Vn.GlDZha1l;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentInstrumentItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    public static final Object eszJ2B0a(Context context, int i10, Fragment fragment, PaymentInstrumentItem paymentInstrumentItem, Continuation continuation) {
        PaymentInstrumentItem paymentInstrumentItem2;
        Object objSMxPLer;
        Unit unit;
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        String accRefId = paymentInstrumentItem.getAccRefId();
        if (accRefId != null) {
            O0DWnU.aXYSYCVY("CheckBalanceWrapper", "Check Balance started");
            paymentInstrumentItem2 = paymentInstrumentItem;
            C1651MY3jR c1651MY3jR = new C1651MY3jR(vI3TfJlk, paymentInstrumentItem2);
            boolean z10 = paymentInstrumentItem2.getBioAuthRef() == null;
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                net.one97.paytm.pluginupi.GU39Hcg gU39Hcg = net.one97.paytm.pluginupi.GU39Hcg.eszJ2B0a;
                net.one97.paytm.pluginupi.AAnYcst aAnYcst = new net.one97.paytm.pluginupi.AAnYcst(GlDZha1l.eszJ2B0a.rrOpSI(), "CheckBalance", "TPAP_MONEYTRANSFER", "BottomSheet", null, null, 48, null);
                aAnYcst.oZ7qYn(z10);
                Unit unit2 = Unit.INSTANCE;
                gU39Hcg.oZ7qYn(accRefId, activity, i10, aAnYcst, c1651MY3jR);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
            }
            objSMxPLer = vI3TfJlk.sMxPLer();
            if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return objSMxPLer;
        }
        paymentInstrumentItem2 = paymentInstrumentItem;
        if (vI3TfJlk.isActive()) {
            Result.Companion companion = Result.INSTANCE;
            vI3TfJlk.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new RFQ3AA8(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_UNDEFINED, paymentInstrumentItem2.getPaymentItemIdentifier()))));
        }
        objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }

    /* JADX INFO: renamed from: net.one97.paytm.moneytransfer.eas.helper.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1651MY3jR implements UPICheckBalanceWrapper.UPICheckBalanceListener {
        public final /* synthetic */ kotlinx.coroutines.SFMiYa njNibPNp;
        public final /* synthetic */ PaymentInstrumentItem vo5p9AUA;

        public C1651MY3jR(kotlinx.coroutines.SFMiYa sFMiYa, PaymentInstrumentItem paymentInstrumentItem) {
            this.njNibPNp = sFMiYa;
            this.vo5p9AUA = paymentInstrumentItem;
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
            Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
            if (this.njNibPNp.isActive()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(ResultKt.createFailure(new RFQ3AA8(errorUPI, this.vo5p9AUA.getPaymentItemIdentifier()))));
            }
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onFetchBalanceSuccess(String str, String str2, String accountType) {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            if (this.njNibPNp.isActive()) {
                kotlinx.coroutines.SFMiYa sFMiYa = this.njNibPNp;
                Result.Companion companion = Result.INSTANCE;
                sFMiYa.resumeWith(Result.m429constructorimpl(new AAnYcst(str, str2, accountType, this.vo5p9AUA.getPaymentItemIdentifier())));
            }
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestEnd() {
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestStart() {
        }
    }
}
