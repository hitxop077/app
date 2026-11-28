package com.paytm.scanosaur.camera.analyzer.internal;

import android.graphics.ImageFormat;
import android.hardware.Camera;
import java.nio.ByteBuffer;
import java.util.IdentityHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.H8UuVVi;
import kotlinx.coroutines.JQAVH;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public H8UuVVi aXYSYCVY;
    public final p101d7.MY3jR eLbhX59K;
    public final S6.MY3jR eszJ2B0a;
    public boolean ivfTYNl;
    public volatile boolean osx7Pl0E;
    public final IdentityHashMap zDWsfFRp;

    /* JADX INFO: renamed from: com.paytm.scanosaur.camera.analyzer.internal.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1219MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ ByteBuffer $buffer;
        final /* synthetic */ Camera $camera;
        final /* synthetic */ byte[] $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1219MY3jR(ByteBuffer byteBuffer, Camera camera, byte[] bArr, Continuation<? super C1219MY3jR> continuation) {
            super(2, continuation);
            this.$buffer = byteBuffer;
            this.$camera = camera;
            this.$data = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new C1219MY3jR(this.$buffer, this.$camera, this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    S6.MY3jR mY3jR = MY3jR.this.eszJ2B0a;
                    U6.MY3jR mY3jREszJ2B0a = V6.MY3jR.osx7Pl0E.eszJ2B0a(this.$buffer, this.$camera);
                    this.label = 1;
                    if (mY3jR.eszJ2B0a(mY3jREszJ2B0a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.$camera.addCallbackBuffer(this.$data);
            } catch (Throwable th2) {
                try {
                    MY3jR.this.eLbhX59K.eLbhX59K("onPreviewFrame: " + th2.getMessage(), th2);
                } finally {
                    this.$camera.addCallbackBuffer(this.$data);
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((C1219MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(S6.MY3jR imageAnalyzer, Camera camera) {
        Intrinsics.checkNotNullParameter(imageAnalyzer, "imageAnalyzer");
        Intrinsics.checkNotNullParameter(camera, "camera");
        this.eszJ2B0a = imageAnalyzer;
        this.aXYSYCVY = RkdvoZ.aXYSYCVY(null, 1, null);
        this.eLbhX59K = new p101d7.MY3jR(MY3jR.class.getSimpleName());
        this.zDWsfFRp = new IdentityHashMap();
        Camera.Size previewSize = camera.getParameters().getPreviewSize();
        if (previewSize != null) {
            camera.addCallbackBuffer(osx7Pl0E(previewSize));
        }
    }

    public final void dUI84(byte[] bArr, Camera camera) {
        if (this.ivfTYNl || this.osx7Pl0E || camera == null) {
            return;
        }
        zDWsfFRp();
        if (!this.zDWsfFRp.containsKey(bArr)) {
            this.eLbhX59K.aXYSYCVY("Skipping frame. Could not find ByteBuffer associated with the image data from the camera.");
        }
        ByteBuffer byteBuffer = (ByteBuffer) this.zDWsfFRp.get(bArr);
        if (byteBuffer == null) {
            return;
        }
        JQAVH.aXYSYCVY(null, new C1219MY3jR(byteBuffer, camera, bArr, null), 1, null);
    }

    public final Object eLbhX59K(Continuation continuation) {
        Object objRjljd6i = this.aXYSYCVY.rjljd6i(continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
    }

    public final void ivfTYNl() {
        this.eLbhX59K.aXYSYCVY("clear");
        this.ivfTYNl = true;
        this.eszJ2B0a.onCancel();
        this.zDWsfFRp.clear();
        this.aXYSYCVY = RkdvoZ.aXYSYCVY(null, 1, null);
    }

    public final void oZ7qYn() {
        this.osx7Pl0E = true;
    }

    public final byte[] osx7Pl0E(Camera.Size size) {
        byte[] bArr = new byte[((int) Math.ceil(((((long) size.height) * ((long) size.width)) * ((long) ImageFormat.getBitsPerPixel(17))) / 8.0d)) + 1];
        this.zDWsfFRp.put(bArr, ByteBuffer.wrap(bArr));
        return bArr;
    }

    public final void rjljd6i() {
        this.osx7Pl0E = false;
    }

    public final void zDWsfFRp() {
        if (this.aXYSYCVY.yxejkub()) {
            return;
        }
        this.eLbhX59K.aXYSYCVY("onFirstFrame");
        try {
            Result.Companion companion = Result.INSTANCE;
            Result.m429constructorimpl(Boolean.valueOf(this.aXYSYCVY.uYRSwDm(Unit.INSTANCE)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void zPJpxWz(Camera camera) {
        Camera.Size previewSize;
        Intrinsics.checkNotNullParameter(camera, "camera");
        Camera.Parameters parameters = camera.getParameters();
        if (parameters == null || (previewSize = parameters.getPreviewSize()) == null) {
            return;
        }
        this.zDWsfFRp.clear();
        camera.addCallbackBuffer(osx7Pl0E(previewSize));
    }
}
