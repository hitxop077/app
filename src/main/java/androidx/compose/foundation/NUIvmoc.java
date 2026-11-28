package androidx.compose.foundation;

import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.node.Wg91SLQ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class NUIvmoc extends androidx.compose.foundation.MY3jR implements Wg91SLQ {
    public String iAc5tE;
    public Function0 jjhZYMmG;
    public Function0 xDFeab8G;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m55invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m55invokek4lQ0M(long j10) {
            Function0 function0 = NUIvmoc.this.xDFeab8G;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function3 {
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m56invoked4ec7I((androidx.compose.foundation.gestures.ItX6BnZf) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m56invoked4ec7I(androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf, long j10, Continuation<? super Unit> continuation) {
            LNd998w lNd998w = NUIvmoc.this.new LNd998w(continuation);
            lNd998w.L$0 = itX6BnZf;
            lNd998w.J$0 = j10;
            return lNd998w.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf = (androidx.compose.foundation.gestures.ItX6BnZf) this.L$0;
                long j10 = this.J$0;
                if (NUIvmoc.this.wbdsoq()) {
                    NUIvmoc nUIvmoc = NUIvmoc.this;
                    this.label = 1;
                    if (nUIvmoc.pOWyalWZ(itX6BnZf, j10, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Function0 function0 = NUIvmoc.this.jjhZYMmG;
            if (function0 != null) {
                function0.invoke();
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m57invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m57invokek4lQ0M(long j10) {
            if (NUIvmoc.this.wbdsoq()) {
                NUIvmoc.this.rjEcYLh().invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m58invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m58invokek4lQ0M(long j10) {
            Function0 function0 = NUIvmoc.this.jjhZYMmG;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public /* synthetic */ NUIvmoc(Function0 function0, String str, Function0 function1, Function0 function2, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str2, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, str, function1, function2, vVpVRy, kuh1mAB7, z10, str2, w7Cnq5);
    }

    @Override // androidx.compose.foundation.MY3jR
    public Object jG8vLKI(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation continuation) {
        Object objRjljd6i = androidx.compose.foundation.gestures.YcaGN.rjljd6i(rNKsLmd, (!wbdsoq() || this.xDFeab8G == null) ? null : new AAnYcst(), (!wbdsoq() || this.jjhZYMmG == null) ? null : new RFQ3AA8(), new LNd998w(null), new N1vNRFSd(), continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
    }

    public void mam7B(Function0 function0, String str, Function0 function1, Function0 function2, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str2, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5) {
        boolean z11;
        if (!Intrinsics.areEqual(this.iAc5tE, str)) {
            this.iAc5tE = str;
            MCUSO.aXYSYCVY(this);
        }
        if ((this.jjhZYMmG == null) != (function1 == null)) {
            roOlr();
            MCUSO.aXYSYCVY(this);
            z11 = true;
        } else {
            z11 = false;
        }
        this.jjhZYMmG = function1;
        if ((this.xDFeab8G == null) != (function2 == null)) {
            z11 = true;
        }
        this.xDFeab8G = function2;
        boolean z12 = wbdsoq() == z10 ? z11 : true;
        m9CVKvQy(vVpVRy, kuh1mAB7, z10, str2, w7Cnq5, function0);
        if (z12) {
            hLnhOuCL();
        }
    }

    @Override // androidx.compose.foundation.MY3jR
    public void xh7Miikf(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        if (this.jjhZYMmG != null) {
            androidx.compose.ui.semantics.AXWzg4r.wtGiK9b(xR9Xco, this.iAc5tE, new MY3jR());
        }
    }

    public NUIvmoc(Function0 function0, String str, Function0 function1, Function0 function2, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str2, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5) {
        super(vVpVRy, kuh1mAB7, z10, str2, w7Cnq5, function0, null);
        this.iAc5tE = str;
        this.jjhZYMmG = function1;
        this.xDFeab8G = function2;
    }
}
