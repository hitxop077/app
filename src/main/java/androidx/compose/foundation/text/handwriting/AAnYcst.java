package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.gestures.LksRT6;
import androidx.compose.ui.focus.ItX6BnZf;
import androidx.compose.ui.focus.W7Cnq5;
import androidx.compose.ui.input.pointer.BgOcqi;
import androidx.compose.ui.input.pointer.Gyx10a;
import androidx.compose.ui.input.pointer.Kuh1mAB7;
import androidx.compose.ui.input.pointer.RNKsLmd;
import androidx.compose.ui.input.pointer.U080F;
import androidx.compose.ui.node.VVpVRy;
import androidx.compose.ui.node.Wg91SLQ;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst extends VVpVRy implements Wg91SLQ, W7Cnq5 {
    public final Kuh1mAB7 lw3QOa = (Kuh1mAB7) mbqfW(BgOcqi.eszJ2B0a(new MY3jR(null)));
    public Function0 sRtu3PUY;
    public boolean ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.handwriting.AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0410MY3jR extends RestrictedSuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ AAnYcst this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0410MY3jR(AAnYcst aAnYcst, Continuation<? super C0410MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0410MY3jR c0410MY3jR = new C0410MY3jR(this.this$0, continuation);
                c0410MY3jR.L$0 = obj;
                return c0410MY3jR;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(androidx.compose.ui.input.pointer.AAnYcst aAnYcst, Continuation<? super Unit> continuation) {
                return ((C0410MY3jR) create(aAnYcst, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0059, code lost:
            
                if (r8 == r1) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:40:0x00e8, code lost:
            
                if (r9 == r1) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:67:0x0180, code lost:
            
                if (r5 == r1) goto L68;
             */
            /* JADX WARN: Code restructure failed: missing block: B:68:0x0182, code lost:
            
                return r1;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00e8 -> B:42:0x00ec). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0180 -> B:69:0x0183). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r18) {
                /*
                    Method dump skipped, instruction units count: 455
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.handwriting.AAnYcst.MY3jR.C0410MY3jR.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = AAnYcst.this.new MY3jR(continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                RNKsLmd rNKsLmd = (RNKsLmd) this.L$0;
                C0410MY3jR c0410MY3jR = new C0410MY3jR(AAnYcst.this, null);
                this.label = 1;
                if (LksRT6.zDWsfFRp(rNKsLmd, c0410MY3jR, this) == coroutine_suspended) {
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
    }

    public AAnYcst(Function0 function0) {
        this.sRtu3PUY = function0;
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void ax4dV() {
        this.lw3QOa.ax4dV();
    }

    public final Function0 j7Fl83() {
        return this.sRtu3PUY;
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void k85yoboL(U080F u080f, Gyx10a gyx10a, long j10) {
        this.lw3QOa.k85yoboL(u080f, gyx10a, j10);
    }

    @Override // androidx.compose.ui.focus.W7Cnq5
    public void o2Yc6s8(ItX6BnZf itX6BnZf) {
        this.ytgMq = itX6BnZf.isFocused();
    }

    public final void ywA25jds(Function0 function0) {
        this.sRtu3PUY = function0;
    }
}
