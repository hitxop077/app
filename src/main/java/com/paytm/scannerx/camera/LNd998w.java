package com.paytm.scannerx.camera;

import androidx.camera.view.SFMiYa;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import nuw20tz.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements ReadOnlyProperty {
    public SFMiYa aXYSYCVY;
    public final p134eb.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LNd998w.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            LNd998w lNd998w = LNd998w.this;
            this.label = 1;
            Object objELbhX59K = LNd998w.eLbhX59K(lNd998w, this);
            return objELbhX59K == coroutine_suspended ? coroutine_suspended : objELbhX59K;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super AXWzg4r> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public LNd998w(p134eb.MY3jR cameraControllerProvider) {
        Intrinsics.checkNotNullParameter(cameraControllerProvider, "cameraControllerProvider");
        this.eszJ2B0a = cameraControllerProvider;
        this.aXYSYCVY = (SFMiYa) cameraControllerProvider.get();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040 A[PHI: r7
  0x0040: PHI (r7v2 com.paytm.scannerx.camera.LNd998w) = (r7v1 com.paytm.scannerx.camera.LNd998w), (r7v3 com.paytm.scannerx.camera.LNd998w) binds: [B:16:0x003d, B:27:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x004b A[PHI: r7
  0x004b: PHI (r7v3 com.paytm.scannerx.camera.LNd998w) = (r7v2 com.paytm.scannerx.camera.LNd998w), (r7v5 com.paytm.scannerx.camera.LNd998w) binds: [B:18:0x0048, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0062 -> B:17:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object eLbhX59K(com.paytm.scannerx.camera.LNd998w r7, kotlin.coroutines.Continuation r8) {
        /*
            boolean r0 = r8 instanceof com.paytm.scannerx.camera.LNd998w.AAnYcst
            if (r0 == 0) goto L13
            r0 = r8
            com.paytm.scannerx.camera.LNd998w$AAnYcst r0 = (com.paytm.scannerx.camera.LNd998w.AAnYcst) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.paytm.scannerx.camera.LNd998w$AAnYcst r0 = new com.paytm.scannerx.camera.LNd998w$AAnYcst
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.L$0
            com.paytm.scannerx.camera.LNd998w r7 = (com.paytm.scannerx.camera.LNd998w) r7
            goto L3d
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            java.lang.Object r7 = r0.L$0
            com.paytm.scannerx.camera.LNd998w r7 = (com.paytm.scannerx.camera.LNd998w) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4b
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
        L40:
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r8 = kotlinx.coroutines.DfHk7.eszJ2B0a(r0)
            if (r8 != r1) goto L4b
            goto L64
        L4b:
            androidx.camera.view.SFMiYa r8 = r7.aXYSYCVY
            if (r8 == 0) goto L54
            nuw20tz.AXWzg4r r8 = r8.mTWLV()
            goto L55
        L54:
            r8 = 0
        L55:
            if (r8 == 0) goto L58
            return r8
        L58:
            r0.L$0 = r7
            r0.label = r3
            r5 = 50
            java.lang.Object r8 = kotlinx.coroutines.VX4rr.aXYSYCVY(r5, r0)
            if (r8 != r1) goto L40
        L64:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.scannerx.camera.LNd998w.eLbhX59K(com.paytm.scannerx.camera.LNd998w, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object aXYSYCVY(Continuation continuation) {
        return HicDZW.dUI84(Q5YIo.eLbhX59K(), new MY3jR(null), continuation);
    }

    public final void dUI84() {
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = (SFMiYa) this.eszJ2B0a.get();
        }
    }

    public final SFMiYa ivfTYNl() {
        return this.aXYSYCVY;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public SFMiYa getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        dUI84();
        SFMiYa sFMiYa = this.aXYSYCVY;
        if (sFMiYa != null) {
            return sFMiYa;
        }
        throw new IllegalStateException("LifecycleCameraControllerDelegate not initialized yet!");
    }

    public final void zDWsfFRp() {
        SFMiYa sFMiYa = this.aXYSYCVY;
        if (sFMiYa != null) {
            sFMiYa.zgyCN88q();
        }
        this.aXYSYCVY = null;
    }
}
