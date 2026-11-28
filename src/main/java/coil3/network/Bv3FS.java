package coil3.network;

import android.content.Context;
import coil3.EY5bX;
import coil3.NUIvmoc;
import coil3.decode.AXWzg4r;
import coil3.decode.O5Z56VT6;
import coil3.util.JmXmcSi;
import com.paytm.network.utils.CommonRequestUtils;
import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS implements giabc.JQAVH {
    public final aa9a0.SFMiYa aXYSYCVY;
    public final Lazy eLbhX59K;
    public final String eszJ2B0a;
    public final Lazy ivfTYNl;
    public final coil3.network.LNd998w osx7Pl0E;
    public final Lazy zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2<VI3TfJlk, Continuation<Object>, Object> $block;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super VI3TfJlk, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$block, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VI3TfJlk vI3TfJlk, Continuation<Object> continuation) {
            return ((AAnYcst) create(vI3TfJlk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            VI3TfJlk vI3TfJlk = (VI3TfJlk) this.L$0;
            int iZDWsfFRp = vI3TfJlk.zDWsfFRp();
            if ((200 > iZDWsfFRp || iZDWsfFRp >= 300) && vI3TfJlk.zDWsfFRp() != 304) {
                throw new coil3.network.W7Cnq5(vI3TfJlk);
            }
            Function2<VI3TfJlk, Continuation<Object>, Object> function2 = this.$block;
            this.label = 1;
            Object objInvoke = function2.invoke(vI3TfJlk, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        /* synthetic */ Object L$0;
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            LNd998w lNd998w = Bv3FS.this.new LNd998w(continuation);
            lNd998w.L$0 = obj;
            return lNd998w;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VI3TfJlk vI3TfJlk, Continuation<? super giabc.U080F> continuation) {
            return ((LNd998w) create(vI3TfJlk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            VI3TfJlk vI3TfJlk;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlk2 = (VI3TfJlk) this.L$0;
                Bv3FS bv3FS = Bv3FS.this;
                Gyx10a gyx10aOsx7Pl0E = coil3.network.internal.N1vNRFSd.osx7Pl0E(vI3TfJlk2);
                this.L$0 = vI3TfJlk2;
                this.label = 1;
                Object objMTWLV = bv3FS.mTWLV(gyx10aOsx7Pl0E, this);
                if (objMTWLV == coroutine_suspended) {
                    return coroutine_suspended;
                }
                vI3TfJlk = vI3TfJlk2;
                obj = objMTWLV;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vI3TfJlk = (VI3TfJlk) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Bv3FS bv3FS2 = Bv3FS.this;
            return new giabc.U080F((O5Z56VT6) obj, bv3FS2.qLLw0g(bv3FS2.eszJ2B0a, vI3TfJlk.ivfTYNl().eLbhX59K("Content-Type")), coil3.decode.XbU7b.NETWORK);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<VI3TfJlk> $cacheResponse;
        final /* synthetic */ SFMiYa $networkRequest;
        final /* synthetic */ Ref.ObjectRef<coil3.disk.MY3jR.RFQ3AA8> $snapshot;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ Bv3FS this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Ref.ObjectRef<coil3.disk.MY3jR.RFQ3AA8> objectRef, Bv3FS bv3FS, Ref.ObjectRef<VI3TfJlk> objectRef2, SFMiYa sFMiYa, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$snapshot = objectRef;
            this.this$0 = bv3FS;
            this.$cacheResponse = objectRef2;
            this.$networkRequest = sFMiYa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            N1vNRFSd n1vNRFSd = new N1vNRFSd(this.$snapshot, this.this$0, this.$cacheResponse, this.$networkRequest, continuation);
            n1vNRFSd.L$0 = obj;
            return n1vNRFSd;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(VI3TfJlk vI3TfJlk, Continuation<? super giabc.U080F> continuation) {
            return ((N1vNRFSd) create(vI3TfJlk, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:31:0x00e1 A[RETURN] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v12, types: [T, coil3.network.VI3TfJlk] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Ref.ObjectRef<coil3.disk.MY3jR.RFQ3AA8> objectRef;
            N1vNRFSd n1vNRFSd;
            VI3TfJlk vI3TfJlk;
            T t10;
            VI3TfJlk vI3TfJlk2;
            VVpVRy vVpVRyIvfTYNl;
            Object obj2;
            p090cr.N1vNRFSd n1vNRFSd2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            String strELbhX59K = null;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                VI3TfJlk vI3TfJlk3 = (VI3TfJlk) this.L$0;
                objectRef = this.$snapshot;
                Bv3FS bv3FS = this.this$0;
                coil3.disk.MY3jR.RFQ3AA8 rfq3aa8 = objectRef.element;
                VI3TfJlk vI3TfJlk4 = this.$cacheResponse.element;
                SFMiYa sFMiYa = this.$networkRequest;
                this.L$0 = vI3TfJlk3;
                this.L$1 = objectRef;
                this.label = 1;
                n1vNRFSd = this;
                Object objJAM6dcNA = bv3FS.jAM6dcNA(rfq3aa8, vI3TfJlk4, sFMiYa, vI3TfJlk3, n1vNRFSd);
                if (objJAM6dcNA != coroutine_suspended) {
                    vI3TfJlk = vI3TfJlk3;
                    t10 = objJAM6dcNA;
                }
                return coroutine_suspended;
            }
            if (i10 == 1) {
                objectRef = (Ref.ObjectRef) this.L$1;
                vI3TfJlk = (VI3TfJlk) this.L$0;
                ResultKt.throwOnFailure(obj);
                n1vNRFSd = this;
                t10 = obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vI3TfJlk2 = (VI3TfJlk) this.L$0;
                ResultKt.throwOnFailure(obj);
                n1vNRFSd = this;
                obj2 = obj;
            }
            n1vNRFSd2 = (p090cr.N1vNRFSd) obj2;
            if (n1vNRFSd2.size() > 0) {
                return null;
            }
            O5Z56VT6 o5z56vt6Yxejkub = n1vNRFSd.this$0.yxejkub(n1vNRFSd2);
            Bv3FS bv3FS2 = n1vNRFSd.this$0;
            return new giabc.U080F(o5z56vt6Yxejkub, bv3FS2.qLLw0g(bv3FS2.eszJ2B0a, vI3TfJlk2.ivfTYNl().eLbhX59K("Content-Type")), coil3.decode.XbU7b.NETWORK);
            objectRef.element = t10;
            coil3.disk.MY3jR.RFQ3AA8 rfq3aa9 = n1vNRFSd.$snapshot.element;
            if (rfq3aa9 != null) {
                Ref.ObjectRef<VI3TfJlk> objectRef2 = n1vNRFSd.$cacheResponse;
                Bv3FS bv3FS3 = n1vNRFSd.this$0;
                Intrinsics.checkNotNull(rfq3aa9);
                objectRef2.element = bv3FS3.rJCQt16(rfq3aa9);
                Bv3FS bv3FS4 = n1vNRFSd.this$0;
                coil3.disk.MY3jR.RFQ3AA8 rfq3aa10 = n1vNRFSd.$snapshot.element;
                Intrinsics.checkNotNull(rfq3aa10);
                O5Z56VT6 o5z56vt6UYRSwDm = bv3FS4.uYRSwDm(rfq3aa10);
                Bv3FS bv3FS5 = n1vNRFSd.this$0;
                String str = bv3FS5.eszJ2B0a;
                VI3TfJlk vI3TfJlk5 = n1vNRFSd.$cacheResponse.element;
                if (vI3TfJlk5 != null && (vVpVRyIvfTYNl = vI3TfJlk5.ivfTYNl()) != null) {
                    strELbhX59K = vVpVRyIvfTYNl.eLbhX59K("Content-Type");
                }
                return new giabc.U080F(o5z56vt6UYRSwDm, bv3FS5.qLLw0g(str, strELbhX59K), coil3.decode.XbU7b.NETWORK);
            }
            Gyx10a gyx10aOsx7Pl0E = coil3.network.internal.N1vNRFSd.osx7Pl0E(vI3TfJlk);
            n1vNRFSd.L$0 = vI3TfJlk;
            n1vNRFSd.L$1 = null;
            n1vNRFSd.label = 2;
            Object objIvfTYNl = coil3.network.internal.N1vNRFSd.ivfTYNl(gyx10aOsx7Pl0E, this);
            if (objIvfTYNl != coroutine_suspended) {
                vI3TfJlk2 = vI3TfJlk;
                obj2 = objIvfTYNl;
                n1vNRFSd2 = (p090cr.N1vNRFSd) obj2;
                if (n1vNRFSd2.size() > 0) {
                    return null;
                }
                O5Z56VT6 o5z56vt6Yxejkub2 = n1vNRFSd.this$0.yxejkub(n1vNRFSd2);
                Bv3FS bv3FS6 = n1vNRFSd.this$0;
                return new giabc.U080F(o5z56vt6Yxejkub2, bv3FS6.qLLw0g(bv3FS6.eszJ2B0a, vI3TfJlk2.ivfTYNl().eLbhX59K("Content-Type")), coil3.decode.XbU7b.NETWORK);
            }
            return coroutine_suspended;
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
            return Bv3FS.this.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Bv3FS.this.jAM6dcNA(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Bv3FS.this.mTWLV(null, this);
        }
    }

    public Bv3FS(String str, aa9a0.SFMiYa sFMiYa, Lazy lazy, Lazy lazy2, Lazy lazy3, coil3.network.LNd998w lNd998w) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = sFMiYa;
        this.eLbhX59K = lazy;
        this.zDWsfFRp = lazy2;
        this.ivfTYNl = lazy3;
        this.osx7Pl0E = lNd998w;
    }

    /* JADX WARN: Code duplicated, block: B:110:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0146  */
    /* JADX WARN: Code duplicated, block: B:74:0x014b A[Catch: Exception -> 0x0166, TRY_LEAVE, TryCatch #5 {Exception -> 0x0166, blocks: (B:72:0x0147, B:74:0x014b), top: B:103:0x0147 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:84:0x016a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x0177  */
    /* JADX WARN: Code duplicated, block: B:93:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, coil3.disk.MY3jR$RFQ3AA8] */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, coil3.network.VI3TfJlk] */
    @Override // giabc.JQAVH
    public Object eszJ2B0a(Continuation continuation) throws Exception {
        RFQ3AA8 rfq3aa8;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        coil3.network.AAnYcst.C0818AAnYcst c0818AAnYcst;
        Ref.ObjectRef objectRef4;
        Exception exc;
        Ref.ObjectRef objectRef5;
        SFMiYa sFMiYaEszJ2B0a;
        Ref.ObjectRef objectRef6;
        giabc.U080F u080f;
        coil3.disk.MY3jR.RFQ3AA8 rfq3aa9;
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
        Object objOZ7qYn = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objOZ7qYn);
            Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
            objectRef7.element = uTIfLNK0();
            try {
                objectRef2 = new Ref.ObjectRef();
                if (objectRef7.element != 0) {
                    Long lZDWsfFRp = zPJpxWz().yxejkub(((coil3.disk.MY3jR.RFQ3AA8) objectRef7.element).eLbhX59K()).zDWsfFRp();
                    if (lZDWsfFRp != null && lZDWsfFRp.longValue() == 0) {
                        return new giabc.U080F(uYRSwDm((coil3.disk.MY3jR.RFQ3AA8) objectRef7.element), qLLw0g(this.eszJ2B0a, null), coil3.decode.XbU7b.DISK);
                    }
                    ?? RJCQt16 = rJCQt16((coil3.disk.MY3jR.RFQ3AA8) objectRef7.element);
                    objectRef2.element = RJCQt16;
                    if (RJCQt16 != 0) {
                        coil3.network.AAnYcst aAnYcst = (coil3.network.AAnYcst) this.ivfTYNl.getValue();
                        VI3TfJlk vI3TfJlk = (VI3TfJlk) objectRef2.element;
                        SFMiYa sFMiYaQ1ORKN = q1ORKN();
                        aa9a0.SFMiYa sFMiYa = this.aXYSYCVY;
                        rfq3aa8.L$0 = objectRef7;
                        rfq3aa8.L$1 = objectRef2;
                        rfq3aa8.label = 1;
                        Object objEszJ2B0a = aAnYcst.eszJ2B0a(vI3TfJlk, sFMiYaQ1ORKN, sFMiYa, rfq3aa8);
                        if (objEszJ2B0a != coroutine_suspended) {
                            objectRef4 = objectRef7;
                            objOZ7qYn = objEszJ2B0a;
                        }
                    }
                    return coroutine_suspended;
                }
                objectRef3 = objectRef7;
                c0818AAnYcst = null;
                objectRef5 = objectRef2;
                if (c0818AAnYcst != null) {
                    sFMiYaEszJ2B0a = q1ORKN();
                    SFMiYa sFMiYa2 = sFMiYaEszJ2B0a;
                    Function2 n1vNRFSd = new N1vNRFSd(objectRef3, this, objectRef5, sFMiYa2, null);
                    rfq3aa8.L$0 = objectRef3;
                    rfq3aa8.L$1 = null;
                    rfq3aa8.label = 2;
                    objOZ7qYn = oZ7qYn(sFMiYa2, n1vNRFSd, rfq3aa8);
                    if (objOZ7qYn != coroutine_suspended) {
                        objectRef6 = objectRef3;
                        u080f = (giabc.U080F) objOZ7qYn;
                        if (u080f != null) {
                            return u080f;
                        }
                        SFMiYa sFMiYaQ1ORKN2 = q1ORKN();
                        Function2 lNd998w = new LNd998w(null);
                        rfq3aa8.L$0 = objectRef6;
                        rfq3aa8.label = 3;
                        objOZ7qYn = oZ7qYn(sFMiYaQ1ORKN2, lNd998w, rfq3aa8);
                        if (objOZ7qYn != coroutine_suspended) {
                            objectRef = objectRef6;
                            return (giabc.U080F) objOZ7qYn;
                        }
                    }
                    return coroutine_suspended;
                }
                try {
                    sFMiYaEszJ2B0a = c0818AAnYcst.eszJ2B0a();
                    if (sFMiYaEszJ2B0a == null) {
                        try {
                            sFMiYaEszJ2B0a = q1ORKN();
                        } catch (Exception e10) {
                            e = e10;
                            exc = e;
                            objectRef = objectRef3;
                            rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
                            if (rfq3aa9 == null) {
                                throw exc;
                            }
                            coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
                            throw exc;
                        }
                    }
                    SFMiYa sFMiYa3 = sFMiYaEszJ2B0a;
                    try {
                        Function2 n1vNRFSd2 = new N1vNRFSd(objectRef3, this, objectRef5, sFMiYa3, null);
                        rfq3aa8.L$0 = objectRef3;
                        rfq3aa8.L$1 = null;
                        rfq3aa8.label = 2;
                        objOZ7qYn = oZ7qYn(sFMiYa3, n1vNRFSd2, rfq3aa8);
                        if (objOZ7qYn != coroutine_suspended) {
                            objectRef6 = objectRef3;
                            u080f = (giabc.U080F) objOZ7qYn;
                            if (u080f != null) {
                                return u080f;
                            }
                            SFMiYa sFMiYaQ1ORKN3 = q1ORKN();
                            Function2 lNd998w2 = new LNd998w(null);
                            rfq3aa8.L$0 = objectRef6;
                            rfq3aa8.label = 3;
                            objOZ7qYn = oZ7qYn(sFMiYaQ1ORKN3, lNd998w2, rfq3aa8);
                            if (objOZ7qYn != coroutine_suspended) {
                                objectRef = objectRef6;
                                return (giabc.U080F) objOZ7qYn;
                            }
                        }
                        return coroutine_suspended;
                    } catch (Exception e11) {
                        e = e11;
                        exc = e;
                        objectRef = objectRef3;
                        rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
                        if (rfq3aa9 == null) {
                            throw exc;
                        }
                        coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
                        throw exc;
                    }
                } catch (Exception e12) {
                    exc = e12;
                    objectRef = objectRef3;
                    rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
                    if (rfq3aa9 == null) {
                        throw exc;
                    }
                    coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
                    throw exc;
                }
            } catch (Exception e13) {
                e = e13;
                objectRef = objectRef7;
                exc = e;
                rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
                if (rfq3aa9 == null) {
                    throw exc;
                }
                coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
                throw exc;
            }
            rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
            if (rfq3aa9 == null) {
                throw exc;
            }
            coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
            throw exc;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                objectRef6 = (Ref.ObjectRef) rfq3aa8.L$0;
                try {
                    ResultKt.throwOnFailure(objOZ7qYn);
                    try {
                        u080f = (giabc.U080F) objOZ7qYn;
                        if (u080f != null) {
                            return u080f;
                        }
                        SFMiYa sFMiYaQ1ORKN4 = q1ORKN();
                        Function2 lNd998w3 = new LNd998w(null);
                        rfq3aa8.L$0 = objectRef6;
                        rfq3aa8.label = 3;
                        objOZ7qYn = oZ7qYn(sFMiYaQ1ORKN4, lNd998w3, rfq3aa8);
                        if (objOZ7qYn != coroutine_suspended) {
                            objectRef = objectRef6;
                        }
                        return coroutine_suspended;
                    } catch (Exception e14) {
                        exc = e14;
                        objectRef = objectRef6;
                        rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
                        if (rfq3aa9 == null) {
                            throw exc;
                        }
                        coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
                        throw exc;
                    }
                } catch (Exception e15) {
                    exc = e15;
                    objectRef = objectRef6;
                    rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
                    if (rfq3aa9 == null) {
                        throw exc;
                    }
                    coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
                    throw exc;
                }
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) rfq3aa8.L$0;
            try {
                ResultKt.throwOnFailure(objOZ7qYn);
            } catch (Exception e16) {
                exc = e16;
            }
            try {
                return (giabc.U080F) objOZ7qYn;
            } catch (Exception e17) {
                e = e17;
                exc = e;
                rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
                if (rfq3aa9 == null) {
                    throw exc;
                }
                coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
                throw exc;
            }
        }
        objectRef2 = (Ref.ObjectRef) rfq3aa8.L$1;
        objectRef4 = (Ref.ObjectRef) rfq3aa8.L$0;
        try {
            ResultKt.throwOnFailure(objOZ7qYn);
        } catch (Exception e18) {
            exc = e18;
            objectRef = objectRef4;
        }
        c0818AAnYcst = (coil3.network.AAnYcst.C0818AAnYcst) objOZ7qYn;
        if (c0818AAnYcst.aXYSYCVY() != null) {
            return new giabc.U080F(uYRSwDm((coil3.disk.MY3jR.RFQ3AA8) objectRef4.element), qLLw0g(this.eszJ2B0a, c0818AAnYcst.aXYSYCVY().ivfTYNl().eLbhX59K("Content-Type")), coil3.decode.XbU7b.DISK);
        }
        objectRef3 = objectRef4;
        objectRef5 = objectRef2;
        if (c0818AAnYcst != null) {
            sFMiYaEszJ2B0a = q1ORKN();
            SFMiYa sFMiYa4 = sFMiYaEszJ2B0a;
            Function2 n1vNRFSd3 = new N1vNRFSd(objectRef3, this, objectRef5, sFMiYa4, null);
            rfq3aa8.L$0 = objectRef3;
            rfq3aa8.L$1 = null;
            rfq3aa8.label = 2;
            objOZ7qYn = oZ7qYn(sFMiYa4, n1vNRFSd3, rfq3aa8);
            if (objOZ7qYn != coroutine_suspended) {
                objectRef6 = objectRef3;
                u080f = (giabc.U080F) objOZ7qYn;
                if (u080f != null) {
                    return u080f;
                }
                SFMiYa sFMiYaQ1ORKN5 = q1ORKN();
                Function2 lNd998w4 = new LNd998w(null);
                rfq3aa8.L$0 = objectRef6;
                rfq3aa8.label = 3;
                objOZ7qYn = oZ7qYn(sFMiYaQ1ORKN5, lNd998w4, rfq3aa8);
                if (objOZ7qYn != coroutine_suspended) {
                    objectRef = objectRef6;
                    return (giabc.U080F) objOZ7qYn;
                }
            }
            return coroutine_suspended;
        }
        sFMiYaEszJ2B0a = c0818AAnYcst.eszJ2B0a();
        if (sFMiYaEszJ2B0a == null) {
            sFMiYaEszJ2B0a = q1ORKN();
        }
        SFMiYa sFMiYa5 = sFMiYaEszJ2B0a;
        Function2 n1vNRFSd4 = new N1vNRFSd(objectRef3, this, objectRef5, sFMiYa5, null);
        rfq3aa8.L$0 = objectRef3;
        rfq3aa8.L$1 = null;
        rfq3aa8.label = 2;
        objOZ7qYn = oZ7qYn(sFMiYa5, n1vNRFSd4, rfq3aa8);
        if (objOZ7qYn != coroutine_suspended) {
            objectRef6 = objectRef3;
            u080f = (giabc.U080F) objOZ7qYn;
            if (u080f != null) {
                return u080f;
            }
            SFMiYa sFMiYaQ1ORKN6 = q1ORKN();
            Function2 lNd998w5 = new LNd998w(null);
            rfq3aa8.L$0 = objectRef6;
            rfq3aa8.label = 3;
            objOZ7qYn = oZ7qYn(sFMiYaQ1ORKN6, lNd998w5, rfq3aa8);
            if (objOZ7qYn != coroutine_suspended) {
                objectRef = objectRef6;
                return (giabc.U080F) objOZ7qYn;
            }
        }
        return coroutine_suspended;
        rfq3aa9 = (coil3.disk.MY3jR.RFQ3AA8) objectRef.element;
        if (rfq3aa9 == null) {
            throw exc;
        }
        coil3.network.internal.N1vNRFSd.eLbhX59K(rfq3aa9);
        throw exc;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:72:0x011e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0100, code lost:
    
        if (r0.ksKCnVS(r2, r3, r7) == r1) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object jAM6dcNA(coil3.disk.MY3jR.RFQ3AA8 r12, coil3.network.VI3TfJlk r13, coil3.network.SFMiYa r14, coil3.network.VI3TfJlk r15, kotlin.coroutines.Continuation r16) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.network.Bv3FS.jAM6dcNA(coil3.disk.MY3jR$RFQ3AA8, coil3.network.VI3TfJlk, coil3.network.SFMiYa, coil3.network.VI3TfJlk, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object mTWLV(Gyx10a gyx10a, Continuation continuation) {
        XbU7b xbU7b;
        p090cr.N1vNRFSd n1vNRFSd;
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
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p090cr.N1vNRFSd n1vNRFSd2 = new p090cr.N1vNRFSd();
            xbU7b.L$0 = n1vNRFSd2;
            xbU7b.label = 1;
            if (gyx10a.pOWyalWZ(n1vNRFSd2, xbU7b) == coroutine_suspended) {
                return coroutine_suspended;
            }
            n1vNRFSd = n1vNRFSd2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n1vNRFSd = (p090cr.N1vNRFSd) xbU7b.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return yxejkub(n1vNRFSd);
    }

    public final Object oZ7qYn(SFMiYa sFMiYa, Function2 function2, Continuation continuation) {
        if (this.aXYSYCVY.oZ7qYn().getReadEnabled()) {
            coil3.network.internal.XbU7b.eszJ2B0a();
        }
        return ((HicDZW) this.eLbhX59K.getValue()).eszJ2B0a(sFMiYa, new AAnYcst(function2, null), continuation);
    }

    public final SFMiYa q1ORKN() {
        VVpVRy.MY3jR mY3jRZDWsfFRp = GU39Hcg.aXYSYCVY(this.aXYSYCVY).zDWsfFRp();
        boolean readEnabled = this.aXYSYCVY.ivfTYNl().getReadEnabled();
        boolean z10 = this.aXYSYCVY.oZ7qYn().getReadEnabled() && this.osx7Pl0E.isOnline();
        if (!z10 && readEnabled) {
            mY3jRZDWsfFRp.eLbhX59K(CommonRequestUtils.CACHE_CONTROL_HEADER, "only-if-cached, max-stale=2147483647");
        } else if (!z10 || readEnabled) {
            if (!z10 && !readEnabled) {
                mY3jRZDWsfFRp.eLbhX59K(CommonRequestUtils.CACHE_CONTROL_HEADER, "no-cache, only-if-cached");
            }
        } else if (this.aXYSYCVY.ivfTYNl().getWriteEnabled()) {
            mY3jRZDWsfFRp.eLbhX59K(CommonRequestUtils.CACHE_CONTROL_HEADER, "no-cache");
        } else {
            mY3jRZDWsfFRp.eLbhX59K(CommonRequestUtils.CACHE_CONTROL_HEADER, "no-cache, no-store");
        }
        String str = this.eszJ2B0a;
        String strELbhX59K = GU39Hcg.eLbhX59K(this.aXYSYCVY);
        VVpVRy vVpVRyAXYSYCVY = mY3jRZDWsfFRp.aXYSYCVY();
        GU39Hcg.eszJ2B0a(this.aXYSYCVY);
        return new SFMiYa(str, strELbhX59K, vVpVRyAXYSYCVY, null, this.aXYSYCVY.osx7Pl0E());
    }

    public final String qLLw0g(String str, String str2) {
        String strAXYSYCVY;
        if ((str2 == null || StringsKt.startsWith$default(str2, "text/plain", false, 2, (Object) null)) && (strAXYSYCVY = JmXmcSi.eszJ2B0a.aXYSYCVY(str)) != null) {
            return strAXYSYCVY;
        }
        if (str2 != null) {
            return StringsKt.substringBefore$default(str2, ';', (String) null, 2, (Object) null);
        }
        return null;
    }

    public final VI3TfJlk rJCQt16(coil3.disk.MY3jR.RFQ3AA8 rfq3aa8) throws Throwable {
        Throwable th2;
        VI3TfJlk vI3TfJlkEszJ2B0a;
        try {
            p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(zPJpxWz().n84TFkA9(rfq3aa8.eLbhX59K()));
            try {
                vI3TfJlkEszJ2B0a = coil3.network.MY3jR.eszJ2B0a.eszJ2B0a(w7Cnq5ELbhX59K);
                if (w7Cnq5ELbhX59K != null) {
                    try {
                        w7Cnq5ELbhX59K.close();
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                }
                th2 = null;
            } catch (Throwable th4) {
                if (w7Cnq5ELbhX59K != null) {
                    try {
                        w7Cnq5ELbhX59K.close();
                    } catch (Throwable th5) {
                        ExceptionsKt.addSuppressed(th4, th5);
                    }
                }
                th2 = th4;
                vI3TfJlkEszJ2B0a = null;
            }
            if (th2 == null) {
                return vI3TfJlkEszJ2B0a;
            }
            throw th2;
        } catch (IOException unused) {
            return null;
        }
    }

    public final String rjljd6i() {
        String strZDWsfFRp = this.aXYSYCVY.zDWsfFRp();
        return strZDWsfFRp == null ? this.eszJ2B0a : strZDWsfFRp;
    }

    public final coil3.disk.MY3jR.RFQ3AA8 uTIfLNK0() {
        coil3.disk.MY3jR mY3jR;
        if (!this.aXYSYCVY.ivfTYNl().getReadEnabled() || (mY3jR = (coil3.disk.MY3jR) this.zDWsfFRp.getValue()) == null) {
            return null;
        }
        return mY3jR.jAM6dcNA(rjljd6i());
    }

    public final O5Z56VT6 uYRSwDm(coil3.disk.MY3jR.RFQ3AA8 rfq3aa8) {
        return AXWzg4r.zDWsfFRp(rfq3aa8.getData(), zPJpxWz(), rjljd6i(), rfq3aa8, null, 16, null);
    }

    public final O5Z56VT6 yxejkub(p090cr.N1vNRFSd n1vNRFSd) {
        return AXWzg4r.eLbhX59K(n1vNRFSd, zPJpxWz(), null, 4, null);
    }

    public final p090cr.Bv3FS zPJpxWz() {
        p090cr.Bv3FS bv3FSMTWLV;
        coil3.disk.MY3jR mY3jR = (coil3.disk.MY3jR) this.zDWsfFRp.getValue();
        return (mY3jR == null || (bv3FSMTWLV = mY3jR.mTWLV()) == null) ? this.aXYSYCVY.dUI84() : bv3FSMTWLV;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements giabc.JQAVH.MY3jR {
        public final Lazy aXYSYCVY;
        public final coil3.network.internal.AAnYcst eLbhX59K;
        public final Lazy eszJ2B0a;

        /* JADX INFO: renamed from: coil3.network.Bv3FS$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0819MY3jR extends FunctionReferenceImpl implements Function1 {
            public static final C0819MY3jR INSTANCE = new C0819MY3jR();

            public C0819MY3jR() {
                super(1, coil3.network.XbU7b.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final coil3.network.LNd998w invoke(Context context) {
                return coil3.network.XbU7b.eszJ2B0a(context);
            }
        }

        public MY3jR(Function0 function0, Function0 function1, Function1 function2) {
            this.eszJ2B0a = LazyKt.lazy(function0);
            this.aXYSYCVY = LazyKt.lazy(function1);
            this.eLbhX59K = coil3.network.internal.RFQ3AA8.eszJ2B0a(function2);
        }

        private final boolean dUI84(EY5bX eY5bX) {
            return Intrinsics.areEqual(eY5bX.eLbhX59K(), "http") || Intrinsics.areEqual(eY5bX.eLbhX59K(), "https");
        }

        public static final coil3.disk.MY3jR osx7Pl0E(NUIvmoc nUIvmoc) {
            return nUIvmoc.eszJ2B0a();
        }

        public static final coil3.network.AAnYcst zDWsfFRp() {
            return coil3.network.AAnYcst.aXYSYCVY;
        }

        @Override // giabc.JQAVH.MY3jR
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public giabc.JQAVH eszJ2B0a(EY5bX eY5bX, aa9a0.SFMiYa sFMiYa, final NUIvmoc nUIvmoc) {
            if (dUI84(eY5bX)) {
                return new Bv3FS(eY5bX.toString(), sFMiYa, this.eszJ2B0a, LazyKt.lazy(new Function0() { // from class: coil3.network.JQAVH
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Bv3FS.MY3jR.osx7Pl0E(nUIvmoc);
                    }
                }), this.aXYSYCVY, (coil3.network.LNd998w) this.eLbhX59K.eszJ2B0a(sFMiYa.eLbhX59K()));
            }
            return null;
        }

        public /* synthetic */ MY3jR(Function0 function0, Function0 function1, Function1 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(function0, (i10 & 2) != 0 ? new Function0() { // from class: coil3.network.Lx1jI
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Bv3FS.MY3jR.zDWsfFRp();
                }
            } : function1, (i10 & 4) != 0 ? C0819MY3jR.INSTANCE : function2);
        }
    }
}
