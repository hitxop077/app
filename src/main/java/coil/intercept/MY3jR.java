package coil.intercept;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import azd8af.Lx1jI;
import azd8af.SFMiYa;
import azd8af.U080F;
import coil.fetch.VVpVRy;
import coil.memory.MemoryCache;
import coil.util.O5Z56VT6;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR implements coil.intercept.AAnYcst {
    public static final C0807MY3jR zDWsfFRp = new C0807MY3jR(null);
    public final SFMiYa aXYSYCVY;
    public final coil.memory.RFQ3AA8 eLbhX59K;
    public final coil.N1vNRFSd eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final boolean aXYSYCVY;
        public final coil.decode.XbU7b eLbhX59K;
        public final Drawable eszJ2B0a;
        public final String zDWsfFRp;

        public AAnYcst(Drawable drawable, boolean z10, coil.decode.XbU7b xbU7b, String str) {
            this.eszJ2B0a = drawable;
            this.aXYSYCVY = z10;
            this.eLbhX59K = xbU7b;
            this.zDWsfFRp = str;
        }

        public static /* synthetic */ AAnYcst aXYSYCVY(AAnYcst aAnYcst, Drawable drawable, boolean z10, coil.decode.XbU7b xbU7b, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                drawable = aAnYcst.eszJ2B0a;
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
            return aAnYcst.eszJ2B0a(drawable, z10, xbU7b, str);
        }

        public final coil.decode.XbU7b eLbhX59K() {
            return this.eLbhX59K;
        }

        public final AAnYcst eszJ2B0a(Drawable drawable, boolean z10, coil.decode.XbU7b xbU7b, String str) {
            return new AAnYcst(drawable, z10, xbU7b, str);
        }

        public final Drawable ivfTYNl() {
            return this.eszJ2B0a;
        }

        public final boolean osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public final String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends SuspendLambda implements Function2 {
        final /* synthetic */ MemoryCache.Key $cacheKey;
        final /* synthetic */ coil.intercept.AAnYcst.MY3jR $chain;
        final /* synthetic */ coil.RFQ3AA8 $eventListener;
        final /* synthetic */ Object $mappedData;
        final /* synthetic */ Lx1jI $options;
        final /* synthetic */ azd8af.W7Cnq5 $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(azd8af.W7Cnq5 w7Cnq5, Object obj, Lx1jI lx1jI, coil.RFQ3AA8 rfq3aa8, MemoryCache.Key key, coil.intercept.AAnYcst.MY3jR mY3jR, Continuation<? super GU39Hcg> continuation) {
            super(2, continuation);
            this.$request = w7Cnq5;
            this.$mappedData = obj;
            this.$options = lx1jI;
            this.$eventListener = rfq3aa8;
            this.$cacheKey = key;
            this.$chain = mY3jR;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new GU39Hcg(this.$request, this.$mappedData, this.$options, this.$eventListener, this.$cacheKey, this.$chain, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objRjljd6i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = MY3jR.this;
                azd8af.W7Cnq5 w7Cnq5 = this.$request;
                Object obj2 = this.$mappedData;
                Lx1jI lx1jI = this.$options;
                coil.RFQ3AA8 rfq3aa8 = this.$eventListener;
                this.label = 1;
                objRjljd6i = mY3jR.rjljd6i(w7Cnq5, obj2, lx1jI, rfq3aa8, this);
                if (objRjljd6i == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objRjljd6i = obj;
            }
            AAnYcst aAnYcst = (AAnYcst) objRjljd6i;
            boolean zOZ7qYn = MY3jR.this.eLbhX59K.oZ7qYn(this.$cacheKey, this.$request, aAnYcst);
            Drawable drawableIvfTYNl = aAnYcst.ivfTYNl();
            azd8af.W7Cnq5 w7Cnq6 = this.$request;
            coil.decode.XbU7b xbU7bELbhX59K = aAnYcst.eLbhX59K();
            MemoryCache.Key key = this.$cacheKey;
            if (!zOZ7qYn) {
                key = null;
            }
            return new U080F(drawableIvfTYNl, w7Cnq6, xbU7bELbhX59K, key, aAnYcst.zDWsfFRp(), aAnYcst.osx7Pl0E(), coil.util.Lx1jI.rtsRj(this.$chain));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super U080F> continuation) {
            return ((GU39Hcg) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends SuspendLambda implements Function2 {
        final /* synthetic */ coil.RFQ3AA8 $eventListener;
        final /* synthetic */ Lx1jI $options;
        final /* synthetic */ azd8af.W7Cnq5 $request;
        final /* synthetic */ AAnYcst $result;
        final /* synthetic */ List<Object> $transformations;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HicDZW(AAnYcst aAnYcst, Lx1jI lx1jI, List<Object> list, coil.RFQ3AA8 rfq3aa8, azd8af.W7Cnq5 w7Cnq5, Continuation<? super HicDZW> continuation) {
            super(2, continuation);
            this.$result = aAnYcst;
            this.$options = lx1jI;
            this.$transformations = list;
            this.$eventListener = rfq3aa8;
            this.$request = w7Cnq5;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            HicDZW hicDZW = MY3jR.this.new HicDZW(this.$result, this.$options, this.$transformations, this.$eventListener, this.$request, continuation);
            hicDZW.L$0 = obj;
            return hicDZW;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            QLaNltKD qLaNltKD;
            Bitmap bitmapDUI84;
            List<Object> list;
            Lx1jI lx1jI;
            int size;
            int i10;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                qLaNltKD = (QLaNltKD) this.L$0;
                bitmapDUI84 = MY3jR.this.dUI84(this.$result.ivfTYNl(), this.$options, this.$transformations);
                this.$eventListener.yxejkub(this.$request, bitmapDUI84);
                list = this.$transformations;
                lx1jI = this.$options;
                size = list.size();
                i10 = 0;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                size = this.I$1;
                int i12 = this.I$0;
                lx1jI = (Lx1jI) this.L$2;
                list = (List) this.L$1;
                qLaNltKD = (QLaNltKD) this.L$0;
                ResultKt.throwOnFailure(obj);
                bitmapDUI84 = (Bitmap) obj;
                YcaGN.oZ7qYn(qLaNltKD);
                i10 = i12 + 1;
            }
            if (i10 >= size) {
                this.$eventListener.uYRSwDm(this.$request, bitmapDUI84);
                return AAnYcst.aXYSYCVY(this.$result, new BitmapDrawable(this.$request.q1ORKN().getResources(), bitmapDUI84), false, null, null, 14, null);
            }
            android.support.v4.media.MY3jR.eszJ2B0a(list.get(i10));
            lx1jI.yxejkub();
            this.L$0 = qLaNltKD;
            this.L$1 = list;
            this.L$2 = lx1jI;
            this.I$0 = i10;
            this.I$1 = size;
            this.label = 1;
            throw null;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super AAnYcst> continuation) {
            return ((HicDZW) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.rjljd6i(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: coil.intercept.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0807MY3jR {
        public /* synthetic */ C0807MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C0807MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.ObjectRef<coil.AAnYcst> $components;
        final /* synthetic */ coil.RFQ3AA8 $eventListener;
        final /* synthetic */ Ref.ObjectRef<coil.fetch.GU39Hcg> $fetchResult;
        final /* synthetic */ Object $mappedData;
        final /* synthetic */ Ref.ObjectRef<Lx1jI> $options;
        final /* synthetic */ azd8af.W7Cnq5 $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Ref.ObjectRef<coil.fetch.GU39Hcg> objectRef, Ref.ObjectRef<coil.AAnYcst> objectRef2, azd8af.W7Cnq5 w7Cnq5, Object obj, Ref.ObjectRef<Lx1jI> objectRef3, coil.RFQ3AA8 rfq3aa8, Continuation<? super N1vNRFSd> continuation) {
            super(2, continuation);
            this.$fetchResult = objectRef;
            this.$components = objectRef2;
            this.$request = w7Cnq5;
            this.$mappedData = obj;
            this.$options = objectRef3;
            this.$eventListener = rfq3aa8;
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
            VVpVRy vVpVRy = (VVpVRy) this.$fetchResult.element;
            coil.AAnYcst aAnYcst = this.$components.element;
            azd8af.W7Cnq5 w7Cnq5 = this.$request;
            Object obj2 = this.$mappedData;
            Lx1jI lx1jI = this.$options.element;
            coil.RFQ3AA8 rfq3aa8 = this.$eventListener;
            this.label = 1;
            Object objOZ7qYn = mY3jR.oZ7qYn(vVpVRy, aAnYcst, w7Cnq5, obj2, lx1jI, rfq3aa8, this);
            return objOZ7qYn == coroutine_suspended ? coroutine_suspended : objOZ7qYn;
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
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.oZ7qYn(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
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
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public XbU7b(Continuation<? super XbU7b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.zPJpxWz(null, null, null, null, null, this);
        }
    }

    public MY3jR(coil.N1vNRFSd n1vNRFSd, SFMiYa sFMiYa, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = n1vNRFSd;
        this.aXYSYCVY = sFMiYa;
        this.eLbhX59K = new coil.memory.RFQ3AA8(n1vNRFSd, sFMiYa, null);
    }

    public final Bitmap dUI84(Drawable drawable, Lx1jI lx1jI, List list) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (ArraysKt.contains(coil.util.Lx1jI.uYRSwDm(), coil.util.MY3jR.eLbhX59K(bitmap))) {
                return bitmap;
            }
        }
        return coil.util.VVpVRy.eszJ2B0a.eszJ2B0a(drawable, lx1jI.osx7Pl0E(), lx1jI.yxejkub(), lx1jI.uYRSwDm(), lx1jI.eLbhX59K());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.intercept.AAnYcst
    public Object eszJ2B0a(coil.intercept.AAnYcst.MY3jR mY3jR, Continuation continuation) throws Throwable {
        W7Cnq5 w7Cnq5;
        Throwable th2;
        MY3jR mY3jR2;
        MemoryCache.AAnYcst aAnYcstEszJ2B0a;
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
            try {
                azd8af.W7Cnq5 request = mY3jR.getRequest();
                Object objUTIfLNK0 = request.uTIfLNK0();
                l2hxr7s.GU39Hcg gU39HcgAXYSYCVY = mY3jR.aXYSYCVY();
                coil.RFQ3AA8 rfq3aa8DUI84 = coil.util.Lx1jI.dUI84(mY3jR);
                Lx1jI lx1jIOsx7Pl0E = this.aXYSYCVY.osx7Pl0E(request, gU39HcgAXYSYCVY);
                l2hxr7s.W7Cnq5 w7Cnq5UYRSwDm = lx1jIOsx7Pl0E.uYRSwDm();
                rfq3aa8DUI84.rJCQt16(request, objUTIfLNK0);
                Object objDUI84 = this.eszJ2B0a.getComponents().dUI84(objUTIfLNK0, lx1jIOsx7Pl0E);
                rfq3aa8DUI84.dUI84(request, objDUI84);
                MemoryCache.Key keyOsx7Pl0E = this.eLbhX59K.osx7Pl0E(request, objDUI84, lx1jIOsx7Pl0E, rfq3aa8DUI84);
                if (keyOsx7Pl0E != null) {
                    try {
                        aAnYcstEszJ2B0a = this.eLbhX59K.eszJ2B0a(request, keyOsx7Pl0E, gU39HcgAXYSYCVY, w7Cnq5UYRSwDm);
                    } catch (Throwable th3) {
                        th2 = th3;
                        mY3jR2 = this;
                    }
                } else {
                    aAnYcstEszJ2B0a = null;
                }
                if (aAnYcstEszJ2B0a != null) {
                    return this.eLbhX59K.dUI84(mY3jR, request, keyOsx7Pl0E, aAnYcstEszJ2B0a);
                }
                UjGBKKw ujGBKKwBsO5Vo = request.bsO5Vo();
                try {
                    GU39Hcg gU39Hcg = new GU39Hcg(request, objDUI84, lx1jIOsx7Pl0E, rfq3aa8DUI84, keyOsx7Pl0E, mY3jR, null);
                    w7Cnq5.L$0 = this;
                    w7Cnq5.L$1 = mY3jR;
                    w7Cnq5.label = 1;
                    Object objDUI85 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwBsO5Vo, gU39Hcg, w7Cnq5);
                    return objDUI85 == coroutine_suspended ? coroutine_suspended : objDUI85;
                } catch (Throwable th4) {
                    th2 = th4;
                    mY3jR2 = this;
                    mY3jR = mY3jR;
                }
            } catch (Throwable th5) {
                th2 = th5;
                mY3jR2 = this;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mY3jR = (coil.intercept.AAnYcst.MY3jR) w7Cnq5.L$1;
            mY3jR2 = (MY3jR) w7Cnq5.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return obj;
            } catch (Throwable th6) {
                th2 = th6;
            }
        }
        if (th2 instanceof CancellationException) {
            throw th2;
        }
        return mY3jR2.aXYSYCVY.aXYSYCVY(mY3jR.getRequest(), th2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:19:0x0096 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:26:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0097 -> B:21:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object oZ7qYn(coil.fetch.VVpVRy r8, coil.AAnYcst r9, azd8af.W7Cnq5 r10, java.lang.Object r11, azd8af.Lx1jI r12, coil.RFQ3AA8 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.MY3jR.oZ7qYn(coil.fetch.VVpVRy, coil.AAnYcst, azd8af.W7Cnq5, java.lang.Object, azd8af.Lx1jI, coil.RFQ3AA8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object qLLw0g(AAnYcst aAnYcst, azd8af.W7Cnq5 w7Cnq5, Lx1jI lx1jI, coil.RFQ3AA8 rfq3aa8, Continuation continuation) {
        List listANB31q = w7Cnq5.aNB31q();
        if (listANB31q.isEmpty()) {
            return aAnYcst;
        }
        return ((aAnYcst.ivfTYNl() instanceof BitmapDrawable) || w7Cnq5.dUI84()) ? kotlinx.coroutines.HicDZW.dUI84(w7Cnq5.ydGaB1bU(), new HicDZW(aAnYcst, lx1jI, listANB31q, rfq3aa8, w7Cnq5, null), continuation) : aAnYcst;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0227  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:91:0x022c  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ff, code lost:
    
        if (r0 == r9) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v16, types: [T, coil.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v23, types: [T, azd8af.Lx1jI] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, coil.AAnYcst] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object rjljd6i(azd8af.W7Cnq5 r33, java.lang.Object r34, azd8af.Lx1jI r35, coil.RFQ3AA8 r36, kotlin.coroutines.Continuation r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.MY3jR.rjljd6i(azd8af.W7Cnq5, java.lang.Object, azd8af.Lx1jI, coil.RFQ3AA8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:19:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:24:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0091 -> B:21:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object zPJpxWz(coil.AAnYcst r8, azd8af.W7Cnq5 r9, java.lang.Object r10, azd8af.Lx1jI r11, coil.RFQ3AA8 r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: coil.intercept.MY3jR.zPJpxWz(coil.AAnYcst, azd8af.W7Cnq5, java.lang.Object, azd8af.Lx1jI, coil.RFQ3AA8, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
