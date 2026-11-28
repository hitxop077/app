package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.PNhZ1c;
import androidx.compose.foundation.TPlO3;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.IDClkQ0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static final Function1 eszJ2B0a = MY3jR.INSTANCE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ Ref.FloatRef $prev;
        final /* synthetic */ androidx.compose.foundation.gestures.AAnYcst $this_with;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.foundation.gestures.AAnYcst aAnYcst, Ref.FloatRef floatRef) {
            super(2);
            this.$this_with = aAnYcst;
            this.$prev = floatRef;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f10, float f11) {
            this.$this_with.eszJ2B0a(f10, f11);
            this.$prev.element = f10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        float F$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.uTIfLNK0(null, null, 0.0f, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(androidx.compose.ui.input.pointer.IMpOqqn iMpOqqn) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function4 {
        final /* synthetic */ Ref.FloatRef $remainingVelocity;
        final /* synthetic */ androidx.compose.foundation.gestures.N1vNRFSd $this_animateToWithDecay;
        final /* synthetic */ float $velocity;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.foundation.gestures.AAnYcst $$this$anchoredDrag;
            final /* synthetic */ Ref.FloatRef $prev;
            final /* synthetic */ Ref.FloatRef $remainingVelocity;
            final /* synthetic */ float $targetOffset;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(float f10, androidx.compose.foundation.gestures.AAnYcst aAnYcst, Ref.FloatRef floatRef, Ref.FloatRef floatRef2) {
                super(1);
                this.$targetOffset = f10;
                this.$$this$anchoredDrag = aAnYcst;
                this.$remainingVelocity = floatRef;
                this.$prev = floatRef2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.animation.core.GU39Hcg) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
                if (Math.abs(((Number) gU39Hcg.ivfTYNl()).floatValue()) < Math.abs(this.$targetOffset)) {
                    this.$$this$anchoredDrag.eszJ2B0a(((Number) gU39Hcg.ivfTYNl()).floatValue(), ((Number) gU39Hcg.osx7Pl0E()).floatValue());
                    this.$remainingVelocity.element = ((Number) gU39Hcg.osx7Pl0E()).floatValue();
                    this.$prev.element = ((Number) gU39Hcg.ivfTYNl()).floatValue();
                } else {
                    float fUYRSwDm = RFQ3AA8.uYRSwDm(((Number) gU39Hcg.ivfTYNl()).floatValue(), this.$targetOffset);
                    this.$$this$anchoredDrag.eszJ2B0a(fUYRSwDm, ((Number) gU39Hcg.osx7Pl0E()).floatValue());
                    this.$remainingVelocity.element = Float.isNaN(((Number) gU39Hcg.osx7Pl0E()).floatValue()) ? 0.0f : ((Number) gU39Hcg.osx7Pl0E()).floatValue();
                    this.$prev.element = fUYRSwDm;
                    gU39Hcg.eszJ2B0a();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, float f10, Ref.FloatRef floatRef, Continuation<? super N1vNRFSd> continuation) {
            super(4, continuation);
            this.$this_animateToWithDecay = n1vNRFSd;
            this.$velocity = f10;
            this.$remainingVelocity = floatRef;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(androidx.compose.foundation.gestures.AAnYcst aAnYcst, O5Z56VT6 o5z56vt6, Object obj, Continuation<? super Unit> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$this_animateToWithDecay, this.$velocity, this.$remainingVelocity, continuation);
            n1vNRFSd.L$0 = aAnYcst;
            n1vNRFSd.L$1 = o5z56vt6;
            n1vNRFSd.L$2 = obj;
            return n1vNRFSd.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x00c5, code lost:
        
            if (androidx.compose.animation.core.PNhZ1c.oZ7qYn(r1, r3, false, r3, r23, 2, null) == r7) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00d7, code lost:
        
            if (androidx.compose.foundation.gestures.RFQ3AA8.qLLw0g(r0, r15, r0, r4, r8, r23) == r7) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00ed, code lost:
        
            if (androidx.compose.foundation.gestures.RFQ3AA8.qLLw0g(r0, r12, r0, r4, r8, r23) == r7) goto L43;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 247
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.RFQ3AA8.N1vNRFSd.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0339RFQ3AA8 extends SuspendLambda implements Function4 {
        final /* synthetic */ androidx.compose.foundation.gestures.N1vNRFSd $this_animateTo;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0339RFQ3AA8(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, Continuation<? super C0339RFQ3AA8> continuation) {
            super(4, continuation);
            this.$this_animateTo = n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(androidx.compose.foundation.gestures.AAnYcst aAnYcst, O5Z56VT6 o5z56vt6, Object obj, Continuation<? super Unit> continuation) {
            C0339RFQ3AA8 c0339rfq3aa8 = new C0339RFQ3AA8(this.$this_animateTo, continuation);
            c0339rfq3aa8.L$0 = aAnYcst;
            c0339rfq3aa8.L$1 = o5z56vt6;
            c0339rfq3aa8.L$2 = obj;
            return c0339rfq3aa8.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.foundation.gestures.AAnYcst aAnYcst = (androidx.compose.foundation.gestures.AAnYcst) this.L$0;
                O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.L$1;
                Object obj2 = this.L$2;
                androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd = this.$this_animateTo;
                float fJAM6dcNA = n1vNRFSd.jAM6dcNA();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (RFQ3AA8.qLLw0g(n1vNRFSd, fJAM6dcNA, aAnYcst, o5z56vt6, obj2, this) == coroutine_suspended) {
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
    public static final class W7Cnq5 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Function0<Object> $inputs;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ Function2 gmzPK;
            public final /* synthetic */ Ref.ObjectRef njNibPNp;
            public final /* synthetic */ kotlinx.coroutines.QLaNltKD vo5p9AUA;

            /* JADX INFO: compiled from: Obfuscated */
            public static final class AAnYcst extends ContinuationImpl {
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
                    return MY3jR.this.emit(null, this);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.gestures.RFQ3AA8$W7Cnq5$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0340MY3jR extends SuspendLambda implements Function2 {
                final /* synthetic */ kotlinx.coroutines.QLaNltKD $$this$coroutineScope;
                final /* synthetic */ Function2<Object, Continuation<? super Unit>, Object> $block;
                final /* synthetic */ Object $latestInputs;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0340MY3jR(Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Object obj, kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super C0340MY3jR> continuation) {
                    super(2, continuation);
                    this.$block = function2;
                    this.$latestInputs = obj;
                    this.$$this$coroutineScope = qLaNltKD;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0340MY3jR(this.$block, this.$latestInputs, this.$$this$coroutineScope, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i10 = this.label;
                    if (i10 == 0) {
                        ResultKt.throwOnFailure(obj);
                        Function2<Object, Continuation<? super Unit>, Object> function2 = this.$block;
                        Object obj2 = this.$latestInputs;
                        this.label = 1;
                        if (function2.invoke(obj2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    kotlinx.coroutines.YcaGN.zDWsfFRp(this.$$this$coroutineScope, new androidx.compose.foundation.gestures.MY3jR());
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                    return ((C0340MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            public MY3jR(Ref.ObjectRef objectRef, kotlinx.coroutines.QLaNltKD qLaNltKD, Function2 function2) {
                this.njNibPNp = objectRef;
                this.vo5p9AUA = qLaNltKD;
                this.gmzPK = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Type inference failed for: r8v2, types: [T, kotlinx.coroutines.IDClkQ0] */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                AAnYcst aAnYcst;
                MY3jR mY3jR;
                if (continuation instanceof AAnYcst) {
                    aAnYcst = (AAnYcst) continuation;
                    int i10 = aAnYcst.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        aAnYcst.label = i10 - Integer.MIN_VALUE;
                    } else {
                        aAnYcst = new AAnYcst(continuation);
                    }
                } else {
                    aAnYcst = new AAnYcst(continuation);
                }
                Object obj2 = aAnYcst.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = aAnYcst.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    IDClkQ0 iDClkQ0 = (IDClkQ0) this.njNibPNp.element;
                    if (iDClkQ0 != null) {
                        iDClkQ0.dUI84(new androidx.compose.foundation.gestures.MY3jR());
                        aAnYcst.L$0 = this;
                        aAnYcst.L$1 = obj;
                        aAnYcst.L$2 = iDClkQ0;
                        aAnYcst.label = 1;
                        if (iDClkQ0.rrOpSI(aAnYcst) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    mY3jR = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = aAnYcst.L$1;
                    mY3jR = (MY3jR) aAnYcst.L$0;
                    ResultKt.throwOnFailure(obj2);
                }
                Ref.ObjectRef objectRef = mY3jR.njNibPNp;
                kotlinx.coroutines.QLaNltKD qLaNltKD = mY3jR.vo5p9AUA;
                objectRef.element = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, null, kotlinx.coroutines.CWlPQz9u.UNDISPATCHED, new C0340MY3jR(mY3jR.gmzPK, obj, qLaNltKD, null), 1, null);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public W7Cnq5(Function0<Object> function0, Function2<Object, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super W7Cnq5> continuation) {
            super(2, continuation);
            this.$inputs = function0;
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            W7Cnq5 w7Cnq5 = new W7Cnq5(this.$inputs, this.$block, continuation);
            w7Cnq5.L$0 = obj;
            return w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.QLaNltKD qLaNltKD = (kotlinx.coroutines.QLaNltKD) this.L$0;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                kotlinx.coroutines.flow.HicDZW hicDZWRtsRj = SvaBAkIt.rtsRj(this.$inputs);
                MY3jR mY3jR = new MY3jR(objectRef, qLaNltKD, this.$block);
                this.label = 1;
                if (hicDZWRtsRj.collect(mY3jR, this) == coroutine_suspended) {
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
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((W7Cnq5) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFQ3AA8.jAM6dcNA(null, null, this);
        }
    }

    public static final O5Z56VT6 eszJ2B0a(Function1 function1) {
        AXWzg4r aXWzg4r = new AXWzg4r();
        function1.invoke(aXWzg4r);
        return new IMpOqqn(aXWzg4r.aXYSYCVY());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object jAM6dcNA(Function0 function0, Function2 function2, Continuation continuation) {
        XbU7b xbU7b;
        if (continuation instanceof XbU7b) {
            xbU7b = (XbU7b) continuation;
            int i10 = xbU7b.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xbU7b.label = i10 - Integer.MIN_VALUE;
            } else {
                xbU7b = new XbU7b(continuation);
            }
        } else {
            xbU7b = new XbU7b(continuation);
        }
        Object obj = xbU7b.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = xbU7b.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                W7Cnq5 w7Cnq5 = new W7Cnq5(function0, function2, null);
                xbU7b.label = 1;
                if (kotlinx.coroutines.YcaGN.dUI84(w7Cnq5, xbU7b) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (androidx.compose.foundation.gestures.MY3jR unused) {
        }
        return Unit.INSTANCE;
    }

    public static final float mTWLV(androidx.collection.QChIE25g qChIE25g) {
        if (qChIE25g.dUI84() == 1) {
            return Float.NaN;
        }
        float[] fArr = qChIE25g.eLbhX59K;
        long[] jArr = qChIE25g.eszJ2B0a;
        int length = jArr.length - 2;
        float f10 = Float.NEGATIVE_INFINITY;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            float f11 = fArr[(i10 << 3) + i12];
                            if (f11 >= f10) {
                                f10 = f11;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return f10;
                    }
                }
                if (i10 != length) {
                    i10++;
                }
            }
        }
        return f10;
    }

    public static final Object q1ORKN(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, Object obj, Continuation continuation) {
        Object objQLLw0g = androidx.compose.foundation.gestures.N1vNRFSd.qLLw0g(n1vNRFSd, obj, null, new C0339RFQ3AA8(n1vNRFSd, null), continuation, 2, null);
        return objQLLw0g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objQLLw0g : Unit.INSTANCE;
    }

    public static final Object qLLw0g(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, float f10, androidx.compose.foundation.gestures.AAnYcst aAnYcst, O5Z56VT6 o5z56vt6, Object obj, Continuation continuation) {
        Object objAXYSYCVY;
        float fIvfTYNl = o5z56vt6.ivfTYNl(obj);
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = Float.isNaN(n1vNRFSd.rtsRj()) ? 0.0f : n1vNRFSd.rtsRj();
        if (!Float.isNaN(fIvfTYNl)) {
            float f11 = floatRef.element;
            if (f11 != fIvfTYNl && (objAXYSYCVY = PNhZ1c.aXYSYCVY(f11, fIvfTYNl, f10, n1vNRFSd.n84TFkA9(), new AAnYcst(aAnYcst, floatRef), continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objAXYSYCVY;
            }
        }
        return Unit.INSTANCE;
    }

    public static final float rJCQt16(androidx.collection.QChIE25g qChIE25g) {
        if (qChIE25g.dUI84() == 1) {
            return Float.NaN;
        }
        float[] fArr = qChIE25g.eLbhX59K;
        long[] jArr = qChIE25g.eszJ2B0a;
        int length = jArr.length - 2;
        float f10 = Float.POSITIVE_INFINITY;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            float f11 = fArr[(i10 << 3) + i12];
                            if (f11 <= f10) {
                                f10 = f11;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        return f10;
                    }
                }
                if (i10 != length) {
                    i10++;
                }
            }
        }
        return f10;
    }

    public static final androidx.compose.ui.JQAVH rjljd6i(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, AliKj1I aliKj1I, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, TPlO3 tPlO3, boolean z11) {
        return jqavh.ivfTYNl(new AnchoredDraggableElement(n1vNRFSd, aliKj1I, z10, null, vVpVRy, z11, tPlO3));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object uTIfLNK0(androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, Object obj, float f10, Continuation continuation) {
        LNd998w lNd998w;
        Ref.FloatRef floatRef;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        LNd998w lNd998w2 = lNd998w;
        Object obj2 = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj2);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = f10;
            N1vNRFSd n1vNRFSd2 = new N1vNRFSd(n1vNRFSd, f10, floatRef2, null);
            lNd998w2.L$0 = floatRef2;
            lNd998w2.F$0 = f10;
            lNd998w2.label = 1;
            if (androidx.compose.foundation.gestures.N1vNRFSd.qLLw0g(n1vNRFSd, obj, null, n1vNRFSd2, lNd998w2, 2, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = lNd998w2.F$0;
            floatRef = (Ref.FloatRef) lNd998w2.L$0;
            ResultKt.throwOnFailure(obj2);
        }
        return Boxing.boxFloat(f10 - floatRef.element);
    }

    public static final float uYRSwDm(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return f11 > 0.0f ? RangesKt.coerceAtMost(f10, f11) : RangesKt.coerceAtLeast(f10, f11);
    }

    public static final IMpOqqn yxejkub() {
        return new IMpOqqn(new androidx.collection.EY5bX(0, 1, null));
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH zPJpxWz(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.gestures.N1vNRFSd n1vNRFSd, AliKj1I aliKj1I, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy, TPlO3 tPlO3, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z12 = z10;
        androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (i10 & 8) != 0 ? null : vVpVRy;
        TPlO3 tPlO4 = (i10 & 16) != 0 ? null : tPlO3;
        if ((i10 & 32) != 0) {
            z11 = n1vNRFSd.sMxPLer();
        }
        return rjljd6i(jqavh, n1vNRFSd, aliKj1I, z12, vVpVRy2, tPlO4, z11);
    }
}
