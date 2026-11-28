package com.airbnb.lottie.compose;

import android.content.Context;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: com.airbnb.lottie.compose.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0824MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ float $actualSpeed;
        final /* synthetic */ AAnYcst $animatable;
        final /* synthetic */ HicDZW $cancellationBehavior;
        final /* synthetic */ JQAVH $clipSpec;
        final /* synthetic */ com.airbnb.lottie.HicDZW $composition;
        final /* synthetic */ boolean $isPlaying;
        final /* synthetic */ int $iterations;
        final /* synthetic */ boolean $restartOnPlay;
        final /* synthetic */ boolean $reverseOnRepeat;
        final /* synthetic */ boolean $useCompositionFrameRate;
        final /* synthetic */ FjjWA4N $wasPlaying$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0824MY3jR(boolean z10, boolean z11, AAnYcst aAnYcst, com.airbnb.lottie.HicDZW hicDZW, int i10, boolean z12, float f10, JQAVH jqavh, HicDZW hicDZW2, boolean z13, FjjWA4N fjjWA4N, Continuation<? super C0824MY3jR> continuation) {
            super(2, continuation);
            this.$isPlaying = z10;
            this.$restartOnPlay = z11;
            this.$animatable = aAnYcst;
            this.$composition = hicDZW;
            this.$iterations = i10;
            this.$reverseOnRepeat = z12;
            this.$actualSpeed = f10;
            this.$cancellationBehavior = hicDZW2;
            this.$useCompositionFrameRate = z13;
            this.$wasPlaying$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0824MY3jR(this.$isPlaying, this.$restartOnPlay, this.$animatable, this.$composition, this.$iterations, this.$reverseOnRepeat, this.$actualSpeed, null, this.$cancellationBehavior, this.$useCompositionFrameRate, this.$wasPlaying$delegate, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
        
            if (com.airbnb.lottie.compose.AAnYcst.MY3jR.eszJ2B0a(r0, r2, 0, r3, r4, r5, null, r7, false, r9, false, r11, r16, p497q7.SFMiYa.GET_ADDRESS_REQUEST, null) == r15) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                r16 = this;
                r12 = r16
                java.lang.Object r15 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r12.label
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L20
                if (r0 == r2) goto L1c
                if (r0 != r1) goto L14
                kotlin.ResultKt.throwOnFailure(r17)
                goto L6f
            L14:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L1c:
                kotlin.ResultKt.throwOnFailure(r17)
                goto L3e
            L20:
                kotlin.ResultKt.throwOnFailure(r17)
                boolean r0 = r12.$isPlaying
                if (r0 == 0) goto L3e
                androidx.compose.runtime.FjjWA4N r0 = r12.$wasPlaying$delegate
                boolean r0 = com.airbnb.lottie.compose.MY3jR.eszJ2B0a(r0)
                if (r0 != 0) goto L3e
                boolean r0 = r12.$restartOnPlay
                if (r0 == 0) goto L3e
                com.airbnb.lottie.compose.AAnYcst r0 = r12.$animatable
                r12.label = r2
                java.lang.Object r0 = com.airbnb.lottie.compose.LNd998w.ivfTYNl(r0, r12)
                if (r0 != r15) goto L3e
                goto L6e
            L3e:
                androidx.compose.runtime.FjjWA4N r0 = r12.$wasPlaying$delegate
                boolean r2 = r12.$isPlaying
                com.airbnb.lottie.compose.MY3jR.aXYSYCVY(r0, r2)
                boolean r0 = r12.$isPlaying
                if (r0 != 0) goto L4c
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L4c:
                com.airbnb.lottie.compose.AAnYcst r0 = r12.$animatable
                com.airbnb.lottie.HicDZW r2 = r12.$composition
                int r3 = r12.$iterations
                boolean r4 = r12.$reverseOnRepeat
                float r5 = r12.$actualSpeed
                float r7 = r0.rJCQt16()
                com.airbnb.lottie.compose.HicDZW r9 = r12.$cancellationBehavior
                boolean r11 = r12.$useCompositionFrameRate
                r12.label = r1
                r1 = r2
                r2 = 0
                r6 = 0
                r8 = 0
                r10 = 0
                r13 = 514(0x202, float:7.2E-43)
                r14 = 0
                java.lang.Object r0 = com.airbnb.lottie.compose.AAnYcst.MY3jR.eszJ2B0a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                if (r0 != r15) goto L6f
            L6e:
                return r15
            L6f:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.compose.MY3jR.C0824MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C0824MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final GU39Hcg eLbhX59K(com.airbnb.lottie.HicDZW hicDZW, boolean z10, boolean z11, boolean z12, JQAVH jqavh, float f10, int i10, HicDZW hicDZW2, boolean z13, boolean z14, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        sFMiYa.myMyVU(683659508);
        boolean z15 = (i12 & 2) != 0 ? true : z10;
        boolean z16 = (i12 & 4) != 0 ? true : z11;
        boolean z17 = (i12 & 8) != 0 ? false : z12;
        JQAVH jqavh2 = (i12 & 16) != 0 ? null : jqavh;
        float fOsx7Pl0E = (i12 & 32) != 0 ? 1.0f : f10;
        int i13 = (i12 & 64) != 0 ? 1 : i10;
        HicDZW hicDZW3 = (i12 & 128) != 0 ? HicDZW.Immediately : hicDZW2;
        boolean z18 = (i12 & 256) != 0 ? false : z13;
        boolean z19 = (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z14;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(683659508, i11, -1, "com.airbnb.lottie.compose.animateLottieCompositionAsState (animateLottieCompositionAsState.kt:54)");
        }
        if (i13 <= 0) {
            throw new IllegalArgumentException(("Iterations must be a positive number (" + i13 + ").").toString());
        }
        if (Float.isInfinite(fOsx7Pl0E) || Float.isNaN(fOsx7Pl0E)) {
            throw new IllegalArgumentException(("Speed must be a finite number. It is " + fOsx7Pl0E + ".").toString());
        }
        AAnYcst aAnYcstZDWsfFRp = LNd998w.zDWsfFRp(sFMiYa, 0);
        sFMiYa.myMyVU(-180606964);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.valueOf(z15), null, 2, null);
            sFMiYa.z3luKc(objSgXstV);
        }
        FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
        sFMiYa.bzHsCEa();
        sFMiYa.myMyVU(-180606834);
        if (!z18) {
            fOsx7Pl0E /= j05nfv3.Bv3FS.osx7Pl0E((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84()));
        }
        float f11 = fOsx7Pl0E;
        sFMiYa.bzHsCEa();
        CWlPQz9u.oZ7qYn(new Object[]{hicDZW, Boolean.valueOf(z15), jqavh2, Float.valueOf(f11), Integer.valueOf(i13)}, new C0824MY3jR(z15, z16, aAnYcstZDWsfFRp, hicDZW, i13, z17, f11, jqavh2, hicDZW3, z19, fjjWA4N, null), sFMiYa, 72);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.bzHsCEa();
        return aAnYcstZDWsfFRp;
    }

    public static final void ivfTYNl(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final boolean zDWsfFRp(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }
}
