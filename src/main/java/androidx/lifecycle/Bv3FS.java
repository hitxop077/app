package androidx.lifecycle;

import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.F2eIDhA8;
import kotlinx.coroutines.MNBnd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ ZKBAd $this_asFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ RNKsLmd $observer;
            final /* synthetic */ ZKBAd $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(ZKBAd zKBAd, RNKsLmd rNKsLmd, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$this_asFlow = zKBAd;
                this.$observer = rNKsLmd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AAnYcst(this.$this_asFlow, this.$observer, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$this_asFlow.removeObserver(this.$observer);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0603MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ RNKsLmd $observer;
            final /* synthetic */ ZKBAd $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0603MY3jR(ZKBAd zKBAd, RNKsLmd rNKsLmd, Continuation<? super C0603MY3jR> continuation) {
                super(2, continuation);
                this.$this_asFlow = zKBAd;
                this.$observer = rNKsLmd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0603MY3jR(this.$this_asFlow, this.$observer, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$this_asFlow.observeForever(this.$observer);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((C0603MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ZKBAd zKBAd, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$this_asFlow = zKBAd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            MY3jR mY3jR = new MY3jR(this.$this_asFlow, continuation);
            mY3jR.L$0 = obj;
            return mY3jR;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.lifecycle.RNKsLmd] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v5 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            RNKsLmd rNKsLmd;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r10 = this.label;
            try {
                if (r10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    final kotlinx.coroutines.channels.JmXmcSi jmXmcSi = (kotlinx.coroutines.channels.JmXmcSi) this.L$0;
                    RNKsLmd rNKsLmd2 = new RNKsLmd() { // from class: androidx.lifecycle.Lx1jI
                        @Override // androidx.lifecycle.RNKsLmd
                        public final void onChanged(Object obj2) {
                            jmXmcSi.eLbhX59K(obj2);
                        }
                    };
                    MNBnd mNBndCn2fu = kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu();
                    C0603MY3jR c0603MY3jR = new C0603MY3jR(this.$this_asFlow, rNKsLmd2, null);
                    this.L$0 = rNKsLmd2;
                    this.label = 1;
                    rNKsLmd = rNKsLmd2;
                    if (kotlinx.coroutines.HicDZW.dUI84(mNBndCn2fu, c0603MY3jR, this) == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (r10 == 1) {
                    RNKsLmd rNKsLmd3 = (RNKsLmd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    rNKsLmd = rNKsLmd3;
                } else {
                    if (r10 != 2) {
                        if (r10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Throwable th2 = (Throwable) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        throw th2;
                    }
                    RNKsLmd rNKsLmd4 = (RNKsLmd) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r10 = rNKsLmd4;
                }
                throw new KotlinNothingValueException();
                this.L$0 = rNKsLmd;
                this.label = 2;
                r10 = rNKsLmd;
                if (kotlinx.coroutines.VX4rr.eszJ2B0a(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw new KotlinNothingValueException();
            } catch (Throwable th3) {
                CoroutineContext coroutineContextPlus = kotlinx.coroutines.Q5YIo.eLbhX59K().cn2fu().plus(F2eIDhA8.njNibPNp);
                AAnYcst aAnYcst = new AAnYcst(this.$this_asFlow, r10, null);
                this.L$0 = th3;
                this.label = 3;
                if (kotlinx.coroutines.HicDZW.dUI84(coroutineContextPlus, aAnYcst, this) != coroutine_suspended) {
                    throw th3;
                }
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.channels.JmXmcSi jmXmcSi, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(jmXmcSi, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final kotlinx.coroutines.flow.HicDZW eszJ2B0a(ZKBAd zKBAd) {
        Intrinsics.checkNotNullParameter(zKBAd, "<this>");
        return kotlinx.coroutines.flow.Lx1jI.uTIfLNK0(kotlinx.coroutines.flow.Lx1jI.ivfTYNl(new MY3jR(zKBAd, null)));
    }
}
