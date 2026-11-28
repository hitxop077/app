package androidx.work.impl.constraints.controllers;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.channels.JmXmcSi;
import kotlinx.coroutines.channels.O5Z56VT6;
import kotlinx.coroutines.flow.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements LNd998w {
    public final v1rhqhyl.W7Cnq5 eszJ2B0a;

    /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0738MY3jR extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.MY3jR$MY3jR$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements androidx.work.impl.constraints.MY3jR {
            public final /* synthetic */ JmXmcSi aXYSYCVY;
            public final /* synthetic */ MY3jR eszJ2B0a;

            public AAnYcst(MY3jR mY3jR, JmXmcSi jmXmcSi) {
                this.eszJ2B0a = mY3jR;
                this.aXYSYCVY = jmXmcSi;
            }

            @Override // androidx.work.impl.constraints.MY3jR
            public void eszJ2B0a(Object obj) {
                this.aXYSYCVY.getChannel().eLbhX59K(this.eszJ2B0a.osx7Pl0E(obj) ? new androidx.work.impl.constraints.AAnYcst.C0733AAnYcst(this.eszJ2B0a.ivfTYNl()) : androidx.work.impl.constraints.AAnYcst.MY3jR.eszJ2B0a);
            }
        }

        /* JADX INFO: renamed from: androidx.work.impl.constraints.controllers.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0739MY3jR extends Lambda implements Function0 {
            final /* synthetic */ AAnYcst $listener;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0739MY3jR(MY3jR mY3jR, AAnYcst aAnYcst) {
                super(0);
                this.this$0 = mY3jR;
                this.$listener = aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m310invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m310invoke() {
                this.this$0.eszJ2B0a.osx7Pl0E(this.$listener);
            }
        }

        public C0738MY3jR(Continuation<? super C0738MY3jR> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0738MY3jR c0738MY3jR = MY3jR.this.new C0738MY3jR(continuation);
            c0738MY3jR.L$0 = obj;
            return c0738MY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                JmXmcSi jmXmcSi = (JmXmcSi) this.L$0;
                AAnYcst aAnYcst = new AAnYcst(MY3jR.this, jmXmcSi);
                MY3jR.this.eszJ2B0a.eLbhX59K(aAnYcst);
                C0739MY3jR c0739MY3jR = new C0739MY3jR(MY3jR.this, aAnYcst);
                this.label = 1;
                if (O5Z56VT6.aXYSYCVY(jmXmcSi, c0739MY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((C0738MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(v1rhqhyl.W7Cnq5 tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.eszJ2B0a = tracker;
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public boolean aXYSYCVY(weea2.JmXmcSi workSpec) {
        Intrinsics.checkNotNullParameter(workSpec, "workSpec");
        return eLbhX59K(workSpec) && osx7Pl0E(this.eszJ2B0a.ivfTYNl());
    }

    @Override // androidx.work.impl.constraints.controllers.LNd998w
    public kotlinx.coroutines.flow.HicDZW eszJ2B0a(androidx.work.N1vNRFSd constraints) {
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        return Lx1jI.ivfTYNl(new C0738MY3jR(null));
    }

    public abstract int ivfTYNl();

    public abstract boolean osx7Pl0E(Object obj);
}
