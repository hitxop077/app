package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.FtzTzIH2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst implements JQAVH {
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AAnYcst.this.emit(null, this);
            }
        }

        public AAnYcst(Function2 function2, Ref.ObjectRef objectRef) {
            this.njNibPNp = function2;
            this.vo5p9AUA = objectRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.JQAVH
        public Object emit(Object obj, Continuation continuation) {
            MY3jR mY3jR;
            AAnYcst aAnYcst;
            T t10;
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
            Object objInvoke = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Function2 function2 = this.njNibPNp;
                mY3jR.L$0 = this;
                mY3jR.L$1 = obj;
                mY3jR.label = 1;
                InlineMarker.mark(6);
                objInvoke = function2.invoke(obj, mY3jR);
                InlineMarker.mark(7);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aAnYcst = this;
                t10 = obj;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = mY3jR.L$1;
                aAnYcst = (AAnYcst) mY3jR.L$0;
                ResultKt.throwOnFailure(objInvoke);
                t10 = obj2;
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.INSTANCE;
            }
            aAnYcst.vo5p9AUA.element = t10;
            throw new kotlinx.coroutines.flow.internal.MY3jR(aAnYcst);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class GU39Hcg extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public GU39Hcg(Continuation<? super GU39Hcg> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.wtGiK9b(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.eTQUrp(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements JQAVH {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;

        public MY3jR(Ref.ObjectRef objectRef) {
            this.njNibPNp = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.JQAVH
        public Object emit(Object obj, Continuation continuation) {
            this.njNibPNp.element = obj;
            throw new kotlinx.coroutines.flow.internal.MY3jR(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class N1vNRFSd implements JQAVH {
        public final /* synthetic */ Ref.ObjectRef njNibPNp;

        public N1vNRFSd(Ref.ObjectRef objectRef) {
            this.njNibPNp = objectRef;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.JQAVH
        public Object emit(Object obj, Continuation continuation) {
            this.njNibPNp.element = obj;
            throw new kotlinx.coroutines.flow.internal.MY3jR(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.mK94T(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Lx1jI.nyeBEo(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class XbU7b implements JQAVH {
        public final /* synthetic */ Function2 njNibPNp;
        public final /* synthetic */ Ref.ObjectRef vo5p9AUA;

        public static final class MY3jR extends ContinuationImpl {
            Object L$0;
            Object L$1;
            int label;
            /* synthetic */ Object result;

            public MY3jR(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return XbU7b.this.emit(null, this);
            }
        }

        public XbU7b(Function2 function2, Ref.ObjectRef objectRef) {
            this.njNibPNp = function2;
            this.vo5p9AUA = objectRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlinx.coroutines.flow.JQAVH
        public Object emit(Object obj, Continuation continuation) {
            MY3jR mY3jR;
            XbU7b xbU7b;
            T t10;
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
            Object objInvoke = mY3jR.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = mY3jR.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                Function2 function2 = this.njNibPNp;
                mY3jR.L$0 = this;
                mY3jR.L$1 = obj;
                mY3jR.label = 1;
                InlineMarker.mark(6);
                objInvoke = function2.invoke(obj, mY3jR);
                InlineMarker.mark(7);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                xbU7b = this;
                t10 = obj;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = mY3jR.L$1;
                xbU7b = (XbU7b) mY3jR.L$0;
                ResultKt.throwOnFailure(objInvoke);
                t10 = obj2;
            }
            if (!((Boolean) objInvoke).booleanValue()) {
                return Unit.INSTANCE;
            }
            xbU7b.vo5p9AUA.element = t10;
            throw new kotlinx.coroutines.flow.internal.MY3jR(xbU7b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, ib.EY5bX] */
    public static final Object aXYSYCVY(HicDZW hicDZW, Function2 function2, Continuation continuation) {
        LNd998w lNd998w;
        Ref.ObjectRef objectRef;
        kotlinx.coroutines.flow.internal.MY3jR e10;
        JQAVH jqavh;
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
        Object obj = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
            JQAVH aAnYcst = new AAnYcst(function2, objectRef2);
            try {
                lNd998w.L$0 = objectRef2;
                lNd998w.L$1 = aAnYcst;
                lNd998w.label = 1;
                if (hicDZW.collect(aAnYcst, lNd998w) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } catch (kotlinx.coroutines.flow.internal.MY3jR e11) {
                objectRef = objectRef2;
                e10 = e11;
                jqavh = aAnYcst;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(lNd998w.get$context());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jqavh = (AAnYcst) lNd998w.L$1;
            objectRef = (Ref.ObjectRef) lNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (kotlinx.coroutines.flow.internal.MY3jR e12) {
                e10 = e12;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(lNd998w.get$context());
            }
        }
        T t10 = objectRef.element;
        if (t10 != kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a) {
            return t10;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object eLbhX59K(HicDZW hicDZW, Continuation continuation) {
        W7Cnq5 w7Cnq5;
        Ref.ObjectRef objectRef;
        kotlinx.coroutines.flow.internal.MY3jR e10;
        JQAVH jqavh;
        if (continuation instanceof W7Cnq5) {
            w7Cnq5 = (W7Cnq5) continuation;
            int i10 = w7Cnq5.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                w7Cnq5.label = i10 - Integer.MIN_VALUE;
            } else {
                w7Cnq5 = new W7Cnq5(continuation);
            }
        } else {
            w7Cnq5 = new W7Cnq5(continuation);
        }
        Object obj = w7Cnq5.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = w7Cnq5.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            JQAVH n1vNRFSd = new N1vNRFSd(objectRef2);
            try {
                w7Cnq5.L$0 = objectRef2;
                w7Cnq5.L$1 = n1vNRFSd;
                w7Cnq5.label = 1;
                if (hicDZW.collect(n1vNRFSd, w7Cnq5) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } catch (kotlinx.coroutines.flow.internal.MY3jR e11) {
                objectRef = objectRef2;
                e10 = e11;
                jqavh = n1vNRFSd;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(w7Cnq5.get$context());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jqavh = (N1vNRFSd) w7Cnq5.L$1;
            objectRef = (Ref.ObjectRef) w7Cnq5.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (kotlinx.coroutines.flow.internal.MY3jR e12) {
                e10 = e12;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(w7Cnq5.get$context());
            }
        }
        return objectRef.element;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, ib.EY5bX] */
    public static final Object eszJ2B0a(HicDZW hicDZW, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        Ref.ObjectRef objectRef;
        kotlinx.coroutines.flow.internal.MY3jR e10;
        JQAVH jqavh;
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
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a;
            JQAVH mY3jR = new MY3jR(objectRef2);
            try {
                rfq3aa8.L$0 = objectRef2;
                rfq3aa8.L$1 = mY3jR;
                rfq3aa8.label = 1;
                if (hicDZW.collect(mY3jR, rfq3aa8) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } catch (kotlinx.coroutines.flow.internal.MY3jR e11) {
                objectRef = objectRef2;
                e10 = e11;
                jqavh = mY3jR;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(rfq3aa8.get$context());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jqavh = (MY3jR) rfq3aa8.L$1;
            objectRef = (Ref.ObjectRef) rfq3aa8.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (kotlinx.coroutines.flow.internal.MY3jR e12) {
                e10 = e12;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(rfq3aa8.get$context());
            }
        }
        T t10 = objectRef.element;
        if (t10 != kotlinx.coroutines.flow.internal.JmXmcSi.eszJ2B0a) {
            return t10;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zDWsfFRp(HicDZW hicDZW, Function2 function2, Continuation continuation) {
        GU39Hcg gU39Hcg;
        Ref.ObjectRef objectRef;
        kotlinx.coroutines.flow.internal.MY3jR e10;
        JQAVH jqavh;
        if (continuation instanceof GU39Hcg) {
            gU39Hcg = (GU39Hcg) continuation;
            int i10 = gU39Hcg.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gU39Hcg.label = i10 - Integer.MIN_VALUE;
            } else {
                gU39Hcg = new GU39Hcg(continuation);
            }
        } else {
            gU39Hcg = new GU39Hcg(continuation);
        }
        Object obj = gU39Hcg.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = gU39Hcg.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            JQAVH xbU7b = new XbU7b(function2, objectRef2);
            try {
                gU39Hcg.L$0 = objectRef2;
                gU39Hcg.L$1 = xbU7b;
                gU39Hcg.label = 1;
                if (hicDZW.collect(xbU7b, gU39Hcg) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                objectRef = objectRef2;
            } catch (kotlinx.coroutines.flow.internal.MY3jR e11) {
                objectRef = objectRef2;
                e10 = e11;
                jqavh = xbU7b;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(gU39Hcg.get$context());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jqavh = (XbU7b) gU39Hcg.L$1;
            objectRef = (Ref.ObjectRef) gU39Hcg.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (kotlinx.coroutines.flow.internal.MY3jR e12) {
                e10 = e12;
                kotlinx.coroutines.flow.internal.Gyx10a.eszJ2B0a(e10, jqavh);
                FtzTzIH2.uTIfLNK0(gU39Hcg.get$context());
            }
        }
        return objectRef.element;
    }
}
