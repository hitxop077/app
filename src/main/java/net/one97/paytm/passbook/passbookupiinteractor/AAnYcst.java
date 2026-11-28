package net.one97.paytm.passbook.passbookupiinteractor;

import Ac.HicDZW;
import Cj.LNd998w;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.pluginupi.GU39Hcg;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.common.util.Bv3FS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AAnYcst implements net.one97.paytm.passbook.passbookupiinteractor.MY3jR {

    /* JADX INFO: renamed from: net.one97.paytm.passbook.passbookupiinteractor.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1748AAnYcst implements Bv3FS.AAnYcst {
        public final /* synthetic */ AAnYcst aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;
        public final /* synthetic */ String ivfTYNl;
        public final /* synthetic */ FragmentActivity zDWsfFRp;

        public C1748AAnYcst(RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, String str, FragmentActivity fragmentActivity, String str2) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = aAnYcst;
            this.eLbhX59K = str;
            this.zDWsfFRp = fragmentActivity;
            this.ivfTYNl = str2;
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void aXYSYCVY() {
            this.aXYSYCVY.osx7Pl0E(this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl + "_incorrect_pin_bs");
            RFQ3AA8.MY3jR.eszJ2B0a(this.eszJ2B0a, CJRConstants.ERROR_CB_BACK_PRESSED, null, null, 4, null);
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eLbhX59K() {
            this.aXYSYCVY.ivfTYNl(this.eLbhX59K, this.zDWsfFRp, this.ivfTYNl, this.eszJ2B0a);
        }

        @Override // net.one97.paytm.upi.common.util.Bv3FS.AAnYcst
        public void eszJ2B0a() {
            RFQ3AA8.MY3jR.eszJ2B0a(this.eszJ2B0a, CJRConstants.ERROR_CB_BACK_PRESSED, null, null, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements UPICheckBalanceWrapper.RFQ3AA8 {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ AAnYcst gmzPK;
        public final /* synthetic */ FragmentActivity njNibPNp;
        public final /* synthetic */ RFQ3AA8 vo5p9AUA;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.passbookupiinteractor.AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1749AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ RFQ3AA8 $callback;
            final /* synthetic */ UPICheckBalanceWrapper.AAnYcst $errorInfo;
            final /* synthetic */ String $messageToShow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1749AAnYcst(RFQ3AA8 rfq3aa8, String str, UPICheckBalanceWrapper.AAnYcst aAnYcst, Continuation<? super C1749AAnYcst> continuation) {
                super(2, continuation);
                this.$callback = rfq3aa8;
                this.$messageToShow = str;
                this.$errorInfo = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C1749AAnYcst(this.$callback, this.$messageToShow, this.$errorInfo, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$callback.eszJ2B0a("ERROR_BOTTOM_SHEET", this.$messageToShow, Boxing.boxInt(this.$errorInfo.aXYSYCVY().getErrorCode()));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C1749AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: net.one97.paytm.passbook.passbookupiinteractor.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1750MY3jR {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.values().length];
                try {
                    iArr[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN_TOO_MANY_TIMES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_BACK_PRESSED.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                eszJ2B0a = iArr;
            }
        }

        public MY3jR(FragmentActivity fragmentActivity, RFQ3AA8 rfq3aa8, AAnYcst aAnYcst, String str, String str2, String str3) {
            this.njNibPNp = fragmentActivity;
            this.vo5p9AUA = rfq3aa8;
            this.gmzPK = aAnYcst;
            this.zYD7SXW6 = str;
            this.xINpNt2d = str2;
            this.fdmP9GD = str3;
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum errorUPI) {
            Intrinsics.checkNotNullParameter(errorUPI, "errorUPI");
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onFetchBalanceSuccess(String str, String str2, String accountType) {
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            if (this.njNibPNp.isFinishing()) {
                return;
            }
            if (str2 != null) {
                try {
                    Double.parseDouble(str2);
                } catch (Exception e10) {
                    onError(UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_BACK_PRESSED);
                    HicDZW.zDWsfFRp(e10);
                    return;
                }
            }
            this.vo5p9AUA.aXYSYCVY(str, str2, accountType, this.fdmP9GD);
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestEnd() {
            this.vo5p9AUA.onRequestEnd();
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.UPICheckBalanceListener
        public void onRequestStart() {
            this.vo5p9AUA.onRequestStart();
        }

        @Override // net.one97.paytm.common.utility.UPICheckBalanceWrapper.RFQ3AA8
        public void w3z30k(UPICheckBalanceWrapper.AAnYcst errorInfo) {
            Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
            String strEszJ2B0a = errorInfo.eszJ2B0a(this.njNibPNp);
            int i10 = C1750MY3jR.eszJ2B0a[errorInfo.aXYSYCVY().ordinal()];
            if (i10 == 1) {
                RFQ3AA8.MY3jR.eszJ2B0a(this.vo5p9AUA, CJRConstants.ERROR_CB_PIN_POPUP_SHOWN, strEszJ2B0a, null, 4, null);
                this.gmzPK.uTIfLNK0(this.zYD7SXW6, this.njNibPNp, this.xINpNt2d, false, this.vo5p9AUA);
            } else if (i10 == 2) {
                RFQ3AA8.MY3jR.eszJ2B0a(this.vo5p9AUA, CJRConstants.ERROR_CB_PIN_POPUP_SHOWN, strEszJ2B0a, null, 4, null);
                this.gmzPK.uTIfLNK0(this.zYD7SXW6, this.njNibPNp, this.xINpNt2d, true, this.vo5p9AUA);
            } else if (i10 != 3) {
                Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new C1749AAnYcst(this.vo5p9AUA, strEszJ2B0a, errorInfo, null), 3, null);
            } else {
                RFQ3AA8.MY3jR.eszJ2B0a(this.vo5p9AUA, CJRConstants.ERROR_CB_BACK_PRESSED, strEszJ2B0a, null, 4, null);
            }
        }
    }

    public static /* synthetic */ net.one97.paytm.pluginupi.AAnYcst q1ORKN(AAnYcst aAnYcst, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str3 = null;
        }
        return aAnYcst.qLLw0g(str, str2, str3);
    }

    @Override // net.one97.paytm.passbook.passbookupiinteractor.MY3jR
    public void aXYSYCVY(Context context, String flowName, String screenName, Function1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GU39Hcg.eszJ2B0a.eszJ2B0a(context, q1ORKN(this, flowName, screenName, null, 4, null), false, callback);
    }

    @Override // net.one97.paytm.passbook.passbookupiinteractor.MY3jR
    public void dUI84(FragmentActivity activity, String accRefId, String screenName, Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GU39Hcg.eszJ2B0a.eTQUrp(activity, accRefId, q1ORKN(this, "set_default_bank", screenName, null, 4, null), callback);
    }

    @Override // net.one97.paytm.passbook.passbookupiinteractor.MY3jR
    public void eLbhX59K(String accRefId, FragmentActivity context, String requestId, String mpin, String str, String screenName, RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(mpin, "mpin");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LNd998w.eszJ2B0a(GU39Hcg.eszJ2B0a, accRefId, context, requestId, mpin, str, zPJpxWz(screenName), rjljd6i(accRefId, context, screenName, requestId, callback));
    }

    @Override // net.one97.paytm.passbook.passbookupiinteractor.MY3jR
    public void eszJ2B0a(FragmentActivity activity, String screenName, Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GU39Hcg.eszJ2B0a.sMxPLer(activity, q1ORKN(this, "profile", screenName, null, 4, null), callback);
    }

    @Override // net.one97.paytm.passbook.passbookupiinteractor.MY3jR
    public void ivfTYNl(String accRefId, FragmentActivity context, String screenName, RFQ3AA8 callback) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strFIz14cTt = ZTkvew3.fIz14cTt();
        GU39Hcg gU39Hcg = GU39Hcg.eszJ2B0a;
        Intrinsics.checkNotNull(strFIz14cTt);
        gU39Hcg.rjljd6i(accRefId, context, strFIz14cTt, zPJpxWz(screenName), rjljd6i(accRefId, context, screenName, strFIz14cTt, callback));
    }

    @Override // net.one97.paytm.passbook.passbookupiinteractor.MY3jR
    public void osx7Pl0E(String accRefId, FragmentActivity activity, String screenName) {
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        GU39Hcg.eszJ2B0a.nyeBEo(accRefId, activity, q1ORKN(this, "set_pin", screenName, null, 4, null), null);
    }

    public final net.one97.paytm.pluginupi.AAnYcst qLLw0g(String str, String str2, String str3) {
        return new net.one97.paytm.pluginupi.AAnYcst(str2, str, BgOcqi.eszJ2B0a.ivfTYNl().value, CJRConstants.PASS_ORIGIN_PASSBOOK, Boolean.FALSE, str3);
    }

    public final UPICheckBalanceWrapper.RFQ3AA8 rjljd6i(String str, FragmentActivity fragmentActivity, String str2, String str3, RFQ3AA8 rfq3aa8) {
        return new MY3jR(fragmentActivity, rfq3aa8, this, str, str2, str3);
    }

    public final void uTIfLNK0(String str, FragmentActivity fragmentActivity, String str2, boolean z10, RFQ3AA8 rfq3aa8) {
        try {
            Bv3FS.Companion companion = Bv3FS.INSTANCE;
            C1748AAnYcst c1748AAnYcst = new C1748AAnYcst(rfq3aa8, this, str, fragmentActivity, str2);
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            companion.eszJ2B0a(c1748AAnYcst, supportFragmentManager, z10);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }

    @Override // net.one97.paytm.passbook.passbookupiinteractor.MY3jR
    public void zDWsfFRp(FragmentActivity activity, String accRefId, String screenName, Function1 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accRefId, "accRefId");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GU39Hcg.eszJ2B0a.yxejkub(activity, accRefId, q1ORKN(this, "profile", screenName, null, 4, null), callback);
    }

    public final net.one97.paytm.pluginupi.AAnYcst zPJpxWz(String str) {
        return qLLw0g(SDKConstants.GA_CHECK_BALANCE_ACTION, str, "uth_check_balance");
    }
}
