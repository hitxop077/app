package androidx.compose.ui.platform;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Db8eU7XV {
    public final androidx.compose.runtime.FjjWA4N aXYSYCVY;
    public final Db8eU7XV eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<MNBnd, Continuation<?>, Object> $session;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ Db8eU7XV this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements MNBnd {
            public final /* synthetic */ AtomicReference gmzPK;
            public final /* synthetic */ MNBnd njNibPNp;
            public final /* synthetic */ MNBnd vo5p9AUA;
            public final /* synthetic */ Db8eU7XV zYD7SXW6;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.Db8eU7XV$AAnYcst$MY3jR$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0529AAnYcst extends Lambda implements Function1 {
                public static final C0529AAnYcst INSTANCE = new C0529AAnYcst();

                public C0529AAnYcst() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((kotlinx.coroutines.QLaNltKD) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(kotlinx.coroutines.QLaNltKD qLaNltKD) {
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.Db8eU7XV$AAnYcst$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0530MY3jR extends ContinuationImpl {
                int label;
                /* synthetic */ Object result;

                public C0530MY3jR(Continuation<? super C0530MY3jR> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.eszJ2B0a(null, this);
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
                final /* synthetic */ MNBnd $parentSession;
                final /* synthetic */ GJpNs6 $request;
                int label;
                final /* synthetic */ Db8eU7XV this$0;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.Db8eU7XV$AAnYcst$MY3jR$RFQ3AA8$AAnYcst, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0531AAnYcst extends SuspendLambda implements Function2 {
                    final /* synthetic */ MNBnd $parentSession;
                    final /* synthetic */ GJpNs6 $request;
                    /* synthetic */ Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0531AAnYcst(GJpNs6 gJpNs6, MNBnd mNBnd, Continuation<? super C0531AAnYcst> continuation) {
                        super(2, continuation);
                        this.$request = gJpNs6;
                        this.$parentSession = mNBnd;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0531AAnYcst c0531AAnYcst = new C0531AAnYcst(this.$request, this.$parentSession, continuation);
                        c0531AAnYcst.L$0 = obj;
                        return c0531AAnYcst;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(HTDmd hTDmd, Continuation<? super Unit> continuation) {
                        return ((C0531AAnYcst) create(hTDmd, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i10 = this.label;
                        if (i10 == 0) {
                            ResultKt.throwOnFailure(obj);
                            HTDmd hTDmd = (HTDmd) this.L$0;
                            GJpNs6 gJpNs6 = this.$request;
                            MNBnd mNBnd = this.$parentSession;
                            this.label = 1;
                            if (hTDmd.eszJ2B0a(gJpNs6, mNBnd, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        throw new KotlinNothingValueException();
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.ui.platform.Db8eU7XV$AAnYcst$MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Obfuscated */
                public static final class C0532MY3jR extends Lambda implements Function0 {
                    final /* synthetic */ Db8eU7XV this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0532MY3jR(Db8eU7XV db8eU7XV) {
                        super(0);
                        this.this$0 = db8eU7XV;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final HTDmd invoke() {
                        return this.this$0.aXYSYCVY();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public RFQ3AA8(Db8eU7XV db8eU7XV, GJpNs6 gJpNs6, MNBnd mNBnd, Continuation<? super RFQ3AA8> continuation) {
                    super(2, continuation);
                    this.this$0 = db8eU7XV;
                    this.$request = gJpNs6;
                    this.$parentSession = mNBnd;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new RFQ3AA8(this.this$0, this.$request, this.$parentSession, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = androidx.compose.runtime.SvaBAkIt.rtsRj(new C0532MY3jR(this.this$0));
                        C0531AAnYcst c0531AAnYcst = new C0531AAnYcst(this.$request, this.$parentSession, null);
                        this.label = 1;
                        if (kotlinx.coroutines.flow.Lx1jI.qLLw0g(hicDZWRtsRj, c0531AAnYcst, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new IllegalStateException("Interceptors flow should never terminate.");
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Unit unit, Continuation<?> continuation) {
                    return ((RFQ3AA8) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(MNBnd mNBnd, AtomicReference atomicReference, Db8eU7XV db8eU7XV) {
                this.vo5p9AUA = mNBnd;
                this.gmzPK = atomicReference;
                this.zYD7SXW6 = db8eU7XV;
                this.njNibPNp = mNBnd;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // androidx.compose.ui.platform.C7hy1o
            public Object eszJ2B0a(GJpNs6 gJpNs6, Continuation continuation) {
                C0530MY3jR c0530MY3jR;
                if (continuation instanceof C0530MY3jR) {
                    c0530MY3jR = (C0530MY3jR) continuation;
                    int i10 = c0530MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0530MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c0530MY3jR = new C0530MY3jR(continuation);
                    }
                } else {
                    c0530MY3jR = new C0530MY3jR(continuation);
                }
                Object obj = c0530MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c0530MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AtomicReference atomicReference = this.gmzPK;
                    C0529AAnYcst c0529AAnYcst = C0529AAnYcst.INSTANCE;
                    RFQ3AA8 rfq3aa8 = new RFQ3AA8(this.zYD7SXW6, gJpNs6, this.vo5p9AUA, null);
                    c0530MY3jR.label = 1;
                    if (androidx.compose.ui.Gyx10a.zDWsfFRp(atomicReference, c0529AAnYcst, rfq3aa8, c0530MY3jR) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlinx.coroutines.QLaNltKD
            public CoroutineContext getCoroutineContext() {
                return this.njNibPNp.getCoroutineContext();
            }

            @Override // androidx.compose.ui.platform.C7hy1o
            public View getView() {
                return this.njNibPNp.getView();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super MNBnd, ? super Continuation<?>, ? extends Object> function2, Db8eU7XV db8eU7XV, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$session = function2;
            this.this$0 = db8eU7XV;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$session, this.this$0, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MNBnd mNBnd, Continuation<?> continuation) {
            return ((AAnYcst) create(mNBnd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR((MNBnd) this.L$0, androidx.compose.ui.Gyx10a.eszJ2B0a(), this.this$0);
                Function2<MNBnd, Continuation<?>, Object> function2 = this.$session;
                this.label = 1;
                if (function2.invoke(mY3jR, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Db8eU7XV.this.zDWsfFRp(null, null, this);
        }
    }

    public Db8eU7XV(HTDmd hTDmd, Db8eU7XV db8eU7XV) {
        this.eszJ2B0a = db8eU7XV;
        this.aXYSYCVY = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(hTDmd, null, 2, null);
    }

    public final HTDmd aXYSYCVY() {
        return (HTDmd) this.aXYSYCVY.getValue();
    }

    public final void eLbhX59K(HTDmd hTDmd) {
        this.aXYSYCVY.setValue(hTDmd);
    }

    public final void ivfTYNl(HTDmd hTDmd) {
        eLbhX59K(hTDmd);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zDWsfFRp(androidx.compose.ui.node.PNhZ1c pNhZ1c, Function2 function2, Continuation continuation) {
        MY3jR mY3jR;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Db8eU7XV db8eU7XV = this.eszJ2B0a;
            AAnYcst aAnYcst = new AAnYcst(function2, this, null);
            mY3jR.label = 1;
            if (FOuNY.zDWsfFRp(pNhZ1c, db8eU7XV, aAnYcst, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
