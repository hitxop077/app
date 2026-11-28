package com.paytm.android.chat.ui.components.message;

import androidx.compose.ui.graphics.IY86dI;
import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.network.utils.RedirectTrail;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class KeEzd6Yp {
    public static final com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetX;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$offsetX = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$offsetX, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$offsetX;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                androidx.compose.animation.core.HicDZW hicDZWDalcauvV = com.paytm.android.chat.ui.screen.IGmZk.dalcauvV();
                this.label = 1;
                if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZWDalcauvV, null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $offsetX;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$offsetX = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$offsetX, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jR = this.$offsetX;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                androidx.compose.animation.core.HicDZW hicDZWDalcauvV = com.paytm.android.chat.ui.screen.IGmZk.dalcauvV();
                this.label = 1;
                if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR, fBoxFloat, hicDZWDalcauvV, null, null, this, 12, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(new androidx.compose.ui.text.LNd998w("Money transfer completed", null, null, 6, null), ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()));
        ChatMessageState chatMessageState = ChatMessageState.FAILED;
        C2.GU39Hcg gU39Hcg = new C2.GU39Hcg("Chithlal", null, SFConstants.SF_DARK_COLOR_CONSTANT, "", "", "qwerrttyy", null, "1023", "", false);
        androidx.compose.ui.text.LNd998w.MY3jR mY3jR = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
        mY3jR.zPJpxWz("User has entered the chat");
        eszJ2B0a = new com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI("123", rfq3aa8, true, "", 1234524L, "100", "paid for swiggy for the new order blah blah blah blah blah blah", 1, "10:30 AM", chatMessageState, gU39Hcg, "100", 42, true, mY3jR.rJCQt16(), null, false, null, null, false, "This is a Sender Receiver Note", null, "N/A", false, "", "", "", 0L, "", "", "N/A", "N/A", null, null, false, false, false, false, false, false, p497q7.SFMiYa.RETRY, 1121212L, null, false, null, null, null, false, 3112960, 62718, null);
    }

    public static final void jAM6dcNA(androidx.compose.ui.JQAVH jqavh, final String text, final long j10, final long j11, final Function0 onPayClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onPayClick, "onPayClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-75092543);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(text) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onPayClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-75092543, i12, -1, "com.paytm.android.chat.ui.components.message.TryAgainButton (TransferFailureMessage.kt:380)");
            }
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(jqavh4, fxz8mb.GU39Hcg.qLLw0g(25)), false, null, onPayClick, 3, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.ANdw3bYe
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KeEzd6Yp.rtsRj((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            float f10 = 40;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundUniversalLight, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(1), j11, r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10)));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(text, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(4)), j10, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa2, ((i12 >> 3) & 14) | (i12 & 896), 0, 65016);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.EzDLb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KeEzd6Yp.oyaOvpOs(jqavh3, text, j10, j11, onPayClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit mTWLV(com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI, kotlinx.coroutines.QLaNltKD qLaNltKD, Function0 function0, androidx.compose.animation.core.MY3jR mY3jR) {
        if (!lx1jI.jdF33N()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(mY3jR, null), 3, null);
        }
        if (lx1jI.jdF33N() && lx1jI.gA0EO()) {
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new AAnYcst(mY3jR, null), 3, null);
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(androidx.compose.ui.JQAVH jqavh, String str, long j10, long j11, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jAM6dcNA(jqavh, str, j10, j11, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(Function2 function2, C2.LNd998w lNd998w, com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI) {
        function2.invoke(lNd998w, lx1jI.eImdmIyv());
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH qLLw0g(Function0 function0, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(conditional, false, 1000L, null, function0, 5, null);
    }

    public static final Unit rJCQt16(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI, boolean z10, boolean z11, boolean z12, C2.LNd998w lNd998w, Function4 function4, Function1 function1, Function0 function0, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zPJpxWz(jqavh, lx1jI, z10, z11, z12, lNd998w, function4, function1, function0, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(Function4 function4, com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI, Ref.BooleanRef booleanRef, C2.LNd998w lNd998w) {
        String strELbhX59K = null;
        p643v2.AAnYcst aAnYcst = new p643v2.AAnYcst(lx1jI.c1pvtY(), "", null, null, null, null, null, null, false, null, false, 2044, null);
        String strEImdmIyv = lx1jI.eImdmIyv();
        if (booleanRef.element && lNd998w != null) {
            strELbhX59K = lNd998w.eLbhX59K();
        }
        function4.invoke(aAnYcst, strEImdmIyv, strELbhX59K, lx1jI.mTWLV());
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(String str, Function1 function1) {
        if (str != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI message, final boolean z10, final boolean z11, final boolean z12, C2.LNd998w lNd998w, Function4 onRetryClick, Function1 onReplyMessageClick, final Function0 onClick, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        float fQLLw0g;
        long jRtsRj;
        int i14;
        float fQLLw0g2;
        final com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI;
        String str;
        androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR;
        final Function1 function1;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI2;
        final Function4 function4;
        final androidx.compose.ui.JQAVH jqavh3;
        final C2.LNd998w lNd998w2 = lNd998w;
        final Function2 onInlineCTAClicked = function2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onRetryClick, "onRetryClick");
        Intrinsics.checkNotNullParameter(onReplyMessageClick, "onReplyMessageClick");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onInlineCTAClicked, "onInlineCTAClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1483813440);
        int i15 = i11 & 1;
        if (i15 != 0) {
            jqavh2 = jqavh;
            i12 = i10 | 6;
        } else {
            jqavh2 = jqavh;
            i12 = (i10 & 6) == 0 ? i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) : i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
        }
        int i16 = i12;
        if ((i11 & 4) != 0) {
            i16 |= 384;
        } else if ((i10 & 384) == 0) {
            i16 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i16 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i16 |= sFMiYaMK94T.rtsRj(z11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i16 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i16 |= sFMiYaMK94T.rtsRj(z12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i16 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i16 |= sFMiYaMK94T.mTWLV(lNd998w2) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onRetryClick) ? 1048576 : 524288;
        }
        if ((128 & i11) != 0) {
            i16 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 8388608 : 4194304;
        }
        if ((256 & i11) != 0) {
            i16 |= 100663296;
        } else if ((i10 & 100663296) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onClick) ? 67108864 : 33554432;
        }
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i16 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onInlineCTAClicked) ? 536870912 : 268435456;
        }
        if ((306783379 & i16) == 306783378 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa3 = sFMiYaMK94T;
            jqavh3 = jqavh2;
            function1 = onReplyMessageClick;
            function4 = onRetryClick;
            lx1jI2 = message;
        } else {
            if (i15 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1483813440, i16, -1, "com.paytm.android.chat.ui.components.message.TransferFailureMessage (TransferFailureMessage.kt:92)");
            }
            float fWsnPLH = ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
            float f10 = 8;
            float fWsnPLH2 = ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float f11 = 12;
            float fWsnPLH3 = ((fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl())).wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
            if (message.eLbhX59K()) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(80);
                i13 = 16;
            } else {
                i13 = 16;
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(16);
            }
            float fQLLw0g3 = message.eLbhX59K() ? fxz8mb.GU39Hcg.qLLw0g(i13) : fxz8mb.GU39Hcg.qLLw0g(80);
            if (message.nyeBEo() == 1) {
                sFMiYaMK94T.rJCQt16(-481857829);
                long jRtsRj2 = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNegativeWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
                jRtsRj = jRtsRj2;
            } else {
                sFMiYaMK94T.rJCQt16(-481781507);
                jRtsRj = AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNoticeWeak, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.rJCQt16(-15537094);
            ComposeList<C2.N1vNRFSd> composeListOyaOvpOs = message.oyaOvpOs();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(composeListOyaOvpOs, 10)), 16));
            for (C2.N1vNRFSd n1vNRFSd : composeListOyaOvpOs) {
                Pair pair = TuplesKt.to(n1vNRFSd.eszJ2B0a(), QwG7ExJ.f4bPf(n1vNRFSd.aXYSYCVY(), sFMiYaMK94T, 0));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            sFMiYaMK94T.uYRSwDm();
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I);
                objSgXstV = aliKj1I;
            }
            final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            final androidx.compose.animation.core.MY3jR mY3jR4 = (androidx.compose.animation.core.MY3jR) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null), null, false, 3, null);
            if (z10) {
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
                i14 = 2;
            } else {
                i14 = 2;
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            float f12 = i14;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhETQUrp, fQLLw0g, fQLLw0g2, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(f12));
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz = message.eLbhX59K() ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.zPJpxWz() : androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), aAnYcstZPJpxWz, sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR5.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
            Function2 function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = message.eLbhX59K() ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.osx7Pl0E() : androidx.compose.ui.RFQ3AA8.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR6, androidx.compose.foundation.layout.FsJiNjAN.Min);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
            Function0 function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            String str2 = message.eLbhX59K() ? "mlp-chat-transfer-fail-message-sender" : "mlp-chat-transfer-fail-message-receiver";
            androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.foundation.layout.VX4rr.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR6, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(231), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(((Number) mY3jR4.uYRSwDm()).floatValue()), fxz8mb.GU39Hcg.qLLw0g(0));
            boolean zELbhX59K = message.eLbhX59K();
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR7 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            float f13 = 1;
            androidx.compose.ui.JQAVH jqavh4 = jqavh2;
            int i17 = i16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(jqavhAXYSYCVY2, zELbhX59K, z10, jRtsRj, mY3jR7.ivfTYNl(), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(f13), (256 & 256) != 0 ? false : false), str2);
            float f14 = 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhEszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f14), 2, null);
            sFMiYaMK94T.rJCQt16(5004770);
            int i18 = i17 & 112;
            boolean z13 = i18 == 32;
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z13 || objSgXstV3 == mY3jR3.eszJ2B0a()) {
                lx1jI = message;
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.I8loLBkM
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return KeEzd6Yp.mTWLV(lx1jI, qLaNltKDEszJ2B0a, onClick, mY3jR4);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                lx1jI = message;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhUYRSwDm, false, null, (Function0) objSgXstV3, 3, null);
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            Function0 function0EszJ2B0a3 = mY3jR5.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            C2.GU39Hcg gU39HcgSMxPLer = lx1jI.sMxPLer();
            if (gU39HcgSMxPLer != null && (strZDWsfFRp = gU39HcgSMxPLer.osx7Pl0E()) != null) {
                str = strZDWsfFRp;
            } else if (gU39HcgSMxPLer != null) {
                String strZDWsfFRp = gU39HcgSMxPLer.zDWsfFRp();
                str = strZDWsfFRp;
            } else {
                str = null;
            }
            final String strDUI84 = gU39HcgSMxPLer != null ? gU39HcgSMxPLer.dUI84() : null;
            if (gU39HcgSMxPLer == null || str == null || StringsKt.isBlank(str)) {
                mY3jR = mY3jR7;
                function1 = onReplyMessageClick;
                sFMiYa2 = sFMiYaMK94T;
                mY3jR2 = mY3jR6;
                sFMiYa2.rJCQt16(-1628785438);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(10)), sFMiYa2, 6);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1630221792);
                sFMiYaMK94T.rJCQt16(5004770);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(gU39HcgSMxPLer);
                Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV4 == mY3jR3.eszJ2B0a()) {
                    function1 = onReplyMessageClick;
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.SiyNFU
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KeEzd6Yp.yxejkub(strDUI84, function1);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    function1 = onReplyMessageClick;
                }
                final Function0 function0 = (Function0) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                String strOZ7qYn = lx1jI.sMxPLer().oZ7qYn();
                mY3jR = mY3jR7;
                long jRtsRj3 = com.paytm.android.chat.Bv3FS.rtsRj(mY3jR, lx1jI.sMxPLer().eLbhX59K());
                long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.dim, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR6, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null);
                mY3jR2 = mY3jR6;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavhUYRSwDm2, 0.0f, 1, null);
                boolean z14 = strDUI84 != null;
                sFMiYaMK94T.rJCQt16(5004770);
                boolean zMTWLV2 = sFMiYaMK94T.mTWLV(function0);
                Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2 || objSgXstV5 == mY3jR3.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.LV4CzgpJ
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KeEzd6Yp.qLLw0g(function0, (androidx.compose.ui.JQAVH) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                IGmZk.aXYSYCVY(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(NZ3tK.vY04b(jqavhOZ7qYn, z14, (Function1) objSgXstV5), "mlp-chat-transfer-failed-message-reply"), strOZ7qYn, str, null, jRtsRj3, jEszJ2B0a, lx1jI.sMxPLer().ivfTYNl(), true, sFMiYaMK94T, 12585984, 0);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.uYRSwDm();
            }
            float f15 = 4;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR2, mY3jR8.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null);
            String strJAM6dcNA = lx1jI.jAM6dcNA();
            int iNyeBEo = lx1jI.nyeBEo();
            int iUTIfLNK0 = message.uTIfLNK0();
            int i19 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
            QwG7ExJ.uYRSwDm(jqavhUYRSwDm3, strJAM6dcNA, iUTIfLNK0, iNyeBEo, AppUtilKt.rtsRj(i19, sFMiYa4, 0), sFMiYa4, 0);
            sFMiYa3 = sFMiYa4;
            androidx.compose.foundation.text.LNd998w.eszJ2B0a(message.uYRSwDm(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR2, mY3jR8.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "mlp-chat-transfer-failed-message-title"), androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), AppUtilKt.rtsRj(i19, sFMiYa3, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), null, 0, false, 0, 0, linkedHashMap, null, sFMiYa3, 48, 760);
            sFMiYa3.rJCQt16(1887160419);
            if (!StringsKt.isBlank(message.rJCQt16())) {
                androidx.compose.material.HTDmd.aXYSYCVY(message.rJCQt16(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR2, mY3jR8.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "mlp-chat-transfer-failed-message-description"), AppUtilKt.rtsRj(i19, sFMiYa3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa3, 48, 0, 65528);
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(1887181777);
            if (!StringsKt.isBlank(message.eImdmIyv())) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR9 = mY3jR2;
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), fxz8mb.GU39Hcg.qLLw0g(f13)), 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralStrong, sFMiYa3, 0), new com.paytm.android.chat.ui.utils.RFQ3AA8(fxz8mb.GU39Hcg.qLLw0g(10), null)), sFMiYa3, 0);
                mY3jR2 = mY3jR9;
                QwG7ExJ.c1pvtY(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR9, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), 0.0f, 1, null), mY3jR8.qLLw0g(), false, 2, null), "mlp-chat-transfer-failed-message-sender-note"), AppUtilKt.rtsRj(i19, sFMiYa3, 0), message.eImdmIyv(), sFMiYa3, 0, 0);
            }
            sFMiYa3.uYRSwDm();
            sFMiYa3.rJCQt16(1887223962);
            lNd998w2 = lNd998w;
            if (lNd998w2 != null) {
                sFMiYa3.rJCQt16(1849434622);
                Object objSgXstV6 = sFMiYa3.sgXstV();
                if (objSgXstV6 == mY3jR3.eszJ2B0a()) {
                    lx1jI2 = message;
                    onInlineCTAClicked = function2;
                    objSgXstV6 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.GAJbYy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KeEzd6Yp.q1ORKN(onInlineCTAClicked, lNd998w2, lx1jI2);
                        }
                    };
                    sFMiYa3.z3luKc(objSgXstV6);
                } else {
                    lx1jI2 = message;
                    onInlineCTAClicked = function2;
                }
                Function0 function3 = (Function0) objSgXstV6;
                sFMiYa3.uYRSwDm();
                if (lNd998w2.zDWsfFRp() || (lNd998w2.ivfTYNl() && z12)) {
                    sFMiYa3.rJCQt16(1887243194);
                    androidx.compose.ui.text.LNd998w.MY3jR mY3jR10 = new androidx.compose.ui.text.LNd998w.MY3jR(0, 1, null);
                    mY3jR10.zPJpxWz(lNd998w2.eLbhX59K() + " ");
                    int iMTWLV = mY3jR10.mTWLV(new androidx.compose.ui.text.EY5bX(AppUtilKt.rtsRj(i19, sFMiYa3, 0), 0L, (androidx.compose.ui.text.font.ZKBAd) null, (androidx.compose.ui.text.font.IMpOqqn) null, (androidx.compose.ui.text.font.PGzD6265) null, (androidx.compose.ui.text.font.VI3TfJlk) null, (String) null, 0L, (androidx.compose.ui.text.style.MY3jR) null, (androidx.compose.ui.text.style.U080F) null, (yerx2.N1vNRFSd) null, 0L, (androidx.compose.ui.text.style.Lx1jI) null, (IY86dI) null, (androidx.compose.ui.text.ItX6BnZf) null, (androidx.compose.ui.graphics.drawscope.W7Cnq5) null, 65534, (DefaultConstructorMarker) null));
                    try {
                        mY3jR10.zPJpxWz(lNd998w2.eszJ2B0a());
                        Unit unit = Unit.INSTANCE;
                        mY3jR10.uTIfLNK0(iMTWLV);
                        androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = mY3jR10.rJCQt16();
                        sFMiYa3.uYRSwDm();
                        androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(i19, sFMiYa3, 0), com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(10, sFMiYa3, 6), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null);
                        androidx.compose.ui.JQAVH jqavhQ1ORKN2 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR2, mY3jR8.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), false, null, function3, 3, null);
                        sFMiYa3.rJCQt16(1849434622);
                        Object objSgXstV7 = sFMiYa3.sgXstV();
                        if (objSgXstV7 == mY3jR3.eszJ2B0a()) {
                            objSgXstV7 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.PxxW8Q1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return KeEzd6Yp.uTIfLNK0((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYa3.z3luKc(objSgXstV7);
                        }
                        sFMiYa3.uYRSwDm();
                        androidx.compose.material.HTDmd.eLbhX59K(lNd998wRJCQt16, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV7, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, zTkvew3, sFMiYa3, 0, 0, 131068);
                    } catch (Throwable th2) {
                        mY3jR10.uTIfLNK0(iMTWLV);
                        throw th2;
                    }
                }
            } else {
                lx1jI2 = message;
                onInlineCTAClicked = function2;
            }
            sFMiYa3.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhUYRSwDm4 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.ivfTYNl(), mY3jR8.eszJ2B0a(), sFMiYa3, 54);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa3.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhUYRSwDm4);
            Function0 function0EszJ2B0a4 = mY3jR5.eszJ2B0a();
            if (sFMiYa3.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa3.rjljd6i();
            if (sFMiYa3.eImdmIyv()) {
                sFMiYa3.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa3.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            if (lx1jI2.eLbhX59K() && z11 && lx1jI2.c1pvtY() != null) {
                sFMiYa3.rJCQt16(-2016296963);
                boolean z15 = lx1jI2.n84TFkA9() == MessagePaymentStatus.IN_PROGRESS || lx1jI2.n84TFkA9() == MessagePaymentStatus.PRE_PROCESSING_IN_PROGRESS;
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                if (lNd998w2 != null) {
                    booleanRef.element = lNd998w2.zDWsfFRp() || (lNd998w2.ivfTYNl() && z12);
                }
                sFMiYa3.rJCQt16(5004770);
                boolean z16 = i18 == 32;
                Object objSgXstV8 = sFMiYa3.sgXstV();
                if (z16 || objSgXstV8 == mY3jR3.eszJ2B0a()) {
                    function4 = onRetryClick;
                    objSgXstV8 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.KPH7ZX6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return KeEzd6Yp.uYRSwDm(function4, lx1jI2, booleanRef, lNd998w2);
                        }
                    };
                    sFMiYa3.z3luKc(objSgXstV8);
                } else {
                    function4 = onRetryClick;
                }
                Function0 function5 = (Function0) objSgXstV8;
                sFMiYa3.uYRSwDm();
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR8.yxejkub(), false);
                int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa3.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, mY3jR2);
                Function0 function0EszJ2B0a5 = mY3jR5.eszJ2B0a();
                if (sFMiYa3.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa3.rjljd6i();
                if (sFMiYa3.eImdmIyv()) {
                    sFMiYa3.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYa3.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                Function2 function2AXYSYCVY5 = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                jAM6dcNA(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(75), 0.0f, 2, null), mY3jR8.ivfTYNl()), "mlp-chat-transfer-failed-message-retry-cta"), lx1jI2.c1pvtY(), AppUtilKt.rtsRj(Kc.AAnYcst.textUniversalDark, sFMiYa3, 0), mY3jR.ivfTYNl(), function5, sFMiYa3, 3072, 0);
                sFMiYa3.rJCQt16(-366469201);
                if (z15) {
                    androidx.compose.material.TPlO3.aXYSYCVY(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS.dUI84(mY3jR2, mY3jR8.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(20)), "mlp-chat-transfer-failed-message-retry-cta-loading"), AppUtilKt.rtsRj(Kc.AAnYcst.borderNeutralWeak, sFMiYa3, 0), fxz8mb.GU39Hcg.qLLw0g(f12), 0L, 0, sFMiYa3, 384, 24);
                }
                sFMiYa3.uYRSwDm();
                sFMiYa3.dUI84();
                sFMiYa3.uYRSwDm();
            } else {
                function4 = onRetryClick;
                sFMiYa3.rJCQt16(-2013660103);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(mY3jR2, sFMiYa3, 6);
                sFMiYa3.uYRSwDm();
            }
            JmXmcSi.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR2, null, false, 3, null), lx1jI2.wtGiK9b(), lx1jI2.nyeBEo() == 0 ? lx1jI2.bsO5Vo() : null, lx1jI2.eLbhX59K(), lx1jI2.fk0tr(), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYa3, 0), sFMiYa3, 6, 0);
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final com.paytm.android.chat.data.models.messages.W7Cnq5.Lx1jI lx1jI3 = lx1jI2;
            final Function4 function6 = function4;
            final Function2 function7 = onInlineCTAClicked;
            final Function1 function8 = function1;
            final C2.LNd998w lNd998w3 = lNd998w2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.S9Hj6Bxi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KeEzd6Yp.rJCQt16(jqavh3, lx1jI3, z10, z11, z12, lNd998w3, function6, function8, onClick, function7, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
