package net.one97.paytm.design.element;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class OQ2mkx {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ androidx.compose.ui.graphics.CpUzy vo5p9AUA;

        public AAnYcst(int i10, androidx.compose.ui.graphics.CpUzy cpUzy) {
            this.njNibPNp = i10;
            this.vo5p9AUA = cpUzy;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI let, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(let, "$this$let");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(318602303, i10, -1, "net.one97.paytm.design.element.VoiceSearch.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceSearch.kt:95)");
            }
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(this.njNibPNp, sFMiYa, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24)), null, null, 0.0f, this.vo5p9AUA, sFMiYa, 432, 56);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.BooleanRef $iconClickAllowed;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Ref.BooleanRef booleanRef, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$iconClickAllowed = booleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$iconClickAllowed, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$iconClickAllowed.element = true;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ androidx.compose.ui.graphics.CpUzy vo5p9AUA;

        public RFQ3AA8(int i10, androidx.compose.ui.graphics.CpUzy cpUzy) {
            this.njNibPNp = i10;
            this.vo5p9AUA = cpUzy;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI let, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(let, "$this$let");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(657124508, i10, -1, "net.one97.paytm.design.element.VoiceSearch.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VoiceSearch.kt:106)");
            }
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(this.njNibPNp, sFMiYa, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24)), null, null, 0.0f, this.vo5p9AUA, sFMiYa, 432, 56);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit dUI84(Activity activity, Function0 function0, Ref.BooleanRef booleanRef, IY86dI iY86dI, kotlinx.coroutines.QLaNltKD qLaNltKD) {
        View currentFocus = activity.getWindow().getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        if ((function0 == null || !((Boolean) function0.invoke()).booleanValue()) && booleanRef.element) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            iY86dI.ivfTYNl((FragmentActivity) activity);
            Tc.RFQ3AA8.MY3jR.aXYSYCVY(Tc.RFQ3AA8.eszJ2B0a, "voice_search", "voice_search_icon_clicked", null, null, iY86dI.aXYSYCVY(), iY86dI.eLbhX59K(), null, null, 204, null);
            booleanRef.element = false;
            kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, null, new MY3jR(booleanRef, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(IY86dI iY86dI, int i10, Function0 function0, p046bd.MY3jR mY3jR, androidx.compose.ui.graphics.CpUzy cpUzy, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        zDWsfFRp(iY86dI, i10, function0, mY3jR, cpUzy, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018a  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:112:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:115:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:117:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:120:0x0206  */
    /* JADX WARN: Code duplicated, block: B:123:0x0259  */
    /* JADX WARN: Code duplicated, block: B:126:0x0265  */
    /* JADX WARN: Code duplicated, block: B:127:0x0269  */
    /* JADX WARN: Code duplicated, block: B:130:0x0288  */
    /* JADX WARN: Code duplicated, block: B:132:0x0296  */
    /* JADX WARN: Code duplicated, block: B:135:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:139:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:145:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:149:0x030f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0325  */
    /* JADX WARN: Code duplicated, block: B:157:0x034b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0371  */
    /* JADX WARN: Code duplicated, block: B:161:0x037e  */
    /* JADX WARN: Code duplicated, block: B:165:0x038d  */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0148  */
    /* JADX WARN: Code duplicated, block: B:99:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [Tc.AAnYcst] */
    /* JADX WARN: Type inference failed for: r11v10, types: [kotlin.jvm.functions.Function3] */
    public static final void zDWsfFRp(IY86dI iY86dI, int i10, Function0 function0, p046bd.MY3jR mY3jR, androidx.compose.ui.graphics.CpUzy cpUzy, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        IY86dI iY86dI2;
        int i13;
        int i14;
        Function0 function1;
        int i15;
        p046bd.MY3jR mY3jR2;
        int i16;
        int i17;
        androidx.compose.ui.graphics.CpUzy cpUzyIvfTYNl;
        int i18;
        Object objIvfTYNl;
        IY86dI iY86dI3;
        int i19;
        int i20;
        final Function0 function2;
        final p046bd.MY3jR mY3jR3;
        final IY86dI iY86dI4;
        Object objM429constructorimpl;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR4;
        Object objSgXstV2;
        final String strEszJ2B0a;
        androidx.compose.ui.JQAVH.MY3jR mY3jR5;
        float f10;
        boolean zMTWLV;
        Object objSgXstV3;
        Object objSgXstV4;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        ?? EszJ2B0a;
        Integer numZDWsfFRp;
        Function3 function3IvfTYNl;
        androidx.compose.ui.JQAVH.MY3jR mY3jR6;
        float f11;
        androidx.compose.ui.graphics.CpUzy cpUzy2;
        final int i21;
        final androidx.compose.ui.graphics.CpUzy cpUzy3;
        final Function0 function3;
        final IY86dI iY86dI5;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        int i22;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(875555625);
        int i23 = i12 & 1;
        if (i23 != 0) {
            i13 = i11 | 6;
            iY86dI2 = iY86dI;
        } else if ((i11 & 6) == 0) {
            iY86dI2 = iY86dI;
            i13 = (sFMiYaMK94T.mTWLV(iY86dI2) ? 4 : 2) | i11;
        } else {
            iY86dI2 = iY86dI;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            if ((i12 & 2) == 0) {
                i14 = i10;
                if (sFMiYaMK94T.n84TFkA9(i14)) {
                    i22 = 32;
                }
                i13 |= i22;
            } else {
                i14 = i10;
            }
            i22 = 16;
            i13 |= i22;
        } else {
            i14 = i10;
        }
        int i24 = i12 & 4;
        if (i24 == 0) {
            if ((i11 & 384) == 0) {
                function1 = function0;
                i13 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
            }
            i15 = i12 & 8;
            if (i15 != 0) {
                if ((i11 & 3072) == 0) {
                    mY3jR2 = mY3jR;
                    if (sFMiYaMK94T.aNB31q(mY3jR2)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i16;
                }
                i17 = i12 & 16;
                if (i17 != 0) {
                    if ((i11 & 24576) == 0) {
                        cpUzyIvfTYNl = cpUzy;
                        if (sFMiYaMK94T.mTWLV(cpUzyIvfTYNl)) {
                            i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i18 = 8192;
                        }
                        i13 |= i18;
                    }
                    if ((i13 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.fIz14cTt();
                        objIvfTYNl = null;
                        if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                            if (i23 != 0) {
                                iY86dI3 = new IY86dI(null, null, null, 7, null);
                            } else {
                                iY86dI3 = iY86dI2;
                            }
                            if ((i12 & 2) != 0) {
                                i13 &= -113;
                                i14 = Kc.N1vNRFSd.mic;
                            }
                            if (i24 != 0) {
                                function1 = null;
                            }
                            if (i15 != 0) {
                                mY3jR2 = null;
                            }
                            if (i17 != 0) {
                                cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                            }
                            i19 = i13;
                            i20 = i14;
                            function2 = function1;
                            mY3jR3 = mY3jR2;
                            iY86dI4 = iY86dI3;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            if ((i12 & 2) != 0) {
                                i13 &= -113;
                            }
                            iY86dI4 = iY86dI2;
                            i19 = i13;
                            i20 = i14;
                            function2 = function1;
                            mY3jR3 = mY3jR2;
                        }
                        sFMiYaMK94T.egsKh();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                        }
                        sFMiYaMK94T.rJCQt16(-1513923237);
                        sFMiYaMK94T.rJCQt16(-1513925529);
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                            objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                        }
                        final Activity activity = (Activity) objM429constructorimpl;
                        sFMiYaMK94T.uYRSwDm();
                        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                        sFMiYaMK94T.rJCQt16(-1513920495);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR4.eszJ2B0a()) {
                            objSgXstV = Boolean.TRUE;
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        boolean zBooleanValue = ((Boolean) objSgXstV).booleanValue();
                        sFMiYaMK94T.uYRSwDm();
                        booleanRef.element = zBooleanValue;
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                            androidx.compose.runtime.AliKj1I aliKj1I = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                            sFMiYaMK94T.z3luKc(aliKj1I);
                            objSgXstV2 = aliKj1I;
                        }
                        final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                        if (mY3jR3 != null || (strEszJ2B0a = mY3jR3.eszJ2B0a()) == null) {
                            strEszJ2B0a = "Voice search";
                        } else {
                            if (StringsKt.isBlank(strEszJ2B0a)) {
                                strEszJ2B0a = null;
                            }
                            if (strEszJ2B0a == null) {
                                strEszJ2B0a = "Voice search";
                            }
                        }
                        mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        f10 = 24;
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR7 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhWtGiK9b = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA, mY3jR7.osx7Pl0E(), false, 2, null);
                        sFMiYaMK94T.rJCQt16(-1513904950);
                        zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV3 == mY3jR4.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b, true, (Function1) objSgXstV3);
                        sFMiYaMK94T.rJCQt16(-1513899545);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                            objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OQ2mkx.dUI84(activity, function2, booleanRef, iY86dI4, qLaNltKDEszJ2B0a);
                            }
                        }, 4, null), "mic_icon");
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR7.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR8.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR8.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR8.dUI84());
                        function2AXYSYCVY = mY3jR8.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR8.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        sFMiYaMK94T.rJCQt16(-2072304951);
                        if (mY3jR3 == null) {
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                            mY3jR3 = mY3jR3;
                        } else {
                            EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                            sFMiYaMK94T.rJCQt16(-2072302915);
                            if (EszJ2B0a == 0) {
                                mY3jR6 = mY3jR5;
                                f11 = f10;
                            } else {
                                androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                                numZDWsfFRp = mY3jR3.zDWsfFRp();
                                sFMiYaMK94T.rJCQt16(-1083434921);
                                if (numZDWsfFRp == null) {
                                    function3IvfTYNl = null;
                                } else {
                                    function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                if (function3IvfTYNl == null) {
                                    function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                                }
                                Function3 function4 = function3IvfTYNl;
                                Integer numAXYSYCVY = mY3jR3.aXYSYCVY();
                                sFMiYaMK94T.rJCQt16(-1083421193);
                                objIvfTYNl = numAXYSYCVY != null ? androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(657124508, true, new RFQ3AA8(numAXYSYCVY.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54) : null;
                                sFMiYaMK94T.uYRSwDm();
                                if (objIvfTYNl == null) {
                                    objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                                }
                                mY3jR6 = mY3jR5;
                                f11 = f10;
                                EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA2, mY3jR3, function4, objIvfTYNl, sFMiYaMK94T, 6);
                                objIvfTYNl = Unit.INSTANCE;
                            }
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-2072305117);
                        if (objIvfTYNl == null) {
                            cpUzy2 = cpUzyIvfTYNl;
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                            sFMiYaMK94T = sFMiYaMK94T;
                            Unit unit = Unit.INSTANCE;
                        } else {
                            cpUzy2 = cpUzyIvfTYNl;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        i21 = i20;
                        cpUzy3 = cpUzy2;
                        function3 = function2;
                        iY86dI5 = iY86dI4;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        iY86dI5 = iY86dI2;
                        i21 = i14;
                        function3 = function1;
                        mY3jR3 = mY3jR2;
                        cpUzy3 = cpUzyIvfTYNl;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 24576;
                cpUzyIvfTYNl = cpUzy;
                if ((i13 & 9363) == 9362) {
                    sFMiYaMK94T.fIz14cTt();
                    objIvfTYNl = null;
                    if ((i11 & 1) != 0) {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    } else {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                    }
                    sFMiYaMK94T.rJCQt16(-1513923237);
                    sFMiYaMK94T.rJCQt16(-1513925529);
                    Result.Companion companion3 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                    sFMiYaMK94T.uYRSwDm();
                    if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                        objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                    }
                    final Activity activity2 = (Activity) objM429constructorimpl;
                    sFMiYaMK94T.uYRSwDm();
                    final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    sFMiYaMK94T.rJCQt16(-1513920495);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR4.eszJ2B0a()) {
                        objSgXstV = Boolean.TRUE;
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    boolean zBooleanValue2 = ((Boolean) objSgXstV).booleanValue();
                    sFMiYaMK94T.uYRSwDm();
                    booleanRef2.element = zBooleanValue2;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I2 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I2);
                        objSgXstV2 = aliKj1I2;
                    }
                    final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a2 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                    if (mY3jR3 != null) {
                        strEszJ2B0a = "Voice search";
                    } else {
                        strEszJ2B0a = "Voice search";
                    }
                    mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 24;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA3 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhWtGiK9b2 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA3, mY3jR9.osx7Pl0E(), false, 2, null);
                    sFMiYaMK94T.rJCQt16(-1513904950);
                    zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b2, true, (Function1) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1513899545);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K2, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OQ2mkx.dUI84(activity2, function2, booleanRef2, iY86dI4, qLaNltKDEszJ2B0a2);
                        }
                    }, 4, null), "mic_icon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR9.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR10.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR10.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR10.dUI84());
                    function2AXYSYCVY = mY3jR10.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR10.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-2072304951);
                    if (mY3jR3 == null) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        mY3jR3 = mY3jR3;
                    } else {
                        EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                        sFMiYaMK94T.rJCQt16(-2072302915);
                        if (EszJ2B0a == 0) {
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                        } else {
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA4 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                            numZDWsfFRp = mY3jR3.zDWsfFRp();
                            sFMiYaMK94T.rJCQt16(-1083434921);
                            if (numZDWsfFRp == null) {
                                function3IvfTYNl = null;
                            } else {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (function3IvfTYNl == null) {
                                function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                            }
                            Function3 function5 = function3IvfTYNl;
                            Integer numAXYSYCVY2 = mY3jR3.aXYSYCVY();
                            sFMiYaMK94T.rJCQt16(-1083421193);
                            if (numAXYSYCVY2 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (objIvfTYNl == null) {
                                objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                            }
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                            EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA4, mY3jR3, function5, objIvfTYNl, sFMiYaMK94T, 6);
                            objIvfTYNl = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2072305117);
                    if (objIvfTYNl == null) {
                        cpUzy2 = cpUzyIvfTYNl;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                        sFMiYaMK94T = sFMiYaMK94T;
                        Unit unit2 = Unit.INSTANCE;
                    } else {
                        cpUzy2 = cpUzyIvfTYNl;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i21 = i20;
                    cpUzy3 = cpUzy2;
                    function3 = function2;
                    iY86dI5 = iY86dI4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    objIvfTYNl = null;
                    if ((i11 & 1) != 0) {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    } else {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                    }
                    sFMiYaMK94T.rJCQt16(-1513923237);
                    sFMiYaMK94T.rJCQt16(-1513925529);
                    Result.Companion companion4 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                    sFMiYaMK94T.uYRSwDm();
                    if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                        objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                    }
                    final Activity activity3 = (Activity) objM429constructorimpl;
                    sFMiYaMK94T.uYRSwDm();
                    final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
                    sFMiYaMK94T.rJCQt16(-1513920495);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR4.eszJ2B0a()) {
                        objSgXstV = Boolean.TRUE;
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    boolean zBooleanValue3 = ((Boolean) objSgXstV).booleanValue();
                    sFMiYaMK94T.uYRSwDm();
                    booleanRef3.element = zBooleanValue3;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I3 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I3);
                        objSgXstV2 = aliKj1I3;
                    }
                    final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a3 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                    if (mY3jR3 != null) {
                        strEszJ2B0a = "Voice search";
                    } else {
                        strEszJ2B0a = "Voice search";
                    }
                    mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 24;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA5 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhWtGiK9b3 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA5, mY3jR11.osx7Pl0E(), false, 2, null);
                    sFMiYaMK94T.rJCQt16(-1513904950);
                    zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b3, true, (Function1) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1513899545);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K3, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OQ2mkx.dUI84(activity3, function2, booleanRef3, iY86dI4, qLaNltKDEszJ2B0a3);
                        }
                    }, 4, null), "mic_icon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR11.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR12.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR12.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR12.dUI84());
                    function2AXYSYCVY = mY3jR12.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR12.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-2072304951);
                    if (mY3jR3 == null) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        mY3jR3 = mY3jR3;
                    } else {
                        EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                        sFMiYaMK94T.rJCQt16(-2072302915);
                        if (EszJ2B0a == 0) {
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                        } else {
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA6 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                            numZDWsfFRp = mY3jR3.zDWsfFRp();
                            sFMiYaMK94T.rJCQt16(-1083434921);
                            if (numZDWsfFRp == null) {
                                function3IvfTYNl = null;
                            } else {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (function3IvfTYNl == null) {
                                function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                            }
                            Function3 function6 = function3IvfTYNl;
                            Integer numAXYSYCVY3 = mY3jR3.aXYSYCVY();
                            sFMiYaMK94T.rJCQt16(-1083421193);
                            if (numAXYSYCVY3 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (objIvfTYNl == null) {
                                objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                            }
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                            EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA6, mY3jR3, function6, objIvfTYNl, sFMiYaMK94T, 6);
                            objIvfTYNl = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2072305117);
                    if (objIvfTYNl == null) {
                        cpUzy2 = cpUzyIvfTYNl;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                        sFMiYaMK94T = sFMiYaMK94T;
                        Unit unit3 = Unit.INSTANCE;
                    } else {
                        cpUzy2 = cpUzyIvfTYNl;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i21 = i20;
                    cpUzy3 = cpUzy2;
                    function3 = function2;
                    iY86dI5 = iY86dI4;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            mY3jR2 = mY3jR;
            i17 = i12 & 16;
            if (i17 != 0) {
                if ((i11 & 24576) == 0) {
                    cpUzyIvfTYNl = cpUzy;
                    if (sFMiYaMK94T.mTWLV(cpUzyIvfTYNl)) {
                        i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i18 = 8192;
                    }
                    i13 |= i18;
                }
                if ((i13 & 9363) == 9362) {
                    sFMiYaMK94T.fIz14cTt();
                    objIvfTYNl = null;
                    if ((i11 & 1) != 0) {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    } else {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                    }
                    sFMiYaMK94T.rJCQt16(-1513923237);
                    sFMiYaMK94T.rJCQt16(-1513925529);
                    Result.Companion companion5 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                    sFMiYaMK94T.uYRSwDm();
                    if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                        objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                    }
                    final Activity activity4 = (Activity) objM429constructorimpl;
                    sFMiYaMK94T.uYRSwDm();
                    final Ref.BooleanRef booleanRef4 = new Ref.BooleanRef();
                    sFMiYaMK94T.rJCQt16(-1513920495);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR4.eszJ2B0a()) {
                        objSgXstV = Boolean.TRUE;
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    boolean zBooleanValue4 = ((Boolean) objSgXstV).booleanValue();
                    sFMiYaMK94T.uYRSwDm();
                    booleanRef4.element = zBooleanValue4;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I4 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I4);
                        objSgXstV2 = aliKj1I4;
                    }
                    final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a4 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                    if (mY3jR3 != null) {
                        strEszJ2B0a = "Voice search";
                    } else {
                        strEszJ2B0a = "Voice search";
                    }
                    mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 24;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA7 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR13 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhWtGiK9b4 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA7, mY3jR13.osx7Pl0E(), false, 2, null);
                    sFMiYaMK94T.rJCQt16(-1513904950);
                    zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K4 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b4, true, (Function1) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1513899545);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K4, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OQ2mkx.dUI84(activity4, function2, booleanRef4, iY86dI4, qLaNltKDEszJ2B0a4);
                        }
                    }, 4, null), "mic_icon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR13.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR14.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR14.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR14.dUI84());
                    function2AXYSYCVY = mY3jR14.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR14.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-2072304951);
                    if (mY3jR3 == null) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        mY3jR3 = mY3jR3;
                    } else {
                        EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                        sFMiYaMK94T.rJCQt16(-2072302915);
                        if (EszJ2B0a == 0) {
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                        } else {
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA8 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                            numZDWsfFRp = mY3jR3.zDWsfFRp();
                            sFMiYaMK94T.rJCQt16(-1083434921);
                            if (numZDWsfFRp == null) {
                                function3IvfTYNl = null;
                            } else {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (function3IvfTYNl == null) {
                                function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                            }
                            Function3 function7 = function3IvfTYNl;
                            Integer numAXYSYCVY4 = mY3jR3.aXYSYCVY();
                            sFMiYaMK94T.rJCQt16(-1083421193);
                            if (numAXYSYCVY4 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (objIvfTYNl == null) {
                                objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                            }
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                            EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA8, mY3jR3, function7, objIvfTYNl, sFMiYaMK94T, 6);
                            objIvfTYNl = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2072305117);
                    if (objIvfTYNl == null) {
                        cpUzy2 = cpUzyIvfTYNl;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                        sFMiYaMK94T = sFMiYaMK94T;
                        Unit unit4 = Unit.INSTANCE;
                    } else {
                        cpUzy2 = cpUzyIvfTYNl;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i21 = i20;
                    cpUzy3 = cpUzy2;
                    function3 = function2;
                    iY86dI5 = iY86dI4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    objIvfTYNl = null;
                    if ((i11 & 1) != 0) {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    } else {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                    }
                    sFMiYaMK94T.rJCQt16(-1513923237);
                    sFMiYaMK94T.rJCQt16(-1513925529);
                    Result.Companion companion6 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                    sFMiYaMK94T.uYRSwDm();
                    if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                        objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                    }
                    final Activity activity5 = (Activity) objM429constructorimpl;
                    sFMiYaMK94T.uYRSwDm();
                    final Ref.BooleanRef booleanRef5 = new Ref.BooleanRef();
                    sFMiYaMK94T.rJCQt16(-1513920495);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR4.eszJ2B0a()) {
                        objSgXstV = Boolean.TRUE;
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    boolean zBooleanValue5 = ((Boolean) objSgXstV).booleanValue();
                    sFMiYaMK94T.uYRSwDm();
                    booleanRef5.element = zBooleanValue5;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I5 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I5);
                        objSgXstV2 = aliKj1I5;
                    }
                    final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a5 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                    if (mY3jR3 != null) {
                        strEszJ2B0a = "Voice search";
                    } else {
                        strEszJ2B0a = "Voice search";
                    }
                    mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 24;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA9 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR15 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhWtGiK9b5 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA9, mY3jR15.osx7Pl0E(), false, 2, null);
                    sFMiYaMK94T.rJCQt16(-1513904950);
                    zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K5 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b5, true, (Function1) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1513899545);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K5, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OQ2mkx.dUI84(activity5, function2, booleanRef5, iY86dI4, qLaNltKDEszJ2B0a5);
                        }
                    }, 4, null), "mic_icon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR15.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR16 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR16.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR16.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR16.dUI84());
                    function2AXYSYCVY = mY3jR16.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR16.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-2072304951);
                    if (mY3jR3 == null) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        mY3jR3 = mY3jR3;
                    } else {
                        EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                        sFMiYaMK94T.rJCQt16(-2072302915);
                        if (EszJ2B0a == 0) {
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                        } else {
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA10 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                            numZDWsfFRp = mY3jR3.zDWsfFRp();
                            sFMiYaMK94T.rJCQt16(-1083434921);
                            if (numZDWsfFRp == null) {
                                function3IvfTYNl = null;
                            } else {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (function3IvfTYNl == null) {
                                function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                            }
                            Function3 function8 = function3IvfTYNl;
                            Integer numAXYSYCVY5 = mY3jR3.aXYSYCVY();
                            sFMiYaMK94T.rJCQt16(-1083421193);
                            if (numAXYSYCVY5 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (objIvfTYNl == null) {
                                objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                            }
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                            EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA10, mY3jR3, function8, objIvfTYNl, sFMiYaMK94T, 6);
                            objIvfTYNl = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2072305117);
                    if (objIvfTYNl == null) {
                        cpUzy2 = cpUzyIvfTYNl;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                        sFMiYaMK94T = sFMiYaMK94T;
                        Unit unit5 = Unit.INSTANCE;
                    } else {
                        cpUzy2 = cpUzyIvfTYNl;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i21 = i20;
                    cpUzy3 = cpUzy2;
                    function3 = function2;
                    iY86dI5 = iY86dI4;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            cpUzyIvfTYNl = cpUzy;
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                objIvfTYNl = null;
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                } else {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                }
                sFMiYaMK94T.rJCQt16(-1513923237);
                sFMiYaMK94T.rJCQt16(-1513925529);
                Result.Companion companion7 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                sFMiYaMK94T.uYRSwDm();
                if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                    objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                }
                final Activity activity6 = (Activity) objM429constructorimpl;
                sFMiYaMK94T.uYRSwDm();
                final Ref.BooleanRef booleanRef6 = new Ref.BooleanRef();
                sFMiYaMK94T.rJCQt16(-1513920495);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = Boolean.TRUE;
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                boolean zBooleanValue6 = ((Boolean) objSgXstV).booleanValue();
                sFMiYaMK94T.uYRSwDm();
                booleanRef6.element = zBooleanValue6;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I6 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I6);
                    objSgXstV2 = aliKj1I6;
                }
                final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a6 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                if (mY3jR3 != null) {
                    strEszJ2B0a = "Voice search";
                } else {
                    strEszJ2B0a = "Voice search";
                }
                mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 24;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA11 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhWtGiK9b6 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA11, mY3jR17.osx7Pl0E(), false, 2, null);
                sFMiYaMK94T.rJCQt16(-1513904950);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K6 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b6, true, (Function1) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1513899545);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K6, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OQ2mkx.dUI84(activity6, function2, booleanRef6, iY86dI4, qLaNltKDEszJ2B0a6);
                    }
                }, 4, null), "mic_icon");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR17.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR18.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR18.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR18.dUI84());
                function2AXYSYCVY = mY3jR18.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR18.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2072304951);
                if (mY3jR3 == null) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    mY3jR3 = mY3jR3;
                } else {
                    EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-2072302915);
                    if (EszJ2B0a == 0) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                    } else {
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA12 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                        numZDWsfFRp = mY3jR3.zDWsfFRp();
                        sFMiYaMK94T.rJCQt16(-1083434921);
                        if (numZDWsfFRp == null) {
                            function3IvfTYNl = null;
                        } else {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (function3IvfTYNl == null) {
                            function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                        }
                        Function3 function9 = function3IvfTYNl;
                        Integer numAXYSYCVY6 = mY3jR3.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-1083421193);
                        if (numAXYSYCVY6 != null) {
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (objIvfTYNl == null) {
                            objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                        }
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA12, mY3jR3, function9, objIvfTYNl, sFMiYaMK94T, 6);
                        objIvfTYNl = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2072305117);
                if (objIvfTYNl == null) {
                    cpUzy2 = cpUzyIvfTYNl;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit6 = Unit.INSTANCE;
                } else {
                    cpUzy2 = cpUzyIvfTYNl;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i20;
                cpUzy3 = cpUzy2;
                function3 = function2;
                iY86dI5 = iY86dI4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                objIvfTYNl = null;
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                } else {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                }
                sFMiYaMK94T.rJCQt16(-1513923237);
                sFMiYaMK94T.rJCQt16(-1513925529);
                Result.Companion companion8 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                sFMiYaMK94T.uYRSwDm();
                if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                    objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                }
                final Activity activity7 = (Activity) objM429constructorimpl;
                sFMiYaMK94T.uYRSwDm();
                final Ref.BooleanRef booleanRef7 = new Ref.BooleanRef();
                sFMiYaMK94T.rJCQt16(-1513920495);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = Boolean.TRUE;
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                boolean zBooleanValue7 = ((Boolean) objSgXstV).booleanValue();
                sFMiYaMK94T.uYRSwDm();
                booleanRef7.element = zBooleanValue7;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I7 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I7);
                    objSgXstV2 = aliKj1I7;
                }
                final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a7 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                if (mY3jR3 != null) {
                    strEszJ2B0a = "Voice search";
                } else {
                    strEszJ2B0a = "Voice search";
                }
                mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 24;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA13 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR19 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhWtGiK9b7 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA13, mY3jR19.osx7Pl0E(), false, 2, null);
                sFMiYaMK94T.rJCQt16(-1513904950);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K7 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b7, true, (Function1) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1513899545);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K7, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OQ2mkx.dUI84(activity7, function2, booleanRef7, iY86dI4, qLaNltKDEszJ2B0a7);
                    }
                }, 4, null), "mic_icon");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR19.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR110.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR110.dUI84());
                function2AXYSYCVY = mY3jR110.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR110.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2072304951);
                if (mY3jR3 == null) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    mY3jR3 = mY3jR3;
                } else {
                    EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-2072302915);
                    if (EszJ2B0a == 0) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                    } else {
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA14 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                        numZDWsfFRp = mY3jR3.zDWsfFRp();
                        sFMiYaMK94T.rJCQt16(-1083434921);
                        if (numZDWsfFRp == null) {
                            function3IvfTYNl = null;
                        } else {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (function3IvfTYNl == null) {
                            function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                        }
                        Function3 function10 = function3IvfTYNl;
                        Integer numAXYSYCVY7 = mY3jR3.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-1083421193);
                        if (numAXYSYCVY7 != null) {
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (objIvfTYNl == null) {
                            objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                        }
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA14, mY3jR3, function10, objIvfTYNl, sFMiYaMK94T, 6);
                        objIvfTYNl = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2072305117);
                if (objIvfTYNl == null) {
                    cpUzy2 = cpUzyIvfTYNl;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit7 = Unit.INSTANCE;
                } else {
                    cpUzy2 = cpUzyIvfTYNl;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i20;
                cpUzy3 = cpUzy2;
                function3 = function2;
                iY86dI5 = iY86dI4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        function1 = function0;
        i15 = i12 & 8;
        if (i15 != 0) {
            if ((i11 & 3072) == 0) {
                mY3jR2 = mY3jR;
                if (sFMiYaMK94T.aNB31q(mY3jR2)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i16;
            }
            i17 = i12 & 16;
            if (i17 != 0) {
                if ((i11 & 24576) == 0) {
                    cpUzyIvfTYNl = cpUzy;
                    if (sFMiYaMK94T.mTWLV(cpUzyIvfTYNl)) {
                        i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i18 = 8192;
                    }
                    i13 |= i18;
                }
                if ((i13 & 9363) == 9362) {
                    sFMiYaMK94T.fIz14cTt();
                    objIvfTYNl = null;
                    if ((i11 & 1) != 0) {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    } else {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                    }
                    sFMiYaMK94T.rJCQt16(-1513923237);
                    sFMiYaMK94T.rJCQt16(-1513925529);
                    Result.Companion companion9 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                    sFMiYaMK94T.uYRSwDm();
                    if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                        objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                    }
                    final Activity activity8 = (Activity) objM429constructorimpl;
                    sFMiYaMK94T.uYRSwDm();
                    final Ref.BooleanRef booleanRef8 = new Ref.BooleanRef();
                    sFMiYaMK94T.rJCQt16(-1513920495);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR4.eszJ2B0a()) {
                        objSgXstV = Boolean.TRUE;
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    boolean zBooleanValue8 = ((Boolean) objSgXstV).booleanValue();
                    sFMiYaMK94T.uYRSwDm();
                    booleanRef8.element = zBooleanValue8;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I8 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I8);
                        objSgXstV2 = aliKj1I8;
                    }
                    final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a8 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                    if (mY3jR3 != null) {
                        strEszJ2B0a = "Voice search";
                    } else {
                        strEszJ2B0a = "Voice search";
                    }
                    mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 24;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA15 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhWtGiK9b8 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA15, mY3jR111.osx7Pl0E(), false, 2, null);
                    sFMiYaMK94T.rJCQt16(-1513904950);
                    zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K8 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b8, true, (Function1) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1513899545);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K8, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OQ2mkx.dUI84(activity8, function2, booleanRef8, iY86dI4, qLaNltKDEszJ2B0a8);
                        }
                    }, 4, null), "mic_icon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR111.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a8);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR112.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn8, mY3jR112.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR112.dUI84());
                    function2AXYSYCVY = mY3jR112.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR112.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS8 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-2072304951);
                    if (mY3jR3 == null) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        mY3jR3 = mY3jR3;
                    } else {
                        EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                        sFMiYaMK94T.rJCQt16(-2072302915);
                        if (EszJ2B0a == 0) {
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                        } else {
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA16 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                            numZDWsfFRp = mY3jR3.zDWsfFRp();
                            sFMiYaMK94T.rJCQt16(-1083434921);
                            if (numZDWsfFRp == null) {
                                function3IvfTYNl = null;
                            } else {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (function3IvfTYNl == null) {
                                function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                            }
                            Function3 function11 = function3IvfTYNl;
                            Integer numAXYSYCVY8 = mY3jR3.aXYSYCVY();
                            sFMiYaMK94T.rJCQt16(-1083421193);
                            if (numAXYSYCVY8 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (objIvfTYNl == null) {
                                objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                            }
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                            EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA16, mY3jR3, function11, objIvfTYNl, sFMiYaMK94T, 6);
                            objIvfTYNl = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2072305117);
                    if (objIvfTYNl == null) {
                        cpUzy2 = cpUzyIvfTYNl;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                        sFMiYaMK94T = sFMiYaMK94T;
                        Unit unit8 = Unit.INSTANCE;
                    } else {
                        cpUzy2 = cpUzyIvfTYNl;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i21 = i20;
                    cpUzy3 = cpUzy2;
                    function3 = function2;
                    iY86dI5 = iY86dI4;
                } else {
                    sFMiYaMK94T.fIz14cTt();
                    objIvfTYNl = null;
                    if ((i11 & 1) != 0) {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    } else {
                        if (i23 != 0) {
                            iY86dI3 = new IY86dI(null, null, null, 7, null);
                        } else {
                            iY86dI3 = iY86dI2;
                        }
                        if ((i12 & 2) != 0) {
                            i13 &= -113;
                            i14 = Kc.N1vNRFSd.mic;
                        }
                        if (i24 != 0) {
                            function1 = null;
                        }
                        if (i15 != 0) {
                            mY3jR2 = null;
                        }
                        if (i17 != 0) {
                            cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                        }
                        i19 = i13;
                        i20 = i14;
                        function2 = function1;
                        mY3jR3 = mY3jR2;
                        iY86dI4 = iY86dI3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                    }
                    sFMiYaMK94T.rJCQt16(-1513923237);
                    sFMiYaMK94T.rJCQt16(-1513925529);
                    Result.Companion companion10 = Result.INSTANCE;
                    objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                    sFMiYaMK94T.uYRSwDm();
                    if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                        objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                    }
                    final Activity activity9 = (Activity) objM429constructorimpl;
                    sFMiYaMK94T.uYRSwDm();
                    final Ref.BooleanRef booleanRef9 = new Ref.BooleanRef();
                    sFMiYaMK94T.rJCQt16(-1513920495);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR4.eszJ2B0a()) {
                        objSgXstV = Boolean.TRUE;
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    boolean zBooleanValue9 = ((Boolean) objSgXstV).booleanValue();
                    sFMiYaMK94T.uYRSwDm();
                    booleanRef9.element = zBooleanValue9;
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        androidx.compose.runtime.AliKj1I aliKj1I9 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                        sFMiYaMK94T.z3luKc(aliKj1I9);
                        objSgXstV2 = aliKj1I9;
                    }
                    final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a9 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                    if (mY3jR3 != null) {
                        strEszJ2B0a = "Voice search";
                    } else {
                        strEszJ2B0a = "Voice search";
                    }
                    mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 24;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA17 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhWtGiK9b9 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA17, mY3jR113.osx7Pl0E(), false, 2, null);
                    sFMiYaMK94T.rJCQt16(-1513904950);
                    zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    } else {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhELbhX59K9 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b9, true, (Function1) objSgXstV3);
                    sFMiYaMK94T.rJCQt16(-1513899545);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K9, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OQ2mkx.dUI84(activity9, function2, booleanRef9, iY86dI4, qLaNltKDEszJ2B0a9);
                        }
                    }, 4, null), "mic_icon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR113.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a9);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR114 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR114.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR114.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR114.dUI84());
                    function2AXYSYCVY = mY3jR114.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR114.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS9 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-2072304951);
                    if (mY3jR3 == null) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        mY3jR3 = mY3jR3;
                    } else {
                        EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                        sFMiYaMK94T.rJCQt16(-2072302915);
                        if (EszJ2B0a == 0) {
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                        } else {
                            androidx.compose.ui.JQAVH jqavhJAM6dcNA18 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                            numZDWsfFRp = mY3jR3.zDWsfFRp();
                            sFMiYaMK94T.rJCQt16(-1083434921);
                            if (numZDWsfFRp == null) {
                                function3IvfTYNl = null;
                            } else {
                                function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (function3IvfTYNl == null) {
                                function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                            }
                            Function3 function12 = function3IvfTYNl;
                            Integer numAXYSYCVY9 = mY3jR3.aXYSYCVY();
                            sFMiYaMK94T.rJCQt16(-1083421193);
                            if (numAXYSYCVY9 != null) {
                            }
                            sFMiYaMK94T.uYRSwDm();
                            if (objIvfTYNl == null) {
                                objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                            }
                            mY3jR6 = mY3jR5;
                            f11 = f10;
                            EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA18, mY3jR3, function12, objIvfTYNl, sFMiYaMK94T, 6);
                            objIvfTYNl = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-2072305117);
                    if (objIvfTYNl == null) {
                        cpUzy2 = cpUzyIvfTYNl;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                        sFMiYaMK94T = sFMiYaMK94T;
                        Unit unit9 = Unit.INSTANCE;
                    } else {
                        cpUzy2 = cpUzyIvfTYNl;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i21 = i20;
                    cpUzy3 = cpUzy2;
                    function3 = function2;
                    iY86dI5 = iY86dI4;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 24576;
            cpUzyIvfTYNl = cpUzy;
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                objIvfTYNl = null;
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                } else {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                }
                sFMiYaMK94T.rJCQt16(-1513923237);
                sFMiYaMK94T.rJCQt16(-1513925529);
                Result.Companion companion11 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                sFMiYaMK94T.uYRSwDm();
                if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                    objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                }
                final Activity activity10 = (Activity) objM429constructorimpl;
                sFMiYaMK94T.uYRSwDm();
                final Ref.BooleanRef booleanRef10 = new Ref.BooleanRef();
                sFMiYaMK94T.rJCQt16(-1513920495);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = Boolean.TRUE;
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                boolean zBooleanValue10 = ((Boolean) objSgXstV).booleanValue();
                sFMiYaMK94T.uYRSwDm();
                booleanRef10.element = zBooleanValue10;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I10 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I10);
                    objSgXstV2 = aliKj1I10;
                }
                final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a10 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                if (mY3jR3 != null) {
                    strEszJ2B0a = "Voice search";
                } else {
                    strEszJ2B0a = "Voice search";
                }
                mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 24;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA19 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhWtGiK9b10 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA19, mY3jR115.osx7Pl0E(), false, 2, null);
                sFMiYaMK94T.rJCQt16(-1513904950);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K10 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b10, true, (Function1) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1513899545);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a10 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K10, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OQ2mkx.dUI84(activity10, function2, booleanRef10, iY86dI4, qLaNltKDEszJ2B0a10);
                    }
                }, 4, null), "mic_icon");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR115.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR116.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn10, mY3jR116.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR116.dUI84());
                function2AXYSYCVY = mY3jR116.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR116.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS10 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2072304951);
                if (mY3jR3 == null) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    mY3jR3 = mY3jR3;
                } else {
                    EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-2072302915);
                    if (EszJ2B0a == 0) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                    } else {
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA110 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                        numZDWsfFRp = mY3jR3.zDWsfFRp();
                        sFMiYaMK94T.rJCQt16(-1083434921);
                        if (numZDWsfFRp == null) {
                            function3IvfTYNl = null;
                        } else {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (function3IvfTYNl == null) {
                            function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                        }
                        Function3 function13 = function3IvfTYNl;
                        Integer numAXYSYCVY10 = mY3jR3.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-1083421193);
                        if (numAXYSYCVY10 != null) {
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (objIvfTYNl == null) {
                            objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                        }
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA110, mY3jR3, function13, objIvfTYNl, sFMiYaMK94T, 6);
                        objIvfTYNl = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2072305117);
                if (objIvfTYNl == null) {
                    cpUzy2 = cpUzyIvfTYNl;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit10 = Unit.INSTANCE;
                } else {
                    cpUzy2 = cpUzyIvfTYNl;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i20;
                cpUzy3 = cpUzy2;
                function3 = function2;
                iY86dI5 = iY86dI4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                objIvfTYNl = null;
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                } else {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                }
                sFMiYaMK94T.rJCQt16(-1513923237);
                sFMiYaMK94T.rJCQt16(-1513925529);
                Result.Companion companion12 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                sFMiYaMK94T.uYRSwDm();
                if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                    objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                }
                final Activity activity11 = (Activity) objM429constructorimpl;
                sFMiYaMK94T.uYRSwDm();
                final Ref.BooleanRef booleanRef11 = new Ref.BooleanRef();
                sFMiYaMK94T.rJCQt16(-1513920495);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = Boolean.TRUE;
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                boolean zBooleanValue11 = ((Boolean) objSgXstV).booleanValue();
                sFMiYaMK94T.uYRSwDm();
                booleanRef11.element = zBooleanValue11;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I11 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I11);
                    objSgXstV2 = aliKj1I11;
                }
                final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a11 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                if (mY3jR3 != null) {
                    strEszJ2B0a = "Voice search";
                } else {
                    strEszJ2B0a = "Voice search";
                }
                mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 24;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA111 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR117 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhWtGiK9b11 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA111, mY3jR117.osx7Pl0E(), false, 2, null);
                sFMiYaMK94T.rJCQt16(-1513904950);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K11 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b11, true, (Function1) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1513899545);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K11, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OQ2mkx.dUI84(activity11, function2, booleanRef11, iY86dI4, qLaNltKDEszJ2B0a11);
                    }
                }, 4, null), "mic_icon");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR117.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR118.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11, mY3jR118.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR118.dUI84());
                function2AXYSYCVY = mY3jR118.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR118.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS11 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2072304951);
                if (mY3jR3 == null) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    mY3jR3 = mY3jR3;
                } else {
                    EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-2072302915);
                    if (EszJ2B0a == 0) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                    } else {
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA112 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                        numZDWsfFRp = mY3jR3.zDWsfFRp();
                        sFMiYaMK94T.rJCQt16(-1083434921);
                        if (numZDWsfFRp == null) {
                            function3IvfTYNl = null;
                        } else {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (function3IvfTYNl == null) {
                            function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                        }
                        Function3 function14 = function3IvfTYNl;
                        Integer numAXYSYCVY11 = mY3jR3.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-1083421193);
                        if (numAXYSYCVY11 != null) {
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (objIvfTYNl == null) {
                            objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                        }
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA112, mY3jR3, function14, objIvfTYNl, sFMiYaMK94T, 6);
                        objIvfTYNl = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2072305117);
                if (objIvfTYNl == null) {
                    cpUzy2 = cpUzyIvfTYNl;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit11 = Unit.INSTANCE;
                } else {
                    cpUzy2 = cpUzyIvfTYNl;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i20;
                cpUzy3 = cpUzy2;
                function3 = function2;
                iY86dI5 = iY86dI4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        mY3jR2 = mY3jR;
        i17 = i12 & 16;
        if (i17 != 0) {
            if ((i11 & 24576) == 0) {
                cpUzyIvfTYNl = cpUzy;
                if (sFMiYaMK94T.mTWLV(cpUzyIvfTYNl)) {
                    i18 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i18 = 8192;
                }
                i13 |= i18;
            }
            if ((i13 & 9363) == 9362) {
                sFMiYaMK94T.fIz14cTt();
                objIvfTYNl = null;
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                } else {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                }
                sFMiYaMK94T.rJCQt16(-1513923237);
                sFMiYaMK94T.rJCQt16(-1513925529);
                Result.Companion companion13 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                sFMiYaMK94T.uYRSwDm();
                if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                    objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                }
                final Activity activity12 = (Activity) objM429constructorimpl;
                sFMiYaMK94T.uYRSwDm();
                final Ref.BooleanRef booleanRef12 = new Ref.BooleanRef();
                sFMiYaMK94T.rJCQt16(-1513920495);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = Boolean.TRUE;
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                boolean zBooleanValue12 = ((Boolean) objSgXstV).booleanValue();
                sFMiYaMK94T.uYRSwDm();
                booleanRef12.element = zBooleanValue12;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I12 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I12);
                    objSgXstV2 = aliKj1I12;
                }
                final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a12 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                if (mY3jR3 != null) {
                    strEszJ2B0a = "Voice search";
                } else {
                    strEszJ2B0a = "Voice search";
                }
                mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 24;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA113 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR119 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhWtGiK9b12 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA113, mY3jR119.osx7Pl0E(), false, 2, null);
                sFMiYaMK94T.rJCQt16(-1513904950);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K12 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b12, true, (Function1) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1513899545);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a12 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K12, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OQ2mkx.dUI84(activity12, function2, booleanRef12, iY86dI4, qLaNltKDEszJ2B0a12);
                    }
                }, 4, null), "mic_icon");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR119.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn12, mY3jR1110.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR1110.dUI84());
                function2AXYSYCVY = mY3jR1110.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR1110.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS12 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2072304951);
                if (mY3jR3 == null) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    mY3jR3 = mY3jR3;
                } else {
                    EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-2072302915);
                    if (EszJ2B0a == 0) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                    } else {
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA114 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                        numZDWsfFRp = mY3jR3.zDWsfFRp();
                        sFMiYaMK94T.rJCQt16(-1083434921);
                        if (numZDWsfFRp == null) {
                            function3IvfTYNl = null;
                        } else {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (function3IvfTYNl == null) {
                            function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                        }
                        Function3 function15 = function3IvfTYNl;
                        Integer numAXYSYCVY12 = mY3jR3.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-1083421193);
                        if (numAXYSYCVY12 != null) {
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (objIvfTYNl == null) {
                            objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                        }
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA114, mY3jR3, function15, objIvfTYNl, sFMiYaMK94T, 6);
                        objIvfTYNl = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2072305117);
                if (objIvfTYNl == null) {
                    cpUzy2 = cpUzyIvfTYNl;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit12 = Unit.INSTANCE;
                } else {
                    cpUzy2 = cpUzyIvfTYNl;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i20;
                cpUzy3 = cpUzy2;
                function3 = function2;
                iY86dI5 = iY86dI4;
            } else {
                sFMiYaMK94T.fIz14cTt();
                objIvfTYNl = null;
                if ((i11 & 1) != 0) {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                } else {
                    if (i23 != 0) {
                        iY86dI3 = new IY86dI(null, null, null, 7, null);
                    } else {
                        iY86dI3 = iY86dI2;
                    }
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                        i14 = Kc.N1vNRFSd.mic;
                    }
                    if (i24 != 0) {
                        function1 = null;
                    }
                    if (i15 != 0) {
                        mY3jR2 = null;
                    }
                    if (i17 != 0) {
                        cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                    }
                    i19 = i13;
                    i20 = i14;
                    function2 = function1;
                    mY3jR3 = mY3jR2;
                    iY86dI4 = iY86dI3;
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
                }
                sFMiYaMK94T.rJCQt16(-1513923237);
                sFMiYaMK94T.rJCQt16(-1513925529);
                Result.Companion companion14 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
                sFMiYaMK94T.uYRSwDm();
                if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                    objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
                }
                final Activity activity13 = (Activity) objM429constructorimpl;
                sFMiYaMK94T.uYRSwDm();
                final Ref.BooleanRef booleanRef13 = new Ref.BooleanRef();
                sFMiYaMK94T.rJCQt16(-1513920495);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR4.eszJ2B0a()) {
                    objSgXstV = Boolean.TRUE;
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                boolean zBooleanValue13 = ((Boolean) objSgXstV).booleanValue();
                sFMiYaMK94T.uYRSwDm();
                booleanRef13.element = zBooleanValue13;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    androidx.compose.runtime.AliKj1I aliKj1I13 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                    sFMiYaMK94T.z3luKc(aliKj1I13);
                    objSgXstV2 = aliKj1I13;
                }
                final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a13 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
                if (mY3jR3 != null) {
                    strEszJ2B0a = "Voice search";
                } else {
                    strEszJ2B0a = "Voice search";
                }
                mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 24;
                androidx.compose.ui.JQAVH jqavhJAM6dcNA115 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1111 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhWtGiK9b13 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA115, mY3jR1111.osx7Pl0E(), false, 2, null);
                sFMiYaMK94T.rJCQt16(-1513904950);
                zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K13 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b13, true, (Function1) objSgXstV3);
                sFMiYaMK94T.rJCQt16(-1513899545);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a13 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K13, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return OQ2mkx.dUI84(activity13, function2, booleanRef13, iY86dI4, qLaNltKDEszJ2B0a13);
                    }
                }, 4, null), "mic_icon");
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1111.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR1112.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR1112.dUI84());
                function2AXYSYCVY = mY3jR1112.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR1112.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS13 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-2072304951);
                if (mY3jR3 == null) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    mY3jR3 = mY3jR3;
                } else {
                    EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-2072302915);
                    if (EszJ2B0a == 0) {
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                    } else {
                        androidx.compose.ui.JQAVH jqavhJAM6dcNA116 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                        numZDWsfFRp = mY3jR3.zDWsfFRp();
                        sFMiYaMK94T.rJCQt16(-1083434921);
                        if (numZDWsfFRp == null) {
                            function3IvfTYNl = null;
                        } else {
                            function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (function3IvfTYNl == null) {
                            function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                        }
                        Function3 function16 = function3IvfTYNl;
                        Integer numAXYSYCVY13 = mY3jR3.aXYSYCVY();
                        sFMiYaMK94T.rJCQt16(-1083421193);
                        if (numAXYSYCVY13 != null) {
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (objIvfTYNl == null) {
                            objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                        }
                        mY3jR6 = mY3jR5;
                        f11 = f10;
                        EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA116, mY3jR3, function16, objIvfTYNl, sFMiYaMK94T, 6);
                        objIvfTYNl = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-2072305117);
                if (objIvfTYNl == null) {
                    cpUzy2 = cpUzyIvfTYNl;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                    sFMiYaMK94T = sFMiYaMK94T;
                    Unit unit13 = Unit.INSTANCE;
                } else {
                    cpUzy2 = cpUzyIvfTYNl;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i20;
                cpUzy3 = cpUzy2;
                function3 = function2;
                iY86dI5 = iY86dI4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 24576;
        cpUzyIvfTYNl = cpUzy;
        if ((i13 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            objIvfTYNl = null;
            if ((i11 & 1) != 0) {
                if (i23 != 0) {
                    iY86dI3 = new IY86dI(null, null, null, 7, null);
                } else {
                    iY86dI3 = iY86dI2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    i14 = Kc.N1vNRFSd.mic;
                }
                if (i24 != 0) {
                    function1 = null;
                }
                if (i15 != 0) {
                    mY3jR2 = null;
                }
                if (i17 != 0) {
                    cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                }
                i19 = i13;
                i20 = i14;
                function2 = function1;
                mY3jR3 = mY3jR2;
                iY86dI4 = iY86dI3;
            } else {
                if (i23 != 0) {
                    iY86dI3 = new IY86dI(null, null, null, 7, null);
                } else {
                    iY86dI3 = iY86dI2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    i14 = Kc.N1vNRFSd.mic;
                }
                if (i24 != 0) {
                    function1 = null;
                }
                if (i15 != 0) {
                    mY3jR2 = null;
                }
                if (i17 != 0) {
                    cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                }
                i19 = i13;
                i20 = i14;
                function2 = function1;
                mY3jR3 = mY3jR2;
                iY86dI4 = iY86dI3;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
            }
            sFMiYaMK94T.rJCQt16(-1513923237);
            sFMiYaMK94T.rJCQt16(-1513925529);
            Result.Companion companion15 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
            sFMiYaMK94T.uYRSwDm();
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
            }
            final Activity activity14 = (Activity) objM429constructorimpl;
            sFMiYaMK94T.uYRSwDm();
            final Ref.BooleanRef booleanRef14 = new Ref.BooleanRef();
            sFMiYaMK94T.rJCQt16(-1513920495);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = Boolean.TRUE;
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            boolean zBooleanValue14 = ((Boolean) objSgXstV).booleanValue();
            sFMiYaMK94T.uYRSwDm();
            booleanRef14.element = zBooleanValue14;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I14 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I14);
                objSgXstV2 = aliKj1I14;
            }
            final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a14 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
            if (mY3jR3 != null) {
                strEszJ2B0a = "Voice search";
            } else {
                strEszJ2B0a = "Voice search";
            }
            mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            f10 = 24;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA117 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1113 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhWtGiK9b14 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA117, mY3jR1113.osx7Pl0E(), false, 2, null);
            sFMiYaMK94T.rJCQt16(-1513904950);
            zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K14 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b14, true, (Function1) objSgXstV3);
            sFMiYaMK94T.rJCQt16(-1513899545);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a14 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K14, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OQ2mkx.dUI84(activity14, function2, booleanRef14, iY86dI4, qLaNltKDEszJ2B0a14);
                }
            }, 4, null), "mic_icon");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1113.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a14);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1114 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1114.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn14, mY3jR1114.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR1114.dUI84());
            function2AXYSYCVY = mY3jR1114.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR1114.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS14 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-2072304951);
            if (mY3jR3 == null) {
                mY3jR6 = mY3jR5;
                f11 = f10;
                mY3jR3 = mY3jR3;
            } else {
                EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-2072302915);
                if (EszJ2B0a == 0) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                } else {
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA118 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    numZDWsfFRp = mY3jR3.zDWsfFRp();
                    sFMiYaMK94T.rJCQt16(-1083434921);
                    if (numZDWsfFRp == null) {
                        function3IvfTYNl = null;
                    } else {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function3IvfTYNl == null) {
                        function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                    }
                    Function3 function17 = function3IvfTYNl;
                    Integer numAXYSYCVY14 = mY3jR3.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-1083421193);
                    if (numAXYSYCVY14 != null) {
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (objIvfTYNl == null) {
                        objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                    }
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA118, mY3jR3, function17, objIvfTYNl, sFMiYaMK94T, 6);
                    objIvfTYNl = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-2072305117);
            if (objIvfTYNl == null) {
                cpUzy2 = cpUzyIvfTYNl;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                sFMiYaMK94T = sFMiYaMK94T;
                Unit unit14 = Unit.INSTANCE;
            } else {
                cpUzy2 = cpUzyIvfTYNl;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i21 = i20;
            cpUzy3 = cpUzy2;
            function3 = function2;
            iY86dI5 = iY86dI4;
        } else {
            sFMiYaMK94T.fIz14cTt();
            objIvfTYNl = null;
            if ((i11 & 1) != 0) {
                if (i23 != 0) {
                    iY86dI3 = new IY86dI(null, null, null, 7, null);
                } else {
                    iY86dI3 = iY86dI2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    i14 = Kc.N1vNRFSd.mic;
                }
                if (i24 != 0) {
                    function1 = null;
                }
                if (i15 != 0) {
                    mY3jR2 = null;
                }
                if (i17 != 0) {
                    cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                }
                i19 = i13;
                i20 = i14;
                function2 = function1;
                mY3jR3 = mY3jR2;
                iY86dI4 = iY86dI3;
            } else {
                if (i23 != 0) {
                    iY86dI3 = new IY86dI(null, null, null, 7, null);
                } else {
                    iY86dI3 = iY86dI2;
                }
                if ((i12 & 2) != 0) {
                    i13 &= -113;
                    i14 = Kc.N1vNRFSd.mic;
                }
                if (i24 != 0) {
                    function1 = null;
                }
                if (i15 != 0) {
                    mY3jR2 = null;
                }
                if (i17 != 0) {
                    cpUzyIvfTYNl = Oc.MY3jR.ivfTYNl();
                }
                i19 = i13;
                i20 = i14;
                function2 = function1;
                mY3jR3 = mY3jR2;
                iY86dI4 = iY86dI3;
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(875555625, i19, -1, "net.one97.paytm.design.element.VoiceSearch (VoiceSearch.kt:41)");
            }
            sFMiYaMK94T.rJCQt16(-1513923237);
            sFMiYaMK94T.rJCQt16(-1513925529);
            Result.Companion companion16 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(Yc.LNd998w.eszJ2B0a((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84())));
            sFMiYaMK94T.uYRSwDm();
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                objM429constructorimpl = (FragmentActivity) sFMiYaMK94T.gA0EO(p076cd.AAnYcst.eLbhX59K());
            }
            final Activity activity15 = (Activity) objM429constructorimpl;
            sFMiYaMK94T.uYRSwDm();
            final Ref.BooleanRef booleanRef15 = new Ref.BooleanRef();
            sFMiYaMK94T.rJCQt16(-1513920495);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = Boolean.TRUE;
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            boolean zBooleanValue15 = ((Boolean) objSgXstV).booleanValue();
            sFMiYaMK94T.uYRSwDm();
            booleanRef15.element = zBooleanValue15;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                androidx.compose.runtime.AliKj1I aliKj1I15 = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYaMK94T));
                sFMiYaMK94T.z3luKc(aliKj1I15);
                objSgXstV2 = aliKj1I15;
            }
            final kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a15 = ((androidx.compose.runtime.AliKj1I) objSgXstV2).eszJ2B0a();
            if (mY3jR3 != null) {
                strEszJ2B0a = "Voice search";
            } else {
                strEszJ2B0a = "Voice search";
            }
            mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            f10 = 24;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA119 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1115 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhWtGiK9b15 = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(jqavhJAM6dcNA119, mY3jR1115.osx7Pl0E(), false, 2, null);
            sFMiYaMK94T.rJCQt16(-1513904950);
            zMTWLV = sFMiYaMK94T.mTWLV(strEszJ2B0a);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.design.element.Vq0zTrP6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return OQ2mkx.osx7Pl0E(strEszJ2B0a, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K15 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhWtGiK9b15, true, (Function1) objSgXstV3);
            sFMiYaMK94T.rJCQt16(-1513899545);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a15 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhELbhX59K15, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4, null, false, null, androidx.compose.ui.semantics.W7Cnq5.oZ7qYn(androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a()), new Function0() { // from class: net.one97.paytm.design.element.J91M57db
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return OQ2mkx.dUI84(activity15, function2, booleanRef15, iY86dI4, qLaNltKDEszJ2B0a15);
                }
            }, 4, null), "mic_icon");
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR1115.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a15);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1116 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1116.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn15, mY3jR1116.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR1116.dUI84());
            function2AXYSYCVY = mY3jR1116.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR1116.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS15 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-2072304951);
            if (mY3jR3 == null) {
                mY3jR6 = mY3jR5;
                f11 = f10;
                mY3jR3 = mY3jR3;
            } else {
                EszJ2B0a = Kc.MY3jR.eszJ2B0a.eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-2072302915);
                if (EszJ2B0a == 0) {
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                } else {
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA1110 = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(f10));
                    numZDWsfFRp = mY3jR3.zDWsfFRp();
                    sFMiYaMK94T.rJCQt16(-1083434921);
                    if (numZDWsfFRp == null) {
                        function3IvfTYNl = null;
                    } else {
                        function3IvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(318602303, true, new AAnYcst(numZDWsfFRp.intValue(), cpUzyIvfTYNl), sFMiYaMK94T, 54);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (function3IvfTYNl == null) {
                        function3IvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.eszJ2B0a();
                    }
                    Function3 function18 = function3IvfTYNl;
                    Integer numAXYSYCVY15 = mY3jR3.aXYSYCVY();
                    sFMiYaMK94T.rJCQt16(-1083421193);
                    if (numAXYSYCVY15 != null) {
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (objIvfTYNl == null) {
                        objIvfTYNl = net.one97.paytm.design.element.AAnYcst.eszJ2B0a.aXYSYCVY();
                    }
                    mY3jR6 = mY3jR5;
                    f11 = f10;
                    EszJ2B0a.aXYSYCVY(jqavhJAM6dcNA1110, mY3jR3, function18, objIvfTYNl, sFMiYaMK94T, 6);
                    objIvfTYNl = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-2072305117);
            if (objIvfTYNl == null) {
                cpUzy2 = cpUzyIvfTYNl;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i20, sFMiYaMK94T, (i19 >> 3) & 14), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, cpUzy2, sFMiYaMK94T, (3670016 & (i19 << 6)) | 432, 56);
                sFMiYaMK94T = sFMiYaMK94T;
                Unit unit15 = Unit.INSTANCE;
            } else {
                cpUzy2 = cpUzyIvfTYNl;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i21 = i20;
            cpUzy3 = cpUzy2;
            function3 = function2;
            iY86dI5 = iY86dI4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.design.element.OkJT6HP
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OQ2mkx.ivfTYNl(iY86dI5, i21, function3, mY3jR3, cpUzy3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
