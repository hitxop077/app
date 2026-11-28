package androidx.compose.foundation.gestures;

import androidx.compose.ui.node.Wg91SLQ;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.TEyEX;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Gyx10a extends androidx.compose.ui.node.VVpVRy implements Wg91SLQ, androidx.compose.ui.node.GU39Hcg {
    public boolean aunfN;
    public androidx.compose.foundation.interaction.AAnYcst gzG2nSGx;
    public final Function1 kEFka3 = new MY3jR();
    public boolean lw3QOa;
    public androidx.compose.ui.input.pointer.Kuh1mAB7 lxTJQA;
    public kotlinx.coroutines.channels.W7Cnq5 nhkrxQ;
    public androidx.compose.foundation.interaction.VVpVRy qLTwSRg;
    public AliKj1I sRtu3PUY;
    public Function1 ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.Gyx10a$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0332AAnYcst extends Lambda implements Function2 {
            final /* synthetic */ ukcyk.LNd998w $velocityTracker;
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0332AAnYcst(ukcyk.LNd998w lNd998w, Gyx10a gyx10a) {
                super(2);
                this.$velocityTracker = lNd998w;
                this.this$0 = gyx10a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m65invokeUv8p0NA((androidx.compose.ui.input.pointer.IMpOqqn) obj, ((fu36n3.W7Cnq5) obj2).bsO5Vo());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-Uv8p0NA, reason: not valid java name */
            public final void m65invokeUv8p0NA(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, long j10) {
                ukcyk.N1vNRFSd.eLbhX59K(this.$velocityTracker, iMpOqqn);
                kotlinx.coroutines.channels.W7Cnq5 w7Cnq5 = this.this$0.nhkrxQ;
                if (w7Cnq5 != null) {
                    kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(w7Cnq5.eLbhX59K(new U080F.AAnYcst(j10, null)));
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            final /* synthetic */ ukcyk.LNd998w $velocityTracker;
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(ukcyk.LNd998w lNd998w, Gyx10a gyx10a) {
                super(1);
                this.$velocityTracker = lNd998w;
                this.this$0 = gyx10a;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.input.pointer.IMpOqqn) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
                ukcyk.N1vNRFSd.eLbhX59K(this.$velocityTracker, iMpOqqn);
                float fOZ7qYn = ((TEyEX) androidx.compose.ui.node.HicDZW.eszJ2B0a(this.this$0, CuakH3s9.rtsRj())).oZ7qYn();
                long jAXYSYCVY = this.$velocityTracker.aXYSYCVY(fxz8mb.RkdvoZ.eszJ2B0a(fOZ7qYn, fOZ7qYn));
                this.$velocityTracker.ivfTYNl();
                kotlinx.coroutines.channels.W7Cnq5 w7Cnq5 = this.this$0.nhkrxQ;
                if (w7Cnq5 != null) {
                    kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(w7Cnq5.eLbhX59K(new U080F.LNd998w(JmXmcSi.qLLw0g(jAXYSYCVY), null)));
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ androidx.compose.ui.input.pointer.RNKsLmd $$this$SuspendingPointerInputModifierNode;
            final /* synthetic */ Function2<androidx.compose.ui.input.pointer.IMpOqqn, fu36n3.W7Cnq5, Unit> $onDrag;
            final /* synthetic */ Function0<Unit> $onDragCancel;
            final /* synthetic */ Function1<androidx.compose.ui.input.pointer.IMpOqqn, Unit> $onDragEnd;
            final /* synthetic */ Function3<androidx.compose.ui.input.pointer.IMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn, fu36n3.W7Cnq5, Unit> $onDragStart;
            final /* synthetic */ Function0<Boolean> $shouldAwaitTouchSlop;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Gyx10a gyx10a, androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Function3<? super androidx.compose.ui.input.pointer.IMpOqqn, ? super androidx.compose.ui.input.pointer.IMpOqqn, ? super fu36n3.W7Cnq5, Unit> function3, Function1<? super androidx.compose.ui.input.pointer.IMpOqqn, Unit> function1, Function0<Unit> function0, Function0<Boolean> function2, Function2<? super androidx.compose.ui.input.pointer.IMpOqqn, ? super fu36n3.W7Cnq5, Unit> function4, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = gyx10a;
                this.$$this$SuspendingPointerInputModifierNode = rNKsLmd;
                this.$onDragStart = function3;
                this.$onDragEnd = function1;
                this.$onDragCancel = function0;
                this.$shouldAwaitTouchSlop = function2;
                this.$onDrag = function4;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.this$0, this.$$this$SuspendingPointerInputModifierNode, this.$onDragStart, this.$onDragEnd, this.$onDragCancel, this.$shouldAwaitTouchSlop, this.$onDrag, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:24:0x0055  */
            /* JADX WARN: Code duplicated, block: B:29:0x0067  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlinx.coroutines.QLaNltKD qLaNltKD;
                MY3jR mY3jR;
                CancellationException cancellationException;
                kotlinx.coroutines.channels.W7Cnq5 w7Cnq5;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    try {
                        AliKj1I aliKj1I = this.this$0.sRtu3PUY;
                        androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = this.$$this$SuspendingPointerInputModifierNode;
                        Function3<androidx.compose.ui.input.pointer.IMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn, fu36n3.W7Cnq5, Unit> function3 = this.$onDragStart;
                        Function1<androidx.compose.ui.input.pointer.IMpOqqn, Unit> function1 = this.$onDragEnd;
                        Function0<Unit> function0 = this.$onDragCancel;
                        Function0<Boolean> function2 = this.$shouldAwaitTouchSlop;
                        Function2<androidx.compose.ui.input.pointer.IMpOqqn, fu36n3.W7Cnq5, Unit> function4 = this.$onDrag;
                        this.L$0 = qLaNltKD;
                        this.label = 1;
                        mY3jR = this;
                        try {
                            if (VI3TfJlk.ivfTYNl(rNKsLmd, function3, function1, function0, function2, aliKj1I, function4, mY3jR) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } catch (CancellationException e10) {
                            e = e10;
                            cancellationException = e;
                            w7Cnq5 = mY3jR.this$0.nhkrxQ;
                            if (w7Cnq5 != null) {
                                kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(w7Cnq5.eLbhX59K(U080F.MY3jR.eszJ2B0a));
                            }
                            if (!kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                                throw cancellationException;
                            }
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        mY3jR = this;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                    } catch (CancellationException e12) {
                        cancellationException = e12;
                        mY3jR = this;
                        w7Cnq5 = mY3jR.this$0.nhkrxQ;
                        if (w7Cnq5 != null) {
                            kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(w7Cnq5.eLbhX59K(U080F.MY3jR.eszJ2B0a));
                        }
                        if (!kotlinx.coroutines.YcaGN.rjljd6i(qLaNltKD)) {
                            throw cancellationException;
                        }
                    }
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends Lambda implements Function3 {
            final /* synthetic */ ukcyk.LNd998w $velocityTracker;
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(Gyx10a gyx10a, ukcyk.LNd998w lNd998w) {
                super(3);
                this.this$0 = gyx10a;
                this.$velocityTracker = lNd998w;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                m66invoke0AR0LA0((androidx.compose.ui.input.pointer.IMpOqqn) obj, (androidx.compose.ui.input.pointer.IMpOqqn) obj2, ((fu36n3.W7Cnq5) obj3).bsO5Vo());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-0AR0LA0, reason: not valid java name */
            public final void m66invoke0AR0LA0(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn, androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn2, long j10) {
                if (((Boolean) this.this$0.e6rmnLZn().invoke(iMpOqqn)).booleanValue()) {
                    if (!this.this$0.aunfN) {
                        if (this.this$0.nhkrxQ == null) {
                            this.this$0.nhkrxQ = kotlinx.coroutines.channels.JQAVH.aXYSYCVY(IntCompanionObject.MAX_VALUE, null, null, 6, null);
                        }
                        this.this$0.sjlceay();
                    }
                    ukcyk.N1vNRFSd.eLbhX59K(this.$velocityTracker, iMpOqqn);
                    long jRJCQt16 = fu36n3.W7Cnq5.rJCQt16(iMpOqqn2.oZ7qYn(), j10);
                    kotlinx.coroutines.channels.W7Cnq5 w7Cnq5 = this.this$0.nhkrxQ;
                    if (w7Cnq5 != null) {
                        kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(w7Cnq5.eLbhX59K(new U080F.RFQ3AA8(jRJCQt16, null)));
                    }
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function0 {
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(Gyx10a gyx10a) {
                super(0);
                this.this$0 = gyx10a;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m67invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m67invoke() {
                kotlinx.coroutines.channels.W7Cnq5 w7Cnq5 = this.this$0.nhkrxQ;
                if (w7Cnq5 != null) {
                    kotlinx.coroutines.channels.Lx1jI.aXYSYCVY(w7Cnq5.eLbhX59K(U080F.MY3jR.eszJ2B0a));
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends Lambda implements Function0 {
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(Gyx10a gyx10a) {
                super(0);
                this.this$0 = gyx10a;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(!this.this$0.m9CVKvQy());
            }
        }

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = Gyx10a.this.new AAnYcst(continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(rNKsLmd, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.input.pointer.RNKsLmd rNKsLmd = (androidx.compose.ui.input.pointer.RNKsLmd) this.L$0;
                ukcyk.LNd998w lNd998w = new ukcyk.LNd998w();
                MY3jR mY3jR = new MY3jR(Gyx10a.this, rNKsLmd, new N1vNRFSd(Gyx10a.this, lNd998w), new LNd998w(lNd998w, Gyx10a.this), new RFQ3AA8(Gyx10a.this), new XbU7b(Gyx10a.this), new C0332AAnYcst(lNd998w, Gyx10a.this), null);
                this.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(mY3jR, this) == coroutine_suspended) {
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.this.hLnhOuCL(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
            return (Boolean) Gyx10a.this.e6rmnLZn().invoke(iMpOqqn);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public N1vNRFSd(Continuation<? super N1vNRFSd> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.this.kD6QDVn(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Gyx10a.this.cSLNcU(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref.ObjectRef<U080F> $event;
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ Gyx10a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Ref.ObjectRef<U080F> objectRef, Gyx10a gyx10a, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.$event = objectRef;
                this.this$0 = gyx10a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                MY3jR mY3jR = new MY3jR(this.$event, this.this$0, continuation);
                mY3jR.L$0 = obj;
                return mY3jR;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Function1 function1;
                U080F u080f;
                T t10;
                Ref.ObjectRef<U080F> objectRef;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    function1 = (Function1) this.L$0;
                    u080f = this.$event.element;
                    if (!(u080f instanceof U080F.LNd998w) || (u080f instanceof U080F.MY3jR)) {
                        return Unit.INSTANCE;
                    }
                    t10 = 0;
                    U080F.AAnYcst aAnYcst = u080f instanceof U080F.AAnYcst ? (U080F.AAnYcst) u080f : null;
                    if (aAnYcst != null) {
                        function1.invoke(aAnYcst);
                    }
                    objectRef = this.$event;
                    kotlinx.coroutines.channels.W7Cnq5 w7Cnq5 = this.this$0.nhkrxQ;
                    if (w7Cnq5 != null) {
                        this.L$0 = function1;
                        this.L$1 = objectRef;
                        this.label = 1;
                        obj = w7Cnq5.sMxPLer(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    objectRef.element = t10;
                    u080f = this.$event.element;
                    if (u080f instanceof U080F.LNd998w) {
                    }
                    return Unit.INSTANCE;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef = (Ref.ObjectRef) this.L$1;
                function1 = (Function1) this.L$0;
                ResultKt.throwOnFailure(obj);
                t10 = (U080F) obj;
                objectRef.element = t10;
                u080f = this.$event.element;
                if (u080f instanceof U080F.LNd998w) {
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Function1<? super U080F.AAnYcst, Unit> function1, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(function1, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            XbU7b xbU7b = Gyx10a.this.new XbU7b(continuation);
            xbU7b.L$0 = obj;
            return xbU7b;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0034 A[PHI: r1 r3
  0x0034: PHI (r1v14 kotlin.jvm.internal.Ref$ObjectRef) = (r1v6 kotlin.jvm.internal.Ref$ObjectRef), (r1v19 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]
  0x0034: PHI (r3v8 kotlinx.coroutines.QLaNltKD) = (r3v5 kotlinx.coroutines.QLaNltKD), (r3v11 kotlinx.coroutines.QLaNltKD) binds: [B:13:0x0031, B:36:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:19:0x005e A[PHI: r4
  0x005e: PHI (r4v7 kotlinx.coroutines.QLaNltKD) = 
  (r4v0 kotlinx.coroutines.QLaNltKD)
  (r4v3 kotlinx.coroutines.QLaNltKD)
  (r4v3 kotlinx.coroutines.QLaNltKD)
  (r4v3 kotlinx.coroutines.QLaNltKD)
  (r4v5 kotlinx.coroutines.QLaNltKD)
  (r4v8 kotlinx.coroutines.QLaNltKD)
 binds: [B:18:0x0056, B:45:0x00dc, B:47:0x00eb, B:41:0x00d5, B:30:0x008e, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x0064  */
        /* JADX WARN: Code duplicated, block: B:23:0x0071  */
        /* JADX WARN: Code duplicated, block: B:26:0x0082  */
        /* JADX WARN: Code duplicated, block: B:31:0x0090  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:44:0x00da A[Catch: CancellationException -> 0x00d8, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Code duplicated, block: B:46:0x00de A[Catch: CancellationException -> 0x00d8, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00d8, blocks: (B:38:0x00bb, B:40:0x00c1, B:44:0x00da, B:46:0x00de), top: B:59:0x00bb }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00d5 -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00dc -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00eb -> B:19:0x005e). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00fb -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 276
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.Gyx10a.XbU7b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((XbU7b) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public Gyx10a(Function1 function1, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, AliKj1I aliKj1I) {
        this.sRtu3PUY = aliKj1I;
        this.ytgMq = function1;
        this.lw3QOa = z10;
        this.qLTwSRg = vVpVRy;
    }

    public static /* synthetic */ void mam7B(Gyx10a gyx10a, Function1 function1, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, AliKj1I aliKj1I, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: update");
        }
        if ((i10 & 1) != 0) {
            function1 = gyx10a.ytgMq;
        }
        if ((i10 & 2) != 0) {
            z10 = gyx10a.lw3QOa;
        }
        if ((i10 & 4) != 0) {
            vVpVRy = gyx10a.qLTwSRg;
        }
        if ((i10 & 8) != 0) {
            aliKj1I = gyx10a.sRtu3PUY;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        boolean z12 = z11;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = vVpVRy;
        Function1 function2 = function1;
        gyx10a.c8t6q(function2, z10, vVpVRy2, aliKj1I, z12);
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void ax4dV() {
        androidx.compose.ui.input.pointer.Kuh1mAB7 kuh1mAB7 = this.lxTJQA;
        if (kuh1mAB7 != null) {
            kuh1mAB7.ax4dV();
        }
    }

    public final void c8t6q(Function1 function1, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, AliKj1I aliKj1I, boolean z11) {
        androidx.compose.ui.input.pointer.Kuh1mAB7 kuh1mAB7;
        this.ytgMq = function1;
        boolean z12 = true;
        if (this.lw3QOa != z10) {
            this.lw3QOa = z10;
            if (!z10) {
                yFlnvGrD();
                androidx.compose.ui.input.pointer.Kuh1mAB7 kuh1mAB8 = this.lxTJQA;
                if (kuh1mAB8 != null) {
                    mpAwBV(kuh1mAB8);
                }
                this.lxTJQA = null;
            }
            z11 = true;
        }
        if (!Intrinsics.areEqual(this.qLTwSRg, vVpVRy)) {
            yFlnvGrD();
            this.qLTwSRg = vVpVRy;
        }
        if (this.sRtu3PUY != aliKj1I) {
            this.sRtu3PUY = aliKj1I;
        } else {
            z12 = z11;
        }
        if (!z12 || (kuh1mAB7 = this.lxTJQA) == null) {
            return;
        }
        kuh1mAB7.iQJlO();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object cSLNcU(Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Gyx10a gyx10a;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object obj = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.compose.foundation.interaction.AAnYcst aAnYcst = this.gzG2nSGx;
            if (aAnYcst != null) {
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.qLTwSRg;
                if (vVpVRy != null) {
                    androidx.compose.foundation.interaction.MY3jR mY3jR = new androidx.compose.foundation.interaction.MY3jR(aAnYcst);
                    rfq3aa8.L$0 = this;
                    rfq3aa8.label = 1;
                    if (vVpVRy.aXYSYCVY(mY3jR, rfq3aa8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                gyx10a = this;
            } else {
                gyx10a = this;
            }
            gyx10a.pOWyalWZ(fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        gyx10a = (Gyx10a) rfq3aa8.L$0;
        ResultKt.throwOnFailure(obj);
        gyx10a.gzG2nSGx = null;
        gyx10a.pOWyalWZ(fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public final Function1 e6rmnLZn() {
        return this.ytgMq;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r2.aXYSYCVY(r5, r0) == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object hLnhOuCL(androidx.compose.foundation.gestures.U080F.RFQ3AA8 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.Gyx10a.LNd998w
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.gestures.Gyx10a$LNd998w r0 = (androidx.compose.foundation.gestures.Gyx10a.LNd998w) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.Gyx10a$LNd998w r0 = new androidx.compose.foundation.gestures.Gyx10a$LNd998w
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L40
            if (r2 != r3) goto L38
            java.lang.Object r7 = r0.L$2
            androidx.compose.foundation.interaction.AAnYcst r7 = (androidx.compose.foundation.interaction.AAnYcst) r7
            java.lang.Object r1 = r0.L$1
            androidx.compose.foundation.gestures.U080F$RFQ3AA8 r1 = (androidx.compose.foundation.gestures.U080F.RFQ3AA8) r1
            java.lang.Object r0 = r0.L$0
            androidx.compose.foundation.gestures.Gyx10a r0 = (androidx.compose.foundation.gestures.Gyx10a) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L85
        L38:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L40:
            java.lang.Object r7 = r0.L$1
            androidx.compose.foundation.gestures.U080F$RFQ3AA8 r7 = (androidx.compose.foundation.gestures.U080F.RFQ3AA8) r7
            java.lang.Object r2 = r0.L$0
            androidx.compose.foundation.gestures.Gyx10a r2 = (androidx.compose.foundation.gestures.Gyx10a) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6a
        L4c:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.interaction.AAnYcst r8 = r6.gzG2nSGx
            if (r8 == 0) goto L69
            androidx.compose.foundation.interaction.VVpVRy r2 = r6.qLTwSRg
            if (r2 == 0) goto L69
            androidx.compose.foundation.interaction.MY3jR r5 = new androidx.compose.foundation.interaction.MY3jR
            r5.<init>(r8)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r2.aXYSYCVY(r5, r0)
            if (r8 != r1) goto L69
            goto L81
        L69:
            r2 = r6
        L6a:
            androidx.compose.foundation.interaction.AAnYcst r8 = new androidx.compose.foundation.interaction.AAnYcst
            r8.<init>()
            androidx.compose.foundation.interaction.VVpVRy r4 = r2.qLTwSRg
            if (r4 == 0) goto L88
            r0.L$0 = r2
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.Object r0 = r4.aXYSYCVY(r8, r0)
            if (r0 != r1) goto L82
        L81:
            return r1
        L82:
            r1 = r7
            r7 = r8
            r0 = r2
        L85:
            r8 = r7
            r2 = r0
            r7 = r1
        L88:
            r2.gzG2nSGx = r8
            long r7 = r7.eszJ2B0a()
            r2.rjEcYLh(r7)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.Gyx10a.hLnhOuCL(androidx.compose.foundation.gestures.U080F$RFQ3AA8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.node.Wg91SLQ
    public void k85yoboL(androidx.compose.ui.input.pointer.U080F u080f, androidx.compose.ui.input.pointer.Gyx10a gyx10a, long j10) {
        if (this.lw3QOa && this.lxTJQA == null) {
            this.lxTJQA = (androidx.compose.ui.input.pointer.Kuh1mAB7) mbqfW(wbdsoq());
        }
        androidx.compose.ui.input.pointer.Kuh1mAB7 kuh1mAB7 = this.lxTJQA;
        if (kuh1mAB7 != null) {
            kuh1mAB7.k85yoboL(u080f, gyx10a, j10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object kD6QDVn(U080F.LNd998w lNd998w, Continuation continuation) {
        N1vNRFSd n1vNRFSd;
        Gyx10a gyx10a;
        if (continuation instanceof N1vNRFSd) {
            n1vNRFSd = (N1vNRFSd) continuation;
            int i10 = n1vNRFSd.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                n1vNRFSd.label = i10 - Integer.MIN_VALUE;
            } else {
                n1vNRFSd = new N1vNRFSd(continuation);
            }
        } else {
            n1vNRFSd = new N1vNRFSd(continuation);
        }
        Object obj = n1vNRFSd.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = n1vNRFSd.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            androidx.compose.foundation.interaction.AAnYcst aAnYcst = this.gzG2nSGx;
            if (aAnYcst != null) {
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.qLTwSRg;
                if (vVpVRy != null) {
                    androidx.compose.foundation.interaction.RFQ3AA8 rfq3aa8 = new androidx.compose.foundation.interaction.RFQ3AA8(aAnYcst);
                    n1vNRFSd.L$0 = this;
                    n1vNRFSd.L$1 = lNd998w;
                    n1vNRFSd.label = 1;
                    if (vVpVRy.aXYSYCVY(rfq3aa8, n1vNRFSd) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                gyx10a = this;
            } else {
                gyx10a = this;
            }
            gyx10a.pOWyalWZ(lNd998w.eszJ2B0a());
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        lNd998w = (U080F.LNd998w) n1vNRFSd.L$1;
        gyx10a = (Gyx10a) n1vNRFSd.L$0;
        ResultKt.throwOnFailure(obj);
        gyx10a.gzG2nSGx = null;
        gyx10a.pOWyalWZ(lNd998w.eszJ2B0a());
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void lJEvO() {
        this.aunfN = false;
        yFlnvGrD();
    }

    public abstract boolean m9CVKvQy();

    public final boolean nMgzJAb() {
        return this.lw3QOa;
    }

    public abstract void pOWyalWZ(long j10);

    public abstract void rjEcYLh(long j10);

    public abstract Object roOlr(Function2 function2, Continuation continuation);

    public final void sjlceay() {
        this.aunfN = true;
        kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new XbU7b(null), 3, null);
    }

    public final androidx.compose.ui.input.pointer.Kuh1mAB7 wbdsoq() {
        return androidx.compose.ui.input.pointer.BgOcqi.eszJ2B0a(new AAnYcst(null));
    }

    public final void yFlnvGrD() {
        androidx.compose.foundation.interaction.AAnYcst aAnYcst = this.gzG2nSGx;
        if (aAnYcst != null) {
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = this.qLTwSRg;
            if (vVpVRy != null) {
                vVpVRy.eszJ2B0a(new androidx.compose.foundation.interaction.MY3jR(aAnYcst));
            }
            this.gzG2nSGx = null;
        }
    }
}
