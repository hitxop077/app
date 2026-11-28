package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td {
    public static final int osx7Pl0E = 8;
    public final String eszJ2B0a;
    public final androidx.compose.runtime.collection.AAnYcst aXYSYCVY = new androidx.compose.runtime.collection.AAnYcst(new MY3jR[16], 0);
    public final androidx.compose.runtime.FjjWA4N eLbhX59K = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
    public long zDWsfFRp = Long.MIN_VALUE;
    public final androidx.compose.runtime.FjjWA4N ivfTYNl = AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $toolingOverride;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ UvR31Td this$0;

        /* JADX INFO: renamed from: androidx.compose.animation.core.UvR31Td$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0321AAnYcst extends Lambda implements Function0 {
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$LaunchedEffect;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0321AAnYcst(kotlinx.coroutines.QLaNltKD qLaNltKD) {
                super(0);
                this.$$this$LaunchedEffect = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(PNhZ1c.uYRSwDm(this.$$this$LaunchedEffect.getCoroutineContext()));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$LaunchedEffect;
            final /* synthetic */ Ref.FloatRef $durationScale;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $toolingOverride;
            final /* synthetic */ UvR31Td this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N, UvR31Td uvR31Td, Ref.FloatRef floatRef, kotlinx.coroutines.QLaNltKD qLaNltKD) {
                super(1);
                this.$toolingOverride = fjjWA4N;
                this.this$0 = uvR31Td;
                this.$durationScale = floatRef;
                this.$$this$LaunchedEffect = qLaNltKD;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j10) {
                QwG7ExJ qwG7ExJ = (QwG7ExJ) this.$toolingOverride.getValue();
                long jLongValue = qwG7ExJ != null ? ((Number) qwG7ExJ.getValue()).longValue() : j10;
                int i10 = 0;
                if (this.this$0.zDWsfFRp == Long.MIN_VALUE || this.$durationScale.element != PNhZ1c.uYRSwDm(this.$$this$LaunchedEffect.getCoroutineContext())) {
                    this.this$0.zDWsfFRp = j10;
                    androidx.compose.runtime.collection.AAnYcst aAnYcst = this.this$0.aXYSYCVY;
                    int iBsO5Vo = aAnYcst.bsO5Vo();
                    if (iBsO5Vo > 0) {
                        Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
                        int i11 = 0;
                        do {
                            ((MY3jR) objArrOyaOvpOs[i11]).z3luKc();
                            i11++;
                        } while (i11 < iBsO5Vo);
                    }
                    this.$durationScale.element = PNhZ1c.uYRSwDm(this.$$this$LaunchedEffect.getCoroutineContext());
                }
                if (this.$durationScale.element != 0.0f) {
                    this.this$0.qLLw0g((long) ((jLongValue - this.this$0.zDWsfFRp) / this.$durationScale.element));
                    return;
                }
                androidx.compose.runtime.collection.AAnYcst aAnYcst2 = this.this$0.aXYSYCVY;
                int iBsO5Vo2 = aAnYcst2.bsO5Vo();
                if (iBsO5Vo2 > 0) {
                    Object[] objArrOyaOvpOs2 = aAnYcst2.oyaOvpOs();
                    do {
                        ((MY3jR) objArrOyaOvpOs2[i10]).ceTXybVl();
                        i10++;
                    } while (i10 < iBsO5Vo2);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
            /* synthetic */ float F$0;
            int label;

            public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(continuation);
                rfq3aa8.F$0 = ((Number) obj).floatValue();
                return rfq3aa8;
            }

            public final Object invoke(float f10, Continuation<? super Boolean> continuation) {
                return ((RFQ3AA8) create(Float.valueOf(f10), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.F$0 > 0.0f);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).floatValue(), (Continuation<? super Boolean>) obj2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.FjjWA4N fjjWA4N, UvR31Td uvR31Td, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$toolingOverride = fjjWA4N;
            this.this$0 = uvR31Td;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$toolingOverride, this.this$0, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0040 A[PHI: r1 r8
  0x0040: PHI (r1v3 kotlin.jvm.internal.Ref$FloatRef) = 
  (r1v1 kotlin.jvm.internal.Ref$FloatRef)
  (r1v2 kotlin.jvm.internal.Ref$FloatRef)
  (r1v2 kotlin.jvm.internal.Ref$FloatRef)
  (r1v7 kotlin.jvm.internal.Ref$FloatRef)
 binds: [B:10:0x0030, B:15:0x005b, B:17:0x0076, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]
  0x0040: PHI (r8v4 kotlinx.coroutines.QLaNltKD) = 
  (r8v2 kotlinx.coroutines.QLaNltKD)
  (r8v3 kotlinx.coroutines.QLaNltKD)
  (r8v3 kotlinx.coroutines.QLaNltKD)
  (r8v7 kotlinx.coroutines.QLaNltKD)
 binds: [B:10:0x0030, B:15:0x005b, B:17:0x0076, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:14:0x0056 A[PHI: r1 r8
  0x0056: PHI (r1v2 kotlin.jvm.internal.Ref$FloatRef) = (r1v3 kotlin.jvm.internal.Ref$FloatRef), (r1v5 kotlin.jvm.internal.Ref$FloatRef) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r8v3 kotlinx.coroutines.QLaNltKD) = (r8v4 kotlinx.coroutines.QLaNltKD), (r8v5 kotlinx.coroutines.QLaNltKD) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x005d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005b -> B:11:0x0040). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:11:0x0040). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L30
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.L$1
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
                java.lang.Object r4 = r7.L$0
                kotlinx.coroutines.QLaNltKD r4 = (kotlinx.coroutines.QLaNltKD) r4
                kotlin.ResultKt.throwOnFailure(r8)
                r8 = r4
                goto L40
            L1b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L23:
                java.lang.Object r1 = r7.L$1
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
                java.lang.Object r4 = r7.L$0
                kotlinx.coroutines.QLaNltKD r4 = (kotlinx.coroutines.QLaNltKD) r4
                kotlin.ResultKt.throwOnFailure(r8)
                r8 = r4
                goto L56
            L30:
                kotlin.ResultKt.throwOnFailure(r8)
                java.lang.Object r8 = r7.L$0
                kotlinx.coroutines.QLaNltKD r8 = (kotlinx.coroutines.QLaNltKD) r8
                kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.element = r4
            L40:
                androidx.compose.animation.core.UvR31Td$AAnYcst$MY3jR r4 = new androidx.compose.animation.core.UvR31Td$AAnYcst$MY3jR
                androidx.compose.runtime.FjjWA4N r5 = r7.$toolingOverride
                androidx.compose.animation.core.UvR31Td r6 = r7.this$0
                r4.<init>(r5, r6, r1, r8)
                r7.L$0 = r8
                r7.L$1 = r1
                r7.label = r3
                java.lang.Object r4 = androidx.compose.animation.core.UjGBKKw.eszJ2B0a(r4, r7)
                if (r4 != r0) goto L56
                goto L78
            L56:
                float r4 = r1.element
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L40
                androidx.compose.animation.core.UvR31Td$AAnYcst$AAnYcst r4 = new androidx.compose.animation.core.UvR31Td$AAnYcst$AAnYcst
                r4.<init>(r8)
                kotlinx.coroutines.flow.HicDZW r4 = androidx.compose.runtime.SvaBAkIt.rtsRj(r4)
                androidx.compose.animation.core.UvR31Td$AAnYcst$RFQ3AA8 r5 = new androidx.compose.animation.core.UvR31Td$AAnYcst$RFQ3AA8
                r6 = 0
                r5.<init>(r6)
                r7.L$0 = r8
                r7.L$1 = r1
                r7.label = r2
                java.lang.Object r4 = kotlinx.coroutines.flow.Lx1jI.eTQUrp(r4, r5, r7)
                if (r4 != r0) goto L40
            L78:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.UvR31Td.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class MY3jR implements QwG7ExJ {
        public boolean dNE3s;
        public HicDZW fdmP9GD;
        public final Wg91SLQ gmzPK;
        public long i2VlO;
        public Object njNibPNp;
        public boolean pz7TsV;
        public Object vo5p9AUA;
        public VaiTyLF vskcqLTQ;
        public final androidx.compose.runtime.FjjWA4N xINpNt2d;
        public final String zYD7SXW6;

        public MY3jR(Object obj, Object obj2, Wg91SLQ wg91SLQ, HicDZW hicDZW, String str) {
            this.njNibPNp = obj;
            this.vo5p9AUA = obj2;
            this.gmzPK = wg91SLQ;
            this.zYD7SXW6 = str;
            this.xINpNt2d = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
            this.fdmP9GD = hicDZW;
            this.vskcqLTQ = new VaiTyLF(this.fdmP9GD, wg91SLQ, this.njNibPNp, this.vo5p9AUA, null, 16, null);
        }

        public final void ceTXybVl() {
            egsKh(this.vskcqLTQ.osx7Pl0E());
            this.dNE3s = true;
        }

        public final void d3penA(Object obj, Object obj2, HicDZW hicDZW) {
            this.njNibPNp = obj;
            this.vo5p9AUA = obj2;
            this.fdmP9GD = hicDZW;
            this.vskcqLTQ = new VaiTyLF(hicDZW, this.gmzPK, obj, obj2, null, 16, null);
            UvR31Td.this.uYRSwDm(true);
            this.pz7TsV = false;
            this.dNE3s = true;
        }

        public void egsKh(Object obj) {
            this.xINpNt2d.setValue(obj);
        }

        public final void fk0tr(long j10) {
            UvR31Td.this.uYRSwDm(false);
            if (this.dNE3s) {
                this.dNE3s = false;
                this.i2VlO = j10;
            }
            long j11 = j10 - this.i2VlO;
            egsKh(this.vskcqLTQ.ivfTYNl(j11));
            this.pz7TsV = this.vskcqLTQ.aXYSYCVY(j11);
        }

        public final boolean gA0EO() {
            return this.pz7TsV;
        }

        @Override // androidx.compose.runtime.QwG7ExJ
        public Object getValue() {
            return this.xINpNt2d.getValue();
        }

        public final Wg91SLQ jdF33N() {
            return this.gmzPK;
        }

        public final HicDZW q1ORKN() {
            return this.fdmP9GD;
        }

        public final Object sMxPLer() {
            return this.vo5p9AUA;
        }

        public final Object yxejkub() {
            return this.njNibPNp;
        }

        public final void z3luKc() {
            this.dNE3s = true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(int i10) {
            super(2);
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            UvR31Td.this.uTIfLNK0(sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public UvR31Td(String str) {
        this.eszJ2B0a = str;
    }

    public final List dUI84() {
        return this.aXYSYCVY.qLLw0g();
    }

    public final String oZ7qYn() {
        return this.eszJ2B0a;
    }

    public final void osx7Pl0E(MY3jR mY3jR) {
        this.aXYSYCVY.eLbhX59K(mY3jR);
        uYRSwDm(true);
    }

    public final void q1ORKN(MY3jR mY3jR) {
        this.aXYSYCVY.nyeBEo(mY3jR);
    }

    public final void qLLw0g(long j10) {
        boolean z10;
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.aXYSYCVY;
        int iBsO5Vo = aAnYcst.bsO5Vo();
        if (iBsO5Vo > 0) {
            Object[] objArrOyaOvpOs = aAnYcst.oyaOvpOs();
            z10 = true;
            int i10 = 0;
            do {
                MY3jR mY3jR = (MY3jR) objArrOyaOvpOs[i10];
                if (!mY3jR.gA0EO()) {
                    mY3jR.fk0tr(j10);
                }
                if (!mY3jR.gA0EO()) {
                    z10 = false;
                }
                i10++;
            } while (i10 < iBsO5Vo);
        } else {
            z10 = true;
        }
        yxejkub(!z10);
    }

    public final boolean rjljd6i() {
        return ((Boolean) this.eLbhX59K.getValue()).booleanValue();
    }

    public final void uTIfLNK0(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-318043801);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-318043801, i11, -1, "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:171)");
            }
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            if (zPJpxWz() || rjljd6i()) {
                sFMiYaMK94T.rJCQt16(1719915818);
                boolean zANB31q = sFMiYaMK94T.aNB31q(this);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new AAnYcst(fjjWA4N, this, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                androidx.compose.runtime.CWlPQz9u.dUI84(this, (Function2) objSgXstV2, sFMiYaMK94T, i11 & 14);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1721436120);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(i10));
        }
    }

    public final void uYRSwDm(boolean z10) {
        this.eLbhX59K.setValue(Boolean.valueOf(z10));
    }

    public final void yxejkub(boolean z10) {
        this.ivfTYNl.setValue(Boolean.valueOf(z10));
    }

    public final boolean zPJpxWz() {
        return ((Boolean) this.ivfTYNl.getValue()).booleanValue();
    }
}
