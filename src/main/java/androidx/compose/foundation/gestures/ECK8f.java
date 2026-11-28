package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.Ctz0A;
import androidx.compose.animation.core.FjjWA4N;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f {
    public long aXYSYCVY = Long.MIN_VALUE;
    public androidx.compose.animation.core.VVpVRy eLbhX59K = oZ7qYn;
    public final Ctz0A eszJ2B0a;
    public float ivfTYNl;
    public boolean zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;
    public static final androidx.compose.animation.core.VVpVRy oZ7qYn = new androidx.compose.animation.core.VVpVRy(0.0f);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ECK8f.this.oZ7qYn(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ Function1<Float, Unit> $beforeFrame;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function1<? super Float, Unit> function1) {
            super(1);
            this.$beforeFrame = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j10) {
            float fRjljd6i = ECK8f.this.rjljd6i();
            ECK8f.this.zPJpxWz(0.0f);
            this.$beforeFrame.invoke(Float.valueOf(fRjljd6i));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aXYSYCVY(float f10) {
            return Math.abs(f10) < 0.01f;
        }

        public final androidx.compose.animation.core.VVpVRy eszJ2B0a() {
            return ECK8f.oZ7qYn;
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ Function1<Float, Unit> $beforeFrame;
        final /* synthetic */ float $durationScale;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(float f10, Function1<? super Float, Unit> function1) {
            super(1);
            this.$durationScale = f10;
            this.$beforeFrame = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j10) {
            if (ECK8f.this.aXYSYCVY == Long.MIN_VALUE) {
                ECK8f.this.aXYSYCVY = j10;
            }
            androidx.compose.animation.core.VVpVRy vVpVRy = new androidx.compose.animation.core.VVpVRy(ECK8f.this.rjljd6i());
            long jAXYSYCVY = this.$durationScale == 0.0f ? ECK8f.this.eszJ2B0a.aXYSYCVY(new androidx.compose.animation.core.VVpVRy(ECK8f.this.rjljd6i()), ECK8f.osx7Pl0E.eszJ2B0a(), ECK8f.this.eLbhX59K) : MathKt.roundToLong((j10 - ECK8f.this.aXYSYCVY) / this.$durationScale);
            float fOsx7Pl0E = ((androidx.compose.animation.core.VVpVRy) ECK8f.this.eszJ2B0a.osx7Pl0E(jAXYSYCVY, vVpVRy, ECK8f.osx7Pl0E.eszJ2B0a(), ECK8f.this.eLbhX59K)).osx7Pl0E();
            ECK8f eCK8f = ECK8f.this;
            eCK8f.eLbhX59K = (androidx.compose.animation.core.VVpVRy) eCK8f.eszJ2B0a.ivfTYNl(jAXYSYCVY, vVpVRy, ECK8f.osx7Pl0E.eszJ2B0a(), ECK8f.this.eLbhX59K);
            ECK8f.this.aXYSYCVY = j10;
            float fRjljd6i = ECK8f.this.rjljd6i() - fOsx7Pl0E;
            ECK8f.this.zPJpxWz(fOsx7Pl0E);
            this.$beforeFrame.invoke(Float.valueOf(fRjljd6i));
        }
    }

    public ECK8f(androidx.compose.animation.core.HicDZW hicDZW) {
        this.eszJ2B0a = hicDZW.eszJ2B0a(FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0082 A[Catch: all -> 0x00ae, PHI: r0 r2 r12 r13 r14
  0x0082: PHI (r0v9 ??) = (r0v3 ??), (r0v15 ??) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r2v4 androidx.compose.foundation.gestures.ECK8f$AAnYcst) = (r2v2 androidx.compose.foundation.gestures.ECK8f$AAnYcst), (r2v5 androidx.compose.foundation.gestures.ECK8f$AAnYcst) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r12v7 float) = (r12v4 float), (r12v8 float) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r13v7 kotlin.jvm.functions.Function1) = (r13v4 kotlin.jvm.functions.Function1), (r13v8 kotlin.jvm.functions.Function1) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r14v15 androidx.compose.foundation.gestures.ECK8f) = (r14v9 androidx.compose.foundation.gestures.ECK8f), (r14v16 androidx.compose.foundation.gestures.ECK8f) binds: [B:30:0x007b, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x00ae, blocks: (B:36:0x00a2, B:31:0x0082, B:33:0x008c), top: B:59:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[Catch: all -> 0x00ae, TryCatch #2 {all -> 0x00ae, blocks: (B:36:0x00a2, B:31:0x0082, B:33:0x008c), top: B:59:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9 A[PHI: r0 r2 r13 r14
  0x00a9: PHI (r0v4 ??) = (r0v16 ??), (r0v17 ??) binds: [B:32:0x008a, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r2v3 androidx.compose.foundation.gestures.ECK8f$AAnYcst) = (r2v4 androidx.compose.foundation.gestures.ECK8f$AAnYcst), (r2v5 androidx.compose.foundation.gestures.ECK8f$AAnYcst) binds: [B:32:0x008a, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r13v5 kotlin.jvm.functions.Function1) = (r13v7 kotlin.jvm.functions.Function1), (r13v8 kotlin.jvm.functions.Function1) binds: [B:32:0x008a, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r14v11 androidx.compose.foundation.gestures.ECK8f) = (r14v15 androidx.compose.foundation.gestures.ECK8f), (r14v16 androidx.compose.foundation.gestures.ECK8f) binds: [B:32:0x008a, B:38:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bc A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:13:0x0034, B:48:0x00d1, B:42:0x00b1, B:45:0x00bc), top: B:55:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2 A[EXC_TOP_SPLITTER, PHI: r0 r2 r12 r13 r14
  0x00a2: PHI (r0v10 ??) = (r0v14 ??), (r0v11 ??) binds: [B:34:0x009f, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r2v5 androidx.compose.foundation.gestures.ECK8f$AAnYcst) = (r2v4 androidx.compose.foundation.gestures.ECK8f$AAnYcst), (r2v8 androidx.compose.foundation.gestures.ECK8f$AAnYcst) binds: [B:34:0x009f, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r12v8 float) = (r12v7 float), (r12v13 float) binds: [B:34:0x009f, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r13v8 kotlin.jvm.functions.Function1) = (r13v7 kotlin.jvm.functions.Function1), (r13v15 kotlin.jvm.functions.Function1) binds: [B:34:0x009f, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r14v16 androidx.compose.foundation.gestures.ECK8f) = (r14v15 androidx.compose.foundation.gestures.ECK8f), (r14v18 androidx.compose.foundation.gestures.ECK8f) binds: [B:34:0x009f, B:21:0x0055] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v12, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.compose.foundation.gestures.ECK8f] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.foundation.gestures.ECK8f] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009f -> B:59:0x00a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object oZ7qYn(kotlin.jvm.functions.Function1 r12, kotlin.jvm.functions.Function0 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.ECK8f.oZ7qYn(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final float rjljd6i() {
        return this.ivfTYNl;
    }

    public final void zPJpxWz(float f10) {
        this.ivfTYNl = f10;
    }
}
