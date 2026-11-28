package net.one97.paytm.passbook.v2.home.ui.component;

import android.content.Context;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.BcXKTU;
import androidx.compose.ui.graphics.DVb0tc;
import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.JmDWKvbs;
import androidx.compose.ui.graphics.WK4bFH;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p537ri.Info;
import p537ri.Instrument;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class YcaGN {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $allowFlip$delegate;
        final /* synthetic */ boolean $coinPresent;
        final /* synthetic */ int $scratchCount;
        final /* synthetic */ FjjWA4N $showScratch$delegate;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(int i10, boolean z10, FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$scratchCount = i10;
            this.$coinPresent = z10;
            this.$allowFlip$delegate = fjjWA4N;
            this.$showScratch$delegate = fjjWA4N2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$scratchCount, this.$coinPresent, this.$allowFlip$delegate, this.$showScratch$delegate, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x003e  */
        /* JADX WARN: Code duplicated, block: B:19:0x004a A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0048 -> B:20:0x004b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r5.label
                r2 = 1
                if (r1 == 0) goto L1b
                if (r1 != r2) goto L13
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.QLaNltKD r1 = (kotlinx.coroutines.QLaNltKD) r1
                kotlin.ResultKt.throwOnFailure(r6)
                goto L4b
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1b:
                kotlin.ResultKt.throwOnFailure(r6)
                java.lang.Object r6 = r5.L$0
                kotlinx.coroutines.QLaNltKD r6 = (kotlinx.coroutines.QLaNltKD) r6
                int r1 = r5.$scratchCount
                if (r1 <= 0) goto L5b
                androidx.compose.runtime.FjjWA4N r1 = r5.$allowFlip$delegate
                boolean r1 = net.one97.paytm.passbook.v2.home.ui.component.YcaGN.dhljW(r1)
                if (r1 == 0) goto L5b
                boolean r1 = r5.$coinPresent
                if (r1 == 0) goto L56
                androidx.compose.runtime.FjjWA4N r1 = r5.$showScratch$delegate
                net.one97.paytm.passbook.v2.home.ui.component.YcaGN.zlPyDfl(r1, r2)
                r1 = r6
            L38:
                boolean r6 = kotlinx.coroutines.YcaGN.rjljd6i(r1)
                if (r6 == 0) goto L5b
                r5.L$0 = r1
                r5.label = r2
                r3 = 5000(0x1388, double:2.4703E-320)
                java.lang.Object r6 = kotlinx.coroutines.VX4rr.aXYSYCVY(r3, r5)
                if (r6 != r0) goto L4b
                return r0
            L4b:
                androidx.compose.runtime.FjjWA4N r6 = r5.$showScratch$delegate
                boolean r3 = net.one97.paytm.passbook.v2.home.ui.component.YcaGN.baBvqf(r6)
                r3 = r3 ^ r2
                net.one97.paytm.passbook.v2.home.ui.component.YcaGN.zlPyDfl(r6, r3)
                goto L38
            L56:
                androidx.compose.runtime.FjjWA4N r6 = r5.$showScratch$delegate
                net.one97.paytm.passbook.v2.home.ui.component.YcaGN.zlPyDfl(r6, r2)
            L5b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.v2.home.ui.component.YcaGN.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function3 {
        public final /* synthetic */ long fdmP9GD;
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ float vo5p9AUA;
        public final /* synthetic */ long xINpNt2d;
        public final /* synthetic */ float zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.animation.core.MY3jR $alphaAnim;
            final /* synthetic */ int $durationMillis;
            final /* synthetic */ androidx.compose.animation.core.MY3jR $progress;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.animation.core.MY3jR mY3jR, int i10, androidx.compose.animation.core.MY3jR mY3jR2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$progress = mY3jR;
                this.$durationMillis = i10;
                this.$alphaAnim = mY3jR2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$progress, this.$durationMillis, this.$alphaAnim, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
            
                if (androidx.compose.animation.core.MY3jR.osx7Pl0E(r6, r7, r8, null, null, r11, 12, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                /*
                    r14 = this;
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r14.label
                    r2 = 0
                    r3 = 0
                    r4 = 1
                    r5 = 2
                    if (r1 == 0) goto L21
                    if (r1 == r4) goto L1c
                    if (r1 != r5) goto L14
                    kotlin.ResultKt.throwOnFailure(r15)
                    goto L64
                L14:
                    java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r15.<init>(r0)
                    throw r15
                L1c:
                    kotlin.ResultKt.throwOnFailure(r15)
                    r11 = r14
                    goto L45
                L21:
                    kotlin.ResultKt.throwOnFailure(r15)
                    androidx.compose.animation.core.MY3jR r6 = r14.$progress
                    r15 = 1065353216(0x3f800000, float:1.0)
                    java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r15)
                    int r15 = r14.$durationMillis
                    androidx.compose.animation.core.ItX6BnZf r1 = androidx.compose.animation.core.ZKBAd.ivfTYNl()
                    androidx.compose.animation.core.AjKBk r8 = androidx.compose.animation.core.JQAVH.uYRSwDm(r15, r3, r1, r5, r2)
                    r14.label = r4
                    r9 = 0
                    r10 = 0
                    r12 = 12
                    r13 = 0
                    r11 = r14
                    java.lang.Object r15 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r6, r7, r8, r9, r10, r11, r12, r13)
                    if (r15 != r0) goto L45
                    goto L63
                L45:
                    androidx.compose.animation.core.MY3jR r6 = r11.$alphaAnim
                    r15 = 0
                    java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r15)
                    r15 = 300(0x12c, float:4.2E-43)
                    androidx.compose.animation.core.ItX6BnZf r1 = androidx.compose.animation.core.ZKBAd.ivfTYNl()
                    androidx.compose.animation.core.AjKBk r8 = androidx.compose.animation.core.JQAVH.uYRSwDm(r15, r3, r1, r5, r2)
                    r11.label = r5
                    r9 = 0
                    r10 = 0
                    r12 = 12
                    r13 = 0
                    java.lang.Object r15 = androidx.compose.animation.core.MY3jR.osx7Pl0E(r6, r7, r8, r9, r10, r11, r12, r13)
                    if (r15 != r0) goto L64
                L63:
                    return r0
                L64:
                    kotlin.Unit r15 = kotlin.Unit.INSTANCE
                    return r15
                */
                throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.v2.home.ui.component.YcaGN.GU39Hcg.MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public GU39Hcg(int i10, float f10, float f11, float f12, long j10, long j11) {
            this.njNibPNp = i10;
            this.vo5p9AUA = f10;
            this.gmzPK = f11;
            this.zYD7SXW6 = f12;
            this.xINpNt2d = j10;
            this.fdmP9GD = j11;
        }

        public static final Unit ivfTYNl(float f10, float f11, androidx.compose.animation.core.MY3jR mY3jR, long j10, long j11, FjpcyPCD fjpcyPCD, androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI, androidx.compose.animation.core.MY3jR mY3jR2, WK4bFH wK4bFH, fu36n3.HicDZW hicDZW, androidx.compose.ui.graphics.drawscope.RFQ3AA8 onDrawWithContent) {
            Intrinsics.checkNotNullParameter(onDrawWithContent, "$this$onDrawWithContent");
            onDrawWithContent.rD35B();
            if (f10 <= 0.0f || f11 <= 0.0f) {
                return Unit.INSTANCE;
            }
            float fCoerceIn = RangesKt.coerceIn(((Number) mY3jR.uYRSwDm()).floatValue(), 0.0f, 1.0f);
            long jUTIfLNK0 = ANa7XE.uTIfLNK0(j10, ANa7XE.mTWLV(j10) * fCoerceIn, 0.0f, 0.0f, 0.0f, 14, null);
            ANa7XE.uTIfLNK0(j11, ANa7XE.mTWLV(j11) * fCoerceIn, 0.0f, 0.0f, 0.0f, 14, null);
            androidx.compose.ui.graphics.drawscope.XbU7b.kOOHmYh(onDrawWithContent, fjpcyPCD, jUTIfLNK0, 0.0f, lx1jI, null, 0, 52, null);
            float fCoerceIn2 = RangesKt.coerceIn(((Number) mY3jR2.uYRSwDm()).floatValue(), 0.0f, 1.0f) * f10;
            float f12 = fCoerceIn2 + f11;
            FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
            if (f12 <= f10) {
                WK4bFH.aXYSYCVY(wK4bFH, fCoerceIn2, f12, fjpcyPCDEszJ2B0a, false, 8, null);
            } else {
                WK4bFH.aXYSYCVY(wK4bFH, fCoerceIn2, f10, fjpcyPCDEszJ2B0a, false, 8, null);
                WK4bFH.aXYSYCVY(wK4bFH, 0.0f, f12 - f10, fjpcyPCDEszJ2B0a, false, 8, null);
            }
            BcXKTU.MY3jR mY3jR3 = BcXKTU.Companion;
            ANa7XE.MY3jR mY3jR4 = ANa7XE.aXYSYCVY;
            androidx.compose.ui.graphics.drawscope.XbU7b.pv6OM(onDrawWithContent, fjpcyPCDEszJ2B0a, mY3jR3.q1ORKN(CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(mY3jR4.dUI84()), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4294928820L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4288423856L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4288423856L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4294928820L)), ANa7XE.rjljd6i(mY3jR4.dUI84()), ANa7XE.rjljd6i(mY3jR4.dUI84())}), hicDZW.dUI84()), fCoerceIn, lx1jI, null, 0, 48, null);
            return Unit.INSTANCE;
        }

        public static final androidx.compose.ui.draw.Bv3FS zDWsfFRp(float f10, float f11, float f12, final androidx.compose.animation.core.MY3jR mY3jR, final long j10, final long j11, final androidx.compose.animation.core.MY3jR mY3jR2, androidx.compose.ui.draw.W7Cnq5 drawWithCache) {
            Intrinsics.checkNotNullParameter(drawWithCache, "$this$drawWithCache");
            final androidx.compose.ui.graphics.drawscope.Lx1jI lx1jI = new androidx.compose.ui.graphics.drawscope.Lx1jI(drawWithCache.wsnPLH(f10), 0.0f, DVb0tc.eszJ2B0a.aXYSYCVY(), 0, null, 26, null);
            float fOsx7Pl0E = lx1jI.osx7Pl0E() / 2.0f;
            final fu36n3.HicDZW hicDZW = new fu36n3.HicDZW(fOsx7Pl0E, fOsx7Pl0E, fu36n3.VVpVRy.rjljd6i(drawWithCache.eszJ2B0a()) - fOsx7Pl0E, fu36n3.VVpVRy.dUI84(drawWithCache.eszJ2B0a()) - fOsx7Pl0E);
            fu36n3.Lx1jI lx1jIIvfTYNl = fu36n3.Bv3FS.ivfTYNl(hicDZW, fu36n3.AAnYcst.aXYSYCVY(drawWithCache.wsnPLH(f11), 0.0f, 2, null));
            final FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
            FjpcyPCD.qLLw0g(fjpcyPCDEszJ2B0a, lx1jIIvfTYNl, null, 2, null);
            final WK4bFH wK4bFHEszJ2B0a = androidx.compose.ui.graphics.AL02fFI.eszJ2B0a();
            wK4bFHEszJ2B0a.eLbhX59K(fjpcyPCDEszJ2B0a, false);
            final float length = wK4bFHEszJ2B0a.getLength();
            final float f13 = length * f12;
            return drawWithCache.jAM6dcNA(new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.BgOcqi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return YcaGN.GU39Hcg.ivfTYNl(length, f13, mY3jR, j10, j11, fjpcyPCDEszJ2B0a, lx1jI, mY3jR2, wK4bFHEszJ2B0a, hicDZW, (androidx.compose.ui.graphics.drawscope.RFQ3AA8) obj);
                }
            });
        }

        public final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH composed, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            sFMiYa.rJCQt16(561202343);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(561202343, i10, -1, "net.one97.paytm.passbook.v2.home.ui.component.animatedOvalBorder.<anonymous> (PBTopWidget.kt:375)");
            }
            sFMiYa.rJCQt16(-988908035);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.animation.core.AAnYcst.aXYSYCVY(0.0f, 0.0f, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            final androidx.compose.animation.core.MY3jR mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-988906499);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.animation.core.AAnYcst.aXYSYCVY(1.0f, 0.0f, 2, null);
                sFMiYa.z3luKc(objSgXstV2);
            }
            final androidx.compose.animation.core.MY3jR mY3jR3 = (androidx.compose.animation.core.MY3jR) objSgXstV2;
            sFMiYa.uYRSwDm();
            Unit unit = Unit.INSTANCE;
            sFMiYa.rJCQt16(-988904419);
            boolean zANB31q = sFMiYa.aNB31q(mY3jR2) | sFMiYa.n84TFkA9(this.njNibPNp) | sFMiYa.aNB31q(mY3jR3);
            int i11 = this.njNibPNp;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new MY3jR(mY3jR2, i11, mY3jR3, null);
                sFMiYa.z3luKc(objSgXstV3);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV3, sFMiYa, 6);
            sFMiYa.rJCQt16(-988888962);
            boolean zOyaOvpOs = sFMiYa.oyaOvpOs(this.vo5p9AUA) | sFMiYa.oyaOvpOs(this.gmzPK) | sFMiYa.oyaOvpOs(this.zYD7SXW6) | sFMiYa.aNB31q(mY3jR3) | sFMiYa.bsO5Vo(this.xINpNt2d) | sFMiYa.bsO5Vo(this.fdmP9GD) | sFMiYa.aNB31q(mY3jR2);
            final float f10 = this.vo5p9AUA;
            final float f11 = this.gmzPK;
            final float f12 = this.zYD7SXW6;
            final long j10 = this.xINpNt2d;
            final long j11 = this.fdmP9GD;
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zOyaOvpOs || objSgXstV4 == mY3jR.eszJ2B0a()) {
                Object obj = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return YcaGN.GU39Hcg.zDWsfFRp(f10, f11, f12, mY3jR3, j10, j11, mY3jR2, (androidx.compose.ui.draw.W7Cnq5) obj2);
                    }
                };
                sFMiYa.z3luKc(obj);
                objSgXstV4 = obj;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.draw.Lx1jI.eLbhX59K(composed, (Function1) objSgXstV4);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhELbhX59K;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return eLbhX59K((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function2 {
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ p658vi.RFQ3AA8 njNibPNp;
        public final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy vo5p9AUA;
        public final /* synthetic */ Context zYD7SXW6;

        public LNd998w(p658vi.RFQ3AA8 rfq3aa8, androidx.compose.foundation.interaction.VVpVRy vVpVRy, String str, Context context) {
            this.njNibPNp = rfq3aa8;
            this.vo5p9AUA = vVpVRy;
            this.gmzPK = str;
            this.zYD7SXW6 = context;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2114201897, i10, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBTopWidget.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PBTopWidget.kt:175)");
            }
            YcaGN.bsO5Vo(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, sFMiYa, 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ FjjWA4N $allowFlip$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$allowFlip$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$allowFlip$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (!YcaGN.jdF33N(this.$allowFlip$delegate)) {
                    this.label = 1;
                    if (kotlinx.coroutines.VX4rr.aXYSYCVY(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            YcaGN.gA0EO(this.$allowFlip$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function2 {
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public N1vNRFSd(int i10, String str, Function0 function0) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = function0;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(20267216, i10, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBTopWidget.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PBTopWidget.kt:179)");
            }
            if (this.njNibPNp > 0) {
                sFMiYa.rJCQt16(-1852283366);
                YcaGN.jNLC3lHE(this.njNibPNp, this.vo5p9AUA, this.gmzPK, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-1852175703);
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYa.dUI84();
                sFMiYa.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ p658vi.RFQ3AA8 $instrumentWithTab;
        final /* synthetic */ String $layoutType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, p658vi.RFQ3AA8 rfq3aa8, String str, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$instrumentWithTab = rfq3aa8;
            this.$layoutType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$context, this.$instrumentWithTab, this.$layoutType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Instrument instrumentOsx7Pl0E;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            p658vi.RFQ3AA8 rfq3aa8 = this.$instrumentWithTab;
            net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(context, "passbook_viewed", CollectionsKt.arrayListOf((rfq3aa8 == null || (instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E()) == null) ? null : instrumentOsx7Pl0E.getCardType(), null, null, null, this.$layoutType));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements androidx.compose.runtime.UvR31Td {
        public final /* synthetic */ Function0 eszJ2B0a;

        public W7Cnq5(Function0 function0) {
            this.eszJ2B0a = function0;
        }

        @Override // androidx.compose.runtime.UvR31Td
        public void dispose() {
            p687wi.MY3jR.eszJ2B0a.zDWsfFRp(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function4 {
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ Context vskcqLTQ;
        public final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy xINpNt2d;
        public final /* synthetic */ p658vi.RFQ3AA8 zYD7SXW6;

        public XbU7b(int i10, String str, Function0 function0, p658vi.RFQ3AA8 rfq3aa8, androidx.compose.foundation.interaction.VVpVRy vVpVRy, String str2, Context context) {
            this.njNibPNp = i10;
            this.vo5p9AUA = str;
            this.gmzPK = function0;
            this.zYD7SXW6 = rfq3aa8;
            this.xINpNt2d = vVpVRy;
            this.fdmP9GD = str2;
            this.vskcqLTQ = context;
        }

        public final void eszJ2B0a(androidx.compose.animation.LNd998w AnimatedContent, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1197870658, i10, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBTopWidget.<anonymous>.<anonymous>.<anonymous> (PBTopWidget.kt:220)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = Wg91SLQ.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
            int i11 = this.njNibPNp;
            String str = this.vo5p9AUA;
            Function0 function0 = this.gmzPK;
            p658vi.RFQ3AA8 rfq3aa8 = this.zYD7SXW6;
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.xINpNt2d;
            String str2 = this.fdmP9GD;
            Context context = this.vskcqLTQ;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (z10) {
                sFMiYa.rJCQt16(-1850264398);
                YcaGN.jNLC3lHE(i11, str, function0, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(-1850148117);
                YcaGN.bsO5Vo(rfq3aa8, vVpVRy, str2, context, sFMiYa, 48);
                sFMiYa.uYRSwDm();
            }
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            eszJ2B0a((androidx.compose.animation.LNd998w) obj, ((Boolean) obj2).booleanValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit aNB31q(CuakH3s9.MY3jR layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        return Unit.INSTANCE;
    }

    public static final Unit akPTh9t(androidx.compose.ui.layout.Jg4Z0Io9 coords) {
        Intrinsics.checkNotNullParameter(coords, "coords");
        fu36n3.HicDZW hicDZWELbhX59K = androidx.compose.ui.layout.XR9Xco.eLbhX59K(coords);
        p687wi.MY3jR.eszJ2B0a.ivfTYNl(fu36n3.W7Cnq5.uTIfLNK0(hicDZWELbhX59K.dUI84()), fu36n3.W7Cnq5.uYRSwDm(hicDZWELbhX59K.dUI84()));
        return Unit.INSTANCE;
    }

    public static final void bsO5Vo(final p658vi.RFQ3AA8 rfq3aa8, final androidx.compose.foundation.interaction.VVpVRy vVpVRy, final String str, final Context context, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Info info;
        String logoUrl;
        Instrument instrumentOsx7Pl0E;
        Info info2;
        Instrument instrumentOsx7Pl0E2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1379672310);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(rfq3aa8) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(vVpVRy) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(context) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1379672310, i11, -1, "net.one97.paytm.passbook.v2.home.ui.component.DefaultView (PBTopWidget.kt:247)");
            }
            String title = (rfq3aa8 == null || (instrumentOsx7Pl0E2 = rfq3aa8.osx7Pl0E()) == null) ? null : instrumentOsx7Pl0E2.getTitle();
            String str2 = "";
            if (title == null) {
                title = "";
            }
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_open_offer, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1682830399);
            final String strELbhX59K = !StringsKt.isBlank(title) ? yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.a11y_account_card_simple, new Object[]{title}, sFMiYaMK94T, 0) : strAXYSYCVY;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1682843295);
            boolean zANB31q = sFMiYaMK94T.aNB31q(context) | ((i11 & 14) == 4) | ((i11 & 896) == 256);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RkdvoZ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return YcaGN.sMxPLer(context, rfq3aa8, str);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(mY3jR, vVpVRy, null, false, strAXYSYCVY, null, (Function0) objSgXstV, 20, null);
            sFMiYaMK94T.rJCQt16(1682851962);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strELbhX59K);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.IMpOqqn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.c1pvtY(strELbhX59K, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV2, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            String text = (rfq3aa8 == null || (instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E()) == null || (info2 = instrumentOsx7Pl0E.getInfo()) == null) ? null : info2.getText();
            sFMiYaMK94T.rJCQt16(2088690153);
            if (text == null) {
                sFMiYa2 = sFMiYaMK94T;
            } else {
                Instrument instrumentOsx7Pl0E3 = rfq3aa8.osx7Pl0E();
                String logoUrl2 = instrumentOsx7Pl0E3 != null ? instrumentOsx7Pl0E3.getLogoUrl() : null;
                if (logoUrl2 == null || logoUrl2.length() == 0) {
                    sFMiYaMK94T.rJCQt16(1426478478);
                    i12 = 0;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_18dp, sFMiYaMK94T, 0));
                    sFMiYaMK94T.rJCQt16(1431496510);
                    Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AliKj1I
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return YcaGN.mK94T((androidx.compose.ui.layout.Jg4Z0Io9) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.layout.AL02fFI.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV3), sFMiYaMK94T, 0);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(1425621855);
                    com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA2 = Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_18dp, sFMiYaMK94T, 0));
                    sFMiYaMK94T.rJCQt16(1431466846);
                    Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.PGzD6265
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return YcaGN.eImdmIyv((androidx.compose.ui.layout.Jg4Z0Io9) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.layout.AL02fFI.eszJ2B0a(jqavhJAM6dcNA2, (Function1) objSgXstV4), "net.one97.paytm:id/top-cashback-logo");
                    androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
                    Instrument instrumentOsx7Pl0E4 = rfq3aa8.osx7Pl0E();
                    if (instrumentOsx7Pl0E4 != null && (logoUrl = instrumentOsx7Pl0E4.getLogoUrl()) != null) {
                        str2 = logoUrl;
                    }
                    hicDZW.oZ7qYn(str2, null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), jqavhEszJ2B0a, null, null, null, lx1jIIvfTYNl, 0.0f, null, null, sFMiYaMK94T, 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                    sFMiYaMK94T = sFMiYaMK94T;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                    sFMiYaMK94T.uYRSwDm();
                    i12 = 0;
                }
                Instrument instrumentOsx7Pl0E5 = rfq3aa8.osx7Pl0E();
                String text2 = (instrumentOsx7Pl0E5 == null || (info = instrumentOsx7Pl0E5.getInfo()) == null) ? null : info.getText();
                sFMiYaMK94T.rJCQt16(2088740673);
                if (text2 == null) {
                    sFMiYa2 = sFMiYaMK94T;
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(text2, rfq3aa8.oZ7qYn(), sFMiYaMK94T, i12), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, i12), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa2, 0, 0, 65530);
                    Unit unit = Unit.INSTANCE;
                }
                sFMiYa2.uYRSwDm();
                Unit unit2 = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.ItX6BnZf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return YcaGN.eTQUrp(rfq3aa8, vVpVRy, str, context, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void bzHsCEa(FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final Unit c1pvtY(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.runtime.UvR31Td ceTXybVl(final FjjWA4N fjjWA4N, final FjjWA4N fjjWA4N2, androidx.compose.runtime.O0DWnU DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        Function0 function0 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.component.LksRT6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return YcaGN.d3penA(fjjWA4N, fjjWA4N2);
            }
        };
        p687wi.MY3jR.eszJ2B0a.eszJ2B0a(function0);
        return new W7Cnq5(function0);
    }

    public static final float cn2fu(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(424855311);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(424855311, i11, -1, "net.one97.paytm.passbook.v2.home.ui.component.toDp (PBTopWidget.kt:237)");
        }
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(i10 / ((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())).getResources().getDisplayMetrics().density);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return fQLLw0g;
    }

    public static final Unit d3penA(FjjWA4N fjjWA4N, FjjWA4N fjjWA4N2) {
        gA0EO(fjjWA4N, true);
        egsKh(fjjWA4N2, true);
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv(androidx.compose.ui.layout.Jg4Z0Io9 coords) {
        Intrinsics.checkNotNullParameter(coords, "coords");
        fu36n3.HicDZW hicDZWELbhX59K = androidx.compose.ui.layout.XR9Xco.eLbhX59K(coords);
        p687wi.MY3jR.eszJ2B0a.ivfTYNl(fu36n3.W7Cnq5.uTIfLNK0(hicDZWELbhX59K.dUI84()), fu36n3.W7Cnq5.uYRSwDm(hicDZWELbhX59K.dUI84()));
        return Unit.INSTANCE;
    }

    public static final Unit eTQUrp(p658vi.RFQ3AA8 rfq3aa8, androidx.compose.foundation.interaction.VVpVRy vVpVRy, String str, Context context, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        bsO5Vo(rfq3aa8, vVpVRy, str, context, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void egsKh(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit f4bPf(QwG7ExJ qwG7ExJ, JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.eLbhX59K(fk0tr(qwG7ExJ));
        return Unit.INSTANCE;
    }

    public static final Unit fIz14cTt(JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.rJCQt16(false);
        return Unit.INSTANCE;
    }

    public static final float fk0tr(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final void gA0EO(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final int gOqrBax(FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }

    public static final androidx.compose.ui.JQAVH gbFHS2(androidx.compose.ui.JQAVH jqavh, long j10, long j11, float f10, float f11, int i10, float f12) {
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new GU39Hcg(i10, f10, f11, f12, j10, j11), 1, null);
    }

    public static final Unit hOK23P5(p658vi.RFQ3AA8 rfq3aa8, String str, p716xi.RFQ3AA8 rfq3aa9, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        nyeBEo(rfq3aa8, str, rfq3aa9, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void jNLC3lHE(final int i10, final String str, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1709757546);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        if ((i12 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1709757546, i12, -1, "net.one97.paytm.passbook.v2.home.ui.component.ScratchView (PBTopWidget.kt:324)");
            }
            sFMiYaMK94T.rJCQt16(-1822944572);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_view_scratch_cards, sFMiYaMK94T, 0);
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1822932907);
            boolean z10 = (i12 & 896) == 256;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.component.O0DWnU
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return YcaGN.kOOHmYh(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.SFMiYa.aXYSYCVY(mY3jR2, vVpVRy, null, false, strAXYSYCVY, null, (Function0) objSgXstV2, 20, null);
            sFMiYaMK94T.rJCQt16(-1822931291);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.QLaNltKD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.wZvYQ(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhAXYSYCVY, false, (Function1) objSgXstV3, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR2, yse280u.XbU7b.eszJ2B0a(Kc.LNd998w.dimen_18dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(-396445624);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.akPTh9t((androidx.compose.ui.layout.Jg4Z0Io9) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            hicDZW.oZ7qYn(str, null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_merchant_logo, sFMiYaMK94T, 0), androidx.compose.ui.layout.AL02fFI.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV4), null, null, null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, null, sFMiYaMK94T, ((i12 >> 3) & 14) | 100663296, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(net.one97.paytm.passbook.v2.util.JQAVH.dUI84(String.valueOf(i10), p506qh.AAnYcst.NUMBER, sFMiYaMK94T, 48), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa2, 0, 0, 65530);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return YcaGN.oqgjooY(i10, str, function0, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean jdF33N(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit kOOHmYh(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(androidx.compose.ui.layout.Jg4Z0Io9 coords) {
        Intrinsics.checkNotNullParameter(coords, "coords");
        fu36n3.HicDZW hicDZWELbhX59K = androidx.compose.ui.layout.XR9Xco.eLbhX59K(coords);
        p687wi.MY3jR.eszJ2B0a.ivfTYNl(fu36n3.W7Cnq5.uTIfLNK0(hicDZWELbhX59K.dUI84()), fu36n3.W7Cnq5.uYRSwDm(hicDZWELbhX59K.dUI84()));
        return Unit.INSTANCE;
    }

    public static final Unit myMyVU(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:106:0x0223  */
    /* JADX WARN: Code duplicated, block: B:110:0x022d  */
    /* JADX WARN: Code duplicated, block: B:113:0x025e  */
    /* JADX WARN: Code duplicated, block: B:116:0x027f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0281  */
    /* JADX WARN: Code duplicated, block: B:120:0x0289  */
    /* JADX WARN: Code duplicated, block: B:121:0x028c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0296  */
    /* JADX WARN: Code duplicated, block: B:126:0x029c  */
    /* JADX WARN: Code duplicated, block: B:129:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:135:0x0329  */
    /* JADX WARN: Code duplicated, block: B:138:0x038f  */
    /* JADX WARN: Code duplicated, block: B:141:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:144:0x03df  */
    /* JADX WARN: Code duplicated, block: B:145:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:148:0x0402  */
    /* JADX WARN: Code duplicated, block: B:150:0x0410  */
    /* JADX WARN: Code duplicated, block: B:153:0x0430  */
    /* JADX WARN: Code duplicated, block: B:155:0x0434  */
    /* JADX WARN: Code duplicated, block: B:157:0x0438  */
    /* JADX WARN: Code duplicated, block: B:158:0x043a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0453  */
    /* JADX WARN: Code duplicated, block: B:162:0x0455  */
    /* JADX WARN: Code duplicated, block: B:165:0x045d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0471  */
    /* JADX WARN: Code duplicated, block: B:172:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:176:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:179:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:180:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:183:0x0506  */
    /* JADX WARN: Code duplicated, block: B:185:0x0514  */
    /* JADX WARN: Code duplicated, block: B:188:0x0531 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x0544  */
    /* JADX WARN: Code duplicated, block: B:195:0x0569  */
    /* JADX WARN: Code duplicated, block: B:198:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:202:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:72:0x010e  */
    /* JADX WARN: Code duplicated, block: B:75:0x012e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0150  */
    /* JADX WARN: Code duplicated, block: B:81:0x0162  */
    /* JADX WARN: Code duplicated, block: B:84:0x016d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0170  */
    /* JADX WARN: Code duplicated, block: B:90:0x0179  */
    /* JADX WARN: Code duplicated, block: B:93:0x017e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0188  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final void nyeBEo(final p658vi.RFQ3AA8 rfq3aa8, final String layoutType, final p716xi.RFQ3AA8 rfq3aa9, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function0 function1;
        Function0 function2;
        Context context;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy;
        int iELbhX59K;
        String strZDWsfFRp;
        Object objSgXstV2;
        FjjWA4N fjjWA4N;
        Object objSgXstV3;
        FjjWA4N fjjWA4N2;
        Object objSgXstV4;
        final FjjWA4N fjjWA4N3;
        String logoUrl;
        boolean z10;
        boolean z11;
        float f10;
        final String str;
        final QwG7ExJ qwG7ExJZDWsfFRp;
        Object objSgXstV5;
        final FjjWA4N fjjWA4N4;
        Object objSgXstV6;
        boolean zN84TFkA9;
        Object objSgXstV7;
        Object objSgXstV8;
        int i13;
        boolean z12;
        int i14;
        boolean z13;
        boolean z14;
        Object objSgXstV9;
        androidx.compose.ui.JQAVH jqavhSupclA;
        boolean zMTWLV;
        Object objSgXstV10;
        androidx.compose.ui.JQAVH jqavh;
        int i15;
        final Function0 function3;
        Object objSgXstV11;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        Object objSgXstV12;
        ?? r10;
        boolean z19;
        androidx.compose.ui.JQAVH jqavh2;
        final FjjWA4N fjjWA4N5;
        final Context context2;
        final androidx.compose.foundation.interaction.VVpVRy vVpVRy2;
        int i16;
        Function0 function4;
        androidx.compose.ui.JQAVH jqavhSMxPLer;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        boolean z20;
        Object objSgXstV13;
        Object objSgXstV14;
        final Function0 function5;
        Instrument instrumentOsx7Pl0E;
        Object objSgXstV15;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(934456975);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(rfq3aa8) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(layoutType) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(rfq3aa9) ? 256 : 128;
        }
        int i17 = i11 & 8;
        if (i17 == 0) {
            if ((i10 & 3072) == 0) {
                function1 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function1) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    sFMiYaMK94T.rJCQt16(-802611641);
                    objSgXstV15 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV15 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV15 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.component.Jg4Z0Io9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return YcaGN.wtGiK9b();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV15);
                    }
                    function2 = (Function0) objSgXstV15;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(934456975, i12, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBTopWidget (PBTopWidget.kt:71)");
                }
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                sFMiYaMK94T.rJCQt16(-802609204);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                if (rfq3aa9 != null) {
                    iELbhX59K = rfq3aa9.eLbhX59K();
                } else {
                    iELbhX59K = 0;
                }
                if (rfq3aa9 != null || (strZDWsfFRp = rfq3aa9.zDWsfFRp()) == null) {
                    strZDWsfFRp = "";
                }
                sFMiYaMK94T.rJCQt16(-802603449);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-802601693);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-802599289);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                if (rfq3aa8 != null || (instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E()) == null) {
                    logoUrl = null;
                } else {
                    logoUrl = instrumentOsx7Pl0E.getLogoUrl();
                }
                if (logoUrl != null || logoUrl.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = !z10;
                if (iELbhX59K > 0 || !z10 || jdF33N(fjjWA4N3)) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                str = strZDWsfFRp;
                qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, "pb_top_fade", null, sFMiYaMK94T, 3072, 20);
                sFMiYaMK94T.rJCQt16(-802583769);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                    objSgXstV5 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                fjjWA4N4 = (FjjWA4N) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Integer numValueOf = Integer.valueOf(iELbhX59K);
                sFMiYaMK94T.rJCQt16(-802579034);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                    objSgXstV6 = new MY3jR(fjjWA4N3, null);
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf, (Function2) objSgXstV6, sFMiYaMK94T, 0);
                Integer numValueOf2 = Integer.valueOf(iELbhX59K);
                Boolean boolValueOf = Boolean.valueOf(jdF33N(fjjWA4N3));
                Boolean boolValueOf2 = Boolean.valueOf(z11);
                sFMiYaMK94T.rJCQt16(-802571032);
                zN84TFkA9 = sFMiYaMK94T.n84TFkA9(iELbhX59K) | sFMiYaMK94T.rtsRj(z11);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                    objSgXstV7 = new AAnYcst(iELbhX59K, z11, fjjWA4N3, fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.ivfTYNl(numValueOf2, boolValueOf, boolValueOf2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                Unit unit = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-802553883);
                objSgXstV8 = sFMiYaMK94T.sgXstV();
                if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                    objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.EY5bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return YcaGN.ceTXybVl(fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV8);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.eLbhX59K(unit, (Function1) objSgXstV8, sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(-802544388);
                boolean zANB31q = sFMiYaMK94T.aNB31q(context);
                i13 = i12 & 14;
                if (i13 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z21 = zANB31q | z12;
                i14 = i12 & 112;
                if (i14 == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = z21 | z13;
                objSgXstV9 = sFMiYaMK94T.sgXstV();
                if (z14 || objSgXstV9 == mY3jR.eszJ2B0a()) {
                    objSgXstV9 = new RFQ3AA8(context, rfq3aa8, layoutType, null);
                    sFMiYaMK94T.z3luKc(objSgXstV9);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(rfq3aa8, (Function2) objSgXstV9, sFMiYaMK94T, i13);
                jqavhSupclA = androidx.compose.ui.JQAVH.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-802533607);
                zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp);
                objSgXstV10 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV10 == mY3jR.eszJ2B0a()) {
                    objSgXstV10 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AfGFIA
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return YcaGN.f4bPf(qwG7ExJZDWsfFRp, (JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV10);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhSupclA, (Function1) objSgXstV10), fxz8mb.GU39Hcg.qLLw0g(32));
                sFMiYaMK94T.rJCQt16(-802530494);
                if (z3luKc(fjjWA4N4)) {
                    i15 = 16;
                    jqavhSupclA = supclA(jqavhSupclA, ANa7XE.uTIfLNK0(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderPrimaryStrong, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(1), fxz8mb.GU39Hcg.qLLw0g(16), 0, 0.0f, 48, null);
                    jqavh = jqavhSupclA;
                } else {
                    jqavh = jqavhSupclA;
                    i15 = 16;
                }
                sFMiYaMK94T.uYRSwDm();
                function3 = function2;
                float f11 = i15;
                androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhRjljd6i.ivfTYNl(jqavhSupclA), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), ANa7XE.uTIfLNK0(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 2, null);
                sFMiYaMK94T.rJCQt16(-802502652);
                objSgXstV11 = sFMiYaMK94T.sgXstV();
                if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                    objSgXstV11 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RNKsLmd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return YcaGN.myMyVU((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV11);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV11, 1, null), "net.one97.paytm:id/top-cashback-container");
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1507603133);
                if (i13 == 4) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (i14 == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zANB31q2 = z16 | z15 | sFMiYaMK94T.aNB31q(context) | sFMiYaMK94T.n84TFkA9(iELbhX59K) | sFMiYaMK94T.mTWLV(str);
                if ((i12 & 7168) == 2048) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                z18 = zANB31q2 | z17;
                objSgXstV12 = sFMiYaMK94T.sgXstV();
                if (!z18 || objSgXstV12 == mY3jR.eszJ2B0a()) {
                    r10 = 1;
                    z19 = false;
                    jqavh2 = null;
                    final int i18 = iELbhX59K;
                    fjjWA4N5 = fjjWA4N2;
                    context2 = context;
                    vVpVRy2 = vVpVRy;
                    Function2 function6 = new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.I1KGSb0S
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return YcaGN.ydGaB1bU(rfq3aa8, vVpVRy2, layoutType, context2, i18, str, function3, fjjWA4N5, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                        }
                    };
                    i16 = i18;
                    function4 = function3;
                    sFMiYaMK94T.z3luKc(function6);
                    objSgXstV12 = function6;
                } else {
                    i16 = iELbhX59K;
                    vVpVRy2 = vVpVRy;
                    fjjWA4N5 = fjjWA4N2;
                    r10 = 1;
                    z19 = false;
                    jqavh2 = null;
                    context2 = context;
                    function4 = function3;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.layout.BcXKTU.eszJ2B0a(jqavh2, (Function2) objSgXstV12, sFMiYaMK94T, z19 ? 1 : 0, r10);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = Wg91SLQ.zDWsfFRp(jqavh, 0.0f, r10, jqavh2);
                sFMiYaMK94T.rJCQt16(1507634563);
                if (gOqrBax(fjjWA4N5) > 0) {
                    jqavhSMxPLer = Wg91SLQ.sMxPLer(jqavh, cn2fu(gOqrBax(fjjWA4N5), sFMiYaMK94T, z19 ? 1 : 0));
                } else {
                    jqavhSMxPLer = jqavh;
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhZDWsfFRp.ivfTYNl(jqavhSMxPLer);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), z19);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, z19 ? 1 : 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                z20 = z19;
                z20 = z19;
                if (sgXstV(fjjWA4N) && i16 > 0) {
                    z20 = r10;
                }
                sFMiYaMK94T.rJCQt16(-54809101);
                objSgXstV13 = sFMiYaMK94T.sgXstV();
                if (objSgXstV13 == mY3jR.eszJ2B0a()) {
                    objSgXstV13 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.UjGBKKw
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return YcaGN.fIz14cTt((JmDWKvbs) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV13);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavh, (Function1) objSgXstV13);
                Boolean boolValueOf3 = Boolean.valueOf(z20);
                sFMiYaMK94T.rJCQt16(-54834248);
                objSgXstV14 = sFMiYaMK94T.sgXstV();
                if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                    objSgXstV14 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.QChIE25g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return YcaGN.sVizei((androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV14);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.AAnYcst.aXYSYCVY(boolValueOf3, jqavhEszJ2B0a2, (Function1) objSgXstV14, null, "pb_top_flip", null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1197870658, r10, new XbU7b(i16, str, function4, rfq3aa8, vVpVRy2, layoutType, context2), sFMiYaMK94T, 54), sFMiYaMK94T, 1597872, 40);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function4;
            } else {
                sFMiYaMK94T.qLLw0g();
                function5 = function1;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.UvR31Td
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return YcaGN.hOK23P5(rfq3aa8, layoutType, rfq3aa9, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        function1 = function0;
        if ((i12 & 1171) == 1170) {
            if (i17 != 0) {
                sFMiYaMK94T.rJCQt16(-802611641);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV15 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.component.Jg4Z0Io9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return YcaGN.wtGiK9b();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                function2 = (Function0) objSgXstV15;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(934456975, i12, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBTopWidget (PBTopWidget.kt:71)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(-802609204);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            if (rfq3aa9 != null) {
                iELbhX59K = rfq3aa9.eLbhX59K();
            } else {
                iELbhX59K = 0;
            }
            if (rfq3aa9 != null) {
                strZDWsfFRp = "";
            } else {
                strZDWsfFRp = "";
            }
            sFMiYaMK94T.rJCQt16(-802603449);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-802601693);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-802599289);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            fjjWA4N3 = (FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            if (rfq3aa8 != null) {
                logoUrl = null;
            } else {
                logoUrl = null;
            }
            if (logoUrl != null) {
                z10 = true;
            } else {
                z10 = true;
            }
            z11 = !z10;
            if (iELbhX59K > 0) {
                f10 = 1.0f;
            } else {
                f10 = 1.0f;
            }
            str = strZDWsfFRp;
            qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, "pb_top_fade", null, sFMiYaMK94T, 3072, 20);
            sFMiYaMK94T.rJCQt16(-802583769);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            fjjWA4N4 = (FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            Integer numValueOf3 = Integer.valueOf(iELbhX59K);
            sFMiYaMK94T.rJCQt16(-802579034);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = new MY3jR(fjjWA4N3, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf3, (Function2) objSgXstV6, sFMiYaMK94T, 0);
            Integer numValueOf4 = Integer.valueOf(iELbhX59K);
            Boolean boolValueOf4 = Boolean.valueOf(jdF33N(fjjWA4N3));
            Boolean boolValueOf5 = Boolean.valueOf(z11);
            sFMiYaMK94T.rJCQt16(-802571032);
            zN84TFkA9 = sFMiYaMK94T.n84TFkA9(iELbhX59K) | sFMiYaMK94T.rtsRj(z11);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zN84TFkA9) {
                objSgXstV7 = new AAnYcst(iELbhX59K, z11, fjjWA4N3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new AAnYcst(iELbhX59K, z11, fjjWA4N3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.ivfTYNl(numValueOf4, boolValueOf4, boolValueOf5, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            Unit unit2 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-802553883);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.EY5bX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.ceTXybVl(fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(unit2, (Function1) objSgXstV8, sFMiYaMK94T, 54);
            sFMiYaMK94T.rJCQt16(-802544388);
            boolean zANB31q3 = sFMiYaMK94T.aNB31q(context);
            i13 = i12 & 14;
            if (i13 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z22 = zANB31q3 | z12;
            i14 = i12 & 112;
            if (i14 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z22 | z13;
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV9 = new RFQ3AA8(context, rfq3aa8, layoutType, null);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            } else {
                objSgXstV9 = new RFQ3AA8(context, rfq3aa8, layoutType, null);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(rfq3aa8, (Function2) objSgXstV9, sFMiYaMK94T, i13);
            jqavhSupclA = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-802533607);
            zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp);
            objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AfGFIA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.f4bPf(qwG7ExJZDWsfFRp, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV10);
            } else {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AfGFIA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.f4bPf(qwG7ExJZDWsfFRp, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV10);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhRjljd6i2 = Wg91SLQ.rjljd6i(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhSupclA, (Function1) objSgXstV10), fxz8mb.GU39Hcg.qLLw0g(32));
            sFMiYaMK94T.rJCQt16(-802530494);
            if (z3luKc(fjjWA4N4)) {
                i15 = 16;
                jqavhSupclA = supclA(jqavhSupclA, ANa7XE.uTIfLNK0(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderPrimaryStrong, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(1), fxz8mb.GU39Hcg.qLLw0g(16), 0, 0.0f, 48, null);
                jqavh = jqavhSupclA;
            } else {
                jqavh = jqavhSupclA;
                i15 = 16;
            }
            sFMiYaMK94T.uYRSwDm();
            function3 = function2;
            float f12 = i15;
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhRjljd6i2.ivfTYNl(jqavhSupclA), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), ANa7XE.uTIfLNK0(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 2, null);
            sFMiYaMK94T.rJCQt16(-802502652);
            objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                objSgXstV11 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RNKsLmd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.myMyVU((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV11, 1, null), "net.one97.paytm:id/top-cashback-container");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR4.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1507603133);
            if (i13 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (i14 == 32) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zANB31q4 = z16 | z15 | sFMiYaMK94T.aNB31q(context) | sFMiYaMK94T.n84TFkA9(iELbhX59K) | sFMiYaMK94T.mTWLV(str);
            if ((i12 & 7168) == 2048) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = zANB31q4 | z17;
            objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (z18) {
                r10 = 1;
                z19 = false;
                jqavh2 = null;
                final int i19 = iELbhX59K;
                fjjWA4N5 = fjjWA4N2;
                context2 = context;
                vVpVRy2 = vVpVRy;
                Function2 function7 = new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return YcaGN.ydGaB1bU(rfq3aa8, vVpVRy2, layoutType, context2, i19, str, function3, fjjWA4N5, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                i16 = i19;
                function4 = function3;
                sFMiYaMK94T.z3luKc(function7);
                objSgXstV12 = function7;
            } else {
                r10 = 1;
                z19 = false;
                jqavh2 = null;
                final int i110 = iELbhX59K;
                fjjWA4N5 = fjjWA4N2;
                context2 = context;
                vVpVRy2 = vVpVRy;
                Function2 function8 = new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return YcaGN.ydGaB1bU(rfq3aa8, vVpVRy2, layoutType, context2, i110, str, function3, fjjWA4N5, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                i16 = i110;
                function4 = function3;
                sFMiYaMK94T.z3luKc(function8);
                objSgXstV12 = function8;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.layout.BcXKTU.eszJ2B0a(jqavh2, (Function2) objSgXstV12, sFMiYaMK94T, z19 ? 1 : 0, r10);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = Wg91SLQ.zDWsfFRp(jqavh, 0.0f, r10, jqavh2);
            sFMiYaMK94T.rJCQt16(1507634563);
            if (gOqrBax(fjjWA4N5) > 0) {
                jqavhSMxPLer = Wg91SLQ.sMxPLer(jqavh, cn2fu(gOqrBax(fjjWA4N5), sFMiYaMK94T, z19 ? 1 : 0));
            } else {
                jqavhSMxPLer = jqavh;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = jqavhZDWsfFRp2.ivfTYNl(jqavhSMxPLer);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.ivfTYNl(), z19);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, z19 ? 1 : 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl2);
            function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            z20 = z19;
            z20 = z19;
            if (sgXstV(fjjWA4N)) {
                z20 = r10;
            }
            sFMiYaMK94T.rJCQt16(-54809101);
            objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (objSgXstV13 == mY3jR.eszJ2B0a()) {
                objSgXstV13 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.UjGBKKw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.fIz14cTt((JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV13);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavh, (Function1) objSgXstV13);
            Boolean boolValueOf6 = Boolean.valueOf(z20);
            sFMiYaMK94T.rJCQt16(-54834248);
            objSgXstV14 = sFMiYaMK94T.sgXstV();
            if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                objSgXstV14 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.QChIE25g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.sVizei((androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV14);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.AAnYcst.aXYSYCVY(boolValueOf6, jqavhEszJ2B0a4, (Function1) objSgXstV14, null, "pb_top_flip", null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1197870658, r10, new XbU7b(i16, str, function4, rfq3aa8, vVpVRy2, layoutType, context2), sFMiYaMK94T, 54), sFMiYaMK94T, 1597872, 40);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function5 = function4;
        } else {
            if (i17 != 0) {
                sFMiYaMK94T.rJCQt16(-802611641);
                objSgXstV15 = sFMiYaMK94T.sgXstV();
                if (objSgXstV15 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV15 = new Function0() { // from class: net.one97.paytm.passbook.v2.home.ui.component.Jg4Z0Io9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return YcaGN.wtGiK9b();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV15);
                }
                function2 = (Function0) objSgXstV15;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(934456975, i12, -1, "net.one97.paytm.passbook.v2.home.ui.component.PBTopWidget (PBTopWidget.kt:71)");
            }
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            sFMiYaMK94T.rJCQt16(-802609204);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            if (rfq3aa9 != null) {
                iELbhX59K = rfq3aa9.eLbhX59K();
            } else {
                iELbhX59K = 0;
            }
            if (rfq3aa9 != null) {
                strZDWsfFRp = "";
            } else {
                strZDWsfFRp = "";
            }
            sFMiYaMK94T.rJCQt16(-802603449);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-802601693);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = AWBQ0Hz.ivfTYNl(0, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-802599289);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            fjjWA4N3 = (FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            if (rfq3aa8 != null) {
                logoUrl = null;
            } else {
                logoUrl = null;
            }
            if (logoUrl != null) {
                z10 = true;
            } else {
                z10 = true;
            }
            z11 = !z10;
            if (iELbhX59K > 0) {
                f10 = 1.0f;
            } else {
                f10 = 1.0f;
            }
            str = strZDWsfFRp;
            qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, androidx.compose.animation.core.JQAVH.uYRSwDm(1000, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, "pb_top_fade", null, sFMiYaMK94T, 3072, 20);
            sFMiYaMK94T.rJCQt16(-802583769);
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            fjjWA4N4 = (FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            Integer numValueOf5 = Integer.valueOf(iELbhX59K);
            sFMiYaMK94T.rJCQt16(-802579034);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = new MY3jR(fjjWA4N3, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(numValueOf5, (Function2) objSgXstV6, sFMiYaMK94T, 0);
            Integer numValueOf6 = Integer.valueOf(iELbhX59K);
            Boolean boolValueOf7 = Boolean.valueOf(jdF33N(fjjWA4N3));
            Boolean boolValueOf8 = Boolean.valueOf(z11);
            sFMiYaMK94T.rJCQt16(-802571032);
            zN84TFkA9 = sFMiYaMK94T.n84TFkA9(iELbhX59K) | sFMiYaMK94T.rtsRj(z11);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zN84TFkA9) {
                objSgXstV7 = new AAnYcst(iELbhX59K, z11, fjjWA4N3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new AAnYcst(iELbhX59K, z11, fjjWA4N3, fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.ivfTYNl(numValueOf6, boolValueOf7, boolValueOf8, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            Unit unit3 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-802553883);
            objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR.eszJ2B0a()) {
                objSgXstV8 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.EY5bX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.ceTXybVl(fjjWA4N3, fjjWA4N4, (androidx.compose.runtime.O0DWnU) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(unit3, (Function1) objSgXstV8, sFMiYaMK94T, 54);
            sFMiYaMK94T.rJCQt16(-802544388);
            boolean zANB31q5 = sFMiYaMK94T.aNB31q(context);
            i13 = i12 & 14;
            if (i13 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z23 = zANB31q5 | z12;
            i14 = i12 & 112;
            if (i14 == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 = z23 | z13;
            objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (z14) {
                objSgXstV9 = new RFQ3AA8(context, rfq3aa8, layoutType, null);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            } else {
                objSgXstV9 = new RFQ3AA8(context, rfq3aa8, layoutType, null);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(rfq3aa8, (Function2) objSgXstV9, sFMiYaMK94T, i13);
            jqavhSupclA = androidx.compose.ui.JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-802533607);
            zMTWLV = sFMiYaMK94T.mTWLV(qwG7ExJZDWsfFRp);
            objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AfGFIA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.f4bPf(qwG7ExJZDWsfFRp, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV10);
            } else {
                objSgXstV10 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.AfGFIA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.f4bPf(qwG7ExJZDWsfFRp, (JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV10);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhRjljd6i3 = Wg91SLQ.rjljd6i(androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhSupclA, (Function1) objSgXstV10), fxz8mb.GU39Hcg.qLLw0g(32));
            sFMiYaMK94T.rJCQt16(-802530494);
            if (z3luKc(fjjWA4N4)) {
                i15 = 16;
                jqavhSupclA = supclA(jqavhSupclA, ANa7XE.uTIfLNK0(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderPrimaryStrong, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(1), fxz8mb.GU39Hcg.qLLw0g(16), 0, 0.0f, 48, null);
                jqavh = jqavhSupclA;
            } else {
                jqavh = jqavhSupclA;
                i15 = 16;
            }
            sFMiYaMK94T.uYRSwDm();
            function3 = function2;
            float f13 = i15;
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhRjljd6i3.ivfTYNl(jqavhSupclA), fxz8mb.GU39Hcg.qLLw0g(1), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.borderNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), ANa7XE.uTIfLNK0(net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 2, null);
            sFMiYaMK94T.rJCQt16(-802502652);
            objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (objSgXstV11 == mY3jR.eszJ2B0a()) {
                objSgXstV11 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.RNKsLmd
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.myMyVU((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN3, false, (Function1) objSgXstV11, 1, null), "net.one97.paytm:id/top-cashback-container");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR6.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1507603133);
            if (i13 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            if (i14 == 32) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean zANB31q6 = z16 | z15 | sFMiYaMK94T.aNB31q(context) | sFMiYaMK94T.n84TFkA9(iELbhX59K) | sFMiYaMK94T.mTWLV(str);
            if ((i12 & 7168) == 2048) {
                z17 = true;
            } else {
                z17 = false;
            }
            z18 = zANB31q6 | z17;
            objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (z18) {
                r10 = 1;
                z19 = false;
                jqavh2 = null;
                final int i111 = iELbhX59K;
                fjjWA4N5 = fjjWA4N2;
                context2 = context;
                vVpVRy2 = vVpVRy;
                Function2 function9 = new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return YcaGN.ydGaB1bU(rfq3aa8, vVpVRy2, layoutType, context2, i111, str, function3, fjjWA4N5, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                i16 = i111;
                function4 = function3;
                sFMiYaMK94T.z3luKc(function9);
                objSgXstV12 = function9;
            } else {
                r10 = 1;
                z19 = false;
                jqavh2 = null;
                final int i112 = iELbhX59K;
                fjjWA4N5 = fjjWA4N2;
                context2 = context;
                vVpVRy2 = vVpVRy;
                Function2 function10 = new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return YcaGN.ydGaB1bU(rfq3aa8, vVpVRy2, layoutType, context2, i112, str, function3, fjjWA4N5, (androidx.compose.ui.layout.Wg91SLQ) obj, (fxz8mb.AAnYcst) obj2);
                    }
                };
                i16 = i112;
                function4 = function3;
                sFMiYaMK94T.z3luKc(function10);
                objSgXstV12 = function10;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.layout.BcXKTU.eszJ2B0a(jqavh2, (Function2) objSgXstV12, sFMiYaMK94T, z19 ? 1 : 0, r10);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = Wg91SLQ.zDWsfFRp(jqavh, 0.0f, r10, jqavh2);
            sFMiYaMK94T.rJCQt16(1507634563);
            if (gOqrBax(fjjWA4N5) > 0) {
                jqavhSMxPLer = Wg91SLQ.sMxPLer(jqavh, cn2fu(gOqrBax(fjjWA4N5), sFMiYaMK94T, z19 ? 1 : 0));
            } else {
                jqavhSMxPLer = jqavh;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhIvfTYNl3 = jqavhZDWsfFRp3.ivfTYNl(jqavhSMxPLer);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR6.ivfTYNl(), z19);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, z19 ? 1 : 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl3);
            function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            z20 = z19;
            z20 = z19;
            if (sgXstV(fjjWA4N)) {
                z20 = r10;
            }
            sFMiYaMK94T.rJCQt16(-54809101);
            objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (objSgXstV13 == mY3jR.eszJ2B0a()) {
                objSgXstV13 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.UjGBKKw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.fIz14cTt((JmDWKvbs) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV13);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavh, (Function1) objSgXstV13);
            Boolean boolValueOf9 = Boolean.valueOf(z20);
            sFMiYaMK94T.rJCQt16(-54834248);
            objSgXstV14 = sFMiYaMK94T.sgXstV();
            if (objSgXstV14 == mY3jR.eszJ2B0a()) {
                objSgXstV14 = new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.QChIE25g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return YcaGN.sVizei((androidx.compose.animation.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV14);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.AAnYcst.aXYSYCVY(boolValueOf9, jqavhEszJ2B0a6, (Function1) objSgXstV14, null, "pb_top_flip", null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1197870658, r10, new XbU7b(i16, str, function4, rfq3aa8, vVpVRy2, layoutType, context2), sFMiYaMK94T, 54), sFMiYaMK94T, 1597872, 40);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function5 = function4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.v2.home.ui.component.UvR31Td
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return YcaGN.hOK23P5(rfq3aa8, layoutType, rfq3aa9, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oqgjooY(int i10, String str, Function0 function0, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jNLC3lHE(i10, str, function0, sFMiYa, FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final int rrOpSI(int i10) {
        return (-i10) / 2;
    }

    public static final Unit sMxPLer(Context context, p658vi.RFQ3AA8 rfq3aa8, String str) {
        Instrument instrumentOsx7Pl0E;
        Instrument instrumentOsx7Pl0E2;
        Info info;
        String cardType = null;
        String deeplink = (rfq3aa8 == null || (instrumentOsx7Pl0E2 = rfq3aa8.osx7Pl0E()) == null || (info = instrumentOsx7Pl0E2.getInfo()) == null) ? null : info.getDeeplink();
        if (rfq3aa8 != null && (instrumentOsx7Pl0E = rfq3aa8.osx7Pl0E()) != null) {
            cardType = instrumentOsx7Pl0E.getCardType();
        }
        net.one97.paytm.passbook.v2.util.JQAVH.qLLw0g(context, deeplink, cardType, p497q7.SFMiYa.KEY_SEATS_INFO, str);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.animation.NUIvmoc sVizei(androidx.compose.animation.XbU7b AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return AnimatedContent.eLbhX59K(androidx.compose.animation.AAnYcst.ivfTYNl(androidx.compose.animation.Jg4Z0Io9.gA0EO(androidx.compose.animation.core.JQAVH.uYRSwDm(480, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(YcaGN.m7KrVcu(((Integer) obj).intValue()));
            }
        }).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS, 0, null, 6, null), 0.0f, 2, null)).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rtsRj(androidx.compose.animation.core.JQAVH.uYRSwDm(480, 0, null, 6, null), 0.92f, 0L, 4, null)), androidx.compose.animation.Jg4Z0Io9.d3penA(androidx.compose.animation.core.JQAVH.uYRSwDm(420, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(YcaGN.rrOpSI(((Integer) obj).intValue()));
            }
        }).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(200, 0, null, 6, null), 0.0f, 2, null))), androidx.compose.animation.AAnYcst.zDWsfFRp(false, null, 2, null));
    }

    public static final boolean sgXstV(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH supclA(androidx.compose.ui.JQAVH jqavh, long j10, long j11, float f10, float f11, int i10, float f12, int i11, Object obj) {
        return gbFHS2(jqavh, j10, j11, f10, f11, (i11 & 16) != 0 ? 1200 : i10, (i11 & 32) != 0 ? 0.22f : f12);
    }

    public static final Unit wZvYQ(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit wtGiK9b() {
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.layout.O0DWnU ydGaB1bU(p658vi.RFQ3AA8 rfq3aa8, androidx.compose.foundation.interaction.VVpVRy vVpVRy, String str, Context context, int i10, String str2, Function0 function0, FjjWA4N fjjWA4N, androidx.compose.ui.layout.Wg91SLQ SubcomposeLayout, fxz8mb.AAnYcst aAnYcst) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(SubcomposeLayout, "$this$SubcomposeLayout");
        List listTV9jQB5 = SubcomposeLayout.tV9jQB5("default", androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-2114201897, true, new LNd998w(rfq3aa8, vVpVRy, str, context)));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTV9jQB5, 10));
        Iterator it2 = listTV9jQB5.iterator();
        while (it2.hasNext()) {
            arrayList.add(((androidx.compose.ui.layout.QChIE25g) it2.next()).pIeOLUO0(aAnYcst.jAM6dcNA()));
        }
        List listTV9jQB6 = SubcomposeLayout.tV9jQB5("scratch", androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(20267216, true, new N1vNRFSd(i10, str2, function0)));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTV9jQB6, 10));
        Iterator it3 = listTV9jQB6.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((androidx.compose.ui.layout.QChIE25g) it3.next()).pIeOLUO0(aAnYcst.jAM6dcNA()));
        }
        Iterator it4 = arrayList.iterator();
        Integer numValueOf2 = null;
        if (it4.hasNext()) {
            numValueOf = Integer.valueOf(((CuakH3s9) it4.next()).yeAakhkZ());
            while (it4.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((CuakH3s9) it4.next()).yeAakhkZ());
                if (numValueOf.compareTo(numValueOf3) < 0) {
                    numValueOf = numValueOf3;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        Iterator it5 = arrayList2.iterator();
        if (it5.hasNext()) {
            numValueOf2 = Integer.valueOf(((CuakH3s9) it5.next()).yeAakhkZ());
            while (it5.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(((CuakH3s9) it5.next()).yeAakhkZ());
                if (numValueOf2.compareTo(numValueOf4) < 0) {
                    numValueOf2 = numValueOf4;
                }
            }
        }
        bzHsCEa(fjjWA4N, Math.max(iIntValue, numValueOf2 != null ? numValueOf2.intValue() : 0));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(SubcomposeLayout, 0, 0, null, new Function1() { // from class: net.one97.paytm.passbook.v2.home.ui.component.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return YcaGN.aNB31q((CuakH3s9.MY3jR) obj);
            }
        }, 4, null);
    }

    public static final void yiLiUsMh(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final boolean z3luKc(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final int m7KrVcu(int i10) {
        return i10;
    }
}
