package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final CuakH3s9 eszJ2B0a = JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
    public static final CuakH3s9 aXYSYCVY = JQAVH.q1ORKN(0.0f, 0.0f, fxz8mb.GU39Hcg.oZ7qYn(GJpNs6.eszJ2B0a(fxz8mb.GU39Hcg.vo5p9AUA)), 3, null);
    public static final CuakH3s9 eLbhX59K = JQAVH.q1ORKN(0.0f, 0.0f, fu36n3.VVpVRy.eLbhX59K(GJpNs6.zDWsfFRp(fu36n3.VVpVRy.aXYSYCVY)), 3, null);
    public static final CuakH3s9 zDWsfFRp = JQAVH.q1ORKN(0.0f, 0.0f, fu36n3.W7Cnq5.zDWsfFRp(GJpNs6.eLbhX59K(fu36n3.W7Cnq5.aXYSYCVY)), 3, null);
    public static final CuakH3s9 ivfTYNl = JQAVH.q1ORKN(0.0f, 0.0f, GJpNs6.dUI84(fu36n3.HicDZW.ivfTYNl), 3, null);
    public static final CuakH3s9 osx7Pl0E = JQAVH.q1ORKN(0.0f, 0.0f, Integer.valueOf(GJpNs6.aXYSYCVY(IntCompanionObject.INSTANCE)), 3, null);
    public static final CuakH3s9 dUI84 = JQAVH.q1ORKN(0.0f, 0.0f, fxz8mb.SFMiYa.aXYSYCVY(GJpNs6.ivfTYNl(fxz8mb.SFMiYa.aXYSYCVY)), 3, null);
    public static final CuakH3s9 oZ7qYn = JQAVH.q1ORKN(0.0f, 0.0f, fxz8mb.NUIvmoc.aXYSYCVY(GJpNs6.osx7Pl0E(fxz8mb.NUIvmoc.aXYSYCVY)), 3, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ QwG7ExJ $animSpec$delegate;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $animatable;
        final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $channel;
        final /* synthetic */ QwG7ExJ $listener$delegate;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ QwG7ExJ $animSpec$delegate;
            final /* synthetic */ androidx.compose.animation.core.MY3jR $animatable;
            final /* synthetic */ QwG7ExJ $listener$delegate;
            final /* synthetic */ Object $newTarget;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Object obj, androidx.compose.animation.core.MY3jR mY3jR, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$newTarget = obj;
                this.$animatable = mY3jR;
                this.$animSpec$delegate = qwG7ExJ;
                this.$listener$delegate = qwG7ExJ2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.$newTarget, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                MY3jR mY3jR;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!Intrinsics.areEqual(this.$newTarget, this.$animatable.q1ORKN())) {
                        androidx.compose.animation.core.MY3jR mY3jR2 = this.$animatable;
                        Object obj2 = this.$newTarget;
                        HicDZW hicDZWOZ7qYn = RFQ3AA8.oZ7qYn(this.$animSpec$delegate);
                        this.label = 1;
                        mY3jR = this;
                        if (androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jR2, obj2, hicDZWOZ7qYn, null, null, mY3jR, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                mY3jR = this;
                Function1 function1DUI84 = RFQ3AA8.dUI84(mY3jR.$listener$delegate);
                if (function1DUI84 != null) {
                    function1DUI84.invoke(mY3jR.$animatable.uYRSwDm());
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, androidx.compose.animation.core.MY3jR mY3jR, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$channel = w7Cnq5;
            this.$animatable = mY3jR;
            this.$animSpec$delegate = qwG7ExJ;
            this.$listener$delegate = qwG7ExJ2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$channel, this.$animatable, this.$animSpec$delegate, this.$listener$delegate, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0039 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0042  */
        /* JADX WARN: Code duplicated, block: B:16:0x0052  */
        /* JADX WARN: Code duplicated, block: B:17:0x0054  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0037 -> B:12:0x003a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0039
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r11.L$1
                kotlinx.coroutines.channels.HicDZW r1 = (kotlinx.coroutines.channels.HicDZW) r1
                java.lang.Object r3 = r11.L$0
                kotlinx.coroutines.QLaNltKD r3 = (kotlinx.coroutines.QLaNltKD) r3
                kotlin.ResultKt.throwOnFailure(r12)
                goto L3a
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                kotlinx.coroutines.QLaNltKD r12 = (kotlinx.coroutines.QLaNltKD) r12
                kotlinx.coroutines.channels.W7Cnq5 r1 = r11.$channel
                kotlinx.coroutines.channels.HicDZW r1 = r1.iterator()
                r3 = r12
            L2d:
                r11.L$0 = r3
                r11.L$1 = r1
                r11.label = r2
                java.lang.Object r12 = r1.eszJ2B0a(r11)
                if (r12 != r0) goto L3a
                return r0
            L3a:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto L6a
                java.lang.Object r12 = r1.next()
                kotlinx.coroutines.channels.W7Cnq5 r4 = r11.$channel
                java.lang.Object r4 = r4.mTWLV()
                java.lang.Object r4 = kotlinx.coroutines.channels.Lx1jI.osx7Pl0E(r4)
                if (r4 != 0) goto L54
                r6 = r12
                goto L55
            L54:
                r6 = r4
            L55:
                androidx.compose.animation.core.RFQ3AA8$AAnYcst$MY3jR r5 = new androidx.compose.animation.core.RFQ3AA8$AAnYcst$MY3jR
                androidx.compose.animation.core.MY3jR r7 = r11.$animatable
                androidx.compose.runtime.QwG7ExJ r8 = r11.$animSpec$delegate
                androidx.compose.runtime.QwG7ExJ r9 = r11.$listener$delegate
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r7 = 3
                r8 = 0
                r4 = 0
                r6 = r5
                r5 = 0
                kotlinx.coroutines.HicDZW.zDWsfFRp(r3, r4, r5, r6, r7, r8)
                goto L2d
            L6a:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.RFQ3AA8.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        final /* synthetic */ kotlinx.coroutines.channels.W7Cnq5 $channel;
        final /* synthetic */ Object $targetValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(kotlinx.coroutines.channels.W7Cnq5 w7Cnq5, Object obj) {
            super(0);
            this.$channel = w7Cnq5;
            this.$targetValue = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m51invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m51invoke() {
            this.$channel.eLbhX59K(this.$targetValue);
        }
    }

    public static final Function1 dUI84(QwG7ExJ qwG7ExJ) {
        return (Function1) qwG7ExJ.getValue();
    }

    public static final QwG7ExJ eLbhX59K(float f10, HicDZW hicDZW, String str, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            hicDZW = aXYSYCVY;
        }
        HicDZW hicDZW2 = hicDZW;
        if ((i11 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1 function2 = function1;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1407150062, i10, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:113)");
        }
        int i12 = i10 << 6;
        QwG7ExJ qwG7ExJOsx7Pl0E = osx7Pl0E(fxz8mb.GU39Hcg.oZ7qYn(f10), FjjWA4N.ivfTYNl(fxz8mb.GU39Hcg.vo5p9AUA), hicDZW2, null, str2, function2, sFMiYa, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & 458752), 8);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJOsx7Pl0E;
    }

    public static final QwG7ExJ ivfTYNl(long j10, HicDZW hicDZW, String str, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            hicDZW = zDWsfFRp;
        }
        HicDZW hicDZW2 = hicDZW;
        if ((i11 & 4) != 0) {
            str = "OffsetAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            function1 = null;
        }
        Function1 function2 = function1;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(357896800, i10, -1, "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:194)");
        }
        int i12 = i10 << 6;
        QwG7ExJ qwG7ExJOsx7Pl0E = osx7Pl0E(fu36n3.W7Cnq5.zDWsfFRp(j10), FjjWA4N.aXYSYCVY(fu36n3.W7Cnq5.aXYSYCVY), hicDZW2, null, str2, function2, sFMiYa, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & 458752), 8);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJOsx7Pl0E;
    }

    public static final HicDZW oZ7qYn(QwG7ExJ qwG7ExJ) {
        return (HicDZW) qwG7ExJ.getValue();
    }

    public static final QwG7ExJ osx7Pl0E(Object obj, Wg91SLQ wg91SLQ, HicDZW hicDZW, Object obj2, String str, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        HicDZW hicDZWQLLw0g;
        kotlinx.coroutines.channels.W7Cnq5 w7Cnq5;
        if ((i11 & 4) != 0) {
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            hicDZWQLLw0g = (CuakH3s9) objSgXstV;
        } else {
            hicDZWQLLw0g = hicDZW;
        }
        Object obj3 = (i11 & 8) != 0 ? null : obj2;
        String str2 = (i11 & 16) != 0 ? "ValueAnimation" : str;
        Function1 function2 = (i11 & 32) != 0 ? null : function1;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1994373980, i10, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:397)");
        }
        Object objSgXstV2 = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
            objSgXstV2 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
            objSgXstV3 = new androidx.compose.animation.core.MY3jR(obj, wg91SLQ, obj3, str2);
            sFMiYa.z3luKc(objSgXstV3);
        }
        androidx.compose.animation.core.MY3jR mY3jR2 = (androidx.compose.animation.core.MY3jR) objSgXstV3;
        QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function2, sFMiYa, (i10 >> 15) & 14);
        if (obj3 != null && (hicDZWQLLw0g instanceof CuakH3s9)) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) hicDZWQLLw0g;
            if (!Intrinsics.areEqual(cuakH3s9.oZ7qYn(), obj3)) {
                hicDZWQLLw0g = JQAVH.qLLw0g(cuakH3s9.osx7Pl0E(), cuakH3s9.dUI84(), obj3);
            }
        }
        QwG7ExJ qwG7ExJJAM6dcNA2 = SvaBAkIt.jAM6dcNA(hicDZWQLLw0g, sFMiYa, 0);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
            objSgXstV4 = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(-1, null, null, 6, null);
            sFMiYa.z3luKc(objSgXstV4);
        }
        kotlinx.coroutines.channels.W7Cnq5 w7Cnq6 = (kotlinx.coroutines.channels.W7Cnq5) objSgXstV4;
        boolean zANB31q = ((((i10 & 14) ^ 6) > 4 && sFMiYa.aNB31q(obj)) || (i10 & 6) == 4) | sFMiYa.aNB31q(w7Cnq6);
        Object objSgXstV5 = sFMiYa.sgXstV();
        if (zANB31q || objSgXstV5 == mY3jR.eszJ2B0a()) {
            objSgXstV5 = new MY3jR(w7Cnq6, obj);
            sFMiYa.z3luKc(objSgXstV5);
        }
        androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV5, sFMiYa, 0);
        boolean zANB31q2 = sFMiYa.aNB31q(w7Cnq6) | sFMiYa.aNB31q(mY3jR2) | sFMiYa.mTWLV(qwG7ExJJAM6dcNA2) | sFMiYa.mTWLV(qwG7ExJJAM6dcNA);
        Object objSgXstV6 = sFMiYa.sgXstV();
        if (zANB31q2 || objSgXstV6 == mY3jR.eszJ2B0a()) {
            w7Cnq5 = w7Cnq6;
            Object aAnYcst = new AAnYcst(w7Cnq5, mY3jR2, qwG7ExJJAM6dcNA2, qwG7ExJJAM6dcNA, null);
            sFMiYa.z3luKc(aAnYcst);
            objSgXstV6 = aAnYcst;
        } else {
            w7Cnq5 = w7Cnq6;
        }
        androidx.compose.runtime.CWlPQz9u.dUI84(w7Cnq5, (Function2) objSgXstV6, sFMiYa, 0);
        QwG7ExJ qwG7ExJDUI84 = (QwG7ExJ) fjjWA4N.getValue();
        if (qwG7ExJDUI84 == null) {
            qwG7ExJDUI84 = mY3jR2.dUI84();
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJDUI84;
    }

    public static final QwG7ExJ zDWsfFRp(float f10, HicDZW hicDZW, float f11, String str, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        if ((i11 & 2) != 0) {
            hicDZW = eszJ2B0a;
        }
        if ((i11 & 4) != 0) {
            f11 = 0.01f;
        }
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        Function1 function2 = (i11 & 16) != 0 ? null : function1;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(668842840, i10, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:68)");
        }
        if (hicDZW == eszJ2B0a) {
            sFMiYa.rJCQt16(1125598679);
            boolean z10 = (((i10 & 896) ^ 384) > 256 && sFMiYa.oyaOvpOs(f11)) || (i10 & 384) == 256;
            Object objSgXstV = sFMiYa.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = JQAVH.q1ORKN(0.0f, 0.0f, Float.valueOf(f11), 3, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            hicDZW = (CuakH3s9) objSgXstV;
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(1125708605);
            sFMiYa.uYRSwDm();
        }
        HicDZW hicDZW2 = hicDZW;
        Float fValueOf = Float.valueOf(f10);
        Wg91SLQ wg91SLQRjljd6i = FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE);
        Float fValueOf2 = Float.valueOf(f11);
        int i12 = i10 << 3;
        QwG7ExJ qwG7ExJOsx7Pl0E = osx7Pl0E(fValueOf, wg91SLQRjljd6i, hicDZW2, fValueOf2, str2, function2, sFMiYa, (i10 & 14) | (i12 & 7168) | (57344 & i12) | (i12 & 458752), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJOsx7Pl0E;
    }
}
