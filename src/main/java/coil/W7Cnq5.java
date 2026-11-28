package coil;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import azd8af.GU39Hcg;
import azd8af.HicDZW;
import azd8af.SFMiYa;
import azd8af.U080F;
import azd8af.VVpVRy;
import coil.fetch.Bv3FS;
import coil.fetch.JQAVH;
import coil.memory.MemoryCache;
import coil.util.JmXmcSi;
import coil.util.O5Z56VT6;
import coil.util.VI3TfJlk;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QChIE25g;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.ZTkvew3;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements coil.N1vNRFSd {
    public static final MY3jR yxejkub = new MY3jR(null);
    public final azd8af.RFQ3AA8 aXYSYCVY;
    public final coil.AAnYcst dUI84;
    public final Lazy eLbhX59K;
    public final Context eszJ2B0a;
    public final Lazy ivfTYNl;
    public final VI3TfJlk oZ7qYn;
    public final coil.RFQ3AA8.InterfaceC0793RFQ3AA8 osx7Pl0E;
    public final coil.AAnYcst q1ORKN;
    public final SFMiYa qLLw0g;
    public final QLaNltKD rjljd6i = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.eLbhX59K().cn2fu()).plus(new N1vNRFSd(QChIE25g.mK94T, this)));
    public final List uTIfLNK0;
    public final AtomicBoolean uYRSwDm;
    public final Lazy zDWsfFRp;
    public final JmXmcSi zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ azd8af.W7Cnq5 $request;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ W7Cnq5 this$0;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ azd8af.W7Cnq5 $request;
            int label;
            final /* synthetic */ W7Cnq5 this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(W7Cnq5 w7Cnq5, azd8af.W7Cnq5 w7Cnq6, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = w7Cnq5;
                this.$request = w7Cnq6;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$request, continuation);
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
                W7Cnq5 w7Cnq5 = this.this$0;
                azd8af.W7Cnq5 w7Cnq6 = this.$request;
                this.label = 1;
                Object objOsx7Pl0E = w7Cnq5.osx7Pl0E(w7Cnq6, 1, this);
                return objOsx7Pl0E == coroutine_suspended ? coroutine_suspended : objOsx7Pl0E;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super GU39Hcg> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(azd8af.W7Cnq5 w7Cnq5, W7Cnq5 w7Cnq6, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$request = w7Cnq5;
            this.this$0 = w7Cnq6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$request, this.this$0, continuation);
            aAnYcst.L$0 = obj;
            return aAnYcst;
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
            ZTkvew3 zTkvew3AXYSYCVY = Lx1jI.aXYSYCVY((QLaNltKD) this.L$0, Q5YIo.eLbhX59K().cn2fu(), null, new MY3jR(this.this$0, this.$request, null), 2, null);
            this.$request.sgXstV();
            this.label = 1;
            Object objRjljd6i = zTkvew3AXYSYCVY.rjljd6i(this);
            return objRjljd6i == coroutine_suspended ? coroutine_suspended : objRjljd6i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super GU39Hcg> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ coil.RFQ3AA8 $eventListener;
        final /* synthetic */ Bitmap $placeholderBitmap;
        final /* synthetic */ azd8af.W7Cnq5 $request;
        final /* synthetic */ l2hxr7s.GU39Hcg $size;
        int label;
        final /* synthetic */ W7Cnq5 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(azd8af.W7Cnq5 w7Cnq5, W7Cnq5 w7Cnq6, l2hxr7s.GU39Hcg gU39Hcg, coil.RFQ3AA8 rfq3aa8, Bitmap bitmap, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$request = w7Cnq5;
            this.this$0 = w7Cnq6;
            this.$size = gU39Hcg;
            this.$eventListener = rfq3aa8;
            this.$placeholderBitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$request, this.this$0, this.$size, this.$eventListener, this.$placeholderBitmap, continuation);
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
            coil.intercept.RFQ3AA8 rfq3aa8 = new coil.intercept.RFQ3AA8(this.$request, this.this$0.uTIfLNK0, 0, this.$request, this.$size, this.$eventListener, this.$placeholderBitmap != null);
            azd8af.W7Cnq5 w7Cnq5 = this.$request;
            this.label = 1;
            Object objDUI84 = rfq3aa8.dUI84(w7Cnq5, this);
            return objDUI84 == coroutine_suspended ? coroutine_suspended : objDUI84;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super GU39Hcg> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AbstractCoroutineContextElement implements QChIE25g {
        public final /* synthetic */ W7Cnq5 njNibPNp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(QChIE25g.MY3jR mY3jR, W7Cnq5 w7Cnq5) {
            super(mY3jR);
            this.njNibPNp = w7Cnq5;
        }

        @Override // kotlinx.coroutines.QChIE25g
        public void handleException(CoroutineContext coroutineContext, Throwable th2) {
            this.njNibPNp.dUI84();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return W7Cnq5.this.osx7Pl0E(null, 0, this);
        }
    }

    public W7Cnq5(Context context, azd8af.RFQ3AA8 rfq3aa8, Lazy lazy, Lazy lazy2, Lazy lazy3, coil.RFQ3AA8.InterfaceC0793RFQ3AA8 interfaceC0793RFQ3AA8, coil.AAnYcst aAnYcst, VI3TfJlk vI3TfJlk, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = rfq3aa8;
        this.eLbhX59K = lazy;
        this.zDWsfFRp = lazy2;
        this.ivfTYNl = lazy3;
        this.osx7Pl0E = interfaceC0793RFQ3AA8;
        this.dUI84 = aAnYcst;
        this.oZ7qYn = vI3TfJlk;
        JmXmcSi jmXmcSi = new JmXmcSi(this, context, vI3TfJlk.zDWsfFRp());
        this.zPJpxWz = jmXmcSi;
        SFMiYa sFMiYa = new SFMiYa(this, jmXmcSi, null);
        this.qLLw0g = sFMiYa;
        this.q1ORKN = aAnYcst.oZ7qYn().zDWsfFRp(new q1m97za7.RFQ3AA8(), HttpUrl.class).zDWsfFRp(new q1m97za7.W7Cnq5(), String.class).zDWsfFRp(new q1m97za7.AAnYcst(), Uri.class).zDWsfFRp(new q1m97za7.XbU7b(), Uri.class).zDWsfFRp(new q1m97za7.N1vNRFSd(), Integer.class).zDWsfFRp(new q1m97za7.MY3jR(), byte[].class).eszJ2B0a(new bwq1zg.RFQ3AA8(), Uri.class).eszJ2B0a(new bwq1zg.MY3jR(vI3TfJlk.eszJ2B0a()), File.class).eLbhX59K(new coil.fetch.Lx1jI.AAnYcst(lazy3, lazy2, vI3TfJlk.ivfTYNl()), Uri.class).eLbhX59K(new JQAVH.MY3jR(), File.class).eLbhX59K(new coil.fetch.MY3jR.C0806MY3jR(), Uri.class).eLbhX59K(new coil.fetch.N1vNRFSd.MY3jR(), Uri.class).eLbhX59K(new Bv3FS.AAnYcst(), Uri.class).eLbhX59K(new coil.fetch.XbU7b.MY3jR(), Drawable.class).eLbhX59K(new coil.fetch.AAnYcst.MY3jR(), Bitmap.class).eLbhX59K(new coil.fetch.RFQ3AA8.MY3jR(), ByteBuffer.class).aXYSYCVY(new coil.decode.LNd998w.RFQ3AA8(vI3TfJlk.eLbhX59K(), vI3TfJlk.aXYSYCVY())).ivfTYNl();
        this.uTIfLNK0 = CollectionsKt.plus((Collection<? extends coil.intercept.MY3jR>) getComponents().eLbhX59K(), new coil.intercept.MY3jR(this, sFMiYa, null));
        this.uYRSwDm = new AtomicBoolean(false);
        jmXmcSi.eLbhX59K();
    }

    @Override // coil.N1vNRFSd
    public azd8af.RFQ3AA8 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final O5Z56VT6 dUI84() {
        return null;
    }

    @Override // coil.N1vNRFSd
    public MemoryCache eLbhX59K() {
        return (MemoryCache) this.eLbhX59K.getValue();
    }

    @Override // coil.N1vNRFSd
    public coil.AAnYcst getComponents() {
        return this.q1ORKN;
    }

    public final void oZ7qYn(azd8af.W7Cnq5 w7Cnq5, coil.RFQ3AA8 rfq3aa8) {
        rfq3aa8.zDWsfFRp(w7Cnq5);
        azd8af.W7Cnq5.AAnYcst aAnYcstETQUrp = w7Cnq5.eTQUrp();
        if (aAnYcstETQUrp != null) {
            aAnYcstETQUrp.zDWsfFRp(w7Cnq5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0113  */
    /* JADX WARN: Code duplicated, block: B:75:0x0183  */
    /* JADX WARN: Code duplicated, block: B:78:0x018d A[Catch: all -> 0x004b, TryCatch #5 {all -> 0x004b, blocks: (B:14:0x0046, B:76:0x0187, B:78:0x018d, B:79:0x0198, B:81:0x019c), top: B:111:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0198 A[Catch: all -> 0x004b, TryCatch #5 {all -> 0x004b, blocks: (B:14:0x0046, B:76:0x0187, B:78:0x018d, B:79:0x0198, B:81:0x019c), top: B:111:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x019c A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #5 {all -> 0x004b, blocks: (B:14:0x0046, B:76:0x0187, B:78:0x018d, B:79:0x0198, B:81:0x019c), top: B:111:0x0046 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x01be A[Catch: all -> 0x01cf, TRY_LEAVE, TryCatch #7 {all -> 0x01cf, blocks: (B:90:0x01ba, B:92:0x01be, B:97:0x01d1, B:98:0x01d4), top: B:113:0x01ba }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01d1 A[Catch: all -> 0x01cf, TRY_ENTER, TryCatch #7 {all -> 0x01cf, blocks: (B:90:0x01ba, B:92:0x01be, B:97:0x01d1, B:98:0x01d4), top: B:113:0x01ba }] */
    public final Object osx7Pl0E(azd8af.W7Cnq5 w7Cnq5, int i10, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        VVpVRy vVpVRyDUI84;
        azd8af.W7Cnq5 w7Cnq5EszJ2B0a;
        W7Cnq5 w7Cnq6;
        VVpVRy vVpVRy;
        coil.RFQ3AA8 rfq3aa9;
        W7Cnq5 w7Cnq7;
        azd8af.W7Cnq5 w7Cnq8;
        coil.RFQ3AA8 rfq3aa10;
        VVpVRy vVpVRy2;
        Bitmap bitmapEszJ2B0a;
        azd8af.W7Cnq5 w7Cnq9;
        W7Cnq5 w7Cnq10;
        VVpVRy vVpVRy3;
        coil.RFQ3AA8 rfq3aa11;
        GU39Hcg gU39Hcg;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i11 = rfq3aa8.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i11 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        Object objDUI84 = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i12 = rfq3aa8.label;
        try {
            if (i12 == 0) {
                ResultKt.throwOnFailure(objDUI84);
                vVpVRyDUI84 = this.qLLw0g.dUI84(w7Cnq5, FtzTzIH2.yxejkub(rfq3aa8.get$context()));
                vVpVRyDUI84.gA0EO();
                w7Cnq5EszJ2B0a = azd8af.W7Cnq5.m7KrVcu(w7Cnq5, null, 1, null).zDWsfFRp(aXYSYCVY()).eszJ2B0a();
                coil.RFQ3AA8 rfq3aa8EszJ2B0a = this.osx7Pl0E.eszJ2B0a(w7Cnq5EszJ2B0a);
                try {
                    if (w7Cnq5EszJ2B0a.uTIfLNK0() == HicDZW.eszJ2B0a) {
                        throw new azd8af.JQAVH();
                    }
                    vVpVRyDUI84.start();
                    if (i10 == 0) {
                        androidx.lifecycle.VI3TfJlk vI3TfJlkMK94T = w7Cnq5EszJ2B0a.mK94T();
                        rfq3aa8.L$0 = this;
                        rfq3aa8.L$1 = vVpVRyDUI84;
                        rfq3aa8.L$2 = w7Cnq5EszJ2B0a;
                        rfq3aa8.L$3 = rfq3aa8EszJ2B0a;
                        rfq3aa8.label = 1;
                        if (coil.util.W7Cnq5.eszJ2B0a(vI3TfJlkMK94T, rfq3aa8) != coroutine_suspended) {
                            w7Cnq7 = this;
                            w7Cnq8 = w7Cnq5EszJ2B0a;
                            rfq3aa10 = rfq3aa8EszJ2B0a;
                            vVpVRy2 = vVpVRyDUI84;
                            vVpVRyDUI84 = vVpVRy2;
                        }
                    } else {
                        w7Cnq7 = this;
                        w7Cnq8 = w7Cnq5EszJ2B0a;
                        rfq3aa10 = rfq3aa8EszJ2B0a;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    w7Cnq6 = this;
                    vVpVRy = vVpVRyDUI84;
                    rfq3aa9 = rfq3aa8EszJ2B0a;
                }
            } else {
                if (i12 != 1) {
                    if (i12 == 2) {
                        bitmapEszJ2B0a = (Bitmap) rfq3aa8.L$4;
                        rfq3aa10 = (coil.RFQ3AA8) rfq3aa8.L$3;
                        azd8af.W7Cnq5 w7Cnq11 = (azd8af.W7Cnq5) rfq3aa8.L$2;
                        vVpVRy3 = (VVpVRy) rfq3aa8.L$1;
                        W7Cnq5 w7Cnq12 = (W7Cnq5) rfq3aa8.L$0;
                        try {
                            ResultKt.throwOnFailure(objDUI84);
                            w7Cnq9 = w7Cnq11;
                            w7Cnq10 = w7Cnq12;
                            Bitmap bitmap = bitmapEszJ2B0a;
                            try {
                                l2hxr7s.GU39Hcg gU39Hcg2 = (l2hxr7s.GU39Hcg) objDUI84;
                                rfq3aa10.uTIfLNK0(w7Cnq9, gU39Hcg2);
                                UjGBKKw ujGBKKwEImdmIyv = w7Cnq9.eImdmIyv();
                                rfq3aa11 = rfq3aa10;
                                try {
                                    LNd998w lNd998w = new LNd998w(w7Cnq9, w7Cnq10, gU39Hcg2, rfq3aa11, bitmap, null);
                                    rfq3aa8.L$0 = w7Cnq10;
                                    rfq3aa8.L$1 = vVpVRy3;
                                    rfq3aa8.L$2 = w7Cnq9;
                                    rfq3aa8.L$3 = rfq3aa10;
                                    rfq3aa8.L$4 = null;
                                    rfq3aa8.label = 3;
                                    objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwEImdmIyv, lNd998w, rfq3aa8);
                                    if (objDUI84 != coroutine_suspended) {
                                        rfq3aa9 = rfq3aa10;
                                        vVpVRy = vVpVRy3;
                                        w7Cnq5EszJ2B0a = w7Cnq9;
                                        w7Cnq6 = w7Cnq10;
                                        gU39Hcg = (GU39Hcg) objDUI84;
                                        if (gU39Hcg instanceof U080F) {
                                            w7Cnq6.zPJpxWz((U080F) gU39Hcg, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                                        } else if (gU39Hcg instanceof azd8af.N1vNRFSd) {
                                            w7Cnq6.rjljd6i((azd8af.N1vNRFSd) gU39Hcg, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                                        }
                                        vVpVRy.ivfTYNl();
                                        return gU39Hcg;
                                    }
                                    return coroutine_suspended;
                                } catch (Throwable th3) {
                                    th = th3;
                                    rfq3aa10 = rfq3aa11;
                                    rfq3aa9 = rfq3aa10;
                                    vVpVRy = vVpVRy3;
                                    w7Cnq5EszJ2B0a = w7Cnq9;
                                    w7Cnq6 = w7Cnq10;
                                    if (th instanceof CancellationException) {
                                        w7Cnq6.oZ7qYn(w7Cnq5EszJ2B0a, rfq3aa9);
                                        throw th;
                                    }
                                    azd8af.N1vNRFSd n1vNRFSdAXYSYCVY = w7Cnq6.qLLw0g.aXYSYCVY(w7Cnq5EszJ2B0a, th);
                                    w7Cnq6.rjljd6i(n1vNRFSdAXYSYCVY, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                                    vVpVRy.ivfTYNl();
                                    return n1vNRFSdAXYSYCVY;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            rfq3aa9 = rfq3aa10;
                            w7Cnq5EszJ2B0a = w7Cnq11;
                            vVpVRy = vVpVRy3;
                            w7Cnq6 = w7Cnq12;
                        }
                    } else {
                        if (i12 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        rfq3aa9 = (coil.RFQ3AA8) rfq3aa8.L$3;
                        w7Cnq5EszJ2B0a = (azd8af.W7Cnq5) rfq3aa8.L$2;
                        vVpVRy = (VVpVRy) rfq3aa8.L$1;
                        w7Cnq6 = (W7Cnq5) rfq3aa8.L$0;
                        try {
                            ResultKt.throwOnFailure(objDUI84);
                            gU39Hcg = (GU39Hcg) objDUI84;
                            if (gU39Hcg instanceof U080F) {
                                w7Cnq6.zPJpxWz((U080F) gU39Hcg, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                            } else if (gU39Hcg instanceof azd8af.N1vNRFSd) {
                                w7Cnq6.rjljd6i((azd8af.N1vNRFSd) gU39Hcg, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                            }
                            vVpVRy.ivfTYNl();
                            return gU39Hcg;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    try {
                        if (th instanceof CancellationException) {
                            w7Cnq6.oZ7qYn(w7Cnq5EszJ2B0a, rfq3aa9);
                            throw th;
                        }
                        azd8af.N1vNRFSd n1vNRFSdAXYSYCVY2 = w7Cnq6.qLLw0g.aXYSYCVY(w7Cnq5EszJ2B0a, th);
                        w7Cnq6.rjljd6i(n1vNRFSdAXYSYCVY2, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                        vVpVRy.ivfTYNl();
                        return n1vNRFSdAXYSYCVY2;
                    } catch (Throwable th7) {
                        vVpVRy.ivfTYNl();
                        throw th7;
                    }
                }
                rfq3aa10 = (coil.RFQ3AA8) rfq3aa8.L$3;
                w7Cnq8 = (azd8af.W7Cnq5) rfq3aa8.L$2;
                vVpVRy2 = (VVpVRy) rfq3aa8.L$1;
                w7Cnq7 = (W7Cnq5) rfq3aa8.L$0;
                try {
                    ResultKt.throwOnFailure(objDUI84);
                    vVpVRyDUI84 = vVpVRy2;
                } catch (Throwable th8) {
                    th = th8;
                    rfq3aa9 = rfq3aa10;
                    w7Cnq5EszJ2B0a = w7Cnq8;
                    vVpVRy = vVpVRy2;
                    w7Cnq6 = w7Cnq7;
                    if (th instanceof CancellationException) {
                        w7Cnq6.oZ7qYn(w7Cnq5EszJ2B0a, rfq3aa9);
                        throw th;
                    }
                    azd8af.N1vNRFSd n1vNRFSdAXYSYCVY3 = w7Cnq6.qLLw0g.aXYSYCVY(w7Cnq5EszJ2B0a, th);
                    w7Cnq6.rjljd6i(n1vNRFSdAXYSYCVY3, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                    vVpVRy.ivfTYNl();
                    return n1vNRFSdAXYSYCVY3;
                }
            }
            MemoryCache memoryCacheELbhX59K = w7Cnq7.eLbhX59K();
            if (memoryCacheELbhX59K == null) {
                bitmapEszJ2B0a = null;
            } else {
                MemoryCache.Key keyZ3luKc = w7Cnq8.z3luKc();
                MemoryCache.AAnYcst aAnYcstAXYSYCVY = keyZ3luKc != null ? memoryCacheELbhX59K.aXYSYCVY(keyZ3luKc) : null;
                if (aAnYcstAXYSYCVY != null) {
                    bitmapEszJ2B0a = aAnYcstAXYSYCVY.eszJ2B0a();
                } else {
                    bitmapEszJ2B0a = null;
                }
            }
            Drawable bitmapDrawable = bitmapEszJ2B0a != null ? new BitmapDrawable(w7Cnq8.q1ORKN().getResources(), bitmapEszJ2B0a) : w7Cnq8.fk0tr();
            fpqzll.MY3jR mY3jRSgXstV = w7Cnq8.sgXstV();
            if (mY3jRSgXstV != null) {
                mY3jRSgXstV.aXYSYCVY(bitmapDrawable);
            }
            rfq3aa10.eLbhX59K(w7Cnq8);
            azd8af.W7Cnq5.AAnYcst aAnYcstETQUrp = w7Cnq8.eTQUrp();
            if (aAnYcstETQUrp != null) {
                aAnYcstETQUrp.eLbhX59K(w7Cnq8);
            }
            rfq3aa10.qLLw0g(w7Cnq8);
            l2hxr7s.HicDZW hicDZWF4bPf = w7Cnq8.f4bPf();
            rfq3aa8.L$0 = w7Cnq7;
            rfq3aa8.L$1 = vVpVRyDUI84;
            rfq3aa8.L$2 = w7Cnq8;
            rfq3aa8.L$3 = rfq3aa10;
            rfq3aa8.L$4 = bitmapEszJ2B0a;
            rfq3aa8.label = 2;
            Object objZDWsfFRp = hicDZWF4bPf.zDWsfFRp(rfq3aa8);
            if (objZDWsfFRp != coroutine_suspended) {
                w7Cnq9 = w7Cnq8;
                w7Cnq10 = w7Cnq7;
                vVpVRy3 = vVpVRyDUI84;
                objDUI84 = objZDWsfFRp;
                Bitmap bitmap2 = bitmapEszJ2B0a;
                l2hxr7s.GU39Hcg gU39Hcg3 = (l2hxr7s.GU39Hcg) objDUI84;
                rfq3aa10.uTIfLNK0(w7Cnq9, gU39Hcg3);
                UjGBKKw ujGBKKwEImdmIyv2 = w7Cnq9.eImdmIyv();
                rfq3aa11 = rfq3aa10;
                LNd998w lNd998w2 = new LNd998w(w7Cnq9, w7Cnq10, gU39Hcg3, rfq3aa11, bitmap2, null);
                rfq3aa8.L$0 = w7Cnq10;
                rfq3aa8.L$1 = vVpVRy3;
                rfq3aa8.L$2 = w7Cnq9;
                rfq3aa8.L$3 = rfq3aa10;
                rfq3aa8.L$4 = null;
                rfq3aa8.label = 3;
                objDUI84 = kotlinx.coroutines.HicDZW.dUI84(ujGBKKwEImdmIyv2, lNd998w2, rfq3aa8);
                if (objDUI84 != coroutine_suspended) {
                    rfq3aa9 = rfq3aa10;
                    vVpVRy = vVpVRy3;
                    w7Cnq5EszJ2B0a = w7Cnq9;
                    w7Cnq6 = w7Cnq10;
                    gU39Hcg = (GU39Hcg) objDUI84;
                    if (gU39Hcg instanceof U080F) {
                        w7Cnq6.zPJpxWz((U080F) gU39Hcg, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                    } else if (gU39Hcg instanceof azd8af.N1vNRFSd) {
                        w7Cnq6.rjljd6i((azd8af.N1vNRFSd) gU39Hcg, w7Cnq5EszJ2B0a.sgXstV(), rfq3aa9);
                    }
                    vVpVRy.ivfTYNl();
                    return gU39Hcg;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th9) {
            th = th9;
            vVpVRy = vVpVRyDUI84;
            rfq3aa9 = rfq3aa10;
            w7Cnq5EszJ2B0a = w7Cnq8;
            w7Cnq6 = w7Cnq7;
        }
    }

    public final void qLLw0g(int i10) {
        MemoryCache memoryCache;
        Lazy lazy = this.eLbhX59K;
        if (lazy == null || (memoryCache = (MemoryCache) lazy.getValue()) == null) {
            return;
        }
        memoryCache.eszJ2B0a(i10);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final void rjljd6i(azd8af.N1vNRFSd n1vNRFSd, fpqzll.MY3jR mY3jR, coil.RFQ3AA8 rfq3aa8) {
        azd8af.W7Cnq5 w7Cnq5AXYSYCVY = n1vNRFSd.aXYSYCVY();
        if (mY3jR instanceof t9uusaj.RFQ3AA8) {
            t9uusaj.AAnYcst aAnYcstEszJ2B0a = n1vNRFSd.aXYSYCVY().fIz14cTt().eszJ2B0a((t9uusaj.RFQ3AA8) mY3jR, n1vNRFSd);
            if (aAnYcstEszJ2B0a instanceof t9uusaj.MY3jR) {
                mY3jR.eLbhX59K(n1vNRFSd.eszJ2B0a());
            } else {
                rfq3aa8.osx7Pl0E(n1vNRFSd.aXYSYCVY(), aAnYcstEszJ2B0a);
                aAnYcstEszJ2B0a.eszJ2B0a();
                rfq3aa8.rjljd6i(n1vNRFSd.aXYSYCVY(), aAnYcstEszJ2B0a);
            }
        } else if (mY3jR != null) {
            mY3jR.eLbhX59K(n1vNRFSd.eszJ2B0a());
        }
        rfq3aa8.aXYSYCVY(w7Cnq5AXYSYCVY, n1vNRFSd);
        azd8af.W7Cnq5.AAnYcst aAnYcstETQUrp = w7Cnq5AXYSYCVY.eTQUrp();
        if (aAnYcstETQUrp != null) {
            aAnYcstETQUrp.aXYSYCVY(w7Cnq5AXYSYCVY, n1vNRFSd);
        }
    }

    @Override // coil.N1vNRFSd
    public Object zDWsfFRp(azd8af.W7Cnq5 w7Cnq5, Continuation continuation) {
        return YcaGN.dUI84(new AAnYcst(w7Cnq5, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public final void zPJpxWz(U080F u080f, fpqzll.MY3jR mY3jR, coil.RFQ3AA8 rfq3aa8) {
        azd8af.W7Cnq5 w7Cnq5AXYSYCVY = u080f.aXYSYCVY();
        u080f.eLbhX59K();
        if (mY3jR instanceof t9uusaj.RFQ3AA8) {
            t9uusaj.AAnYcst aAnYcstEszJ2B0a = u080f.aXYSYCVY().fIz14cTt().eszJ2B0a((t9uusaj.RFQ3AA8) mY3jR, u080f);
            if (aAnYcstEszJ2B0a instanceof t9uusaj.MY3jR) {
                mY3jR.eszJ2B0a(u080f.eszJ2B0a());
            } else {
                rfq3aa8.osx7Pl0E(u080f.aXYSYCVY(), aAnYcstEszJ2B0a);
                aAnYcstEszJ2B0a.eszJ2B0a();
                rfq3aa8.rjljd6i(u080f.aXYSYCVY(), aAnYcstEszJ2B0a);
            }
        } else if (mY3jR != null) {
            mY3jR.eszJ2B0a(u080f.eszJ2B0a());
        }
        rfq3aa8.eszJ2B0a(w7Cnq5AXYSYCVY, u080f);
        azd8af.W7Cnq5.AAnYcst aAnYcstETQUrp = w7Cnq5AXYSYCVY.eTQUrp();
        if (aAnYcstETQUrp != null) {
            aAnYcstETQUrp.eszJ2B0a(w7Cnq5AXYSYCVY, u080f);
        }
    }
}
