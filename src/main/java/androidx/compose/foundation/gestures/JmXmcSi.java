package androidx.compose.foundation.gestures;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static final Function3 eszJ2B0a = new MY3jR(null);
    public static final Function3 aXYSYCVY = new AAnYcst(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((kotlinx.coroutines.QLaNltKD) obj, ((Number) obj2).floatValue(), (Continuation<? super Unit>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, float f10, Continuation<? super Unit> continuation) {
            return new AAnYcst(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m68invoked4ec7I((kotlinx.coroutines.QLaNltKD) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m68invoked4ec7I(kotlinx.coroutines.QLaNltKD qLaNltKD, long j10, Continuation<? super Unit> continuation) {
            return new MY3jR(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
    }

    public static final androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, XR9Xco xR9Xco, AliKj1I aliKj1I, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z11, Function3 function3, Function3 function4, boolean z12) {
        return jqavh.ivfTYNl(new DraggableElement(xR9Xco, aliKj1I, z10, vVpVRy, z11, function3, function4, z12));
    }

    public static final XR9Xco eszJ2B0a(Function1 function1) {
        return new Bv3FS(function1);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH oZ7qYn(androidx.compose.ui.JQAVH jqavh, XR9Xco xR9Xco, AliKj1I aliKj1I, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z11, Function3 function3, Function3 function4, boolean z12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z13 = z10;
        if ((i10 & 8) != 0) {
            vVpVRy = null;
        }
        return dUI84(jqavh, xR9Xco, aliKj1I, z13, vVpVRy, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? eszJ2B0a : function3, (i10 & 64) != 0 ? aXYSYCVY : function4, (i10 & 128) != 0 ? false : z12);
    }

    public static final long qLLw0g(long j10) {
        return fxz8mb.RkdvoZ.eszJ2B0a(Float.isNaN(fxz8mb.LksRT6.oZ7qYn(j10)) ? 0.0f : fxz8mb.LksRT6.oZ7qYn(j10), Float.isNaN(fxz8mb.LksRT6.rjljd6i(j10)) ? 0.0f : fxz8mb.LksRT6.rjljd6i(j10));
    }

    public static final float rjljd6i(long j10, AliKj1I aliKj1I) {
        return aliKj1I == AliKj1I.Vertical ? fu36n3.W7Cnq5.uYRSwDm(j10) : fu36n3.W7Cnq5.uTIfLNK0(j10);
    }

    public static final float zPJpxWz(long j10, AliKj1I aliKj1I) {
        return aliKj1I == AliKj1I.Vertical ? fxz8mb.LksRT6.rjljd6i(j10) : fxz8mb.LksRT6.oZ7qYn(j10);
    }
}
