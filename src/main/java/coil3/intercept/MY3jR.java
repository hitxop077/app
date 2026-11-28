package coil3.intercept;

import aa9a0.VI3TfJlk;
import coil3.JQAVH;
import coil3.NUIvmoc;
import coil3.SFMiYa;
import coil3.util.GMtmhHQ;
import coil3.util.IMpOqqn;
import coil3.util.O5Z56VT6;
import giabc.HicDZW;
import giabc.U080F;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements coil3.intercept.LNd998w {
    public static final C0817MY3jR ivfTYNl = new C0817MY3jR(null);
    public final IMpOqqn aXYSYCVY;
    public final VI3TfJlk eLbhX59K;
    public final NUIvmoc eszJ2B0a;
    public final b0p387t.N1vNRFSd zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final boolean aXYSYCVY;
        public final coil3.decode.XbU7b eLbhX59K;
        public final SFMiYa eszJ2B0a;
        public final String zDWsfFRp;

        public AAnYcst(SFMiYa sFMiYa, boolean z10, coil3.decode.XbU7b xbU7b, String str) {
            this.eszJ2B0a = sFMiYa;
            this.aXYSYCVY = z10;
            this.eLbhX59K = xbU7b;
            this.zDWsfFRp = str;
        }

        public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, SFMiYa sFMiYa, boolean z10, coil3.decode.XbU7b xbU7b, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                sFMiYa = aAnYcst.eszJ2B0a;
            }
            if ((i10 & 2) != 0) {
                z10 = aAnYcst.aXYSYCVY;
            }
            if ((i10 & 4) != 0) {
                xbU7b = aAnYcst.eLbhX59K;
            }
            if ((i10 & 8) != 0) {
                str = aAnYcst.zDWsfFRp;
            }
            return aAnYcst.eszJ2B0a(sFMiYa, z10, xbU7b, str);
        }

        public final coil3.decode.XbU7b eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, aAnYcst.eszJ2B0a) && this.aXYSYCVY == aAnYcst.aXYSYCVY && this.eLbhX59K == aAnYcst.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, aAnYcst.zDWsfFRp);
        }

        public final AAnYcst eszJ2B0a(SFMiYa sFMiYa, boolean z10, coil3.decode.XbU7b xbU7b, String str) {
            return new AAnYcst(sFMiYa, z10, xbU7b, str);
        }

        public int hashCode() {
            int iHashCode = ((((this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY)) * 31) + this.eLbhX59K.hashCode()) * 31;
            String str = this.zDWsfFRp;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final SFMiYa ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final boolean osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public String toString() {
            return "ExecuteResult(image=" + this.eszJ2B0a + ", isSampled=" + this.aXYSYCVY + ", dataSource=" + this.eLbhX59K + ", diskCacheKey=" + this.zDWsfFRp + ')';
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ b0p387t.LNd998w.AAnYcst $cacheKey;
        final /* synthetic */ coil3.intercept.LNd998w.MY3jR $chain;
        final /* synthetic */ JQAVH $eventListener;
        final /* synthetic */ Object $mappedData;
        final /* synthetic */ aa9a0.SFMiYa $options;
        final /* synthetic */ aa9a0.XbU7b $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(aa9a0.XbU7b xbU7b, Object obj, aa9a0.SFMiYa sFMiYa, JQAVH jqavh, b0p387t.LNd998w.AAnYcst aAnYcst, coil3.intercept.LNd998w.MY3jR mY3jR, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$request = xbU7b;
            this.$mappedData = obj;
            this.$options = sFMiYa;
            this.$eventListener = jqavh;
            this.$cacheKey = aAnYcst;
            this.$chain = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new GU39Hcg(this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objOZ7qYn;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = MY3jR.this;
                aa9a0.XbU7b xbU7b = this.$request;
                Object obj2 = this.$mappedData;
                aa9a0.SFMiYa sFMiYa = this.$options;
                JQAVH jqavh = this.$eventListener;
                this.label = 1;
                objOZ7qYn = mY3jR.oZ7qYn(xbU7b, obj2, sFMiYa, jqavh, this);
                if (objOZ7qYn == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objOZ7qYn = obj;
            }
            AAnYcst aAnYcst = (AAnYcst) objOZ7qYn;
            MY3jR.this.aXYSYCVY.eszJ2B0a();
            boolean zOZ7qYn = MY3jR.this.zDWsfFRp.oZ7qYn(this.$cacheKey, this.$request, aAnYcst);
            SFMiYa sFMiYaIvfTYNl = aAnYcst.ivfTYNl();
            aa9a0.XbU7b xbU7b2 = this.$request;
            coil3.decode.XbU7b xbU7bELbhX59K = aAnYcst.eLbhX59K();
            b0p387t.LNd998w.AAnYcst aAnYcst2 = this.$cacheKey;
            if (!zOZ7qYn) {
                aAnYcst2 = null;
            }
            return new aa9a0.NUIvmoc(sFMiYaIvfTYNl, xbU7b2, xbU7bELbhX59K, aAnYcst2, aAnYcst.zDWsfFRp(), aAnYcst.osx7Pl0E(), GMtmhHQ.yxejkub(this.$chain));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super aa9a0.NUIvmoc> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.oZ7qYn(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: coil3.intercept.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0817MY3jR {
        public /* synthetic */ C0817MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0817MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<coil3.GU39Hcg> $components;
        final /* synthetic */ JQAVH $eventListener;
        final /* synthetic */ Ref.ObjectRef<HicDZW> $fetchResult;
        final /* synthetic */ Object $mappedData;
        final /* synthetic */ Ref.ObjectRef<aa9a0.SFMiYa> $options;
        final /* synthetic */ aa9a0.XbU7b $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Ref.ObjectRef<HicDZW> objectRef, Ref.ObjectRef<coil3.GU39Hcg> objectRef2, aa9a0.XbU7b xbU7b, Object obj, Ref.ObjectRef<aa9a0.SFMiYa> objectRef3, JQAVH jqavh, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$fetchResult = objectRef;
            this.$components = objectRef2;
            this.$request = xbU7b;
            this.$mappedData = obj;
            this.$options = objectRef3;
            this.$eventListener = jqavh;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new N1vNRFSd(this.$fetchResult, this.$components, this.$request, this.$mappedData, this.$options, this.$eventListener, continuation);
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
            MY3jR mY3jR = MY3jR.this;
            U080F u080f = (U080F) this.$fetchResult.element;
            coil3.GU39Hcg gU39Hcg = this.$components.element;
            aa9a0.XbU7b xbU7b = this.$request;
            Object obj2 = this.$mappedData;
            aa9a0.SFMiYa sFMiYa = this.$options.element;
            JQAVH jqavh = this.$eventListener;
            this.label = 1;
            Object objDUI84 = mY3jR.dUI84(u080f, gU39Hcg, xbU7b, obj2, sFMiYa, jqavh, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
            return ((N1vNRFSd) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.dUI84(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public W7Cnq5(Continuation<? super W7Cnq5> continuation) {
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
    public static final class XbU7b extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.rjljd6i(null, null, null, null, null, this);
        }
    }

    public MY3jR(NUIvmoc nUIvmoc, IMpOqqn iMpOqqn, VI3TfJlk vI3TfJlk, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = nUIvmoc;
        this.aXYSYCVY = iMpOqqn;
        this.eLbhX59K = vI3TfJlk;
        this.zDWsfFRp = new b0p387t.N1vNRFSd(nUIvmoc, vI3TfJlk, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:19:0x008f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0090  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0090 -> B:21:0x0097). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object dUI84(giabc.U080F r7, coil3.GU39Hcg r8, aa9a0.XbU7b r9, java.lang.Object r10, aa9a0.SFMiYa r11, coil3.JQAVH r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.MY3jR.dUI84(giabc.U080F, coil3.GU39Hcg, aa9a0.XbU7b, java.lang.Object, aa9a0.SFMiYa, coil3.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil3.intercept.LNd998w
    public Object eszJ2B0a(coil3.intercept.LNd998w.MY3jR mY3jR, Continuation continuation) throws Throwable {
        W7Cnq5 w7Cnq5;
        Throwable th2;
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
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            try {
                aa9a0.XbU7b request = mY3jR.getRequest();
                Object objZDWsfFRp = request.zDWsfFRp();
                bk1xwvoq.XbU7b xbU7bAXYSYCVY = mY3jR.aXYSYCVY();
                JQAVH jqavhQ1ORKN = GMtmhHQ.q1ORKN(mY3jR);
                aa9a0.SFMiYa sFMiYaZDWsfFRp = this.eLbhX59K.zDWsfFRp(request, xbU7bAXYSYCVY);
                bk1xwvoq.N1vNRFSd n1vNRFSdZPJpxWz = sFMiYaZDWsfFRp.zPJpxWz();
                jqavhQ1ORKN.q1ORKN(request, objZDWsfFRp);
                Object objZPJpxWz = this.eszJ2B0a.getComponents().zPJpxWz(objZDWsfFRp, sFMiYaZDWsfFRp);
                jqavhQ1ORKN.qLLw0g(request, objZPJpxWz);
                b0p387t.LNd998w.AAnYcst aAnYcstOsx7Pl0E = this.zDWsfFRp.osx7Pl0E(request, objZPJpxWz, sFMiYaZDWsfFRp, jqavhQ1ORKN);
                b0p387t.LNd998w.RFQ3AA8 rfq3aa8EszJ2B0a = aAnYcstOsx7Pl0E != null ? this.zDWsfFRp.eszJ2B0a(request, aAnYcstOsx7Pl0E, xbU7bAXYSYCVY, n1vNRFSdZPJpxWz) : null;
                if (rfq3aa8EszJ2B0a != null) {
                    return this.zDWsfFRp.dUI84(mY3jR, request, aAnYcstOsx7Pl0E, rfq3aa8EszJ2B0a);
                }
                CoroutineContext coroutineContextQ1ORKN = request.q1ORKN();
                try {
                    GU39Hcg gU39Hcg = new GU39Hcg(request, objZPJpxWz, sFMiYaZDWsfFRp, jqavhQ1ORKN, aAnYcstOsx7Pl0E, mY3jR, null);
                    w7Cnq5.L$0 = mY3jR;
                    w7Cnq5.label = 1;
                    Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(coroutineContextQ1ORKN, gU39Hcg, w7Cnq5);
                    return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
                } catch (Throwable th3) {
                    th2 = th3;
                    mY3jR = mY3jR;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
            if (th2 instanceof CancellationException) {
                throw th2;
            }
            return GMtmhHQ.eLbhX59K(mY3jR.getRequest(), th2);
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x016f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0172  */
    /* JADX WARN: Code duplicated, block: B:59:0x0175  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x019a, code lost:
    
        if (r0 == r9) goto L64;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, aa9a0.SFMiYa] */
    /* JADX WARN: Type inference failed for: r2v18, types: [T, coil3.GU39Hcg] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, coil3.GU39Hcg] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object oZ7qYn(aa9a0.XbU7b r16, java.lang.Object r17, aa9a0.SFMiYa r18, coil3.JQAVH r19, kotlin.coroutines.Continuation r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.MY3jR.oZ7qYn(aa9a0.XbU7b, java.lang.Object, aa9a0.SFMiYa, coil3.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x008a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0095 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008a -> B:21:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object rjljd6i(coil3.GU39Hcg r7, aa9a0.XbU7b r8, java.lang.Object r9, aa9a0.SFMiYa r10, coil3.JQAVH r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil3.intercept.MY3jR.rjljd6i(coil3.GU39Hcg, aa9a0.XbU7b, java.lang.Object, aa9a0.SFMiYa, coil3.JQAVH, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
