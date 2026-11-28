package androidx.compose.material3;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float ivfTYNl;
    public final float osx7Pl0E;
    public final float zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.animation.core.MY3jR $animatable;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.JQAVH $interaction;
        final /* synthetic */ float $target;
        int label;
        final /* synthetic */ Lx1jI this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.animation.core.MY3jR mY3jR, float f10, boolean z10, Lx1jI lx1jI, androidx.compose.foundation.interaction.JQAVH jqavh, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$animatable = mY3jR;
            this.$target = f10;
            this.$enabled = z10;
            this.this$0 = lx1jI;
            this.$interaction = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$animatable, this.$target, this.$enabled, this.this$0, this.$interaction, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
        
            if (r7.n84TFkA9(r1, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00af, code lost:
        
            if (androidx.compose.material3.internal.Bv3FS.zDWsfFRp(r7, r1, r3, r4, r6) == r0) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00b1, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L17:
                kotlin.ResultKt.throwOnFailure(r7)
                goto Lb2
            L1c:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.compose.animation.core.MY3jR r7 = r6.$animatable
                java.lang.Object r7 = r7.q1ORKN()
                fxz8mb.GU39Hcg r7 = (fxz8mb.GU39Hcg) r7
                float r7 = r7.rJCQt16()
                float r1 = r6.$target
                boolean r7 = fxz8mb.GU39Hcg.uTIfLNK0(r7, r1)
                if (r7 != 0) goto Lb2
                boolean r7 = r6.$enabled
                if (r7 != 0) goto L48
                androidx.compose.animation.core.MY3jR r7 = r6.$animatable
                float r1 = r6.$target
                fxz8mb.GU39Hcg r1 = fxz8mb.GU39Hcg.oZ7qYn(r1)
                r6.label = r3
                java.lang.Object r7 = r7.n84TFkA9(r1, r6)
                if (r7 != r0) goto Lb2
                goto Lb1
            L48:
                androidx.compose.animation.core.MY3jR r7 = r6.$animatable
                java.lang.Object r7 = r7.q1ORKN()
                fxz8mb.GU39Hcg r7 = (fxz8mb.GU39Hcg) r7
                float r7 = r7.rJCQt16()
                androidx.compose.material3.Lx1jI r1 = r6.this$0
                float r1 = androidx.compose.material3.Lx1jI.zDWsfFRp(r1)
                boolean r1 = fxz8mb.GU39Hcg.uTIfLNK0(r7, r1)
                r3 = 0
                if (r1 == 0) goto L6e
                androidx.compose.foundation.interaction.U080F$AAnYcst r7 = new androidx.compose.foundation.interaction.U080F$AAnYcst
                fu36n3.W7Cnq5$MY3jR r1 = fu36n3.W7Cnq5.aXYSYCVY
                long r4 = r1.eLbhX59K()
                r7.<init>(r4, r3)
                r3 = r7
                goto La3
            L6e:
                androidx.compose.material3.Lx1jI r1 = r6.this$0
                float r1 = androidx.compose.material3.Lx1jI.eLbhX59K(r1)
                boolean r1 = fxz8mb.GU39Hcg.uTIfLNK0(r7, r1)
                if (r1 == 0) goto L80
                androidx.compose.foundation.interaction.GU39Hcg r3 = new androidx.compose.foundation.interaction.GU39Hcg
                r3.<init>()
                goto La3
            L80:
                androidx.compose.material3.Lx1jI r1 = r6.this$0
                float r1 = androidx.compose.material3.Lx1jI.aXYSYCVY(r1)
                boolean r1 = fxz8mb.GU39Hcg.uTIfLNK0(r7, r1)
                if (r1 == 0) goto L92
                androidx.compose.foundation.interaction.N1vNRFSd r3 = new androidx.compose.foundation.interaction.N1vNRFSd
                r3.<init>()
                goto La3
            L92:
                androidx.compose.material3.Lx1jI r1 = r6.this$0
                float r1 = androidx.compose.material3.Lx1jI.eszJ2B0a(r1)
                boolean r7 = fxz8mb.GU39Hcg.uTIfLNK0(r7, r1)
                if (r7 == 0) goto La3
                androidx.compose.foundation.interaction.AAnYcst r3 = new androidx.compose.foundation.interaction.AAnYcst
                r3.<init>()
            La3:
                androidx.compose.animation.core.MY3jR r7 = r6.$animatable
                float r1 = r6.$target
                androidx.compose.foundation.interaction.JQAVH r4 = r6.$interaction
                r6.label = r2
                java.lang.Object r7 = androidx.compose.material3.internal.Bv3FS.zDWsfFRp(r7, r1, r3, r4, r6)
                if (r7 != r0) goto Lb2
            Lb1:
                return r0
            Lb2:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.Lx1jI.AAnYcst.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.interaction.Lx1jI $interactionSource;
        final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 $interactions;
        int label;

        /* JADX INFO: renamed from: androidx.compose.material3.Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0470MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ androidx.compose.runtime.snapshots.Jg4Z0Io9 njNibPNp;

            public C0470MY3jR(androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9) {
                this.njNibPNp = jg4Z0Io9;
            }

            @Override // kotlinx.coroutines.flow.JQAVH
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public final Object emit(androidx.compose.foundation.interaction.JQAVH jqavh, Continuation continuation) {
                if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.HicDZW) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.HicDZW) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.XbU7b) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.XbU7b) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.RFQ3AA8) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.U080F.RFQ3AA8) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.MY3jR) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.U080F.MY3jR) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.AAnYcst) {
                    this.njNibPNp.add(jqavh);
                } else if (jqavh instanceof androidx.compose.foundation.interaction.RFQ3AA8) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.RFQ3AA8) jqavh).eszJ2B0a());
                } else if (jqavh instanceof androidx.compose.foundation.interaction.MY3jR) {
                    this.njNibPNp.remove(((androidx.compose.foundation.interaction.MY3jR) jqavh).eszJ2B0a());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.foundation.interaction.Lx1jI lx1jI, androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$interactionSource = lx1jI;
            this.$interactions = jg4Z0Io9;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$interactionSource, this.$interactions, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.HicDZW hicDZWELbhX59K = this.$interactionSource.eLbhX59K();
                C0470MY3jR c0470MY3jR = new C0470MY3jR(this.$interactions);
                this.label = 1;
                if (hicDZWELbhX59K.collect(c0470MY3jR, this) == coroutine_suspended) {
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

    public /* synthetic */ Lx1jI(float f10, float f11, float f12, float f13, float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Lx1jI)) {
            return false;
        }
        Lx1jI lx1jI = (Lx1jI) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, lx1jI.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, lx1jI.aXYSYCVY) && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, lx1jI.eLbhX59K) && fxz8mb.GU39Hcg.uTIfLNK0(this.zDWsfFRp, lx1jI.zDWsfFRp) && fxz8mb.GU39Hcg.uTIfLNK0(this.osx7Pl0E, lx1jI.osx7Pl0E);
    }

    public int hashCode() {
        return (((((((fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.zDWsfFRp)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.osx7Pl0E);
    }

    public final QwG7ExJ ivfTYNl(boolean z10, androidx.compose.foundation.interaction.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        float f10;
        androidx.compose.animation.core.MY3jR mY3jR;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1421890746, i10, -1, "androidx.compose.material3.CardElevation.animateElevation (Card.kt:670)");
        }
        Object objSgXstV = sFMiYa.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR2.eszJ2B0a()) {
            objSgXstV = SvaBAkIt.osx7Pl0E();
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.runtime.snapshots.Jg4Z0Io9 jg4Z0Io9 = (androidx.compose.runtime.snapshots.Jg4Z0Io9) objSgXstV;
        boolean z11 = true;
        boolean z12 = (((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(lx1jI)) || (i10 & 48) == 32;
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (z12 || objSgXstV2 == mY3jR2.eszJ2B0a()) {
            objSgXstV2 = new MY3jR(lx1jI, jg4Z0Io9, null);
            sFMiYa.z3luKc(objSgXstV2);
        }
        androidx.compose.runtime.CWlPQz9u.dUI84(lx1jI, (Function2) objSgXstV2, sFMiYa, (i10 >> 3) & 14);
        androidx.compose.foundation.interaction.JQAVH jqavh = (androidx.compose.foundation.interaction.JQAVH) CollectionsKt.lastOrNull((List) jg4Z0Io9);
        if (!z10) {
            f10 = this.osx7Pl0E;
        } else if (jqavh instanceof androidx.compose.foundation.interaction.U080F.AAnYcst) {
            f10 = this.aXYSYCVY;
        } else if (jqavh instanceof androidx.compose.foundation.interaction.GU39Hcg) {
            f10 = this.zDWsfFRp;
        } else if (jqavh instanceof androidx.compose.foundation.interaction.N1vNRFSd) {
            f10 = this.eLbhX59K;
        } else {
            f10 = jqavh instanceof androidx.compose.foundation.interaction.AAnYcst ? this.ivfTYNl : this.eszJ2B0a;
        }
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (objSgXstV3 == mY3jR2.eszJ2B0a()) {
            Object mY3jR3 = new androidx.compose.animation.core.MY3jR(fxz8mb.GU39Hcg.oZ7qYn(f10), androidx.compose.animation.core.FjjWA4N.ivfTYNl(fxz8mb.GU39Hcg.vo5p9AUA), null, null, 12, null);
            sFMiYa.z3luKc(mY3jR3);
            objSgXstV3 = mY3jR3;
        }
        androidx.compose.animation.core.MY3jR mY3jR4 = (androidx.compose.animation.core.MY3jR) objSgXstV3;
        fxz8mb.GU39Hcg gU39HcgOZ7qYn = fxz8mb.GU39Hcg.oZ7qYn(f10);
        boolean zANB31q = sFMiYa.aNB31q(mY3jR4) | sFMiYa.oyaOvpOs(f10) | ((((i10 & 14) ^ 6) > 4 && sFMiYa.rtsRj(z10)) || (i10 & 6) == 4);
        if ((((i10 & 896) ^ 384) <= 256 || !sFMiYa.mTWLV(this)) && (i10 & 384) != 256) {
            z11 = false;
        }
        boolean zANB31q2 = zANB31q | z11 | sFMiYa.aNB31q(jqavh);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zANB31q2 || objSgXstV4 == mY3jR2.eszJ2B0a()) {
            mY3jR = mY3jR4;
            Object aAnYcst = new AAnYcst(mY3jR, f10, z10, this, jqavh, null);
            sFMiYa.z3luKc(aAnYcst);
            objSgXstV4 = aAnYcst;
        } else {
            mY3jR = mY3jR4;
        }
        androidx.compose.runtime.CWlPQz9u.dUI84(gU39HcgOZ7qYn, (Function2) objSgXstV4, sFMiYa, 0);
        QwG7ExJ qwG7ExJDUI84 = mY3jR.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return qwG7ExJDUI84;
    }

    public final QwG7ExJ osx7Pl0E(boolean z10, androidx.compose.foundation.interaction.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1763481333);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1763481333, i10, -1, "androidx.compose.material3.CardElevation.shadowElevation (Card.kt:659)");
        }
        sFMiYa.rJCQt16(-734838460);
        if (lx1jI != null) {
            sFMiYa.uYRSwDm();
            QwG7ExJ qwG7ExJIvfTYNl = ivfTYNl(z10, lx1jI, sFMiYa, i10 & 1022);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return qwG7ExJIvfTYNl;
        }
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(this.eszJ2B0a), null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return fjjWA4N;
    }

    public Lx1jI(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        this.ivfTYNl = f14;
        this.osx7Pl0E = f15;
    }
}
