package androidx.compose.foundation;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class U080F extends androidx.compose.foundation.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m60invokek4lQ0M(((fu36n3.W7Cnq5) obj).bsO5Vo());
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m60invokek4lQ0M(long j10) {
            if (U080F.this.wbdsoq()) {
                U080F.this.rjEcYLh().invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        /* synthetic */ long J$0;
        private /* synthetic */ Object L$0;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return m61invoked4ec7I((androidx.compose.foundation.gestures.ItX6BnZf) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo(), (Continuation) obj3);
        }

        /* JADX INFO: renamed from: invoke-d-4ec7I, reason: not valid java name */
        public final Object m61invoked4ec7I(androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf, long j10, Continuation<? super Unit> continuation) {
            MY3jR mY3jR = U080F.this.new MY3jR(continuation);
            mY3jR.L$0 = itX6BnZf;
            mY3jR.J$0 = j10;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.gestures.ItX6BnZf itX6BnZf = (androidx.compose.foundation.gestures.ItX6BnZf) this.L$0;
                long j10 = this.J$0;
                if (U080F.this.wbdsoq()) {
                    U080F u080f = U080F.this;
                    this.label = 1;
                    if (u080f.pOWyalWZ(itX6BnZf, j10, this) == coroutine_suspended) {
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

    public /* synthetic */ U080F(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(vVpVRy, kuh1mAB7, z10, str, w7Cnq5, function0);
    }

    public static /* synthetic */ Object sjlceay(U080F u080f, androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation continuation) {
        Object objOZ7qYn = androidx.compose.foundation.gestures.YcaGN.oZ7qYn(rNKsLmd, u080f.new MY3jR(null), u080f.new AAnYcst(), continuation);
        return objOZ7qYn == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOZ7qYn : Unit.INSTANCE;
    }

    public final void c8t6q(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
        m9CVKvQy(vVpVRy, kuh1mAB7, z10, str, w7Cnq5, function0);
    }

    @Override // androidx.compose.foundation.MY3jR
    public Object jG8vLKI(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation continuation) {
        return sjlceay(this, rNKsLmd, continuation);
    }

    public U080F(androidx.compose.foundation.interaction.VVpVRy vVpVRy, Kuh1mAB7 kuh1mAB7, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
        super(vVpVRy, kuh1mAB7, z10, str, w7Cnq5, function0, null);
    }
}
