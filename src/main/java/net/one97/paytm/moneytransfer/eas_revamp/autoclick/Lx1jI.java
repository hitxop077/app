package net.one97.paytm.moneytransfer.eas_revamp.autoclick;

import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.BcXKTU;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.LzHtV;
import androidx.compose.ui.graphics.VX4rr;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.layout.ZnYtB8l;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.XR9Xco;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.network.utils.RedirectTrail;
import fxz8mb.NUIvmoc;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.moneytransfer.eas_revamp.components.C7hy1o;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Lx1jI {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(48);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(56);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(16);
    public static final float zDWsfFRp = fxz8mb.GU39Hcg.qLLw0g(76);
    public static final float ivfTYNl = fxz8mb.GU39Hcg.qLLw0g(8);
    public static final float osx7Pl0E = fxz8mb.GU39Hcg.qLLw0g(24);
    public static final float dUI84 = fxz8mb.GU39Hcg.qLLw0g(4);
    public static final float oZ7qYn = fxz8mb.GU39Hcg.qLLw0g(20);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $enterAnim;
        final /* synthetic */ boolean $skipEnter;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, androidx.compose.animation.core.MY3jR mY3jR, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$skipEnter = z10;
            this.$enterAnim = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$skipEnter, this.$enterAnim, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            if (r10.n84TFkA9(r1, r9) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
        
            if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r1, r2, r10, null, null, r9, 12, null) == r0) goto L18;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 1
                r3 = 2
                if (r1 == 0) goto L1e
                if (r1 == r2) goto L1a
                if (r1 != r3) goto L12
                kotlin.ResultKt.throwOnFailure(r10)
                goto L5b
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1a:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L36
            L1e:
                kotlin.ResultKt.throwOnFailure(r10)
                boolean r10 = r9.$skipEnter
                r1 = 1065353216(0x3f800000, float:1.0)
                if (r10 == 0) goto L39
                androidx.compose.animation.core.MY3jR r10 = r9.$enterAnim
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                r9.label = r2
                java.lang.Object r10 = r10.n84TFkA9(r1, r9)
                if (r10 != r0) goto L36
                goto L5a
            L36:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                goto L5b
            L39:
                r10 = r1
                androidx.compose.animation.core.MY3jR r1 = r9.$enterAnim
                java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r10)
                androidx.compose.animation.core.ItX6BnZf r10 = androidx.compose.animation.core.ZKBAd.ivfTYNl()
                r4 = 0
                r5 = 700(0x2bc, float:9.81E-43)
                r6 = 0
                androidx.compose.animation.core.AjKBk r10 = androidx.compose.animation.core.JQAVH.uYRSwDm(r5, r6, r10, r3, r4)
                r9.label = r3
                r5 = 0
                r7 = 12
                r8 = 0
                r6 = r9
                r3 = r10
                java.lang.Object r10 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r1, r2, r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.moneytransfer.eas_revamp.autoclick.Lx1jI.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final float bsO5Vo(BcXKTU bcXKTU) {
        return bcXKTU.eszJ2B0a();
    }

    public static final FjpcyPCD c1pvtY(SFMiYa.MY3jR mY3jR, float f10, float f11) {
        FjpcyPCD fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
        if (f10 > 0.0f && f11 >= 2.0f) {
            float f12 = f10 / 2.0f;
            float fELbhX59K = mY3jR.eLbhX59K();
            float fCoerceAtLeast = RangesKt.coerceAtLeast(mY3jR.eLbhX59K() + mY3jR.zDWsfFRp(), fELbhX59K + f10);
            float fCoerceAtLeast2 = RangesKt.coerceAtLeast(mY3jR.aXYSYCVY() - f12, f12);
            float f13 = fELbhX59K + f12;
            float f14 = fCoerceAtLeast - f12;
            if (f13 - fCoerceAtLeast2 >= 8.0f) {
                float fAXYSYCVY = (mY3jR.aXYSYCVY() + fELbhX59K) / 2.0f;
                float fCoerceIn = RangesKt.coerceIn((f10 - f11) / 2.0f, 0.0f, f12);
                float f15 = f10 - fCoerceIn;
                float fCoerceAtLeast3 = RangesKt.coerceAtLeast(fAXYSYCVY - fCoerceAtLeast2, 1.0f) * 0.55f;
                float fCoerceAtLeast4 = RangesKt.coerceAtLeast(f13 - fAXYSYCVY, 1.0f) * 0.55f;
                fjpcyPCDEszJ2B0a.eszJ2B0a(f12, 0.0f);
                fjpcyPCDEszJ2B0a.aXYSYCVY(fCoerceAtLeast2, 0.0f);
                float f16 = fCoerceAtLeast2 + fCoerceAtLeast3;
                float f17 = fAXYSYCVY - fCoerceAtLeast3;
                fjpcyPCDEszJ2B0a.eLbhX59K(f16, 0.0f, f17, fCoerceIn, fAXYSYCVY, fCoerceIn);
                float f18 = fAXYSYCVY + fCoerceAtLeast4;
                float f19 = f13 - fCoerceAtLeast4;
                fjpcyPCDEszJ2B0a.eLbhX59K(f18, fCoerceIn, f19, 0.0f, f13, 0.0f);
                fjpcyPCDEszJ2B0a.aXYSYCVY(f14, 0.0f);
                fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(fCoerceAtLeast - f10, 0.0f, fCoerceAtLeast, f10), 270.0f, 180.0f, false);
                fjpcyPCDEszJ2B0a.aXYSYCVY(f13, f10);
                fjpcyPCDEszJ2B0a.eLbhX59K(f19, f10, f18, f15, fAXYSYCVY, f15);
                fjpcyPCDEszJ2B0a.eLbhX59K(f17, f15, f16, f10, fCoerceAtLeast2, f10);
                fjpcyPCDEszJ2B0a.aXYSYCVY(f12, f10);
                fjpcyPCDEszJ2B0a.uYRSwDm(new fu36n3.HicDZW(0.0f, 0.0f, f10, f10), 90.0f, 180.0f, false);
                fjpcyPCDEszJ2B0a.close();
            }
        }
        return fjpcyPCDEszJ2B0a;
    }

    public static final long eImdmIyv(long j10, long j11) {
        return ANa7XE.mTWLV(j10) >= 0.999f ? j10 : IvVqPzQ.oZ7qYn(j10, j11);
    }

    public static final Pair eTQUrp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-666353623);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-666353623, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.tonalStopColors (AutoClickCountdownRow.kt:445)");
        }
        Pair pair = TuplesKt.to(ANa7XE.rjljd6i(eImdmIyv(C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundOffset2Medium, sFMiYa, 0), C7hy1o.uYRSwDm(Kc.AAnYcst.surface3, sFMiYa, 0))), ANa7XE.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textPrimaryMedium, sFMiYa, 0)));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return pair;
    }

    public static final Unit jAM6dcNA(String str, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final long mK94T(long j10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1000586966);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1000586966, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.opaqueOnSheet (AutoClickCountdownRow.kt:457)");
        }
        long jEImdmIyv = eImdmIyv(j10, C7hy1o.uYRSwDm(Kc.AAnYcst.surface3, sFMiYa, 0));
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return jEImdmIyv;
    }

    public static final fxz8mb.SFMiYa mTWLV(SFMiYa.MY3jR mY3jR, fxz8mb.LNd998w offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(MathKt.roundToInt(mY3jR.eLbhX59K()), 0));
    }

    public static final void n84TFkA9(BcXKTU bcXKTU, float f10) {
        bcXKTU.mTWLV(f10);
    }

    public static final float oyaOvpOs(BcXKTU bcXKTU) {
        return bcXKTU.eszJ2B0a();
    }

    public static final Unit q1ORKN(String str, Integer num, String str2, float f10, boolean z10, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        qLLw0g(str, num, str2, f10, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(final String str, final Integer num, final String str2, final float f10, final boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1856497358);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(num) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.oyaOvpOs(f10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1856497358, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.CtaLabelRow (AutoClickCountdownRow.kt:405)");
            }
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.mTWLV(dUI84, z10 ? mY3jR.qLLw0g() : mY3jR.dUI84());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.MY3jR.eszJ2B0a(jqavhEszJ2B0a.ivfTYNl(z10 ? Wg91SLQ.oZ7qYn(jqavhEszJ2B0a, 0.0f, 1, null) : Wg91SLQ.gA0EO(jqavhEszJ2B0a, null, false, 3, null)), f10);
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdMTWLV, interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1924562293);
            if (num != null) {
                androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(num.intValue(), sFMiYaMK94T, (i11 >> 3) & 14);
                i12 = 0;
                CpUzy cpUzyAXYSYCVY = CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, C7hy1o.uYRSwDm(Kc.AAnYcst.iconUniversalLight, sFMiYaMK94T, 0), 0, 2, null);
                androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(jqavhEszJ2B0a, osx7Pl0E);
                if (str2 != null) {
                    jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(jqavhEszJ2B0a, str2);
                }
                O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, jqavhJAM6dcNA.ivfTYNl(jqavhEszJ2B0a), null, null, 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 48, 56);
            } else {
                i12 = 0;
            }
            sFMiYaMK94T.uYRSwDm();
            long jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, i12);
            ZTkvew3 zTkvew3EgsKh = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, jUYRSwDm, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(z10 ? mY3jR3.osx7Pl0E() : mY3jR3.eszJ2B0a()), 0L, 0, false, 1, 0, null, zTkvew3EgsKh, sFMiYa2, i11 & 14, 3072, 56826);
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Lx1jI.q1ORKN(str, num, str2, f10, z10, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rJCQt16(boolean z10, float f10, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        if (z10) {
            f10 = 1.0f;
        }
        graphicsLayer.eLbhX59K(f10);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0112  */
    /* JADX WARN: Code duplicated, block: B:105:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0135  */
    /* JADX WARN: Code duplicated, block: B:112:0x015e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0164  */
    /* JADX WARN: Code duplicated, block: B:117:0x0182  */
    /* JADX WARN: Code duplicated, block: B:118:0x0185  */
    /* JADX WARN: Code duplicated, block: B:120:0x018e  */
    /* JADX WARN: Code duplicated, block: B:121:0x0190  */
    /* JADX WARN: Code duplicated, block: B:124:0x019b  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:92:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x00fb  */
    public static final void rjljd6i(final float f10, final boolean z10, final Function0 onStop, androidx.compose.ui.JQAVH jqavh, String str, Integer num, boolean z11, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        String str2;
        int i14;
        int i15;
        Integer num2;
        int i16;
        int i17;
        boolean z12;
        int i18;
        androidx.compose.ui.JQAVH jqavh3;
        String str3;
        Integer num3;
        float fCoerceIn;
        int i19;
        boolean z13;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.animation.core.MY3jR mY3jR2;
        boolean zRtsRj;
        Object objSgXstV2;
        float fFloatValue;
        float fDUI84;
        float fRjljd6i;
        final androidx.compose.ui.JQAVH jqavh4;
        final String str4;
        final Integer num4;
        float f11;
        final boolean z14;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onStop, "onStop");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1376975422);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onStop) ? 256 : 128;
        }
        int i20 = i11 & 8;
        if (i20 == 0) {
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    str2 = str;
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i14 = 8192;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 32;
                if (i15 != 0) {
                    if ((196608 & i10) == 0) {
                        num2 = num;
                        if (sFMiYaMK94T.mTWLV(num2)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 64;
                    if (i17 != 0) {
                        if ((1572864 & i10) == 0) {
                            z12 = z11;
                            if (sFMiYaMK94T.rtsRj(z12)) {
                                i18 = 1048576;
                            } else {
                                i18 = 524288;
                            }
                            i12 |= i18;
                        }
                        if ((i12 & 599187) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                            if (i20 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                str3 = null;
                            } else {
                                str3 = str2;
                            }
                            if (i15 != 0) {
                                num3 = null;
                            } else {
                                num3 = num2;
                            }
                            if (i17 != 0) {
                                z12 = true;
                            }
                            if (Gyx10a.d3penA()) {
                                Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                            }
                            fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                            if (z10) {
                                i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                            } else {
                                i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                            }
                            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                            z13 = !z12;
                            sFMiYaMK94T.rJCQt16(1558260773);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            if (objSgXstV == mY3jR.eszJ2B0a()) {
                                if (z12) {
                                    f11 = 0.0f;
                                } else {
                                    f11 = 1.0f;
                                }
                                androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                                sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY);
                                objSgXstV = mY3jRAXYSYCVY;
                            }
                            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                            Boolean boolValueOf = Boolean.valueOf(z13);
                            sFMiYaMK94T.rJCQt16(1558263642);
                            zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (zRtsRj || objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            CWlPQz9u.dUI84(boolValueOf, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                            fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                            if (str3 == null) {
                                fDUI84 = 1.0f;
                            } else {
                                fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                            }
                            if (str3 == null) {
                                fRjljd6i = 0.0f;
                            } else {
                                fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                            }
                            if (fFloatValue < 1.0f) {
                                fCoerceIn = 0.0f;
                            }
                            int i21 = i12 << 3;
                            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                            uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i21 & 458752) | (i21 & 3670016) | ((i12 << 18) & 234881024), 0);
                            if (Gyx10a.d3penA()) {
                                Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh5;
                            str4 = str3;
                            num4 = num3;
                        } else {
                            sFMiYaMK94T.qLLw0g();
                            jqavh4 = jqavh2;
                            str4 = str2;
                            num4 = num2;
                        }
                        z14 = z12;
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 1572864;
                    z12 = z11;
                    if ((i12 & 599187) == 599186) {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY2);
                            objSgXstV = mY3jRAXYSYCVY2;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf2 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf2, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i22 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY2, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i22 & 458752) | (i22 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh6;
                        str4 = str3;
                        num4 = num3;
                    } else {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY3 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY3);
                            objSgXstV = mY3jRAXYSYCVY3;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf3 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf3, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i23 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY3, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i23 & 458752) | (i23 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh7;
                        str4 = str3;
                        num4 = num3;
                    }
                    z14 = z12;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                num2 = num;
                i17 = i11 & 64;
                if (i17 != 0) {
                    if ((1572864 & i10) == 0) {
                        z12 = z11;
                        if (sFMiYaMK94T.rtsRj(z12)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY4 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY4);
                            objSgXstV = mY3jRAXYSYCVY4;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf4 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf4, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i24 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY4, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i24 & 458752) | (i24 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh8;
                        str4 = str3;
                        num4 = num3;
                    } else {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY5 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY5 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY5);
                            objSgXstV = mY3jRAXYSYCVY5;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf5 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf5, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i25 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY5, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i25 & 458752) | (i25 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh9;
                        str4 = str3;
                        num4 = num3;
                    }
                    z14 = z12;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 1572864;
                z12 = z11;
                if ((i12 & 599187) == 599186) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY6 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY6 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY6);
                        objSgXstV = mY3jRAXYSYCVY6;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf6 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf6, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i26 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY6, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i26 & 458752) | (i26 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh10;
                    str4 = str3;
                    num4 = num3;
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY7 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY7 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY7);
                        objSgXstV = mY3jRAXYSYCVY7;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf7 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf7, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i27 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY7, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i27 & 458752) | (i27 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh11;
                    str4 = str3;
                    num4 = num3;
                }
                z14 = z12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            str2 = str;
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    num2 = num;
                    if (sFMiYaMK94T.mTWLV(num2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 64;
                if (i17 != 0) {
                    if ((1572864 & i10) == 0) {
                        z12 = z11;
                        if (sFMiYaMK94T.rtsRj(z12)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY8 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY8 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY8);
                            objSgXstV = mY3jRAXYSYCVY8;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf8 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf8, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i28 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY8, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i28 & 458752) | (i28 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh12;
                        str4 = str3;
                        num4 = num3;
                    } else {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY9 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY9 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY9);
                            objSgXstV = mY3jRAXYSYCVY9;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf9 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf9, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i29 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY9, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i29 & 458752) | (i29 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh13;
                        str4 = str3;
                        num4 = num3;
                    }
                    z14 = z12;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 1572864;
                z12 = z11;
                if ((i12 & 599187) == 599186) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY10 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY10 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY10);
                        objSgXstV = mY3jRAXYSYCVY10;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf10 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf10, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i210 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY10, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i210 & 458752) | (i210 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh14;
                    str4 = str3;
                    num4 = num3;
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY11 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY11 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY11);
                        objSgXstV = mY3jRAXYSYCVY11;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf11 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf11, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i211 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY11, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i211 & 458752) | (i211 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh15;
                    str4 = str3;
                    num4 = num3;
                }
                z14 = z12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            num2 = num;
            i17 = i11 & 64;
            if (i17 != 0) {
                if ((1572864 & i10) == 0) {
                    z12 = z11;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((i12 & 599187) == 599186) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY12 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY12 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY12);
                        objSgXstV = mY3jRAXYSYCVY12;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf12 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf12, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i212 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY12, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i212 & 458752) | (i212 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh16;
                    str4 = str3;
                    num4 = num3;
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY13 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY13 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY13);
                        objSgXstV = mY3jRAXYSYCVY13;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf13 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf13, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i213 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY13, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i213 & 458752) | (i213 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh17;
                    str4 = str3;
                    num4 = num3;
                }
                z14 = z12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            z12 = z11;
            if ((i12 & 599187) == 599186) {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY14 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY14 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY14);
                    objSgXstV = mY3jRAXYSYCVY14;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf14 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf14, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i214 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY14, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i214 & 458752) | (i214 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh18;
                str4 = str3;
                num4 = num3;
            } else {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY15 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY15 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY15);
                    objSgXstV = mY3jRAXYSYCVY15;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf15 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf15, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i215 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh19 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY15, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i215 & 458752) | (i215 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh19;
                str4 = str3;
                num4 = num3;
            }
            z14 = z12;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        jqavh2 = jqavh;
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                str2 = str;
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                if ((196608 & i10) == 0) {
                    num2 = num;
                    if (sFMiYaMK94T.mTWLV(num2)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 64;
                if (i17 != 0) {
                    if ((1572864 & i10) == 0) {
                        z12 = z11;
                        if (sFMiYaMK94T.rtsRj(z12)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i12 |= i18;
                    }
                    if ((i12 & 599187) == 599186) {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY16 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY16 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY16);
                            objSgXstV = mY3jRAXYSYCVY16;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf16 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf16, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i216 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh110 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY16, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i216 & 458752) | (i216 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh110;
                        str4 = str3;
                        num4 = num3;
                    } else {
                        if (i20 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i13 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i15 != 0) {
                            num3 = null;
                        } else {
                            num3 = num2;
                        }
                        if (i17 != 0) {
                            z12 = true;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                        }
                        fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                        if (z10) {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                        } else {
                            i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                        }
                        String strAXYSYCVY17 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                        z13 = !z12;
                        sFMiYaMK94T.rJCQt16(1558260773);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            if (z12) {
                                f11 = 1.0f;
                            } else {
                                f11 = 0.0f;
                            }
                            androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY17 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                            sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY17);
                            objSgXstV = mY3jRAXYSYCVY17;
                        }
                        mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Boolean boolValueOf17 = Boolean.valueOf(z13);
                        sFMiYaMK94T.rJCQt16(1558263642);
                        zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zRtsRj) {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        } else {
                            objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        CWlPQz9u.dUI84(boolValueOf17, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                        fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                        if (str3 == null) {
                            fDUI84 = 1.0f;
                        } else {
                            fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                        }
                        if (str3 == null) {
                            fRjljd6i = 0.0f;
                        } else {
                            fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                        }
                        if (fFloatValue < 1.0f) {
                            fCoerceIn = 0.0f;
                        }
                        int i217 = i12 << 3;
                        androidx.compose.ui.JQAVH jqavh111 = jqavh3;
                        uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY17, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i217 & 458752) | (i217 & 3670016) | ((i12 << 18) & 234881024), 0);
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                        jqavh4 = jqavh111;
                        str4 = str3;
                        num4 = num3;
                    }
                    z14 = z12;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 1572864;
                z12 = z11;
                if ((i12 & 599187) == 599186) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY18 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY18 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY18);
                        objSgXstV = mY3jRAXYSYCVY18;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf18 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf18, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i218 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh112 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY18, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i218 & 458752) | (i218 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh112;
                    str4 = str3;
                    num4 = num3;
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY19 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY19 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY19);
                        objSgXstV = mY3jRAXYSYCVY19;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf19 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf19, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i219 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh113 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY19, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i219 & 458752) | (i219 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh113;
                    str4 = str3;
                    num4 = num3;
                }
                z14 = z12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            num2 = num;
            i17 = i11 & 64;
            if (i17 != 0) {
                if ((1572864 & i10) == 0) {
                    z12 = z11;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((i12 & 599187) == 599186) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY110 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY110 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY110);
                        objSgXstV = mY3jRAXYSYCVY110;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf110 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf110, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i2110 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh114 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY110, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2110 & 458752) | (i2110 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh114;
                    str4 = str3;
                    num4 = num3;
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY111 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY111 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY111);
                        objSgXstV = mY3jRAXYSYCVY111;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf111 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf111, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i2111 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh115 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY111, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2111 & 458752) | (i2111 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh115;
                    str4 = str3;
                    num4 = num3;
                }
                z14 = z12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            z12 = z11;
            if ((i12 & 599187) == 599186) {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY112 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY112 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY112);
                    objSgXstV = mY3jRAXYSYCVY112;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf112 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf112, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i2112 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh116 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY112, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2112 & 458752) | (i2112 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh116;
                str4 = str3;
                num4 = num3;
            } else {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY113 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY113 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY113);
                    objSgXstV = mY3jRAXYSYCVY113;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf113 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf113, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i2113 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh117 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY113, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2113 & 458752) | (i2113 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh117;
                str4 = str3;
                num4 = num3;
            }
            z14 = z12;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        str2 = str;
        i15 = i11 & 32;
        if (i15 != 0) {
            if ((196608 & i10) == 0) {
                num2 = num;
                if (sFMiYaMK94T.mTWLV(num2)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            i17 = i11 & 64;
            if (i17 != 0) {
                if ((1572864 & i10) == 0) {
                    z12 = z11;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i12 |= i18;
                }
                if ((i12 & 599187) == 599186) {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY114 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY114 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY114);
                        objSgXstV = mY3jRAXYSYCVY114;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf114 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf114, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i2114 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh118 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY114, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2114 & 458752) | (i2114 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh118;
                    str4 = str3;
                    num4 = num3;
                } else {
                    if (i20 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i13 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i15 != 0) {
                        num3 = null;
                    } else {
                        num3 = num2;
                    }
                    if (i17 != 0) {
                        z12 = true;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                    }
                    fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                    if (z10) {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                    } else {
                        i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                    }
                    String strAXYSYCVY115 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                    z13 = !z12;
                    sFMiYaMK94T.rJCQt16(1558260773);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        if (z12) {
                            f11 = 1.0f;
                        } else {
                            f11 = 0.0f;
                        }
                        androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY115 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                        sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY115);
                        objSgXstV = mY3jRAXYSYCVY115;
                    }
                    mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Boolean boolValueOf115 = Boolean.valueOf(z13);
                    sFMiYaMK94T.rJCQt16(1558263642);
                    zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zRtsRj) {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    CWlPQz9u.dUI84(boolValueOf115, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                    fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                    if (str3 == null) {
                        fDUI84 = 1.0f;
                    } else {
                        fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                    }
                    if (str3 == null) {
                        fRjljd6i = 0.0f;
                    } else {
                        fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                    }
                    if (fFloatValue < 1.0f) {
                        fCoerceIn = 0.0f;
                    }
                    int i2115 = i12 << 3;
                    androidx.compose.ui.JQAVH jqavh119 = jqavh3;
                    uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY115, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2115 & 458752) | (i2115 & 3670016) | ((i12 << 18) & 234881024), 0);
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh119;
                    str4 = str3;
                    num4 = num3;
                }
                z14 = z12;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            z12 = z11;
            if ((i12 & 599187) == 599186) {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY116 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY116 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY116);
                    objSgXstV = mY3jRAXYSYCVY116;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf116 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf116, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i2116 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh1110 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY116, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2116 & 458752) | (i2116 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1110;
                str4 = str3;
                num4 = num3;
            } else {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY117 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY117 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY117);
                    objSgXstV = mY3jRAXYSYCVY117;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf117 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf117, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i2117 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh1111 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY117, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2117 & 458752) | (i2117 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1111;
                str4 = str3;
                num4 = num3;
            }
            z14 = z12;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        num2 = num;
        i17 = i11 & 64;
        if (i17 != 0) {
            if ((1572864 & i10) == 0) {
                z12 = z11;
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i12 |= i18;
            }
            if ((i12 & 599187) == 599186) {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY118 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY118 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY118);
                    objSgXstV = mY3jRAXYSYCVY118;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf118 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf118, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i2118 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh1112 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY118, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2118 & 458752) | (i2118 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1112;
                str4 = str3;
                num4 = num3;
            } else {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i13 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i15 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                if (i17 != 0) {
                    z12 = true;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
                }
                fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
                if (z10) {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
                } else {
                    i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
                }
                String strAXYSYCVY119 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
                z13 = !z12;
                sFMiYaMK94T.rJCQt16(1558260773);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    if (z12) {
                        f11 = 1.0f;
                    } else {
                        f11 = 0.0f;
                    }
                    androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY119 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                    sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY119);
                    objSgXstV = mY3jRAXYSYCVY119;
                }
                mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Boolean boolValueOf119 = Boolean.valueOf(z13);
                sFMiYaMK94T.rJCQt16(1558263642);
                zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zRtsRj) {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                CWlPQz9u.dUI84(boolValueOf119, (Function2) objSgXstV2, sFMiYaMK94T, 0);
                fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
                if (str3 == null) {
                    fDUI84 = 1.0f;
                } else {
                    fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
                }
                if (str3 == null) {
                    fRjljd6i = 0.0f;
                } else {
                    fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
                }
                if (fFloatValue < 1.0f) {
                    fCoerceIn = 0.0f;
                }
                int i2119 = i12 << 3;
                androidx.compose.ui.JQAVH jqavh1113 = jqavh3;
                uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY119, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i2119 & 458752) | (i2119 & 3670016) | ((i12 << 18) & 234881024), 0);
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh1113;
                str4 = str3;
                num4 = num3;
            }
            z14 = z12;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 1572864;
        z12 = z11;
        if ((i12 & 599187) == 599186) {
            if (i20 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i15 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if (i17 != 0) {
                z12 = true;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
            }
            fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
            if (z10) {
                i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
            } else {
                i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
            }
            String strAXYSYCVY1110 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
            z13 = !z12;
            sFMiYaMK94T.rJCQt16(1558260773);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                if (z12) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.0f;
                }
                androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY1110 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY1110);
                objSgXstV = mY3jRAXYSYCVY1110;
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf1110 = Boolean.valueOf(z13);
            sFMiYaMK94T.rJCQt16(1558263642);
            zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zRtsRj) {
                objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(boolValueOf1110, (Function2) objSgXstV2, sFMiYaMK94T, 0);
            fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
            if (str3 == null) {
                fDUI84 = 1.0f;
            } else {
                fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
            }
            if (str3 == null) {
                fRjljd6i = 0.0f;
            } else {
                fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
            }
            if (fFloatValue < 1.0f) {
                fCoerceIn = 0.0f;
            }
            int i21110 = i12 << 3;
            androidx.compose.ui.JQAVH jqavh1114 = jqavh3;
            uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY1110, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i21110 & 458752) | (i21110 & 3670016) | ((i12 << 18) & 234881024), 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh1114;
            str4 = str3;
            num4 = num3;
        } else {
            if (i20 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i13 != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            if (i15 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if (i17 != 0) {
                z12 = true;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1376975422, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.AutoClickCountdownRow (AutoClickCountdownRow.kt:100)");
            }
            fCoerceIn = RangesKt.coerceIn(f10, 0.0f, 1.0f);
            if (z10) {
                i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating_bio;
            } else {
                i19 = net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_initiating;
            }
            String strAXYSYCVY1111 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, 0);
            z13 = !z12;
            sFMiYaMK94T.rJCQt16(1558260773);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                if (z12) {
                    f11 = 1.0f;
                } else {
                    f11 = 0.0f;
                }
                androidx.compose.animation.core.MY3jR mY3jRAXYSYCVY1111 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(f11, 0.0f, 2, null);
                sFMiYaMK94T.z3luKc(mY3jRAXYSYCVY1111);
                objSgXstV = mY3jRAXYSYCVY1111;
            }
            mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Boolean boolValueOf1111 = Boolean.valueOf(z13);
            sFMiYaMK94T.rJCQt16(1558263642);
            zRtsRj = sFMiYaMK94T.rtsRj(z13) | sFMiYaMK94T.aNB31q(mY3jR2);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zRtsRj) {
                objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new MY3jR(z13, mY3jR2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            CWlPQz9u.dUI84(boolValueOf1111, (Function2) objSgXstV2, sFMiYaMK94T, 0);
            fFloatValue = ((Number) mY3jR2.uYRSwDm()).floatValue();
            if (str3 == null) {
                fDUI84 = 1.0f;
            } else {
                fDUI84 = SFMiYa.eszJ2B0a.dUI84(fFloatValue);
            }
            if (str3 == null) {
                fRjljd6i = 0.0f;
            } else {
                fRjljd6i = SFMiYa.eszJ2B0a.rjljd6i(fFloatValue);
            }
            if (fFloatValue < 1.0f) {
                fCoerceIn = 0.0f;
            }
            int i21111 = i12 << 3;
            androidx.compose.ui.JQAVH jqavh1115 = jqavh3;
            uTIfLNK0(fCoerceIn, fFloatValue, strAXYSYCVY1111, z10, fDUI84, str3, num3, fRjljd6i, onStop, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "autoclick_countdown_row"), sFMiYaMK94T, ((i12 << 6) & 7168) | (i21111 & 458752) | (i21111 & 3670016) | ((i12 << 18) & 234881024), 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh1115;
            str4 = str3;
            num4 = num3;
        }
        z14 = z12;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Lx1jI.zPJpxWz(f10, z10, onStop, jqavh4, str4, num4, z14, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rtsRj(float f10, float f11, String str, boolean z10, float f12, String str2, Integer num, float f13, Function0 function0, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uTIfLNK0(f10, f11, str, z10, f12, str2, num, f13, function0, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void sMxPLer(BcXKTU bcXKTU, float f10) {
        bcXKTU.mTWLV(f10);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0110  */
    /* JADX WARN: Code duplicated, block: B:103:0x0116  */
    /* JADX WARN: Code duplicated, block: B:104:0x0119  */
    /* JADX WARN: Code duplicated, block: B:108:0x0127  */
    /* JADX WARN: Code duplicated, block: B:112:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0138  */
    /* JADX WARN: Code duplicated, block: B:114:0x013c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0143  */
    /* JADX WARN: Code duplicated, block: B:120:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:123:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:125:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:130:0x01df  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:136:0x0263  */
    /* JADX WARN: Code duplicated, block: B:139:0x029f  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:143:0x02af  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:148:0x02de  */
    /* JADX WARN: Code duplicated, block: B:151:0x0310  */
    /* JADX WARN: Code duplicated, block: B:152:0x0312  */
    /* JADX WARN: Code duplicated, block: B:155:0x0322  */
    /* JADX WARN: Code duplicated, block: B:156:0x0324  */
    /* JADX WARN: Code duplicated, block: B:159:0x0335  */
    /* JADX WARN: Code duplicated, block: B:161:0x033b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0382  */
    /* JADX WARN: Code duplicated, block: B:168:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:172:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:175:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:180:0x0401  */
    /* JADX WARN: Code duplicated, block: B:181:0x0404  */
    /* JADX WARN: Code duplicated, block: B:183:0x0421  */
    /* JADX WARN: Code duplicated, block: B:186:0x0459  */
    /* JADX WARN: Code duplicated, block: B:189:0x0465  */
    /* JADX WARN: Code duplicated, block: B:190:0x0469  */
    /* JADX WARN: Code duplicated, block: B:193:0x0488  */
    /* JADX WARN: Code duplicated, block: B:195:0x0496  */
    /* JADX WARN: Code duplicated, block: B:198:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:202:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:205:0x0502  */
    /* JADX WARN: Code duplicated, block: B:207:0x0508  */
    /* JADX WARN: Code duplicated, block: B:210:0x0527  */
    /* JADX WARN: Code duplicated, block: B:211:0x0532  */
    /* JADX WARN: Code duplicated, block: B:214:0x054e  */
    /* JADX WARN: Code duplicated, block: B:216:0x0554  */
    /* JADX WARN: Code duplicated, block: B:219:0x0567  */
    /* JADX WARN: Code duplicated, block: B:220:0x0578  */
    /* JADX WARN: Code duplicated, block: B:223:0x058d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0593  */
    /* JADX WARN: Code duplicated, block: B:228:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:231:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:232:0x05da  */
    /* JADX WARN: Code duplicated, block: B:235:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:237:0x0607  */
    /* JADX WARN: Code duplicated, block: B:240:0x066c  */
    /* JADX WARN: Code duplicated, block: B:243:0x0675  */
    /* JADX WARN: Code duplicated, block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    /* JADX WARN: Code duplicated, block: B:99:0x010a  */
    public static final void uTIfLNK0(final float f10, final float f11, final String str, final boolean z10, final float f12, final String str2, final Integer num, final float f13, final Function0 function0, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.JQAVH jqavh2;
        int i18;
        androidx.compose.ui.JQAVH jqavh3;
        int i19;
        final long jUYRSwDm;
        final long jRjljd6i;
        long jMK94T;
        final float fUTIfLNK0;
        boolean z11;
        float fQLLw0g;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final BcXKTU bcXKTU;
        Object objSgXstV2;
        final BcXKTU bcXKTU2;
        final SFMiYa.MY3jR mY3jRZDWsfFRp;
        final androidx.compose.ui.JQAVH jqavh4;
        Object objSgXstV3;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        androidx.compose.ui.JQAVH.MY3jR mY3jR4;
        boolean z12;
        boolean z13;
        boolean zBsO5Vo;
        Object obj;
        androidx.compose.foundation.layout.Bv3FS bv3FS2;
        final long j10;
        int i20;
        float f14;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Integer numValueOf;
        String str3;
        final String strAXYSYCVY;
        final boolean zOsx7Pl0E;
        boolean zMTWLV;
        Object objSgXstV4;
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        boolean zRtsRj;
        Object objSgXstV5;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        boolean zMTWLV2;
        Object objSgXstV6;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        String str4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1808031242);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f11) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) == 0) {
            if ((i10 & 24576) == 0) {
                i12 |= sFMiYaMK94T.oyaOvpOs(f12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i12 |= i13;
            }
            if ((i11 & 64) != 0) {
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.mTWLV(num)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i12 |= i14;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.oyaOvpOs(f13)) {
                        i15 = 8388608;
                    } else {
                        i15 = 4194304;
                    }
                    i12 |= i15;
                }
                if ((i11 & 256) != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.aNB31q(function0)) {
                            i16 = 67108864;
                        } else {
                            i16 = 33554432;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                    if (i17 != 0) {
                        i12 |= 805306368;
                        jqavh2 = jqavh;
                    } else {
                        jqavh2 = jqavh;
                        if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.mTWLV(jqavh2)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i12 |= i18;
                        }
                    }
                    if ((i12 & 306783379) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (Gyx10a.d3penA()) {
                            Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                        }
                        i19 = i12;
                        long jUYRSwDm2 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                        SFMiYa sFMiYa3 = SFMiYa.eszJ2B0a;
                        jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm2, sFMiYa3.aXYSYCVY(f11));
                        float fUYRSwDm = sFMiYa3.uYRSwDm(f11);
                        Pair pairETQUrp = eTQUrp(sFMiYaMK94T, 0);
                        long jSMxPLer = ((ANa7XE) pairETQUrp.component1()).sMxPLer();
                        long jSMxPLer2 = ((ANa7XE) pairETQUrp.component2()).sMxPLer();
                        androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                        jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa3.q1ORKN(f11)), jSMxPLer, fUYRSwDm), sFMiYaMK94T, 0);
                        long jRjljd6i2 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer2, fUYRSwDm);
                        fUTIfLNK0 = sFMiYa3.uTIfLNK0(f11);
                        if (str2 != null || f13 <= 0.01f) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z10) {
                            fQLLw0g = oZ7qYn;
                        } else {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                        }
                        float f15 = fQLLw0g;
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(-1266628686);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        bcXKTU = (BcXKTU) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-1266626990);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        bcXKTU2 = (BcXKTU) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        float fCoerceAtLeast = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                        float fCoerceAtLeast2 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                        float f16 = zDWsfFRp;
                        float fWsnPLH = lNd998w.wsnPLH(f16);
                        float f17 = ivfTYNl;
                        mY3jRZDWsfFRp = sFMiYa3.zDWsfFRp(f11, fCoerceAtLeast, fCoerceAtLeast2, fWsnPLH, lNd998w.wsnPLH(f17));
                        jqavh4 = jqavh5;
                        androidx.compose.ui.JQAVH jqavhZPJpxWz = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                        sFMiYaMK94T.rJCQt16(-1266613262);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz, (Function1) objSgXstV3), "autoclick_countdown_cta");
                        mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                        mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                        function2AXYSYCVY = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                        bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                        sFMiYaMK94T.rJCQt16(-357440602);
                        if ((i19 & 112) == 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        boolean zBsO5Vo2 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                        if ((i19 & 14) == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        zBsO5Vo = z13 | zBsO5Vo2 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                        Object objSgXstV7 = sFMiYaMK94T.sgXstV();
                        if (!zBsO5Vo || objSgXstV7 == mY3jR.eszJ2B0a()) {
                            bv3FS2 = bv3FS;
                            j10 = jMK94T;
                            i20 = 1;
                            obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                                }
                            };
                            f14 = f11;
                            sFMiYaMK94T.z3luKc(obj);
                        } else {
                            f14 = f11;
                            bv3FS2 = bv3FS;
                            obj = objSgXstV7;
                            j10 = jMK94T;
                            i20 = 1;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a2, (Function1) obj, sFMiYaMK94T, 6);
                        sFMiYaMK94T.rJCQt16(-357365829);
                        if (z11) {
                            androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                            UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                            iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                            function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                            if (sFMiYaMK94T.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYaMK94T.rjljd6i();
                            if (sFMiYaMK94T.eImdmIyv()) {
                                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                            } else {
                                sFMiYaMK94T.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                            function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                            if (str2 == null) {
                                str4 = "";
                            } else {
                                str4 = str2;
                            }
                            sFMiYa2 = sFMiYaMK94T;
                            qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                            sFMiYa2.dUI84();
                        } else {
                            sFMiYa2 = sFMiYaMK94T;
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f16 + f17);
                        float f18 = eLbhX59K;
                        androidx.compose.ui.JQAVH jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E3, f15, f18, fQLLw0g2, f18);
                        UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK0);
                        function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                        function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                        if (z10) {
                            numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                        } else {
                            numValueOf = null;
                        }
                        if (z10) {
                            str3 = "autoclick_countdown_fingerprint";
                        } else {
                            str3 = null;
                        }
                        qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                        sFMiYa2.dUI84();
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                        zOsx7Pl0E = sFMiYa3.osx7Pl0E(f14);
                        androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                        sFMiYa2.rJCQt16(-357312935);
                        zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                        objSgXstV4 = sFMiYa2.sgXstV();
                        if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV4);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI84, (Function1) objSgXstV4), f16), 0.0f, i20, null);
                        if (zOsx7Pl0E) {
                            jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                        } else {
                            jqavhELbhX59K = mY3jR4;
                        }
                        androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhZDWsfFRp2.ivfTYNl(jqavhELbhX59K);
                        sFMiYa2.rJCQt16(-357300290);
                        zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                        objSgXstV5 = sFMiYa2.sgXstV();
                        if (zRtsRj || objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV5);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl, (Function1) objSgXstV5);
                        if (zOsx7Pl0E) {
                            jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                        } else {
                            jqavhZDWsfFRp = mY3jR4;
                        }
                        androidx.compose.ui.JQAVH jqavhIvfTYNl2 = jqavhEszJ2B0a3.ivfTYNl(jqavhZDWsfFRp);
                        sFMiYa2.rJCQt16(-357290671);
                        zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                        objSgXstV6 = sFMiYa2.sgXstV();
                        if (zMTWLV2 || objSgXstV6 == mY3jR.eszJ2B0a()) {
                            objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                                }
                            };
                            sFMiYa2.z3luKc(objSgXstV6);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl2, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                        UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                        RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a4);
                        function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                        if (sFMiYa2.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa2.rjljd6i();
                        if (sFMiYa2.eImdmIyv()) {
                            sFMiYa2.rrOpSI(function0EszJ2B0a3);
                        } else {
                            sFMiYa2.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn4, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                        function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f18, i20, null), jRjljd6i2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        if (Gyx10a.d3penA()) {
                            Gyx10a.m7KrVcu();
                        }
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        f14 = f11;
                        jqavh4 = jqavh2;
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final float f19 = f14;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return Lx1jI.rtsRj(f10, f19, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i12 |= 100663296;
                i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i17 != 0) {
                    i12 |= 805306368;
                    jqavh2 = jqavh;
                } else {
                    jqavh2 = jqavh;
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i12 |= i18;
                    }
                }
                if ((i12 & 306783379) == 306783378) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                    }
                    i19 = i12;
                    long jUYRSwDm3 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                    SFMiYa sFMiYa4 = SFMiYa.eszJ2B0a;
                    jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm3, sFMiYa4.aXYSYCVY(f11));
                    float fUYRSwDm2 = sFMiYa4.uYRSwDm(f11);
                    Pair pairETQUrp2 = eTQUrp(sFMiYaMK94T, 0);
                    long jSMxPLer3 = ((ANa7XE) pairETQUrp2.component1()).sMxPLer();
                    long jSMxPLer4 = ((ANa7XE) pairETQUrp2.component2()).sMxPLer();
                    androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                    jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa4.q1ORKN(f11)), jSMxPLer3, fUYRSwDm2), sFMiYaMK94T, 0);
                    long jRjljd6i3 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer4, fUYRSwDm2);
                    fUTIfLNK0 = sFMiYa4.uTIfLNK0(f11);
                    if (str2 != null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        fQLLw0g = oZ7qYn;
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    }
                    float f110 = fQLLw0g;
                    fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-1266628686);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1266626990);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    bcXKTU2 = (BcXKTU) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    float fCoerceAtLeast3 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                    float fCoerceAtLeast4 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                    float f111 = zDWsfFRp;
                    float fWsnPLH2 = lNd998w2.wsnPLH(f111);
                    float f112 = ivfTYNl;
                    mY3jRZDWsfFRp = sFMiYa4.zDWsfFRp(f11, fCoerceAtLeast3, fCoerceAtLeast4, fWsnPLH2, lNd998w2.wsnPLH(f112));
                    jqavh4 = jqavh6;
                    androidx.compose.ui.JQAVH jqavhZPJpxWz2 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                    sFMiYaMK94T.rJCQt16(-1266613262);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz2, (Function1) objSgXstV3), "autoclick_countdown_cta");
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
                    mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                    sFMiYaMK94T.rJCQt16(-357440602);
                    if ((i19 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zBsO5Vo3 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                    if ((i19 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zBsO5Vo = z13 | zBsO5Vo3 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                    Object objSgXstV8 = sFMiYaMK94T.sgXstV();
                    if (zBsO5Vo) {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    } else {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a6, (Function1) obj, sFMiYaMK94T, 6);
                    sFMiYaMK94T.rJCQt16(-357365829);
                    if (z11) {
                        androidx.compose.ui.JQAVH jqavhQ1ORKN2 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                        UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
                        function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn6, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
                        function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        sFMiYa2 = sFMiYaMK94T;
                        qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                        sFMiYa2.dUI84();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                    float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f111 + f112);
                    float f113 = eLbhX59K;
                    androidx.compose.ui.JQAVH jqavhUTIfLNK1 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E8, f110, f113, fQLLw0g3, f113);
                    UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp7 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK1);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp7, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E9, mY3jR3.osx7Pl0E());
                    if (z10) {
                        numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                    } else {
                        numValueOf = null;
                    }
                    if (z10) {
                        str3 = "autoclick_countdown_fingerprint";
                    } else {
                        str3 = null;
                    }
                    qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                    sFMiYa2.dUI84();
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                    zOsx7Pl0E = sFMiYa4.osx7Pl0E(f14);
                    androidx.compose.ui.JQAVH jqavhDUI85 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                    sFMiYa2.rJCQt16(-357312935);
                    zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI85, (Function1) objSgXstV4), f111), 0.0f, i20, null);
                    if (zOsx7Pl0E) {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                    } else {
                        jqavhELbhX59K = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl3 = jqavhZDWsfFRp3.ivfTYNl(jqavhELbhX59K);
                    sFMiYa2.rJCQt16(-357300290);
                    zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                    objSgXstV5 = sFMiYa2.sgXstV();
                    if (zRtsRj) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl3, (Function1) objSgXstV5);
                    if (zOsx7Pl0E) {
                        jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                    } else {
                        jqavhZDWsfFRp = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl4 = jqavhEszJ2B0a7.ivfTYNl(jqavhZDWsfFRp);
                    sFMiYa2.rJCQt16(-357290671);
                    zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a8 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl4, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                    UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp8 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a8);
                    function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn8, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp8, mY3jR3.dUI84());
                    function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E10, mY3jR3.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f113, i20, null), jRjljd6i3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                    }
                    i19 = i12;
                    long jUYRSwDm4 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                    SFMiYa sFMiYa5 = SFMiYa.eszJ2B0a;
                    jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm4, sFMiYa5.aXYSYCVY(f11));
                    float fUYRSwDm3 = sFMiYa5.uYRSwDm(f11);
                    Pair pairETQUrp3 = eTQUrp(sFMiYaMK94T, 0);
                    long jSMxPLer5 = ((ANa7XE) pairETQUrp3.component1()).sMxPLer();
                    long jSMxPLer6 = ((ANa7XE) pairETQUrp3.component2()).sMxPLer();
                    androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                    jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa5.q1ORKN(f11)), jSMxPLer5, fUYRSwDm3), sFMiYaMK94T, 0);
                    long jRjljd6i4 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer6, fUYRSwDm3);
                    fUTIfLNK0 = sFMiYa5.uTIfLNK0(f11);
                    if (str2 != null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        fQLLw0g = oZ7qYn;
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    }
                    float f114 = fQLLw0g;
                    fxz8mb.LNd998w lNd998w3 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-1266628686);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1266626990);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    bcXKTU2 = (BcXKTU) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    float fCoerceAtLeast5 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                    float fCoerceAtLeast6 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                    float f115 = zDWsfFRp;
                    float fWsnPLH3 = lNd998w3.wsnPLH(f115);
                    float f116 = ivfTYNl;
                    mY3jRZDWsfFRp = sFMiYa5.zDWsfFRp(f11, fCoerceAtLeast5, fCoerceAtLeast6, fWsnPLH3, lNd998w3.wsnPLH(f116));
                    jqavh4 = jqavh7;
                    androidx.compose.ui.JQAVH jqavhZPJpxWz3 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                    sFMiYaMK94T.rJCQt16(-1266613262);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a9 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz3, (Function1) objSgXstV3), "autoclick_countdown_cta");
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a9);
                    mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a10 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                    sFMiYaMK94T.rJCQt16(-357440602);
                    if ((i19 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zBsO5Vo4 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                    if ((i19 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zBsO5Vo = z13 | zBsO5Vo4 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                    Object objSgXstV9 = sFMiYaMK94T.sgXstV();
                    if (zBsO5Vo) {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    } else {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a10, (Function1) obj, sFMiYaMK94T, 6);
                    sFMiYaMK94T.rJCQt16(-357365829);
                    if (z11) {
                        androidx.compose.ui.JQAVH jqavhQ1ORKN3 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                        UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
                        function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn10, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp10, mY3jR3.dUI84());
                        function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E12, mY3jR3.osx7Pl0E());
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        sFMiYa2 = sFMiYaMK94T;
                        qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                        sFMiYa2.dUI84();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                    float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(f115 + f116);
                    float f117 = eLbhX59K;
                    androidx.compose.ui.JQAVH jqavhUTIfLNK2 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E13, f114, f117, fQLLw0g4, f117);
                    UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp11 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK2);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn11, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR3.osx7Pl0E());
                    if (z10) {
                        numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                    } else {
                        numValueOf = null;
                    }
                    if (z10) {
                        str3 = "autoclick_countdown_fingerprint";
                    } else {
                        str3 = null;
                    }
                    qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                    sFMiYa2.dUI84();
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                    zOsx7Pl0E = sFMiYa5.osx7Pl0E(f14);
                    androidx.compose.ui.JQAVH jqavhDUI86 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                    sFMiYa2.rJCQt16(-357312935);
                    zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI86, (Function1) objSgXstV4), f115), 0.0f, i20, null);
                    if (zOsx7Pl0E) {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                    } else {
                        jqavhELbhX59K = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl5 = jqavhZDWsfFRp4.ivfTYNl(jqavhELbhX59K);
                    sFMiYa2.rJCQt16(-357300290);
                    zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                    objSgXstV5 = sFMiYa2.sgXstV();
                    if (zRtsRj) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a11 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl5, (Function1) objSgXstV5);
                    if (zOsx7Pl0E) {
                        jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                    } else {
                        jqavhZDWsfFRp = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl6 = jqavhEszJ2B0a11.ivfTYNl(jqavhZDWsfFRp);
                    sFMiYa2.rJCQt16(-357290671);
                    zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a12 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl6, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                    UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp12 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a12);
                    function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn12, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp12, mY3jR3.dUI84());
                    function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR3.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f117, i20, null), jRjljd6i4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final float f118 = f14;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Lx1jI.rtsRj(f10, f118, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 1572864;
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f13)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            if ((i11 & 256) != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i12 |= i16;
                }
                i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i17 != 0) {
                    i12 |= 805306368;
                    jqavh2 = jqavh;
                } else {
                    jqavh2 = jqavh;
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i12 |= i18;
                    }
                }
                if ((i12 & 306783379) == 306783378) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                    }
                    i19 = i12;
                    long jUYRSwDm5 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                    SFMiYa sFMiYa6 = SFMiYa.eszJ2B0a;
                    jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm5, sFMiYa6.aXYSYCVY(f11));
                    float fUYRSwDm4 = sFMiYa6.uYRSwDm(f11);
                    Pair pairETQUrp4 = eTQUrp(sFMiYaMK94T, 0);
                    long jSMxPLer7 = ((ANa7XE) pairETQUrp4.component1()).sMxPLer();
                    long jSMxPLer8 = ((ANa7XE) pairETQUrp4.component2()).sMxPLer();
                    androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                    jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa6.q1ORKN(f11)), jSMxPLer7, fUYRSwDm4), sFMiYaMK94T, 0);
                    long jRjljd6i5 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer8, fUYRSwDm4);
                    fUTIfLNK0 = sFMiYa6.uTIfLNK0(f11);
                    if (str2 != null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        fQLLw0g = oZ7qYn;
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    }
                    float f119 = fQLLw0g;
                    fxz8mb.LNd998w lNd998w4 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-1266628686);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1266626990);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    bcXKTU2 = (BcXKTU) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    float fCoerceAtLeast7 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                    float fCoerceAtLeast8 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                    float f1110 = zDWsfFRp;
                    float fWsnPLH4 = lNd998w4.wsnPLH(f1110);
                    float f1111 = ivfTYNl;
                    mY3jRZDWsfFRp = sFMiYa6.zDWsfFRp(f11, fCoerceAtLeast7, fCoerceAtLeast8, fWsnPLH4, lNd998w4.wsnPLH(f1111));
                    jqavh4 = jqavh8;
                    androidx.compose.ui.JQAVH jqavhZPJpxWz4 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                    sFMiYaMK94T.rJCQt16(-1266613262);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a13 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz4, (Function1) objSgXstV3), "autoclick_countdown_cta");
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a13);
                    mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E16, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a14 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                    sFMiYaMK94T.rJCQt16(-357440602);
                    if ((i19 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zBsO5Vo5 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                    if ((i19 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zBsO5Vo = z13 | zBsO5Vo5 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                    Object objSgXstV10 = sFMiYaMK94T.sgXstV();
                    if (zBsO5Vo) {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    } else {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a14, (Function1) obj, sFMiYaMK94T, 6);
                    sFMiYaMK94T.rJCQt16(-357365829);
                    if (z11) {
                        androidx.compose.ui.JQAVH jqavhQ1ORKN4 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                        UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN4);
                        function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn14, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp14, mY3jR3.dUI84());
                        function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E17, mY3jR3.osx7Pl0E());
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        sFMiYa2 = sFMiYaMK94T;
                        qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                        sFMiYa2.dUI84();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E18 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                    float fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(f1110 + f1111);
                    float f1112 = eLbhX59K;
                    androidx.compose.ui.JQAVH jqavhUTIfLNK3 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E18, f119, f1112, fQLLw0g5, f1112);
                    UvR31Td uvR31TdOZ7qYn15 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp15 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK3);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn15, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp15, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E19, mY3jR3.osx7Pl0E());
                    if (z10) {
                        numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                    } else {
                        numValueOf = null;
                    }
                    if (z10) {
                        str3 = "autoclick_countdown_fingerprint";
                    } else {
                        str3 = null;
                    }
                    qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                    sFMiYa2.dUI84();
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                    zOsx7Pl0E = sFMiYa6.osx7Pl0E(f14);
                    androidx.compose.ui.JQAVH jqavhDUI87 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                    sFMiYa2.rJCQt16(-357312935);
                    zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI87, (Function1) objSgXstV4), f1110), 0.0f, i20, null);
                    if (zOsx7Pl0E) {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                    } else {
                        jqavhELbhX59K = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl7 = jqavhZDWsfFRp5.ivfTYNl(jqavhELbhX59K);
                    sFMiYa2.rJCQt16(-357300290);
                    zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                    objSgXstV5 = sFMiYa2.sgXstV();
                    if (zRtsRj) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a15 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl7, (Function1) objSgXstV5);
                    if (zOsx7Pl0E) {
                        jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                    } else {
                        jqavhZDWsfFRp = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl8 = jqavhEszJ2B0a15.ivfTYNl(jqavhZDWsfFRp);
                    sFMiYa2.rJCQt16(-357290671);
                    zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a16 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl8, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                    UvR31Td uvR31TdOZ7qYn16 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp16 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a16);
                    function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn16, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp16, mY3jR3.dUI84());
                    function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E110, mY3jR3.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f1112, i20, null), jRjljd6i5, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                    }
                    i19 = i12;
                    long jUYRSwDm6 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                    SFMiYa sFMiYa7 = SFMiYa.eszJ2B0a;
                    jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm6, sFMiYa7.aXYSYCVY(f11));
                    float fUYRSwDm5 = sFMiYa7.uYRSwDm(f11);
                    Pair pairETQUrp5 = eTQUrp(sFMiYaMK94T, 0);
                    long jSMxPLer9 = ((ANa7XE) pairETQUrp5.component1()).sMxPLer();
                    long jSMxPLer10 = ((ANa7XE) pairETQUrp5.component2()).sMxPLer();
                    androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                    jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa7.q1ORKN(f11)), jSMxPLer9, fUYRSwDm5), sFMiYaMK94T, 0);
                    long jRjljd6i6 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer10, fUYRSwDm5);
                    fUTIfLNK0 = sFMiYa7.uTIfLNK0(f11);
                    if (str2 != null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        fQLLw0g = oZ7qYn;
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    }
                    float f1113 = fQLLw0g;
                    fxz8mb.LNd998w lNd998w5 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-1266628686);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1266626990);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    bcXKTU2 = (BcXKTU) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    float fCoerceAtLeast9 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                    float fCoerceAtLeast10 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                    float f1114 = zDWsfFRp;
                    float fWsnPLH5 = lNd998w5.wsnPLH(f1114);
                    float f1115 = ivfTYNl;
                    mY3jRZDWsfFRp = sFMiYa7.zDWsfFRp(f11, fCoerceAtLeast9, fCoerceAtLeast10, fWsnPLH5, lNd998w5.wsnPLH(f1115));
                    jqavh4 = jqavh9;
                    androidx.compose.ui.JQAVH jqavhZPJpxWz5 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                    sFMiYaMK94T.rJCQt16(-1266613262);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a17 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz5, (Function1) objSgXstV3), "autoclick_countdown_cta");
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn17 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a17);
                    mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn17, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a18 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                    sFMiYaMK94T.rJCQt16(-357440602);
                    if ((i19 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zBsO5Vo6 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                    if ((i19 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zBsO5Vo = z13 | zBsO5Vo6 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                    Object objSgXstV11 = sFMiYaMK94T.sgXstV();
                    if (zBsO5Vo) {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    } else {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a18, (Function1) obj, sFMiYaMK94T, 6);
                    sFMiYaMK94T.rJCQt16(-357365829);
                    if (z11) {
                        androidx.compose.ui.JQAVH jqavhQ1ORKN5 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                        UvR31Td uvR31TdOZ7qYn18 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN5);
                        function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn18, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp18, mY3jR3.dUI84());
                        function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E112, mY3jR3.osx7Pl0E());
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        sFMiYa2 = sFMiYaMK94T;
                        qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                        sFMiYa2.dUI84();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E113 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                    float fQLLw0g6 = fxz8mb.GU39Hcg.qLLw0g(f1114 + f1115);
                    float f1116 = eLbhX59K;
                    androidx.compose.ui.JQAVH jqavhUTIfLNK4 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E113, f1113, f1116, fQLLw0g6, f1116);
                    UvR31Td uvR31TdOZ7qYn19 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp19 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK4);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn19, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp19, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E114, mY3jR3.osx7Pl0E());
                    if (z10) {
                        numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                    } else {
                        numValueOf = null;
                    }
                    if (z10) {
                        str3 = "autoclick_countdown_fingerprint";
                    } else {
                        str3 = null;
                    }
                    qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                    sFMiYa2.dUI84();
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                    zOsx7Pl0E = sFMiYa7.osx7Pl0E(f14);
                    androidx.compose.ui.JQAVH jqavhDUI88 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                    sFMiYa2.rJCQt16(-357312935);
                    zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI88, (Function1) objSgXstV4), f1114), 0.0f, i20, null);
                    if (zOsx7Pl0E) {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                    } else {
                        jqavhELbhX59K = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl9 = jqavhZDWsfFRp6.ivfTYNl(jqavhELbhX59K);
                    sFMiYa2.rJCQt16(-357300290);
                    zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                    objSgXstV5 = sFMiYa2.sgXstV();
                    if (zRtsRj) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a19 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl9, (Function1) objSgXstV5);
                    if (zOsx7Pl0E) {
                        jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                    } else {
                        jqavhZDWsfFRp = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl10 = jqavhEszJ2B0a19.ivfTYNl(jqavhZDWsfFRp);
                    sFMiYa2.rJCQt16(-357290671);
                    zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a110 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl10, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                    UvR31Td uvR31TdOZ7qYn110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp110 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a110);
                    function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn110, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp110, mY3jR3.dUI84());
                    function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E115, mY3jR3.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f1116, i20, null), jRjljd6i6, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final float f1117 = f14;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Lx1jI.rtsRj(f10, f1117, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 100663296;
            i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i17 != 0) {
                i12 |= 805306368;
                jqavh2 = jqavh;
            } else {
                jqavh2 = jqavh;
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i12 |= i18;
                }
            }
            if ((i12 & 306783379) == 306783378) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                }
                i19 = i12;
                long jUYRSwDm7 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                SFMiYa sFMiYa8 = SFMiYa.eszJ2B0a;
                jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm7, sFMiYa8.aXYSYCVY(f11));
                float fUYRSwDm6 = sFMiYa8.uYRSwDm(f11);
                Pair pairETQUrp6 = eTQUrp(sFMiYaMK94T, 0);
                long jSMxPLer11 = ((ANa7XE) pairETQUrp6.component1()).sMxPLer();
                long jSMxPLer12 = ((ANa7XE) pairETQUrp6.component2()).sMxPLer();
                androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa8.q1ORKN(f11)), jSMxPLer11, fUYRSwDm6), sFMiYaMK94T, 0);
                long jRjljd6i7 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer12, fUYRSwDm6);
                fUTIfLNK0 = sFMiYa8.uTIfLNK0(f11);
                if (str2 != null) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z10) {
                    fQLLw0g = oZ7qYn;
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                float f1118 = fQLLw0g;
                fxz8mb.LNd998w lNd998w6 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1266628686);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1266626990);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                bcXKTU2 = (BcXKTU) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                float fCoerceAtLeast11 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                float fCoerceAtLeast12 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                float f1119 = zDWsfFRp;
                float fWsnPLH6 = lNd998w6.wsnPLH(f1119);
                float f11110 = ivfTYNl;
                mY3jRZDWsfFRp = sFMiYa8.zDWsfFRp(f11, fCoerceAtLeast11, fCoerceAtLeast12, fWsnPLH6, lNd998w6.wsnPLH(f11110));
                jqavh4 = jqavh10;
                androidx.compose.ui.JQAVH jqavhZPJpxWz6 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                sFMiYaMK94T.rJCQt16(-1266613262);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a111 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz6, (Function1) objSgXstV3), "autoclick_countdown_cta");
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a111);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn111, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E116, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a112 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                sFMiYaMK94T.rJCQt16(-357440602);
                if ((i19 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zBsO5Vo7 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                if ((i19 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zBsO5Vo = z13 | zBsO5Vo7 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                Object objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (zBsO5Vo) {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                } else {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a112, (Function1) obj, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(-357365829);
                if (z11) {
                    androidx.compose.ui.JQAVH jqavhQ1ORKN6 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                    UvR31Td uvR31TdOZ7qYn112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN6);
                    function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn112, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp112, mY3jR3.dUI84());
                    function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E117, mY3jR3.osx7Pl0E());
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                    sFMiYa2.dUI84();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E118 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                float fQLLw0g7 = fxz8mb.GU39Hcg.qLLw0g(f1119 + f11110);
                float f11111 = eLbhX59K;
                androidx.compose.ui.JQAVH jqavhUTIfLNK5 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E118, f1118, f11111, fQLLw0g7, f11111);
                UvR31Td uvR31TdOZ7qYn113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp113 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK5);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn113, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp113, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E119, mY3jR3.osx7Pl0E());
                if (z10) {
                    numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                } else {
                    numValueOf = null;
                }
                if (z10) {
                    str3 = "autoclick_countdown_fingerprint";
                } else {
                    str3 = null;
                }
                qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                sFMiYa2.dUI84();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                zOsx7Pl0E = sFMiYa8.osx7Pl0E(f14);
                androidx.compose.ui.JQAVH jqavhDUI89 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                sFMiYa2.rJCQt16(-357312935);
                zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                objSgXstV4 = sFMiYa2.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI89, (Function1) objSgXstV4), f1119), 0.0f, i20, null);
                if (zOsx7Pl0E) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                } else {
                    jqavhELbhX59K = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl11 = jqavhZDWsfFRp7.ivfTYNl(jqavhELbhX59K);
                sFMiYa2.rJCQt16(-357300290);
                zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (zRtsRj) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a113 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl11, (Function1) objSgXstV5);
                if (zOsx7Pl0E) {
                    jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                } else {
                    jqavhZDWsfFRp = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl12 = jqavhEszJ2B0a113.ivfTYNl(jqavhZDWsfFRp);
                sFMiYa2.rJCQt16(-357290671);
                zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (zMTWLV2) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a114 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl12, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                UvR31Td uvR31TdOZ7qYn114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp114 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a114);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn114, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp114, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E1110, mY3jR3.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f11111, i20, null), jRjljd6i7, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                }
                i19 = i12;
                long jUYRSwDm8 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                SFMiYa sFMiYa9 = SFMiYa.eszJ2B0a;
                jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm8, sFMiYa9.aXYSYCVY(f11));
                float fUYRSwDm7 = sFMiYa9.uYRSwDm(f11);
                Pair pairETQUrp7 = eTQUrp(sFMiYaMK94T, 0);
                long jSMxPLer13 = ((ANa7XE) pairETQUrp7.component1()).sMxPLer();
                long jSMxPLer14 = ((ANa7XE) pairETQUrp7.component2()).sMxPLer();
                androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa9.q1ORKN(f11)), jSMxPLer13, fUYRSwDm7), sFMiYaMK94T, 0);
                long jRjljd6i8 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer14, fUYRSwDm7);
                fUTIfLNK0 = sFMiYa9.uTIfLNK0(f11);
                if (str2 != null) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z10) {
                    fQLLw0g = oZ7qYn;
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                float f11112 = fQLLw0g;
                fxz8mb.LNd998w lNd998w7 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1266628686);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1266626990);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                bcXKTU2 = (BcXKTU) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                float fCoerceAtLeast13 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                float fCoerceAtLeast14 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                float f11113 = zDWsfFRp;
                float fWsnPLH7 = lNd998w7.wsnPLH(f11113);
                float f11114 = ivfTYNl;
                mY3jRZDWsfFRp = sFMiYa9.zDWsfFRp(f11, fCoerceAtLeast13, fCoerceAtLeast14, fWsnPLH7, lNd998w7.wsnPLH(f11114));
                jqavh4 = jqavh11;
                androidx.compose.ui.JQAVH jqavhZPJpxWz7 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                sFMiYaMK94T.rJCQt16(-1266613262);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a115 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz7, (Function1) objSgXstV3), "autoclick_countdown_cta");
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a115);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn115, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a116 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                sFMiYaMK94T.rJCQt16(-357440602);
                if ((i19 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zBsO5Vo8 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                if ((i19 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zBsO5Vo = z13 | zBsO5Vo8 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                Object objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (zBsO5Vo) {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                } else {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a116, (Function1) obj, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(-357365829);
                if (z11) {
                    androidx.compose.ui.JQAVH jqavhQ1ORKN7 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                    UvR31Td uvR31TdOZ7qYn116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN7);
                    function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn116, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp116, mY3jR3.dUI84());
                    function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E1112, mY3jR3.osx7Pl0E());
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                    sFMiYa2.dUI84();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1113 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                float fQLLw0g8 = fxz8mb.GU39Hcg.qLLw0g(f11113 + f11114);
                float f11115 = eLbhX59K;
                androidx.compose.ui.JQAVH jqavhUTIfLNK6 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E1113, f11112, f11115, fQLLw0g8, f11115);
                UvR31Td uvR31TdOZ7qYn117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp117 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK6);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn117, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp117, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1114, mY3jR3.osx7Pl0E());
                if (z10) {
                    numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                } else {
                    numValueOf = null;
                }
                if (z10) {
                    str3 = "autoclick_countdown_fingerprint";
                } else {
                    str3 = null;
                }
                qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                sFMiYa2.dUI84();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                zOsx7Pl0E = sFMiYa9.osx7Pl0E(f14);
                androidx.compose.ui.JQAVH jqavhDUI810 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                sFMiYa2.rJCQt16(-357312935);
                zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                objSgXstV4 = sFMiYa2.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI810, (Function1) objSgXstV4), f11113), 0.0f, i20, null);
                if (zOsx7Pl0E) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                } else {
                    jqavhELbhX59K = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl13 = jqavhZDWsfFRp8.ivfTYNl(jqavhELbhX59K);
                sFMiYa2.rJCQt16(-357300290);
                zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (zRtsRj) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a117 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl13, (Function1) objSgXstV5);
                if (zOsx7Pl0E) {
                    jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                } else {
                    jqavhZDWsfFRp = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl14 = jqavhEszJ2B0a117.ivfTYNl(jqavhZDWsfFRp);
                sFMiYa2.rJCQt16(-357290671);
                zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (zMTWLV2) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a118 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl14, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                UvR31Td uvR31TdOZ7qYn118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp118 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a118);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn118, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp118, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E1115, mY3jR3.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f11115, i20, null), jRjljd6i8, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final float f11116 = f14;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Lx1jI.rtsRj(f10, f11116, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.mTWLV(str2)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i12 |= i13;
        }
        if ((i11 & 64) != 0) {
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.mTWLV(num)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.oyaOvpOs(f13)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i12 |= i15;
            }
            if ((i11 & 256) != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(function0)) {
                        i16 = 67108864;
                    } else {
                        i16 = 33554432;
                    }
                    i12 |= i16;
                }
                i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                if (i17 != 0) {
                    i12 |= 805306368;
                    jqavh2 = jqavh;
                } else {
                    jqavh2 = jqavh;
                    if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.mTWLV(jqavh2)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i12 |= i18;
                    }
                }
                if ((i12 & 306783379) == 306783378) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                    }
                    i19 = i12;
                    long jUYRSwDm9 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                    SFMiYa sFMiYa10 = SFMiYa.eszJ2B0a;
                    jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm9, sFMiYa10.aXYSYCVY(f11));
                    float fUYRSwDm8 = sFMiYa10.uYRSwDm(f11);
                    Pair pairETQUrp8 = eTQUrp(sFMiYaMK94T, 0);
                    long jSMxPLer15 = ((ANa7XE) pairETQUrp8.component1()).sMxPLer();
                    long jSMxPLer16 = ((ANa7XE) pairETQUrp8.component2()).sMxPLer();
                    androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                    jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa10.q1ORKN(f11)), jSMxPLer15, fUYRSwDm8), sFMiYaMK94T, 0);
                    long jRjljd6i9 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer16, fUYRSwDm8);
                    fUTIfLNK0 = sFMiYa10.uTIfLNK0(f11);
                    if (str2 != null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        fQLLw0g = oZ7qYn;
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    }
                    float f11117 = fQLLw0g;
                    fxz8mb.LNd998w lNd998w8 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-1266628686);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1266626990);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    bcXKTU2 = (BcXKTU) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    float fCoerceAtLeast15 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                    float fCoerceAtLeast16 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                    float f11118 = zDWsfFRp;
                    float fWsnPLH8 = lNd998w8.wsnPLH(f11118);
                    float f11119 = ivfTYNl;
                    mY3jRZDWsfFRp = sFMiYa10.zDWsfFRp(f11, fCoerceAtLeast15, fCoerceAtLeast16, fWsnPLH8, lNd998w8.wsnPLH(f11119));
                    jqavh4 = jqavh12;
                    androidx.compose.ui.JQAVH jqavhZPJpxWz8 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                    sFMiYaMK94T.rJCQt16(-1266613262);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a119 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz8, (Function1) objSgXstV3), "autoclick_countdown_cta");
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a119);
                    mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn119, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1116, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a1110 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                    sFMiYaMK94T.rJCQt16(-357440602);
                    if ((i19 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zBsO5Vo9 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                    if ((i19 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zBsO5Vo = z13 | zBsO5Vo9 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                    Object objSgXstV14 = sFMiYaMK94T.sgXstV();
                    if (zBsO5Vo) {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    } else {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a1110, (Function1) obj, sFMiYaMK94T, 6);
                    sFMiYaMK94T.rJCQt16(-357365829);
                    if (z11) {
                        androidx.compose.ui.JQAVH jqavhQ1ORKN8 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                        UvR31Td uvR31TdOZ7qYn1110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E1117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN8);
                        function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn1110, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp1110, mY3jR3.dUI84());
                        function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E1117, mY3jR3.osx7Pl0E());
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        sFMiYa2 = sFMiYaMK94T;
                        qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                        sFMiYa2.dUI84();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1118 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                    float fQLLw0g9 = fxz8mb.GU39Hcg.qLLw0g(f11118 + f11119);
                    float f111110 = eLbhX59K;
                    androidx.compose.ui.JQAVH jqavhUTIfLNK7 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E1118, f11117, f111110, fQLLw0g9, f111110);
                    UvR31Td uvR31TdOZ7qYn1111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp1111 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK7);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn1111, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1111, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1119, mY3jR3.osx7Pl0E());
                    if (z10) {
                        numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                    } else {
                        numValueOf = null;
                    }
                    if (z10) {
                        str3 = "autoclick_countdown_fingerprint";
                    } else {
                        str3 = null;
                    }
                    qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                    sFMiYa2.dUI84();
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                    zOsx7Pl0E = sFMiYa10.osx7Pl0E(f14);
                    androidx.compose.ui.JQAVH jqavhDUI811 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                    sFMiYa2.rJCQt16(-357312935);
                    zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI811, (Function1) objSgXstV4), f11118), 0.0f, i20, null);
                    if (zOsx7Pl0E) {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                    } else {
                        jqavhELbhX59K = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl15 = jqavhZDWsfFRp9.ivfTYNl(jqavhELbhX59K);
                    sFMiYa2.rJCQt16(-357300290);
                    zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                    objSgXstV5 = sFMiYa2.sgXstV();
                    if (zRtsRj) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a1111 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl15, (Function1) objSgXstV5);
                    if (zOsx7Pl0E) {
                        jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                    } else {
                        jqavhZDWsfFRp = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl16 = jqavhEszJ2B0a1111.ivfTYNl(jqavhZDWsfFRp);
                    sFMiYa2.rJCQt16(-357290671);
                    zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a1112 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl16, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                    UvR31Td uvR31TdOZ7qYn1112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp1112 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a1112);
                    function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn1112, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp1112, mY3jR3.dUI84());
                    function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11110, mY3jR3.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f111110, i20, null), jRjljd6i9, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (Gyx10a.d3penA()) {
                        Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                    }
                    i19 = i12;
                    long jUYRSwDm10 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                    SFMiYa sFMiYa11 = SFMiYa.eszJ2B0a;
                    jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm10, sFMiYa11.aXYSYCVY(f11));
                    float fUYRSwDm9 = sFMiYa11.uYRSwDm(f11);
                    Pair pairETQUrp9 = eTQUrp(sFMiYaMK94T, 0);
                    long jSMxPLer17 = ((ANa7XE) pairETQUrp9.component1()).sMxPLer();
                    long jSMxPLer18 = ((ANa7XE) pairETQUrp9.component2()).sMxPLer();
                    androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                    jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa11.q1ORKN(f11)), jSMxPLer17, fUYRSwDm9), sFMiYaMK94T, 0);
                    long jRjljd6i10 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer18, fUYRSwDm9);
                    fUTIfLNK0 = sFMiYa11.uTIfLNK0(f11);
                    if (str2 != null) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        fQLLw0g = oZ7qYn;
                    } else {
                        fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                    }
                    float f111111 = fQLLw0g;
                    fxz8mb.LNd998w lNd998w9 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(-1266628686);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    bcXKTU = (BcXKTU) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-1266626990);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    bcXKTU2 = (BcXKTU) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    float fCoerceAtLeast17 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                    float fCoerceAtLeast18 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                    float f111112 = zDWsfFRp;
                    float fWsnPLH9 = lNd998w9.wsnPLH(f111112);
                    float f111113 = ivfTYNl;
                    mY3jRZDWsfFRp = sFMiYa11.zDWsfFRp(f11, fCoerceAtLeast17, fCoerceAtLeast18, fWsnPLH9, lNd998w9.wsnPLH(f111113));
                    jqavh4 = jqavh13;
                    androidx.compose.ui.JQAVH jqavhZPJpxWz9 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                    sFMiYaMK94T.rJCQt16(-1266613262);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a1113 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz9, (Function1) objSgXstV3), "autoclick_countdown_cta");
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdOZ7qYn1113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp1113 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a1113);
                    mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1113, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1113, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a1114 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                    sFMiYaMK94T.rJCQt16(-357440602);
                    if ((i19 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    boolean zBsO5Vo10 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                    if ((i19 & 14) == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    zBsO5Vo = z13 | zBsO5Vo10 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                    Object objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (zBsO5Vo) {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    } else {
                        bv3FS2 = bv3FS;
                        j10 = jMK94T;
                        i20 = 1;
                        obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                            }
                        };
                        f14 = f11;
                        sFMiYaMK94T.z3luKc(obj);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a1114, (Function1) obj, sFMiYaMK94T, 6);
                    sFMiYaMK94T.rJCQt16(-357365829);
                    if (z11) {
                        androidx.compose.ui.JQAVH jqavhQ1ORKN9 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                        UvR31Td uvR31TdOZ7qYn1114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp1114 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E11112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN9);
                        function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn1114, mY3jR3.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp1114, mY3jR3.dUI84());
                        function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        } else {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11112, mY3jR3.osx7Pl0E());
                        if (str2 == null) {
                            str4 = "";
                        } else {
                            str4 = str2;
                        }
                        sFMiYa2 = sFMiYaMK94T;
                        qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                        sFMiYa2.dUI84();
                    } else {
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11113 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                    float fQLLw0g10 = fxz8mb.GU39Hcg.qLLw0g(f111112 + f111113);
                    float f111114 = eLbhX59K;
                    androidx.compose.ui.JQAVH jqavhUTIfLNK8 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E11113, f111111, f111114, fQLLw0g10, f111114);
                    UvR31Td uvR31TdOZ7qYn1115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp1115 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK8);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn1115, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1115, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11114, mY3jR3.osx7Pl0E());
                    if (z10) {
                        numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                    } else {
                        numValueOf = null;
                    }
                    if (z10) {
                        str3 = "autoclick_countdown_fingerprint";
                    } else {
                        str3 = null;
                    }
                    qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                    sFMiYa2.dUI84();
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                    zOsx7Pl0E = sFMiYa11.osx7Pl0E(f14);
                    androidx.compose.ui.JQAVH jqavhDUI812 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                    sFMiYa2.rJCQt16(-357312935);
                    zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                    objSgXstV4 = sFMiYa2.sgXstV();
                    if (zMTWLV) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV4);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp10 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI812, (Function1) objSgXstV4), f111112), 0.0f, i20, null);
                    if (zOsx7Pl0E) {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                    } else {
                        jqavhELbhX59K = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl17 = jqavhZDWsfFRp10.ivfTYNl(jqavhELbhX59K);
                    sFMiYa2.rJCQt16(-357300290);
                    zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                    objSgXstV5 = sFMiYa2.sgXstV();
                    if (zRtsRj) {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV5);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a1115 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl17, (Function1) objSgXstV5);
                    if (zOsx7Pl0E) {
                        jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                    } else {
                        jqavhZDWsfFRp = mY3jR4;
                    }
                    androidx.compose.ui.JQAVH jqavhIvfTYNl18 = jqavhEszJ2B0a1115.ivfTYNl(jqavhZDWsfFRp);
                    sFMiYa2.rJCQt16(-357290671);
                    zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                    objSgXstV6 = sFMiYa2.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    } else {
                        objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV6);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a1116 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl18, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                    UvR31Td uvR31TdOZ7qYn1116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp1116 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a1116);
                    function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn1116, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp1116, mY3jR3.dUI84());
                    function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    } else {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11115, mY3jR3.osx7Pl0E());
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f111114, i20, null), jRjljd6i10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                    sFMiYa2.dUI84();
                    sFMiYa2.dUI84();
                    if (Gyx10a.d3penA()) {
                        Gyx10a.m7KrVcu();
                    }
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final float f111115 = f14;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return Lx1jI.rtsRj(f10, f111115, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i12 |= 100663296;
            i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i17 != 0) {
                i12 |= 805306368;
                jqavh2 = jqavh;
            } else {
                jqavh2 = jqavh;
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i12 |= i18;
                }
            }
            if ((i12 & 306783379) == 306783378) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                }
                i19 = i12;
                long jUYRSwDm11 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                SFMiYa sFMiYa12 = SFMiYa.eszJ2B0a;
                jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm11, sFMiYa12.aXYSYCVY(f11));
                float fUYRSwDm10 = sFMiYa12.uYRSwDm(f11);
                Pair pairETQUrp10 = eTQUrp(sFMiYaMK94T, 0);
                long jSMxPLer19 = ((ANa7XE) pairETQUrp10.component1()).sMxPLer();
                long jSMxPLer110 = ((ANa7XE) pairETQUrp10.component2()).sMxPLer();
                androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa12.q1ORKN(f11)), jSMxPLer19, fUYRSwDm10), sFMiYaMK94T, 0);
                long jRjljd6i11 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer110, fUYRSwDm10);
                fUTIfLNK0 = sFMiYa12.uTIfLNK0(f11);
                if (str2 != null) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z10) {
                    fQLLw0g = oZ7qYn;
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                float f111116 = fQLLw0g;
                fxz8mb.LNd998w lNd998w10 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1266628686);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1266626990);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                bcXKTU2 = (BcXKTU) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                float fCoerceAtLeast19 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                float fCoerceAtLeast110 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                float f111117 = zDWsfFRp;
                float fWsnPLH10 = lNd998w10.wsnPLH(f111117);
                float f111118 = ivfTYNl;
                mY3jRZDWsfFRp = sFMiYa12.zDWsfFRp(f11, fCoerceAtLeast19, fCoerceAtLeast110, fWsnPLH10, lNd998w10.wsnPLH(f111118));
                jqavh4 = jqavh14;
                androidx.compose.ui.JQAVH jqavhZPJpxWz10 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                sFMiYaMK94T.rJCQt16(-1266613262);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a1117 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz10, (Function1) objSgXstV3), "autoclick_countdown_cta");
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn1117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp1117 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a1117);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn1117, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp1117, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11116, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a1118 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                sFMiYaMK94T.rJCQt16(-357440602);
                if ((i19 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zBsO5Vo11 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                if ((i19 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zBsO5Vo = z13 | zBsO5Vo11 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                Object objSgXstV16 = sFMiYaMK94T.sgXstV();
                if (zBsO5Vo) {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                } else {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a1118, (Function1) obj, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(-357365829);
                if (z11) {
                    androidx.compose.ui.JQAVH jqavhQ1ORKN10 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                    UvR31Td uvR31TdOZ7qYn1118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp1118 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E11117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN10);
                    function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn1118, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp1118, mY3jR3.dUI84());
                    function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11117, mY3jR3.osx7Pl0E());
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                    sFMiYa2.dUI84();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11118 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                float fQLLw0g11 = fxz8mb.GU39Hcg.qLLw0g(f111117 + f111118);
                float f111119 = eLbhX59K;
                androidx.compose.ui.JQAVH jqavhUTIfLNK9 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E11118, f111116, f111119, fQLLw0g11, f111119);
                UvR31Td uvR31TdOZ7qYn1119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp1119 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK9);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn1119, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1119, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11119, mY3jR3.osx7Pl0E());
                if (z10) {
                    numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                } else {
                    numValueOf = null;
                }
                if (z10) {
                    str3 = "autoclick_countdown_fingerprint";
                } else {
                    str3 = null;
                }
                qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                sFMiYa2.dUI84();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                zOsx7Pl0E = sFMiYa12.osx7Pl0E(f14);
                androidx.compose.ui.JQAVH jqavhDUI813 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                sFMiYa2.rJCQt16(-357312935);
                zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                objSgXstV4 = sFMiYa2.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI813, (Function1) objSgXstV4), f111117), 0.0f, i20, null);
                if (zOsx7Pl0E) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                } else {
                    jqavhELbhX59K = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl19 = jqavhZDWsfFRp11.ivfTYNl(jqavhELbhX59K);
                sFMiYa2.rJCQt16(-357300290);
                zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (zRtsRj) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a1119 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl19, (Function1) objSgXstV5);
                if (zOsx7Pl0E) {
                    jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                } else {
                    jqavhZDWsfFRp = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl110 = jqavhEszJ2B0a1119.ivfTYNl(jqavhZDWsfFRp);
                sFMiYa2.rJCQt16(-357290671);
                zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (zMTWLV2) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11110 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl110, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                UvR31Td uvR31TdOZ7qYn11110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp11110 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a11110);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn11110, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11110, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111110, mY3jR3.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f111119, i20, null), jRjljd6i11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                }
                i19 = i12;
                long jUYRSwDm12 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                SFMiYa sFMiYa13 = SFMiYa.eszJ2B0a;
                jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm12, sFMiYa13.aXYSYCVY(f11));
                float fUYRSwDm11 = sFMiYa13.uYRSwDm(f11);
                Pair pairETQUrp11 = eTQUrp(sFMiYaMK94T, 0);
                long jSMxPLer111 = ((ANa7XE) pairETQUrp11.component1()).sMxPLer();
                long jSMxPLer112 = ((ANa7XE) pairETQUrp11.component2()).sMxPLer();
                androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa13.q1ORKN(f11)), jSMxPLer111, fUYRSwDm11), sFMiYaMK94T, 0);
                long jRjljd6i12 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer112, fUYRSwDm11);
                fUTIfLNK0 = sFMiYa13.uTIfLNK0(f11);
                if (str2 != null) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z10) {
                    fQLLw0g = oZ7qYn;
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                float f1111110 = fQLLw0g;
                fxz8mb.LNd998w lNd998w11 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1266628686);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1266626990);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                bcXKTU2 = (BcXKTU) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                float fCoerceAtLeast111 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                float fCoerceAtLeast112 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                float f1111111 = zDWsfFRp;
                float fWsnPLH11 = lNd998w11.wsnPLH(f1111111);
                float f1111112 = ivfTYNl;
                mY3jRZDWsfFRp = sFMiYa13.zDWsfFRp(f11, fCoerceAtLeast111, fCoerceAtLeast112, fWsnPLH11, lNd998w11.wsnPLH(f1111112));
                jqavh4 = jqavh15;
                androidx.compose.ui.JQAVH jqavhZPJpxWz11 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                sFMiYaMK94T.rJCQt16(-1266613262);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11111 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz11, (Function1) objSgXstV3), "autoclick_countdown_cta");
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn11111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11111 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a11111);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11111, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11111, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111111, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11112 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                sFMiYaMK94T.rJCQt16(-357440602);
                if ((i19 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zBsO5Vo12 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                if ((i19 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zBsO5Vo = z13 | zBsO5Vo12 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                Object objSgXstV17 = sFMiYaMK94T.sgXstV();
                if (zBsO5Vo) {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                } else {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a11112, (Function1) obj, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(-357365829);
                if (z11) {
                    androidx.compose.ui.JQAVH jqavhQ1ORKN11 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                    UvR31Td uvR31TdOZ7qYn11112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11112 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN11);
                    function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn11112, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp11112, mY3jR3.dUI84());
                    function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E111112, mY3jR3.osx7Pl0E());
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                    sFMiYa2.dUI84();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111113 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                float fQLLw0g12 = fxz8mb.GU39Hcg.qLLw0g(f1111111 + f1111112);
                float f1111113 = eLbhX59K;
                androidx.compose.ui.JQAVH jqavhUTIfLNK10 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E111113, f1111110, f1111113, fQLLw0g12, f1111113);
                UvR31Td uvR31TdOZ7qYn11113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp11113 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK10);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn11113, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11113, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111114, mY3jR3.osx7Pl0E());
                if (z10) {
                    numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                } else {
                    numValueOf = null;
                }
                if (z10) {
                    str3 = "autoclick_countdown_fingerprint";
                } else {
                    str3 = null;
                }
                qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                sFMiYa2.dUI84();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                zOsx7Pl0E = sFMiYa13.osx7Pl0E(f14);
                androidx.compose.ui.JQAVH jqavhDUI814 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                sFMiYa2.rJCQt16(-357312935);
                zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                objSgXstV4 = sFMiYa2.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp12 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI814, (Function1) objSgXstV4), f1111111), 0.0f, i20, null);
                if (zOsx7Pl0E) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                } else {
                    jqavhELbhX59K = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl111 = jqavhZDWsfFRp12.ivfTYNl(jqavhELbhX59K);
                sFMiYa2.rJCQt16(-357300290);
                zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (zRtsRj) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11113 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl111, (Function1) objSgXstV5);
                if (zOsx7Pl0E) {
                    jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                } else {
                    jqavhZDWsfFRp = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl112 = jqavhEszJ2B0a11113.ivfTYNl(jqavhZDWsfFRp);
                sFMiYa2.rJCQt16(-357290671);
                zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (zMTWLV2) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11114 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl112, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                UvR31Td uvR31TdOZ7qYn11114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp11114 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a11114);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn11114, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11114, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111115, mY3jR3.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f1111113, i20, null), jRjljd6i12, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final float f1111114 = f14;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Lx1jI.rtsRj(f10, f1111114, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 1572864;
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.oyaOvpOs(f13)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i12 |= i15;
        }
        if ((i11 & 256) != 0) {
            if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i16 = 67108864;
                } else {
                    i16 = 33554432;
                }
                i12 |= i16;
            }
            i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
            if (i17 != 0) {
                i12 |= 805306368;
                jqavh2 = jqavh;
            } else {
                jqavh2 = jqavh;
                if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i12 |= i18;
                }
            }
            if ((i12 & 306783379) == 306783378) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                }
                i19 = i12;
                long jUYRSwDm13 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                SFMiYa sFMiYa14 = SFMiYa.eszJ2B0a;
                jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm13, sFMiYa14.aXYSYCVY(f11));
                float fUYRSwDm12 = sFMiYa14.uYRSwDm(f11);
                Pair pairETQUrp12 = eTQUrp(sFMiYaMK94T, 0);
                long jSMxPLer113 = ((ANa7XE) pairETQUrp12.component1()).sMxPLer();
                long jSMxPLer114 = ((ANa7XE) pairETQUrp12.component2()).sMxPLer();
                androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa14.q1ORKN(f11)), jSMxPLer113, fUYRSwDm12), sFMiYaMK94T, 0);
                long jRjljd6i13 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer114, fUYRSwDm12);
                fUTIfLNK0 = sFMiYa14.uTIfLNK0(f11);
                if (str2 != null) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z10) {
                    fQLLw0g = oZ7qYn;
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                float f1111115 = fQLLw0g;
                fxz8mb.LNd998w lNd998w12 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1266628686);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1266626990);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                bcXKTU2 = (BcXKTU) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                float fCoerceAtLeast113 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                float fCoerceAtLeast114 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                float f1111116 = zDWsfFRp;
                float fWsnPLH12 = lNd998w12.wsnPLH(f1111116);
                float f1111117 = ivfTYNl;
                mY3jRZDWsfFRp = sFMiYa14.zDWsfFRp(f11, fCoerceAtLeast113, fCoerceAtLeast114, fWsnPLH12, lNd998w12.wsnPLH(f1111117));
                jqavh4 = jqavh16;
                androidx.compose.ui.JQAVH jqavhZPJpxWz12 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                sFMiYaMK94T.rJCQt16(-1266613262);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11115 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz12, (Function1) objSgXstV3), "autoclick_countdown_cta");
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn11115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11115 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a11115);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11115, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11115, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111116, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11116 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                sFMiYaMK94T.rJCQt16(-357440602);
                if ((i19 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zBsO5Vo13 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                if ((i19 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zBsO5Vo = z13 | zBsO5Vo13 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                Object objSgXstV18 = sFMiYaMK94T.sgXstV();
                if (zBsO5Vo) {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                } else {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a11116, (Function1) obj, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(-357365829);
                if (z11) {
                    androidx.compose.ui.JQAVH jqavhQ1ORKN12 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                    UvR31Td uvR31TdOZ7qYn11116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp11116 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E111117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN12);
                    function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn11116, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp11116, mY3jR3.dUI84());
                    function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E111117, mY3jR3.osx7Pl0E());
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                    sFMiYa2.dUI84();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111118 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                float fQLLw0g13 = fxz8mb.GU39Hcg.qLLw0g(f1111116 + f1111117);
                float f1111118 = eLbhX59K;
                androidx.compose.ui.JQAVH jqavhUTIfLNK11 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E111118, f1111115, f1111118, fQLLw0g13, f1111118);
                UvR31Td uvR31TdOZ7qYn11117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp11117 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E111119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK11);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn11117, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11117, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E111119, mY3jR3.osx7Pl0E());
                if (z10) {
                    numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                } else {
                    numValueOf = null;
                }
                if (z10) {
                    str3 = "autoclick_countdown_fingerprint";
                } else {
                    str3 = null;
                }
                qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                sFMiYa2.dUI84();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                zOsx7Pl0E = sFMiYa14.osx7Pl0E(f14);
                androidx.compose.ui.JQAVH jqavhDUI815 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                sFMiYa2.rJCQt16(-357312935);
                zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                objSgXstV4 = sFMiYa2.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp13 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI815, (Function1) objSgXstV4), f1111116), 0.0f, i20, null);
                if (zOsx7Pl0E) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                } else {
                    jqavhELbhX59K = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl113 = jqavhZDWsfFRp13.ivfTYNl(jqavhELbhX59K);
                sFMiYa2.rJCQt16(-357300290);
                zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (zRtsRj) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11117 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl113, (Function1) objSgXstV5);
                if (zOsx7Pl0E) {
                    jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                } else {
                    jqavhZDWsfFRp = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl114 = jqavhEszJ2B0a11117.ivfTYNl(jqavhZDWsfFRp);
                sFMiYa2.rJCQt16(-357290671);
                zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (zMTWLV2) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11118 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl114, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                UvR31Td uvR31TdOZ7qYn11118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp11118 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a11118);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn11118, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp11118, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E1111110, mY3jR3.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f1111118, i20, null), jRjljd6i13, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
                }
                i19 = i12;
                long jUYRSwDm14 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
                SFMiYa sFMiYa15 = SFMiYa.eszJ2B0a;
                jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm14, sFMiYa15.aXYSYCVY(f11));
                float fUYRSwDm13 = sFMiYa15.uYRSwDm(f11);
                Pair pairETQUrp13 = eTQUrp(sFMiYaMK94T, 0);
                long jSMxPLer115 = ((ANa7XE) pairETQUrp13.component1()).sMxPLer();
                long jSMxPLer116 = ((ANa7XE) pairETQUrp13.component2()).sMxPLer();
                androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa15.q1ORKN(f11)), jSMxPLer115, fUYRSwDm13), sFMiYaMK94T, 0);
                long jRjljd6i14 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer116, fUYRSwDm13);
                fUTIfLNK0 = sFMiYa15.uTIfLNK0(f11);
                if (str2 != null) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                if (z10) {
                    fQLLw0g = oZ7qYn;
                } else {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
                }
                float f1111119 = fQLLw0g;
                fxz8mb.LNd998w lNd998w13 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                sFMiYaMK94T.rJCQt16(-1266628686);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                bcXKTU = (BcXKTU) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1266626990);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                bcXKTU2 = (BcXKTU) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                float fCoerceAtLeast115 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
                float fCoerceAtLeast116 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
                float f11111110 = zDWsfFRp;
                float fWsnPLH13 = lNd998w13.wsnPLH(f11111110);
                float f11111111 = ivfTYNl;
                mY3jRZDWsfFRp = sFMiYa15.zDWsfFRp(f11, fCoerceAtLeast115, fCoerceAtLeast116, fWsnPLH13, lNd998w13.wsnPLH(f11111111));
                jqavh4 = jqavh17;
                androidx.compose.ui.JQAVH jqavhZPJpxWz13 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
                sFMiYaMK94T.rJCQt16(-1266613262);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a11119 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz13, (Function1) objSgXstV3), "autoclick_countdown_cta");
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn11119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11119 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a11119);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11119, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11119, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111111, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a111110 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
                sFMiYaMK94T.rJCQt16(-357440602);
                if ((i19 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean zBsO5Vo14 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
                if ((i19 & 14) == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zBsO5Vo = z13 | zBsO5Vo14 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
                Object objSgXstV19 = sFMiYaMK94T.sgXstV();
                if (zBsO5Vo) {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                } else {
                    bv3FS2 = bv3FS;
                    j10 = jMK94T;
                    i20 = 1;
                    obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                        }
                    };
                    f14 = f11;
                    sFMiYaMK94T.z3luKc(obj);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a111110, (Function1) obj, sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(-357365829);
                if (z11) {
                    androidx.compose.ui.JQAVH jqavhQ1ORKN13 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                    UvR31Td uvR31TdOZ7qYn111110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp111110 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN13);
                    function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn111110, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp111110, mY3jR3.dUI84());
                    function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    } else {
                        sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                        sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E1111112, mY3jR3.osx7Pl0E());
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                    sFMiYa2.dUI84();
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111113 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
                float fQLLw0g14 = fxz8mb.GU39Hcg.qLLw0g(f11111110 + f11111111);
                float f11111112 = eLbhX59K;
                androidx.compose.ui.JQAVH jqavhUTIfLNK12 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E1111113, f1111119, f11111112, fQLLw0g14, f11111112);
                UvR31Td uvR31TdOZ7qYn111111 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp111111 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK12);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn111111, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111111, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1111114, mY3jR3.osx7Pl0E());
                if (z10) {
                    numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
                } else {
                    numValueOf = null;
                }
                if (z10) {
                    str3 = "autoclick_countdown_fingerprint";
                } else {
                    str3 = null;
                }
                qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
                sFMiYa2.dUI84();
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
                zOsx7Pl0E = sFMiYa15.osx7Pl0E(f14);
                androidx.compose.ui.JQAVH jqavhDUI816 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
                sFMiYa2.rJCQt16(-357312935);
                zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
                objSgXstV4 = sFMiYa2.sgXstV();
                if (zMTWLV) {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp14 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI816, (Function1) objSgXstV4), f11111110), 0.0f, i20, null);
                if (zOsx7Pl0E) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
                } else {
                    jqavhELbhX59K = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl115 = jqavhZDWsfFRp14.ivfTYNl(jqavhELbhX59K);
                sFMiYa2.rJCQt16(-357300290);
                zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
                objSgXstV5 = sFMiYa2.sgXstV();
                if (zRtsRj) {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a111111 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl115, (Function1) objSgXstV5);
                if (zOsx7Pl0E) {
                    jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
                } else {
                    jqavhZDWsfFRp = mY3jR4;
                }
                androidx.compose.ui.JQAVH jqavhIvfTYNl116 = jqavhEszJ2B0a111111.ivfTYNl(jqavhZDWsfFRp);
                sFMiYa2.rJCQt16(-357290671);
                zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
                objSgXstV6 = sFMiYa2.sgXstV();
                if (zMTWLV2) {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                } else {
                    objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a111112 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl116, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
                UvR31Td uvR31TdOZ7qYn111112 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                RkdvoZ rkdvoZZDWsfFRp111112 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a111112);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn111112, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111112, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E1111115, mY3jR3.osx7Pl0E());
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f11111112, i20, null), jRjljd6i14, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final float f11111113 = f14;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return Lx1jI.rtsRj(f10, f11111113, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 100663296;
        i17 = i11 & ConstantsKt.MINIMUM_BLOCK_SIZE;
        if (i17 != 0) {
            i12 |= 805306368;
            jqavh2 = jqavh;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i12 |= i18;
            }
        }
        if ((i12 & 306783379) == 306783378) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
            }
            i19 = i12;
            long jUYRSwDm15 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
            jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
            SFMiYa sFMiYa16 = SFMiYa.eszJ2B0a;
            jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm15, sFMiYa16.aXYSYCVY(f11));
            float fUYRSwDm14 = sFMiYa16.uYRSwDm(f11);
            Pair pairETQUrp14 = eTQUrp(sFMiYaMK94T, 0);
            long jSMxPLer117 = ((ANa7XE) pairETQUrp14.component1()).sMxPLer();
            long jSMxPLer118 = ((ANa7XE) pairETQUrp14.component2()).sMxPLer();
            androidx.compose.ui.JQAVH jqavh18 = jqavh3;
            jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa16.q1ORKN(f11)), jSMxPLer117, fUYRSwDm14), sFMiYaMK94T, 0);
            long jRjljd6i15 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer118, fUYRSwDm14);
            fUTIfLNK0 = sFMiYa16.uTIfLNK0(f11);
            if (str2 != null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z10) {
                fQLLw0g = oZ7qYn;
            } else {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
            }
            float f11111114 = fQLLw0g;
            fxz8mb.LNd998w lNd998w14 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
            sFMiYaMK94T.rJCQt16(-1266628686);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bcXKTU = (BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1266626990);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            bcXKTU2 = (BcXKTU) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            float fCoerceAtLeast117 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
            float fCoerceAtLeast118 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
            float f11111115 = zDWsfFRp;
            float fWsnPLH14 = lNd998w14.wsnPLH(f11111115);
            float f11111116 = ivfTYNl;
            mY3jRZDWsfFRp = sFMiYa16.zDWsfFRp(f11, fCoerceAtLeast117, fCoerceAtLeast118, fWsnPLH14, lNd998w14.wsnPLH(f11111116));
            jqavh4 = jqavh18;
            androidx.compose.ui.JQAVH jqavhZPJpxWz14 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
            sFMiYaMK94T.rJCQt16(-1266613262);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a111113 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz14, (Function1) objSgXstV3), "autoclick_countdown_cta");
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn111113 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp111113 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a111113);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn111113, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111113, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E1111116, mY3jR3.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a111114 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
            sFMiYaMK94T.rJCQt16(-357440602);
            if ((i19 & 112) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zBsO5Vo15 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
            if ((i19 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zBsO5Vo = z13 | zBsO5Vo15 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
            Object objSgXstV110 = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo) {
                bv3FS2 = bv3FS;
                j10 = jMK94T;
                i20 = 1;
                obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                    }
                };
                f14 = f11;
                sFMiYaMK94T.z3luKc(obj);
            } else {
                bv3FS2 = bv3FS;
                j10 = jMK94T;
                i20 = 1;
                obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                    }
                };
                f14 = f11;
                sFMiYaMK94T.z3luKc(obj);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a111114, (Function1) obj, sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-357365829);
            if (z11) {
                androidx.compose.ui.JQAVH jqavhQ1ORKN14 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                UvR31Td uvR31TdOZ7qYn111114 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111114 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN14);
                function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn111114, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp111114, mY3jR3.dUI84());
                function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E1111117, mY3jR3.osx7Pl0E());
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                sFMiYa2 = sFMiYaMK94T;
                qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                sFMiYa2.dUI84();
            } else {
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111118 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
            float fQLLw0g15 = fxz8mb.GU39Hcg.qLLw0g(f11111115 + f11111116);
            float f11111117 = eLbhX59K;
            androidx.compose.ui.JQAVH jqavhUTIfLNK13 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E1111118, f11111114, f11111117, fQLLw0g15, f11111117);
            UvR31Td uvR31TdOZ7qYn111115 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            RkdvoZ rkdvoZZDWsfFRp111115 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E1111119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK13);
            function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn111115, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111115, mY3jR3.dUI84());
            function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1111119, mY3jR3.osx7Pl0E());
            if (z10) {
                numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
            } else {
                numValueOf = null;
            }
            if (z10) {
                str3 = "autoclick_countdown_fingerprint";
            } else {
                str3 = null;
            }
            qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
            sFMiYa2.dUI84();
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
            zOsx7Pl0E = sFMiYa16.osx7Pl0E(f14);
            androidx.compose.ui.JQAVH jqavhDUI817 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
            sFMiYa2.rJCQt16(-357312935);
            zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
            objSgXstV4 = sFMiYa2.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV4);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp15 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI817, (Function1) objSgXstV4), f11111115), 0.0f, i20, null);
            if (zOsx7Pl0E) {
                jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
            } else {
                jqavhELbhX59K = mY3jR4;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl117 = jqavhZDWsfFRp15.ivfTYNl(jqavhELbhX59K);
            sFMiYa2.rJCQt16(-357300290);
            zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
            objSgXstV5 = sFMiYa2.sgXstV();
            if (zRtsRj) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a111115 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl117, (Function1) objSgXstV5);
            if (zOsx7Pl0E) {
                jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
            } else {
                jqavhZDWsfFRp = mY3jR4;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl118 = jqavhEszJ2B0a111115.ivfTYNl(jqavhZDWsfFRp);
            sFMiYa2.rJCQt16(-357290671);
            zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
            objSgXstV6 = sFMiYa2.sgXstV();
            if (zMTWLV2) {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV6);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a111116 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl118, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
            UvR31Td uvR31TdOZ7qYn111116 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            RkdvoZ rkdvoZZDWsfFRp111116 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a111116);
            function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn111116, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111116, mY3jR3.dUI84());
            function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11111110, mY3jR3.osx7Pl0E());
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f11111117, i20, null), jRjljd6i15, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1808031242, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.autoclick.GooeyEnterRow (AutoClickCountdownRow.kt:158)");
            }
            i19 = i12;
            long jUYRSwDm16 = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryMedium, sFMiYaMK94T, 0);
            jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0);
            SFMiYa sFMiYa17 = SFMiYa.eszJ2B0a;
            jRjljd6i = IvVqPzQ.rjljd6i(jUYRSwDm, jUYRSwDm16, sFMiYa17.aXYSYCVY(f11));
            float fUYRSwDm15 = sFMiYa17.uYRSwDm(f11);
            Pair pairETQUrp15 = eTQUrp(sFMiYaMK94T, 0);
            long jSMxPLer119 = ((ANa7XE) pairETQUrp15.component1()).sMxPLer();
            long jSMxPLer1110 = ((ANa7XE) pairETQUrp15.component2()).sMxPLer();
            androidx.compose.ui.JQAVH jqavh19 = jqavh3;
            jMK94T = mK94T(IvVqPzQ.rjljd6i(IvVqPzQ.rjljd6i(jRjljd6i, jUYRSwDm, sFMiYa17.q1ORKN(f11)), jSMxPLer119, fUYRSwDm15), sFMiYaMK94T, 0);
            long jRjljd6i16 = IvVqPzQ.rjljd6i(C7hy1o.uYRSwDm(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), jSMxPLer1110, fUYRSwDm15);
            fUTIfLNK0 = sFMiYa17.uTIfLNK0(f11);
            if (str2 != null) {
                z11 = false;
            } else {
                z11 = false;
            }
            if (z10) {
                fQLLw0g = oZ7qYn;
            } else {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(0);
            }
            float f11111118 = fQLLw0g;
            fxz8mb.LNd998w lNd998w15 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
            sFMiYaMK94T.rJCQt16(-1266628686);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            bcXKTU = (BcXKTU) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1266626990);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            bcXKTU2 = (BcXKTU) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            float fCoerceAtLeast119 = RangesKt.coerceAtLeast(oyaOvpOs(bcXKTU), 1.0f);
            float fCoerceAtLeast1110 = RangesKt.coerceAtLeast(bsO5Vo(bcXKTU2), 1.0f);
            float f11111119 = zDWsfFRp;
            float fWsnPLH15 = lNd998w15.wsnPLH(f11111119);
            float f111111110 = ivfTYNl;
            mY3jRZDWsfFRp = sFMiYa17.zDWsfFRp(f11, fCoerceAtLeast119, fCoerceAtLeast1110, fWsnPLH15, lNd998w15.wsnPLH(f111111110));
            jqavh4 = jqavh19;
            androidx.compose.ui.JQAVH jqavhZPJpxWz15 = Wg91SLQ.zPJpxWz(jqavh4, eszJ2B0a, aXYSYCVY);
            sFMiYaMK94T.rJCQt16(-1266613262);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.LNd998w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.uYRSwDm(bcXKTU, bcXKTU2, (NUIvmoc) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a111117 = S9Hj6Bxi.eszJ2B0a(ZnYtB8l.eszJ2B0a(jqavhZPJpxWz15, (Function1) objSgXstV3), "autoclick_countdown_cta");
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn111117 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp111117 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a111117);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn111117, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111117, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11111111, mY3jR3.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a111118 = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "autoclick_countdown_progress");
            sFMiYaMK94T.rJCQt16(-357440602);
            if ((i19 & 112) == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean zBsO5Vo16 = z12 | sFMiYaMK94T.bsO5Vo(jRjljd6i) | sFMiYaMK94T.bsO5Vo(jMK94T);
            if ((i19 & 14) == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            zBsO5Vo = z13 | zBsO5Vo16 | sFMiYaMK94T.bsO5Vo(jUYRSwDm);
            Object objSgXstV111 = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo) {
                bv3FS2 = bv3FS;
                j10 = jMK94T;
                i20 = 1;
                obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                    }
                };
                f14 = f11;
                sFMiYaMK94T.z3luKc(obj);
            } else {
                bv3FS2 = bv3FS;
                j10 = jMK94T;
                i20 = 1;
                obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.N1vNRFSd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.yxejkub(f11, jRjljd6i, f10, j10, jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj2);
                    }
                };
                f14 = f11;
                sFMiYaMK94T.z3luKc(obj);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a111118, (Function1) obj, sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(-357365829);
            if (z11) {
                androidx.compose.ui.JQAVH jqavhQ1ORKN15 = Db8eU7XV.q1ORKN(Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null), 0.0f, eLbhX59K, i20, null);
                UvR31Td uvR31TdOZ7qYn111118 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111118 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN15);
                function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn111118, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp111118, mY3jR3.dUI84());
                function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv()) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                } else {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E11111112, mY3jR3.osx7Pl0E());
                if (str2 == null) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                sFMiYa2 = sFMiYaMK94T;
                qLLw0g(str4, num, null, f13, false, sFMiYa2, ((i19 >> 15) & 112) | 24960 | ((i19 >> 12) & 7168));
                sFMiYa2.dUI84();
            } else {
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111113 = Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, i20, null);
            float fQLLw0g16 = fxz8mb.GU39Hcg.qLLw0g(f11111119 + f111111110);
            float f111111111 = eLbhX59K;
            androidx.compose.ui.JQAVH jqavhUTIfLNK14 = Db8eU7XV.uTIfLNK0(jqavhOsx7Pl0E11111113, f11111118, f111111111, fQLLw0g16, f111111111);
            UvR31Td uvR31TdOZ7qYn111119 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            RkdvoZ rkdvoZZDWsfFRp111119 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK14);
            function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn111119, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp111119, mY3jR3.dUI84());
            function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11111114, mY3jR3.osx7Pl0E());
            if (z10) {
                numValueOf = Integer.valueOf(net.one97.paytm.moneytransfer.NUIvmoc.ic_fingerprint_logo);
            } else {
                numValueOf = null;
            }
            if (z10) {
                str3 = "autoclick_countdown_fingerprint";
            } else {
                str3 = null;
            }
            qLLw0g(str, numValueOf, str3, f12, z10, sFMiYa2, ((i19 >> 6) & 14) | ((i19 >> 3) & 7168) | ((i19 << 3) & 57344));
            sFMiYa2.dUI84();
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop_content_description, sFMiYa2, 0);
            zOsx7Pl0E = sFMiYa17.osx7Pl0E(f14);
            androidx.compose.ui.JQAVH jqavhDUI818 = bv3FS2.dUI84(mY3jR4, mY3jR2.oZ7qYn());
            sFMiYa2.rJCQt16(-357312935);
            zMTWLV = sFMiYa2.mTWLV(mY3jRZDWsfFRp);
            objSgXstV4 = sFMiYa2.sgXstV();
            if (zMTWLV) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV4);
            } else {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.XbU7b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.mTWLV(mY3jRZDWsfFRp, (fxz8mb.LNd998w) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV4);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp16 = Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI818, (Function1) objSgXstV4), f11111119), 0.0f, i20, null);
            if (zOsx7Pl0E) {
                jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(mY3jR4, j10, r11p5ikb.GU39Hcg.eszJ2B0a(50));
            } else {
                jqavhELbhX59K = mY3jR4;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl119 = jqavhZDWsfFRp16.ivfTYNl(jqavhELbhX59K);
            sFMiYa2.rJCQt16(-357300290);
            zRtsRj = sFMiYa2.rtsRj(zOsx7Pl0E) | sFMiYa2.oyaOvpOs(fUTIfLNK0);
            objSgXstV5 = sFMiYa2.sgXstV();
            if (zRtsRj) {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.rJCQt16(zOsx7Pl0E, fUTIfLNK0, (JmDWKvbs) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV5);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a111119 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhIvfTYNl119, (Function1) objSgXstV5);
            if (zOsx7Pl0E) {
                jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(mY3jR4, false, null, null, function0, 7, null);
            } else {
                jqavhZDWsfFRp = mY3jR4;
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl1110 = jqavhEszJ2B0a111119.ivfTYNl(jqavhZDWsfFRp);
            sFMiYa2.rJCQt16(-357290671);
            zMTWLV2 = sFMiYa2.mTWLV(strAXYSYCVY);
            objSgXstV6 = sFMiYa2.sgXstV();
            if (zMTWLV2) {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV6);
            } else {
                objSgXstV6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.GU39Hcg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Lx1jI.jAM6dcNA(strAXYSYCVY, (XR9Xco) obj2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV6);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a1111110 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhIvfTYNl1110, false, (Function1) objSgXstV6, i20, null), "autoclick_countdown_stop");
            UvR31Td uvR31TdOZ7qYn1111110 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            RkdvoZ rkdvoZZDWsfFRp1111110 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11111115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a1111110);
            function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn1111110, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp1111110, mY3jR3.dUI84());
            function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E11111115, mY3jR3.osx7Pl0E());
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_autoclick_stop, sFMiYa2, 0), Db8eU7XV.q1ORKN(mY3jR4, 0.0f, f111111111, i20, null), jRjljd6i16, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa2, 48, 0, 65528);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final float f111111112 = f14;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.autoclick.HicDZW
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return Lx1jI.rtsRj(f10, f111111112, str, z10, f12, str2, num, f13, function0, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final Unit uYRSwDm(BcXKTU bcXKTU, BcXKTU bcXKTU2, NUIvmoc nUIvmoc) {
        n84TFkA9(bcXKTU, NUIvmoc.dUI84(nUIvmoc.zPJpxWz()));
        sMxPLer(bcXKTU2, NUIvmoc.osx7Pl0E(nUIvmoc.zPJpxWz()));
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(float f10, long j10, float f11, long j11, long j12, androidx.compose.ui.graphics.drawscope.XbU7b Canvas) throws Throwable {
        float f12;
        long j13;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float fDUI84 = fu36n3.VVpVRy.dUI84(Canvas.eszJ2B0a());
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a());
        if (fDUI84 <= 0.0f || fRjljd6i <= 0.0f) {
            return Unit.INSTANCE;
        }
        float f13 = fDUI84 / 2.0f;
        SFMiYa sFMiYa = SFMiYa.eszJ2B0a;
        SFMiYa.MY3jR mY3jRZDWsfFRp = sFMiYa.zDWsfFRp(f10, fRjljd6i, fDUI84, Canvas.wsnPLH(zDWsfFRp), Canvas.wsnPLH(ivfTYNl));
        SFMiYa sFMiYa2 = sFMiYa;
        long jEszJ2B0a = fu36n3.AAnYcst.eszJ2B0a(f13, f13);
        FjpcyPCD fjpcyPCDC1pvtY = sFMiYa2.ivfTYNl(f10, fDUI84) ? c1pvtY(mY3jRZDWsfFRp, fDUI84, sFMiYa2.yxejkub(f10, fDUI84)) : VX4rr.eszJ2B0a();
        if (fjpcyPCDC1pvtY.isEmpty()) {
            float fEszJ2B0a = sFMiYa2.ivfTYNl(f10, fDUI84) ? mY3jRZDWsfFRp.eszJ2B0a() : mY3jRZDWsfFRp.aXYSYCVY();
            FjpcyPCD fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
            FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, fu36n3.Bv3FS.zDWsfFRp(0.0f, 0.0f, fEszJ2B0a, fDUI84, jEszJ2B0a), null, 2, null);
            androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(Canvas, fjpcyPCDEszJ2B0a, j10, 0.0f, null, null, 0, 60, null);
            if (f11 > 0.0f) {
                int iAXYSYCVY = LzHtV.eszJ2B0a.aXYSYCVY();
                androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = Canvas.oG3PNj();
                long jEszJ2B0a2 = lNd998wOG3PNj.eszJ2B0a();
                lNd998wOG3PNj.zDWsfFRp().c1pvtY();
                try {
                    lNd998wOG3PNj.dUI84().ivfTYNl(fjpcyPCDEszJ2B0a, iAXYSYCVY);
                    f12 = fDUI84;
                    androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(Canvas, j12, 0L, fu36n3.SFMiYa.eszJ2B0a(fEszJ2B0a * RangesKt.coerceIn(f11, 0.0f, 1.0f), fDUI84), 0.0f, null, null, 0, 122, null);
                    lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                    lNd998wOG3PNj.ivfTYNl(jEszJ2B0a2);
                    sFMiYa2 = sFMiYa2;
                } catch (Throwable th2) {
                    lNd998wOG3PNj.zDWsfFRp().rJCQt16();
                    lNd998wOG3PNj.ivfTYNl(jEszJ2B0a2);
                    throw th2;
                }
            } else {
                f12 = fDUI84;
            }
            if (sFMiYa2.eLbhX59K(f10)) {
                float f14 = f12;
                if (!sFMiYa2.ivfTYNl(f10, f14)) {
                    androidx.compose.ui.graphics.drawscope.XbU7b.bbHLTg0(Canvas, j11, fu36n3.GU39Hcg.eszJ2B0a(mY3jRZDWsfFRp.eLbhX59K(), 0.0f), fu36n3.SFMiYa.eszJ2B0a(mY3jRZDWsfFRp.zDWsfFRp(), f14), jEszJ2B0a, null, 0.0f, null, 0, 240, null);
                }
            }
        } else {
            FjpcyPCD fjpcyPCD = fjpcyPCDC1pvtY;
            androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(Canvas, fjpcyPCD, j10, 0.0f, null, null, 0, 60, null);
            float fCoerceIn = RangesKt.coerceIn((mY3jRZDWsfFRp.aXYSYCVY() + mY3jRZDWsfFRp.eLbhX59K()) / 2.0f, 0.0f, fRjljd6i);
            int iAXYSYCVY2 = LzHtV.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj2 = Canvas.oG3PNj();
            long jEszJ2B0a3 = lNd998wOG3PNj2.eszJ2B0a();
            lNd998wOG3PNj2.zDWsfFRp().c1pvtY();
            try {
                lNd998wOG3PNj2.dUI84().ivfTYNl(fjpcyPCD, iAXYSYCVY2);
                try {
                    j13 = jEszJ2B0a3;
                    try {
                        androidx.compose.ui.graphics.drawscope.XbU7b.rE2D9ww(Canvas, j11, fu36n3.GU39Hcg.eszJ2B0a(fCoerceIn, 0.0f), fu36n3.SFMiYa.eszJ2B0a(RangesKt.coerceAtLeast((mY3jRZDWsfFRp.eLbhX59K() + mY3jRZDWsfFRp.zDWsfFRp()) - fCoerceIn, 0.0f), fDUI84), 0.0f, null, null, 0, 120, null);
                        lNd998wOG3PNj2.zDWsfFRp().rJCQt16();
                        lNd998wOG3PNj2.ivfTYNl(j13);
                    } catch (Throwable th3) {
                        th = th3;
                        lNd998wOG3PNj2.zDWsfFRp().rJCQt16();
                        lNd998wOG3PNj2.ivfTYNl(j13);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    j13 = jEszJ2B0a3;
                }
            } catch (Throwable th5) {
                th = th5;
                j13 = jEszJ2B0a3;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(float f10, boolean z10, Function0 function0, androidx.compose.ui.JQAVH jqavh, String str, Integer num, boolean z11, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rjljd6i(f10, z10, function0, jqavh, str, num, z11, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
