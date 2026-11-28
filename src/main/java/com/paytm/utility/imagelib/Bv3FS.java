package com.paytm.utility.imagelib;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.airbnb.lottie.LottieAnimationView;
import d14g6x.Gyx10a;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    public static Context aXYSYCVY;
    public static Bv3FS eLbhX59K;
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final Lazy zDWsfFRp = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.MY3jR
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.f4bPf();
        }
    });
    public static final Lazy ivfTYNl = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.egsKh();
        }
    });
    public static final Lazy osx7Pl0E = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.supclA();
        }
    });
    public static final Lazy dUI84 = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.d3penA();
        }
    });
    public static final Lazy oZ7qYn = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.gbFHS2();
        }
    });
    public static final Lazy rjljd6i = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.bzHsCEa();
        }
    });
    public static final Lazy zPJpxWz = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.zlPyDfl();
        }
    });
    public static final Lazy qLLw0g = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.fk0tr();
        }
    });
    public static final Lazy q1ORKN = LazyKt.lazy(new Function0() { // from class: com.paytm.utility.imagelib.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.jNLC3lHE();
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements m4vzy.W7Cnq5 {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ String fdmP9GD;
        public final /* synthetic */ LottieAnimationView gmzPK;
        public final /* synthetic */ B7.RFQ3AA8 i2VlO;
        public final /* synthetic */ boolean pz7TsV;
        public final /* synthetic */ ImageView vo5p9AUA;
        public final /* synthetic */ String vskcqLTQ;
        public final /* synthetic */ Object xINpNt2d;
        public final /* synthetic */ ProgressBar zYD7SXW6;
        public final /* synthetic */ boolean zigsCJW;

        public AAnYcst(ImageView imageView, LottieAnimationView lottieAnimationView, ProgressBar progressBar, Object obj, String str, String str2, boolean z10, String str3, B7.RFQ3AA8 rfq3aa8, boolean z11) {
            this.vo5p9AUA = imageView;
            this.gmzPK = lottieAnimationView;
            this.zYD7SXW6 = progressBar;
            this.xINpNt2d = obj;
            this.fdmP9GD = str;
            this.vskcqLTQ = str2;
            this.pz7TsV = z10;
            this.dNE3s = str3;
            this.i2VlO = rfq3aa8;
            this.zigsCJW = z11;
        }

        @Override // m4vzy.W7Cnq5
        public boolean aXYSYCVY(Object resource, Object model, as0iydu.JQAVH jqavh, wtq3v5k.MY3jR dataSource, boolean z10) {
            Object obj;
            wtq3v5k.MY3jR mY3jR;
            Intrinsics.checkNotNullParameter(resource, "resource");
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(dataSource, "dataSource");
            Bv3FS.this.gOqrBax(this.gmzPK, this.zYD7SXW6);
            B7.HicDZW hicDZW = B7.HicDZW.eszJ2B0a;
            Bv3FS bv3FS = Bv3FS.this;
            Object obj2 = this.xINpNt2d;
            String str = this.fdmP9GD;
            String str2 = this.vskcqLTQ;
            String str3 = this.dNE3s;
            if (PaytmLibraryGlideModule.INSTANCE.eszJ2B0a()) {
                obj = resource;
                mY3jR = dataSource;
                bv3FS.yiLiUsMh(obj, obj2, str, str2, mY3jR, str3);
            } else {
                obj = resource;
                mY3jR = dataSource;
            }
            if (Bv3FS.this.iQPti(this.dNE3s)) {
                if (mY3jR == wtq3v5k.MY3jR.REMOTE) {
                    Bv3FS.eszJ2B0a.rJCQt16().incrementAndGet();
                } else {
                    Bv3FS.eszJ2B0a.zPJpxWz().incrementAndGet();
                }
                if (this.vo5p9AUA == null || this.zigsCJW) {
                    Bv3FS.this.rCZ0V(this.dNE3s, false);
                }
            }
            B7.RFQ3AA8 rfq3aa8 = this.i2VlO;
            if (rfq3aa8 != null) {
                rfq3aa8.onSuccess(obj, Bv3FS.this.ydGaB1bU(mY3jR));
            }
            return this.vo5p9AUA == null;
        }

        @Override // m4vzy.W7Cnq5
        public boolean eLbhX59K(Gyx10a gyx10a, Object obj, as0iydu.JQAVH target, boolean z10) {
            Intrinsics.checkNotNullParameter(target, "target");
            Bv3FS.this.hOK23P5(gyx10a, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV, this.dNE3s);
            B7.RFQ3AA8 rfq3aa8 = this.i2VlO;
            if (rfq3aa8 != null) {
                Intrinsics.checkNotNull(gyx10a, "null cannot be cast to non-null type java.lang.Exception");
                rfq3aa8.onError(gyx10a);
            }
            Bv3FS bv3FS = Bv3FS.this;
            String str = this.dNE3s;
            if (bv3FS.iQPti(str)) {
                bv3FS.rCZ0V(str, false);
            }
            return this.vo5p9AUA == null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ boolean $cacheHit;
        final /* synthetic */ Object $imageUrl;
        final /* synthetic */ Drawable $resourceDrawable;
        final /* synthetic */ long $responseTime;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalIdentifier;
        final /* synthetic */ String $verticalName;
        int label;
        final /* synthetic */ Bv3FS this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(Object obj, Drawable drawable, Bitmap bitmap, Bv3FS bv3FS, long j10, String str, String str2, boolean z10, String str3, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$imageUrl = obj;
            this.$resourceDrawable = drawable;
            this.$bitmap = bitmap;
            this.this$0 = bv3FS;
            this.$responseTime = j10;
            this.$verticalName = str;
            this.$screenName = str2;
            this.$cacheHit = z10;
            this.$verticalIdentifier = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$imageUrl, this.$resourceDrawable, this.$bitmap, this.this$0, this.$responseTime, this.$verticalName, this.$screenName, this.$cacheHit, this.$verticalIdentifier, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String string;
            p648v7.N1vNRFSd n1vNRFSdEszJ2B0a;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Thread.currentThread().getName();
                String strValueOf = String.valueOf(this.$imageUrl);
                boolean zELbhX59K = PaytmLibraryGlideModule.INSTANCE.eLbhX59K();
                Drawable drawable = this.$resourceDrawable;
                if (drawable == null || (string = new p706x7.MY3jR(0, drawable.getIntrinsicHeight(), drawable.getIntrinsicWidth(), 1, null).toString()) == null) {
                    Bitmap bitmap = this.$bitmap;
                    string = bitmap != null ? new p706x7.MY3jR(this.this$0.myMyVU(bitmap), bitmap.getHeight(), bitmap.getWidth()).toString() : null;
                }
                String str = string;
                MY3jR mY3jR = Bv3FS.eszJ2B0a;
                Integer num = (Integer) mY3jR.qLLw0g().get(strValueOf);
                p648v7.GU39Hcg gU39Hcg = new p648v7.GU39Hcg(200, num != null ? num.intValue() : 0, this.$responseTime, null, strValueOf, this.$verticalName, this.$screenName, str, zELbhX59K, this.$cacheHit, this.this$0.sVizei(strValueOf), (String) mY3jR.jAM6dcNA().get(strValueOf), this.$verticalIdentifier, 8, null);
                Context context = Bv3FS.aXYSYCVY;
                if (context != null && (n1vNRFSdEszJ2B0a = p648v7.XbU7b.eszJ2B0a.eszJ2B0a()) != null) {
                    n1vNRFSdEszJ2B0a.aXYSYCVY(gU39Hcg, context);
                }
                gU39Hcg.q1ORKN();
                gU39Hcg.toString();
            } catch (Exception e10) {
                e10.getMessage();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HashMap jAM6dcNA() {
            return (HashMap) Bv3FS.oZ7qYn.getValue();
        }

        public final Bv3FS mTWLV() {
            return Bv3FS.eLbhX59K;
        }

        public final void oyaOvpOs(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Bv3FS.aXYSYCVY = context.getApplicationContext();
            Bv3FS.eLbhX59K = new Bv3FS();
        }

        public final HashMap q1ORKN() {
            return (HashMap) Bv3FS.dUI84.getValue();
        }

        public final HashMap qLLw0g() {
            return (HashMap) Bv3FS.ivfTYNl.getValue();
        }

        public final AtomicInteger rJCQt16() {
            return (AtomicInteger) Bv3FS.zPJpxWz.getValue();
        }

        public final HashMap rtsRj() {
            return (HashMap) Bv3FS.osx7Pl0E.getValue();
        }

        public final HashMap uTIfLNK0() {
            return (HashMap) Bv3FS.zDWsfFRp.getValue();
        }

        public final AtomicInteger uYRSwDm() {
            return (AtomicInteger) Bv3FS.rjljd6i.getValue();
        }

        public final AtomicInteger yxejkub() {
            return (AtomicInteger) Bv3FS.q1ORKN.getValue();
        }

        public final AtomicInteger zPJpxWz() {
            return (AtomicInteger) Bv3FS.qLLw0g.getValue();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Gyx10a $exception;
        final /* synthetic */ Object $imageUrl;
        final /* synthetic */ long $responseTime;
        final /* synthetic */ String $screenName;
        final /* synthetic */ String $verticalIdentifier;
        final /* synthetic */ String $verticalName;
        int label;
        final /* synthetic */ Bv3FS this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Object obj, Gyx10a gyx10a, Bv3FS bv3FS, long j10, String str, String str2, String str3, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$imageUrl = obj;
            this.$exception = gyx10a;
            this.this$0 = bv3FS;
            this.$responseTime = j10;
            this.$verticalName = str;
            this.$screenName = str2;
            this.$verticalIdentifier = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$imageUrl, this.$exception, this.this$0, this.$responseTime, this.$verticalName, this.$screenName, this.$verticalIdentifier, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            p648v7.N1vNRFSd n1vNRFSdEszJ2B0a;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Thread.currentThread().getName();
                String strValueOf = String.valueOf(this.$imageUrl);
                MY3jR mY3jR = Bv3FS.eszJ2B0a;
                Integer num = (Integer) mY3jR.uTIfLNK0().get(strValueOf);
                int iIntValue = num != null ? num.intValue() : -1;
                boolean zELbhX59K = PaytmLibraryGlideModule.INSTANCE.eLbhX59K();
                Gyx10a gyx10a = this.$exception;
                p648v7.GU39Hcg gU39Hcg = new p648v7.GU39Hcg(iIntValue, 0, this.$responseTime, gyx10a != null ? gyx10a.getMessage() : null, strValueOf, this.$verticalName, this.$screenName, null, zELbhX59K, false, this.this$0.sVizei(String.valueOf(this.$imageUrl)), (String) mY3jR.jAM6dcNA().get(strValueOf), this.$verticalIdentifier, 642, null);
                Context context = Bv3FS.aXYSYCVY;
                if (context != null && (n1vNRFSdEszJ2B0a = p648v7.XbU7b.eszJ2B0a.eszJ2B0a()) != null) {
                    n1vNRFSdEszJ2B0a.aXYSYCVY(gU39Hcg, context);
                }
                gU39Hcg.eLbhX59K();
                gU39Hcg.toString();
            } catch (Exception e10) {
                e10.getMessage();
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static /* synthetic */ void ajI4U(Bv3FS bv3FS, Object obj, String str, String str2, Bitmap bitmap, long j10, boolean z10, Drawable drawable, String str3, int i10, Object obj2) {
        if ((i10 & 64) != 0) {
            drawable = null;
        }
        if ((i10 & 128) != 0) {
            str3 = null;
        }
        bv3FS.e13FQ6(obj, str, str2, bitmap, j10, z10, drawable, str3);
    }

    public static final AtomicInteger bzHsCEa() {
        return new AtomicInteger(0);
    }

    public static final HashMap d3penA() {
        return new HashMap();
    }

    public static final Unit dhljW(Bv3FS bv3FS, String str) {
        bv3FS.rCZ0V(str, false);
        return Unit.INSTANCE;
    }

    public static final HashMap egsKh() {
        return new HashMap();
    }

    public static final HashMap f4bPf() {
        return new HashMap();
    }

    public static final AtomicInteger fk0tr() {
        return new AtomicInteger(0);
    }

    public static final HashMap gbFHS2() {
        return new HashMap();
    }

    public static final AtomicInteger jNLC3lHE() {
        return new AtomicInteger(0);
    }

    public static final Unit oqgjooY(Bv3FS bv3FS, String str) {
        bv3FS.rCZ0V(str, false);
        return Unit.INSTANCE;
    }

    public static final HashMap supclA() {
        return new HashMap();
    }

    public static final AtomicInteger zlPyDfl() {
        return new AtomicInteger(0);
    }

    public final Future aNB31q(Object obj) {
        MY3jR mY3jR = eszJ2B0a;
        Future future = (Future) mY3jR.q1ORKN().get(obj);
        if (future == null) {
            return null;
        }
        TypeIntrinsics.asMutableMap(mY3jR.q1ORKN()).remove(obj);
        return future;
    }

    public final void akPTh9t(Object obj, ImageView imageView, com.bumptech.glide.Bv3FS bv3FS, m4vzy.W7Cnq5 w7Cnq5, final String str) {
        com.bumptech.glide.Bv3FS bv3FSPwNLHN6 = bv3FS.h50zL1N(obj).pwNLHN6(w7Cnq5);
        Intrinsics.checkNotNullExpressionValue(bv3FSPwNLHN6, "listener(...)");
        if (imageView == null) {
            bv3FSPwNLHN6.hFmLjv();
        } else if (iQPti(str)) {
        } else {
            bv3FSPwNLHN6.oZuW0(imageView);
        }
    }

    public final void baBvqf(String str) {
        Ac.HicDZW.zDWsfFRp(new IllegalAccessError(str));
    }

    public final void ceTXybVl(Object obj, com.bumptech.glide.Bv3FS bv3FS, int i10, int i11) {
        m4vzy.RFQ3AA8 rfq3aa8JQ1un5PA;
        if (obj != null) {
            Object objFIz14cTt = ((obj instanceof String) || (obj instanceof A7.MY3jR)) ? fIz14cTt(obj) : obj;
            if (i10 == Integer.MIN_VALUE) {
                rfq3aa8JQ1un5PA = bv3FS.h50zL1N(obj).rxiMtKDl();
                Intrinsics.checkNotNull(rfq3aa8JQ1un5PA);
            } else {
                rfq3aa8JQ1un5PA = bv3FS.h50zL1N(obj).jQ1un5PA(i10, i11);
                Intrinsics.checkNotNull(rfq3aa8JQ1un5PA);
            }
        }
    }

    public final void cn2fu(String url, int i10, int i11, String mimeType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        if (i11 == 200) {
            eszJ2B0a.qLLw0g().put(url, Integer.valueOf(i10));
        } else {
            eszJ2B0a.uTIfLNK0().put(url, Integer.valueOf(i11));
        }
        eszJ2B0a.jAM6dcNA().put(url, mimeType);
    }

    public final void e13FQ6(Object obj, String str, String str2, Bitmap bitmap, long j10, boolean z10, Drawable drawable, String str3) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(B7.HicDZW.eszJ2B0a.osx7Pl0E(), null, null, new LNd998w(obj, drawable, bitmap, this, j10, str, str2, z10, str3, null), 3, null);
    }

    public final String fIz14cTt(Object obj) {
        String strELbhX59K;
        A7.MY3jR mY3jR = obj instanceof A7.MY3jR ? (A7.MY3jR) obj : null;
        return (mY3jR == null || (strELbhX59K = mY3jR.eLbhX59K()) == null) ? String.valueOf(obj) : strELbhX59K;
    }

    public final void gOqrBax(LottieAnimationView lottieAnimationView, ProgressBar progressBar) {
        if (lottieAnimationView != null) {
            lottieAnimationView.pauseAnimation();
            lottieAnimationView.setVisibility(8);
        }
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    public final void hOK23P5(Gyx10a gyx10a, ImageView imageView, LottieAnimationView lottieAnimationView, ProgressBar progressBar, Object obj, String str, String str2, boolean z10, String str3) {
        gOqrBax(lottieAnimationView, progressBar);
        if (z10) {
            if (imageView != null) {
                imageView.setTag(imageView.getTag() + "|Failed");
            }
            Objects.toString(imageView != null ? imageView.getTag() : null);
        }
        B7.HicDZW hicDZW = B7.HicDZW.eszJ2B0a;
        PaytmLibraryGlideModule.Companion mY3jR = PaytmLibraryGlideModule.INSTANCE;
        if (mY3jR.eszJ2B0a()) {
            qCP0O(obj, gyx10a, str, str2, rrOpSI(obj), str3);
        }
        if (mY3jR.eszJ2B0a()) {
            qCP0O(obj, gyx10a, str, str2, rrOpSI(obj), str3);
        }
    }

    public final void htsFy(Object obj, ImageView imageView, com.bumptech.glide.Bv3FS bv3FS, m4vzy.W7Cnq5 w7Cnq5, boolean z10, final String str, boolean z11, int i10, int i11, z7.RFQ3AA8.MY3jR mY3jR) {
        com.bumptech.glide.Bv3FS bv3FSPwNLHN6 = (z10 ? (com.bumptech.glide.Bv3FS) bv3FS.h50zL1N(obj).oFBLnx7(ffhdx.Lx1jI.class, new ffhdx.VVpVRy((!z11 || i10 <= 0) ? new p764z7.AAnYcst() : new p764z7.RFQ3AA8(aXYSYCVY, i10, i11, mY3jR))) : bv3FS.h50zL1N(obj)).pwNLHN6(w7Cnq5);
        Intrinsics.checkNotNullExpressionValue(bv3FSPwNLHN6, "listener(...)");
        if (imageView == null) {
            bv3FSPwNLHN6.hFmLjv();
        } else if (iQPti(str)) {
        } else {
            bv3FSPwNLHN6.oZuW0(imageView);
        }
    }

    public final boolean iQPti(String str) {
        return PaytmLibraryGlideModule.INSTANCE.ivfTYNl() != null && Intrinsics.areEqual(str, "home");
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008e  */
    public final void kOOHmYh(B7.RFQ3AA8 rfq3aa8, Object obj, ImageView imageView, LottieAnimationView lottieAnimationView, ProgressBar progressBar, m4vzy.GU39Hcg requestOptions, com.bumptech.glide.SFMiYa sFMiYa, boolean z10, boolean z11, boolean z12, float f10, String str, String str2, boolean z13, int i10, int i11, boolean z14, boolean z15, Map map, boolean z16, String str3, boolean z17, int i12, int i13, z7.RFQ3AA8.MY3jR cornerType) {
        Object obj2;
        Object mY3jR;
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(cornerType, "cornerType");
        Objects.toString(obj);
        if (iQPti(str3)) {
            eszJ2B0a.yxejkub().incrementAndGet();
        }
        if (aXYSYCVY != null) {
            if ((obj instanceof String) || (obj instanceof URL) || (obj instanceof Uri)) {
                Uri uri = obj instanceof Uri ? (Uri) obj : Uri.parse(obj.toString());
                boolean zEquals$default = StringsKt.equals$default(uri.getScheme(), "http", false, 2, null);
                obj2 = uri;
                if (zEquals$default) {
                    baBvqf("url with http so request dropped for " + obj);
                    return;
                }
            } else {
                obj2 = obj;
            }
            if (obj2 instanceof Uri) {
                Uri uri2 = (Uri) obj2;
                if (StringsKt.equals$default(uri2.getScheme(), "https", false, 2, null)) {
                    mY3jR = new A7.MY3jR(uri2, map, z16);
                } else {
                    mY3jR = obj;
                }
            } else {
                mY3jR = obj;
            }
            if (z15) {
                if (yRhi0ouT(imageView, String.valueOf(obj))) {
                    return;
                }
                if (imageView != null) {
                    imageView.setTag(String.valueOf(obj));
                }
                Objects.toString(obj);
            }
            B7.HicDZW hicDZW = B7.HicDZW.eszJ2B0a;
            if (PaytmLibraryGlideModule.INSTANCE.eszJ2B0a()) {
                eszJ2B0a.rtsRj().put(fIz14cTt(mY3jR), Long.valueOf(System.currentTimeMillis()));
            }
            com.bumptech.glide.Bv3FS bv3FSM7KrVcu = m7KrVcu(z10, z11, requestOptions, sFMiYa, z12, f10);
            if (z13) {
                Intrinsics.checkNotNull(bv3FSM7KrVcu, "null cannot be cast to non-null type com.bumptech.glide.RequestBuilder<android.graphics.Bitmap>");
                ceTXybVl(mY3jR, bv3FSM7KrVcu, i10, i11);
            } else {
                if (iQPti(str3)) {
                    rCZ0V(str3, true);
                }
                wZvYQ(mY3jR, imageView, bv3FSM7KrVcu, rfq3aa8, lottieAnimationView, progressBar, str, str2, z14, z15, z10, z11, str3, z17, i12, i13, cornerType);
            }
        }
    }

    public final com.bumptech.glide.Bv3FS m7KrVcu(boolean z10, boolean z11, m4vzy.GU39Hcg gU39Hcg, com.bumptech.glide.SFMiYa sFMiYa, boolean z12, float f10) {
        if (z10) {
            Context context = aXYSYCVY;
            Intrinsics.checkNotNull(context);
            com.bumptech.glide.Bv3FS bv3FSAXYSYCVY = com.bumptech.glide.RFQ3AA8.oyaOvpOs(context).aXYSYCVY();
            Intrinsics.checkNotNullExpressionValue(bv3FSAXYSYCVY, "asBitmap(...)");
            if (z12) {
                bv3FSAXYSYCVY.k85yoboL(f10);
            }
            bv3FSAXYSYCVY.eszJ2B0a(gU39Hcg);
            if (sFMiYa != null) {
                bv3FSAXYSYCVY.pjLCAo(sFMiYa);
            }
            return bv3FSAXYSYCVY;
        }
        if (z11) {
            Context context2 = aXYSYCVY;
            Intrinsics.checkNotNull(context2);
            com.bumptech.glide.Bv3FS bv3FSZDWsfFRp = com.bumptech.glide.RFQ3AA8.oyaOvpOs(context2).zDWsfFRp();
            Intrinsics.checkNotNullExpressionValue(bv3FSZDWsfFRp, "asGif(...)");
            if (z12) {
                bv3FSZDWsfFRp.k85yoboL(f10);
            }
            bv3FSZDWsfFRp.eszJ2B0a(gU39Hcg);
            if (sFMiYa != null) {
                bv3FSZDWsfFRp.pjLCAo(sFMiYa);
            }
            return bv3FSZDWsfFRp;
        }
        Context context3 = aXYSYCVY;
        Intrinsics.checkNotNull(context3);
        com.bumptech.glide.Bv3FS bv3FSELbhX59K = com.bumptech.glide.RFQ3AA8.oyaOvpOs(context3).eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(bv3FSELbhX59K, "asDrawable(...)");
        if (z12) {
            bv3FSELbhX59K.k85yoboL(f10);
        }
        bv3FSELbhX59K.eszJ2B0a(gU39Hcg);
        if (sFMiYa != null) {
            bv3FSELbhX59K.pjLCAo(sFMiYa);
        }
        return bv3FSELbhX59K;
    }

    public final int myMyVU(Bitmap bitmap) {
        return bitmap.getAllocationByteCount();
    }

    public final void oFBLnx7(Object obj) {
        MY3jR mY3jR = eszJ2B0a;
        synchronized (mY3jR.rtsRj()) {
        }
    }

    public final void pXVfQS(Object obj, ImageView imageView, com.bumptech.glide.Bv3FS bv3FS, m4vzy.W7Cnq5 w7Cnq5) {
        com.bumptech.glide.Bv3FS bv3FSPwNLHN6 = bv3FS.h50zL1N(obj).pwNLHN6(w7Cnq5);
        Intrinsics.checkNotNullExpressionValue(bv3FSPwNLHN6, "listener(...)");
        if (imageView == null) {
            bv3FSPwNLHN6.hFmLjv();
        } else {
            bv3FSPwNLHN6.oZuW0(imageView);
        }
    }

    public final void qCP0O(Object obj, Gyx10a gyx10a, String str, String str2, long j10, String str3) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(B7.HicDZW.eszJ2B0a.osx7Pl0E(), null, null, new RFQ3AA8(obj, gyx10a, this, j10, str, str2, str3, null), 3, null);
    }

    public final void rCZ0V(String str, boolean z10) {
        if (z10) {
            eszJ2B0a.uYRSwDm().incrementAndGet();
            return;
        }
        MY3jR mY3jR = eszJ2B0a;
        if (mY3jR.uYRSwDm().decrementAndGet() == 0) {
            int i10 = mY3jR.rJCQt16().get();
            int i11 = mY3jR.zPJpxWz().get();
            int i12 = mY3jR.yxejkub().get();
            mY3jR.uYRSwDm().set(0);
            Function3 function3IvfTYNl = PaytmLibraryGlideModule.INSTANCE.ivfTYNl();
            if (function3IvfTYNl != null) {
                function3IvfTYNl.invoke(Integer.valueOf(i12), Integer.valueOf(i10), Integer.valueOf(i11));
            }
            mY3jR.rJCQt16().set(0);
            mY3jR.zPJpxWz().set(0);
            mY3jR.yxejkub().set(0);
        }
    }

    public final long rrOpSI(Object obj) {
        long jCurrentTimeMillis;
        String strFIz14cTt = fIz14cTt(obj);
        MY3jR mY3jR = eszJ2B0a;
        synchronized (mY3jR.rtsRj()) {
            Long l10 = (Long) mY3jR.rtsRj().get(strFIz14cTt);
            if (l10 != null) {
                jCurrentTimeMillis = System.currentTimeMillis() - l10.longValue();
            } else {
                jCurrentTimeMillis = -1;
            }
        }
        return jCurrentTimeMillis;
    }

    public final String sVizei(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        return fileExtensionFromUrl != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : "";
    }

    public final m4vzy.W7Cnq5 sgXstV(ImageView imageView, B7.RFQ3AA8 rfq3aa8, LottieAnimationView lottieAnimationView, ProgressBar progressBar, Object obj, String str, String str2, boolean z10, boolean z11, String str3) {
        return new AAnYcst(imageView, lottieAnimationView, progressBar, obj, str, str2, z10, str3, rfq3aa8, z11);
    }

    public final void wZvYQ(Object obj, ImageView imageView, com.bumptech.glide.Bv3FS bv3FS, B7.RFQ3AA8 rfq3aa8, LottieAnimationView lottieAnimationView, ProgressBar progressBar, String str, String str2, boolean z10, boolean z11, boolean z12, boolean z13, String str3, boolean z14, int i10, int i11, z7.RFQ3AA8.MY3jR mY3jR) {
        if (z12) {
            Intrinsics.checkNotNull(bv3FS, "null cannot be cast to non-null type com.bumptech.glide.RequestBuilder<android.graphics.Bitmap>");
            akPTh9t(obj, imageView, bv3FS, sgXstV(imageView, rfq3aa8 == null ? null : rfq3aa8, lottieAnimationView, progressBar, obj, str, str2, z11, false, str3), str3);
        } else if (z13) {
            Intrinsics.checkNotNull(bv3FS, "null cannot be cast to non-null type com.bumptech.glide.RequestBuilder<com.bumptech.glide.load.resource.gif.GifDrawable>");
            pXVfQS(obj, imageView, bv3FS, sgXstV(imageView, rfq3aa8 == null ? null : rfq3aa8, lottieAnimationView, progressBar, obj, str, str2, z11, true, str3));
        } else {
            Intrinsics.checkNotNull(bv3FS, "null cannot be cast to non-null type com.bumptech.glide.RequestBuilder<android.graphics.drawable.Drawable>");
            htsFy(obj, imageView, bv3FS, sgXstV(imageView, rfq3aa8 == null ? null : rfq3aa8, lottieAnimationView, progressBar, obj, str, str2, z11, false, str3), z10, str3, z14, i10, i11, mY3jR);
        }
    }

    public final boolean yRhi0ouT(ImageView imageView, String str) {
        Object tag;
        if (imageView == null || (tag = imageView.getTag()) == null || !StringsKt.startsWith$default(tag.toString(), str, false, 2, (Object) null) || StringsKt.endsWith$default(tag.toString(), "|Failed", false, 2, (Object) null)) {
            return false;
        }
        tag.toString();
        return true;
    }

    public final B7.LNd998w ydGaB1bU(wtq3v5k.MY3jR mY3jR) {
        Integer numValueOf = mY3jR != null ? Integer.valueOf(mY3jR.ordinal()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            return B7.LNd998w.LOCAL;
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return B7.LNd998w.REMOTE;
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            return B7.LNd998w.DATA_DISK_CACHE;
        }
        if (numValueOf != null && numValueOf.intValue() == 3) {
            return B7.LNd998w.RESOURCE_DISK_CACHE;
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            return B7.LNd998w.MEMORY_CACHE;
        }
        return null;
    }

    public final void yiLiUsMh(Object obj, Object obj2, String str, String str2, wtq3v5k.MY3jR mY3jR, String str3) {
        if (mY3jR != wtq3v5k.MY3jR.REMOTE) {
            oFBLnx7(obj2);
            Objects.toString(mY3jR);
            Objects.toString(obj2);
        } else {
            if (obj instanceof Bitmap) {
                ajI4U(this, obj2, str, str2, (Bitmap) obj, rrOpSI(obj2), false, null, str3, 64, null);
            } else if (obj instanceof Drawable) {
                e13FQ6(obj2, str, str2, null, rrOpSI(obj2), false, (Drawable) obj, str3);
            }
            Objects.toString(mY3jR);
            Objects.toString(obj2);
        }
    }

    public final void z3luKc(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Context context = aXYSYCVY;
        if (context != null) {
            com.bumptech.glide.RFQ3AA8.oyaOvpOs(context).ivfTYNl(imageView);
        }
    }
}
