package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.bean.CtaType;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.network.utils.RedirectTrail;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.CollectRequestType;
import net.one97.paytm.common.entity.moneytransfer.requestmoney.RequestMoneyError;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class FjpcyPCD {
    public static final com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public AAnYcst(String str, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-324778336, i10, -1, "com.paytm.android.chat.ui.components.message.UpiResponse.<anonymous>.<anonymous> (UpiResponseMessage.kt:189)");
            }
            HTDmd.aXYSYCVY(null, FjpcyPCD.rJCQt16(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ com.paytm.android.chat.data.models.messages.H8UuVVi njNibPNp;

        public MY3jR(com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi) {
            this.njNibPNp = h8UuVVi;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.CPitRVD TextButton, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-847690550, i10, -1, "com.paytm.android.chat.ui.components.message.UPIResponseMessage.<anonymous>.<anonymous> (UpiResponseMessage.kt:298)");
            }
            String strEszJ2B0a = this.njNibPNp.eszJ2B0a();
            if (strEszJ2B0a == null) {
                strEszJ2B0a = "";
            }
            String str = strEszJ2B0a;
            androidx.compose.material.HTDmd.aXYSYCVY(str, null, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textLink, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYa, 0, 0, 65530);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.CPitRVD) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements P2.MY3jR {
        public final /* synthetic */ Function4 aXYSYCVY;
        public final /* synthetic */ kotlinx.coroutines.QLaNltKD eLbhX59K;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N eszJ2B0a;
        public final /* synthetic */ Function4 zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ CtaType $ctaType;
            final /* synthetic */ Function4<MTSDKPostPaymentResponse, CollectRequestType, CtaType, Continuation<? super Unit>, Object> $makeTxNotifyCallForRequestMoneyActionResponse;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $markAsSpamBtnVisibilityState;
            final /* synthetic */ CollectRequestType $requestType;
            final /* synthetic */ MTSDKPostPaymentResponse $response;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Function4<? super MTSDKPostPaymentResponse, ? super CollectRequestType, ? super CtaType, ? super Continuation<? super Unit>, ? extends Object> function4, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, CollectRequestType collectRequestType, CtaType ctaType, androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$makeTxNotifyCallForRequestMoneyActionResponse = function4;
                this.$response = mTSDKPostPaymentResponse;
                this.$requestType = collectRequestType;
                this.$ctaType = ctaType;
                this.$markAsSpamBtnVisibilityState = fjjWA4N;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$makeTxNotifyCallForRequestMoneyActionResponse, this.$response, this.$requestType, this.$ctaType, this.$markAsSpamBtnVisibilityState, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Function4<MTSDKPostPaymentResponse, CollectRequestType, CtaType, Continuation<? super Unit>, Object> function4 = this.$makeTxNotifyCallForRequestMoneyActionResponse;
                    MTSDKPostPaymentResponse mTSDKPostPaymentResponse = this.$response;
                    CollectRequestType collectRequestType = this.$requestType;
                    CtaType ctaType = this.$ctaType;
                    this.label = 1;
                    if (function4.invoke(mTSDKPostPaymentResponse, collectRequestType, ctaType, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$markAsSpamBtnVisibilityState.setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public RFQ3AA8(androidx.compose.runtime.FjjWA4N fjjWA4N, Function4 function4, kotlinx.coroutines.QLaNltKD qLaNltKD, Function4 function5) {
            this.eszJ2B0a = fjjWA4N;
            this.aXYSYCVY = function4;
            this.eLbhX59K = qLaNltKD;
            this.zDWsfFRp = function5;
        }

        @Override // P2.MY3jR
        public void aXYSYCVY(MTSDKPostPaymentResponse response, CollectRequestType requestType, CtaType ctaType) {
            Intrinsics.checkNotNullParameter(response, "response");
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
            if (StringsKt.equals("SUCCESS", response.getTransactionStatus(), true) || StringsKt.equals("PENDING", response.getTransactionStatus(), true)) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(this.eLbhX59K, null, null, new MY3jR(this.zDWsfFRp, response, requestType, ctaType, this.eszJ2B0a, null), 3, null);
            } else {
                this.eszJ2B0a.setValue(Boolean.TRUE);
            }
        }

        @Override // P2.MY3jR
        public void eLbhX59K(RequestMoneyError error, String message, CollectRequestType type, CtaType ctaType) {
            Intrinsics.checkNotNullParameter(error, "error");
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
            this.eszJ2B0a.setValue(Boolean.TRUE);
            this.aXYSYCVY.invoke(error, message, type, ctaType);
        }

        @Override // P2.MY3jR
        public void eszJ2B0a(CtaType ctaType) {
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
            this.eszJ2B0a.setValue(Boolean.FALSE);
        }

        @Override // P2.MY3jR
        public void zDWsfFRp(CtaType ctaType) {
            Intrinsics.checkNotNullParameter(ctaType, "ctaType");
        }
    }

    static {
        androidx.compose.ui.text.LNd998w lNd998w = new androidx.compose.ui.text.LNd998w("UPI collect request", null, null, 6, null);
        ComposeList.Companion companion = ComposeList.INSTANCE;
        eszJ2B0a = new com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r(new C2.RFQ3AA8(lNd998w, companion.eszJ2B0a(CollectionsKt.emptyList())), false, "user123", 1700000000L, 0L, "N/A", "", false, "msg-001", "", "", 0L, "", "", null, false, "1,500", null, "Payment for dinner last night", "9:45 PM", ChatMessageState.READ, "Money Requested", null, true, new com.paytm.android.chat.data.models.messages.IMpOqqn("1500", "txn-123456", "Dinner payment", null, "user@paytm", "merchant@paytm", "Rahul Sharma", null, null, companion.eszJ2B0a(CollectionsKt.listOf(new com.paytm.android.chat.data.models.messages.H8UuVVi("Mark as spam", null, "UPI_MARK_AS_SPAM", 2, null))), null, 1416, null), false, 33734784, null);
    }

    public static final void jAM6dcNA(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final Unit mTWLV(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r aXWzg4r, boolean z10, String str, Function1 function1, Function3 function3, Function4 function4, Function4 function5, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uTIfLNK0(jqavh, aXWzg4r, z10, str, function1, function3, function4, function5, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:137:0x0294  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:206:0x064e  */
    public static final void oZ7qYn(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r upiReqData, final P2.MY3jR markAsSpamActionListener, final androidx.compose.runtime.FjjWA4N markAsSpamBtnVisibilityState, final Function1 onReplyMessageClick, final Function3 onMarkAsSpamClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        String str;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean z10;
        ComposeList composeList;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final androidx.compose.ui.JQAVH jqavh3;
        int i13;
        int iJAM6dcNA;
        int i14;
        int iJAM6dcNA2;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        String str2;
        boolean z11;
        long jRtsRj;
        Intrinsics.checkNotNullParameter(upiReqData, "upiReqData");
        Intrinsics.checkNotNullParameter(markAsSpamActionListener, "markAsSpamActionListener");
        Intrinsics.checkNotNullParameter(markAsSpamBtnVisibilityState, "markAsSpamBtnVisibilityState");
        Intrinsics.checkNotNullParameter(onReplyMessageClick, "onReplyMessageClick");
        Intrinsics.checkNotNullParameter(onMarkAsSpamClick, "onMarkAsSpamClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1184836941);
        int i15 = i11 & 1;
        if (i15 != 0) {
            jqavh2 = jqavh;
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(upiReqData) ? 32 : 16;
        }
        int i16 = i12;
        if ((i11 & 4) != 0) {
            i16 |= 384;
        } else if ((i10 & 384) == 0) {
            i16 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(markAsSpamActionListener) : sFMiYaMK94T.aNB31q(markAsSpamActionListener) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i16 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i16 |= sFMiYaMK94T.mTWLV(markAsSpamBtnVisibilityState) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i16 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i16 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onMarkAsSpamClick) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa3 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i15 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1184836941, i16, -1, "com.paytm.android.chat.ui.components.message.UPIResponseMessage (UpiResponseMessage.kt:207)");
            }
            float f10 = 8;
            androidx.compose.ui.JQAVH jqavhSMxPLer = androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavh4, fxz8mb.GU39Hcg.qLLw0g(f10)), fxz8mb.GU39Hcg.qLLw0g(240));
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bOsx7Pl0E = n1vNRFSd.osx7Pl0E();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(xbU7bOsx7Pl0E, mY3jR2.qLLw0g(), sFMiYaMK94T, 6);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhSMxPLer);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            C2.GU39Hcg gU39HcgYxejkub = upiReqData.yxejkub();
            if (gU39HcgYxejkub != null && (strZDWsfFRp = gU39HcgYxejkub.osx7Pl0E()) != null) {
                str = strZDWsfFRp;
            } else if (gU39HcgYxejkub != null) {
                String strZDWsfFRp = gU39HcgYxejkub.zDWsfFRp();
                str = strZDWsfFRp;
            } else {
                str = null;
            }
            String strDUI84 = gU39HcgYxejkub != null ? gU39HcgYxejkub.dUI84() : null;
            sFMiYaMK94T.rJCQt16(-721433116);
            if (gU39HcgYxejkub == null) {
                f10 = f10;
                sFMiYa2 = sFMiYaMK94T;
            } else {
                if (str == null || StringsKt.isBlank(str)) {
                    f10 = f10;
                    sFMiYa2 = sFMiYaMK94T;
                } else {
                    String strOZ7qYn = gU39HcgYxejkub.oZ7qYn();
                    sFMiYaMK94T.rJCQt16(-721426888);
                    String strELbhX59K = gU39HcgYxejkub.eLbhX59K();
                    if (strELbhX59K == null || StringsKt.isBlank(strELbhX59K)) {
                        str2 = strDUI84;
                        z11 = true;
                        jRtsRj = Yc.XbU7b.eszJ2B0a.ivfTYNl(com.paytm.android.chat.Gyx10a.vivid07Weak, null, sFMiYaMK94T, Yc.XbU7b.aXYSYCVY << 6, 2);
                        sFMiYa4 = sFMiYaMK94T;
                    } else {
                        sFMiYa4 = sFMiYaMK94T;
                        str2 = strDUI84;
                        z11 = true;
                        jRtsRj = com.paytm.android.chat.Bv3FS.rtsRj(androidx.compose.ui.graphics.ANa7XE.aXYSYCVY, gU39HcgYxejkub.eLbhX59K());
                    }
                    long j10 = jRtsRj;
                    sFMiYa4.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, z11 ? 1 : 0, null);
                    final String str3 = str2;
                    if (str3 == null) {
                        z11 = false;
                    }
                    sFMiYa4.rJCQt16(-1633490746);
                    boolean zMTWLV = sFMiYa4.mTWLV(str3) | ((i16 & 57344) == 16384);
                    Object objSgXstV = sFMiYa4.sgXstV();
                    if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.Mxizm49z
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FjpcyPCD.rjljd6i(str3, onReplyMessageClick, (androidx.compose.ui.JQAVH) obj);
                            }
                        };
                        sFMiYa4.z3luKc(objSgXstV);
                    }
                    sFMiYa4.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa4;
                    IGmZk.aXYSYCVY(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(NZ3tK.vY04b(jqavhOZ7qYn, z11, (Function1) objSgXstV), "mlp-chat-upi-response-reply"), strOZ7qYn, str, null, j10, 0L, gU39HcgYxejkub.ivfTYNl(), true, sFMiYa5, 12585984, 32);
                    sFMiYa2 = sFMiYa5;
                }
            }
            sFMiYa2.uYRSwDm();
            if (upiReqData.eLbhX59K()) {
                z10 = false;
            } else {
                if (upiReqData.uTIfLNK0().length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            sFMiYa2.rJCQt16(-721398878);
            if (z10) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), null, false, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.q1ORKN(), sFMiYa2, 0);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhETQUrp);
                Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_rupee_symbol, sFMiYa2, 0);
                androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
                int i17 = Kc.AAnYcst.textNeutralStrong;
                androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                composeList = null;
                androidx.compose.material.HTDmd.aXYSYCVY(strAXYSYCVY, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(10), 0.0f, 0.0f, 12, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i17, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3Z3luKc, sFMiYa6, 0, 0, 65528);
                androidx.compose.material.HTDmd.aXYSYCVY(upiReqData.uTIfLNK0(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR4, "mlp-chat-upi-response-amount"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i17, sFMiYa6, 0), sFMiYa6, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa6.gA0EO(Xc.XbU7b.uYRSwDm())).rjljd6i(), sFMiYa6, 48, 0, 65528);
                sFMiYa2 = sFMiYa6;
                sFMiYa2.dUI84();
            } else {
                composeList = null;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR5, z10 ? fxz8mb.GU39Hcg.qLLw0g(f10) : fxz8mb.GU39Hcg.qLLw0g(16)), sFMiYa2, 0);
            sFMiYa2.rJCQt16(-721367301);
            if (StringsKt.isBlank(upiReqData.rJCQt16())) {
                mY3jR = mY3jR5;
            } else {
                String strRJCQt16 = upiReqData.rJCQt16();
                mY3jR = mY3jR5;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-upi-response-title");
                androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc2 = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
                if (upiReqData.eLbhX59K()) {
                    sFMiYa2.rJCQt16(-721356362);
                    i14 = 0;
                    iJAM6dcNA2 = AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0);
                } else {
                    i14 = 0;
                    sFMiYa2.rJCQt16(-721353084);
                    iJAM6dcNA2 = AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0);
                }
                long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(iJAM6dcNA2, sFMiYa2, i14);
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(strRJCQt16, jqavhEszJ2B0a, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Z3luKc2, jEszJ2B0a, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa7, 48, 0, 65532);
                sFMiYa2 = sFMiYa7;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-721346300);
            if (!StringsKt.isBlank(upiReqData.q1ORKN())) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(10)), sFMiYa2, 6);
                String strQ1ORKN = upiReqData.q1ORKN();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-upi-response-description");
                androidx.compose.ui.text.ZTkvew3 zTkvew3Osx7Pl0E = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E();
                if (upiReqData.eLbhX59K()) {
                    sFMiYa2.rJCQt16(-721333066);
                    i13 = 0;
                    iJAM6dcNA = AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0);
                } else {
                    i13 = 0;
                    sFMiYa2.rJCQt16(-721329788);
                    iJAM6dcNA = AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0);
                }
                long jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(iJAM6dcNA, sFMiYa2, i13);
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa8 = sFMiYa2;
                androidx.compose.material.HTDmd.aXYSYCVY(strQ1ORKN, jqavhEszJ2B0a2, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3Osx7Pl0E, jEszJ2B0a2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa8, 48, 3072, 57340);
                sFMiYa2 = sFMiYa8;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-721321669);
            if (upiReqData.eLbhX59K()) {
                com.paytm.android.chat.data.models.messages.IMpOqqn iMpOqqnQLLw0g = upiReqData.qLLw0g();
                if ((iMpOqqnQLLw0g != null ? iMpOqqnQLLw0g.oZ7qYn() : composeList) == null || upiReqData.qLLw0g().oZ7qYn().isEmpty()) {
                    sFMiYa3 = sFMiYa2;
                } else {
                    final com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi = (com.paytm.android.chat.data.models.messages.H8UuVVi) CollectionsKt.getOrNull(upiReqData.qLLw0g().oZ7qYn(), 0);
                    if (h8UuVVi == null || h8UuVVi.aXYSYCVY() != CtaType.UPI_MARK_AS_SPAM) {
                        sFMiYa3 = sFMiYa2;
                    } else {
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR, fxz8mb.GU39Hcg.qLLw0g(0)), "mlp-chat-upi-response-mark-as-spam-cta");
                        boolean zBooleanValue = ((Boolean) markAsSpamBtnVisibilityState.getValue()).booleanValue();
                        sFMiYa2.rJCQt16(-1633490746);
                        boolean zMTWLV2 = ((i16 & 112) == 32) | sFMiYa2.mTWLV(h8UuVVi);
                        Object objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.PEHS84h
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FjpcyPCD.qLLw0g(onMarkAsSpamClick, h8UuVVi, upiReqData, markAsSpamActionListener);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.runtime.SFMiYa sFMiYa9 = sFMiYa2;
                        androidx.compose.material.GU39Hcg.zDWsfFRp((Function0) objSgXstV2, jqavhEszJ2B0a3, zBooleanValue, null, null, null, null, null, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-847690550, true, new MY3jR(h8UuVVi), sFMiYa2, 54), sFMiYa9, 805306416, 504);
                        sFMiYa3 = sFMiYa9;
                    }
                }
            } else {
                sFMiYa3 = sFMiYa2;
            }
            sFMiYa3.uYRSwDm();
            JmXmcSi.uYRSwDm(o5z56vt6.eLbhX59K(mY3jR, mY3jR2.zPJpxWz()), upiReqData.mTWLV(), upiReqData.uYRSwDm(), upiReqData.eLbhX59K(), false, 0L, sFMiYa3, 0, 48);
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.Jgaqro
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FjpcyPCD.q1ORKN(jqavh3, upiReqData, markAsSpamActionListener, markAsSpamBtnVisibilityState, onReplyMessageClick, onMarkAsSpamClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r aXWzg4r, P2.MY3jR mY3jR, androidx.compose.runtime.FjjWA4N fjjWA4N, Function1 function1, Function3 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(jqavh, aXWzg4r, mY3jR, fjjWA4N, function1, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(Function3 function3, com.paytm.android.chat.data.models.messages.H8UuVVi h8UuVVi, com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r aXWzg4r, P2.MY3jR mY3jR) {
        function3.invoke(h8UuVVi, aXWzg4r.qLLw0g(), mY3jR);
        return Unit.INSTANCE;
    }

    public static final float rJCQt16(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final androidx.compose.ui.JQAVH rjljd6i(final String str, final Function1 function1, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(conditional, false, null, new Function0() { // from class: com.paytm.android.chat.ui.components.message.SUkpKn2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FjpcyPCD.zPJpxWz(str, function1);
            }
        }, 3, null);
    }

    public static final void uTIfLNK0(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.AXWzg4r upiReqData, final boolean z10, String messageIdToHighlight, final Function1 onReplyMessageClick, final Function3 onMarkAsSpamClick, final Function4 makeTxNotifyCallForRequestMoneyActionResponse, final Function4 handleRequestMoneyActionError, Function0 removeMessageIdToHighlight, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        int i14;
        float fQLLw0g;
        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
        int i15;
        float fQLLw0g2;
        int i16;
        long jEszJ2B0a;
        String str;
        Function0 function0;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(upiReqData, "upiReqData");
        Intrinsics.checkNotNullParameter(messageIdToHighlight, "messageIdToHighlight");
        Intrinsics.checkNotNullParameter(onReplyMessageClick, "onReplyMessageClick");
        Intrinsics.checkNotNullParameter(onMarkAsSpamClick, "onMarkAsSpamClick");
        Intrinsics.checkNotNullParameter(makeTxNotifyCallForRequestMoneyActionResponse, "makeTxNotifyCallForRequestMoneyActionResponse");
        Intrinsics.checkNotNullParameter(handleRequestMoneyActionError, "handleRequestMoneyActionError");
        Intrinsics.checkNotNullParameter(removeMessageIdToHighlight, "removeMessageIdToHighlight");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(22869310);
        int i17 = i11 & 1;
        if (i17 != 0) {
            jqavh2 = jqavh;
            i13 = i10 | 6;
            i12 = 2;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 6) == 0) {
                i12 = 2;
                i13 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
            } else {
                i12 = 2;
                i13 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(upiReqData) ? 32 : 16;
        }
        int i18 = i13;
        if ((i11 & 4) != 0) {
            i18 |= 384;
        } else if ((i10 & 384) == 0) {
            i18 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i18 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(messageIdToHighlight) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i18 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i18 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onMarkAsSpamClick) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i18 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(makeTxNotifyCallForRequestMoneyActionResponse) ? 1048576 : 524288;
        }
        if ((i11 & 128) != 0) {
            i18 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(handleRequestMoneyActionError) ? 8388608 : 4194304;
        }
        if ((i11 & 256) != 0) {
            i18 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(removeMessageIdToHighlight) ? 67108864 : 33554432;
        }
        int i19 = i18;
        if ((38347923 & i19) == 38347922 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str = messageIdToHighlight;
            function0 = removeMessageIdToHighlight;
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (i17 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(22869310, i19, -1, "com.paytm.android.chat.ui.components.message.UpiResponse (UpiResponseMessage.kt:77)");
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
            float f10 = 8;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(12));
            if (upiReqData.eLbhX59K()) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(80);
                i14 = 16;
            } else {
                i14 = 16;
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(16);
            }
            if (!upiReqData.eLbhX59K()) {
                i14 = 80;
            }
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(i14);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, i12, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            boolean zAreEqual = Intrinsics.areEqual(messageIdToHighlight, upiReqData.zPJpxWz());
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                interfaceC0503RFQ3AA8 = null;
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                objSgXstV3 = fjjWA4NIvfTYNl;
            } else {
                interfaceC0503RFQ3AA8 = null;
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(fjjWA4N2, handleRequestMoneyActionError, qLaNltKDEszJ2B0a, makeTxNotifyCallForRequestMoneyActionResponse);
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, false, 3, interfaceC0503RFQ3AA8);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null), null, false, 3, null);
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.EcP69
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FjpcyPCD.uYRSwDm(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, zAreEqual, (Function1) objSgXstV4);
            if (z10) {
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
                i15 = 2;
            } else {
                i15 = 2;
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, fQLLw0g, fQLLw0g2, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i15));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), upiReqData.eLbhX59K() ? mY3jR2.zPJpxWz() : mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = upiReqData.eLbhX59K() ? mY3jR2.osx7Pl0E() : mY3jR2.oZ7qYn();
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Min);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            boolean zELbhX59K = upiReqData.eLbhX59K();
            if (upiReqData.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(1227236497);
                i16 = 0;
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.sky, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                i16 = 0;
                sFMiYaMK94T.rJCQt16(1227243378);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.ui.JQAVH jqavh4 = jqavh2;
            int i20 = (i19 & 112) | 3072 | (57344 & i19) | (i19 & 458752);
            str = messageIdToHighlight;
            function0 = removeMessageIdToHighlight;
            sFMiYa2 = sFMiYaMK94T;
            oZ7qYn(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(mY3jR4, zELbhX59K, z10, jEszJ2B0a, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, i16), sFMiYaMK94T, i16), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), (256 & 256) != 0 ? false : false), "mlp-chat-upi-response-receiver"), upiReqData, rfq3aa8, fjjWA4N2, onReplyMessageClick, onMarkAsSpamClick, sFMiYa2, i20, 0);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-324778336, true, new AAnYcst(str, function0, fjjWA4N), sFMiYa2, 54), sFMiYa2, 200064, 18);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str2 = str;
            final Function0 function1 = function0;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.AM305
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FjpcyPCD.mTWLV(jqavh3, upiReqData, z10, str2, onReplyMessageClick, onMarkAsSpamClick, makeTxNotifyCallForRequestMoneyActionResponse, handleRequestMoneyActionError, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final androidx.compose.ui.JQAVH uYRSwDm(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.OKFkKs
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FjpcyPCD.yxejkub(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final Unit yxejkub(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        jAM6dcNA(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(String str, Function1 function1) {
        if (str != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }
}
