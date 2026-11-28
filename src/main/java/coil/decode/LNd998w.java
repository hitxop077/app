package coil.decode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.ANa7XE;
import p090cr.Kuh1mAB7;
import p090cr.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements HicDZW {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final azd8af.Lx1jI aXYSYCVY;
    public final p349lb.GU39Hcg eLbhX59K;
    public final VI3TfJlk eszJ2B0a;
    public final Bv3FS zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends p090cr.U080F {
        public Exception njNibPNp;

        public AAnYcst(Kuh1mAB7 kuh1mAB7) {
            super(kuh1mAB7);
        }

        public final Exception eszJ2B0a() {
            return this.njNibPNp;
        }

        @Override // p090cr.U080F, p090cr.Kuh1mAB7
        public long read(p090cr.N1vNRFSd n1vNRFSd, long j10) throws Exception {
            try {
                return super.read(n1vNRFSd, j10);
            } catch (Exception e10) {
                this.njNibPNp = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: coil.decode.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0803LNd998w extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C0803LNd998w(Continuation<? super C0803LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.eszJ2B0a(this);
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
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final W7Cnq5 invoke() {
            return LNd998w.this.ivfTYNl(new BitmapFactory.Options());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements HicDZW.MY3jR {
        public final p349lb.GU39Hcg aXYSYCVY;
        public final Bv3FS eszJ2B0a;

        public RFQ3AA8(int i10, Bv3FS bv3FS) {
            this.eszJ2B0a = bv3FS;
            this.aXYSYCVY = p349lb.Bv3FS.aXYSYCVY(i10, 0, 2, null);
        }

        public boolean equals(Object obj) {
            return obj instanceof RFQ3AA8;
        }

        @Override // coil.decode.HicDZW.MY3jR
        public HicDZW eszJ2B0a(coil.fetch.VVpVRy vVpVRy, azd8af.Lx1jI lx1jI, coil.N1vNRFSd n1vNRFSd) {
            return new LNd998w(vVpVRy.eLbhX59K(), lx1jI, this.aXYSYCVY, this.eszJ2B0a);
        }

        public int hashCode() {
            return RFQ3AA8.class.hashCode();
        }
    }

    public LNd998w(VI3TfJlk vI3TfJlk, azd8af.Lx1jI lx1jI, p349lb.GU39Hcg gU39Hcg, Bv3FS bv3FS) {
        this.eszJ2B0a = vI3TfJlk;
        this.aXYSYCVY = lx1jI;
        this.eLbhX59K = gU39Hcg;
        this.zDWsfFRp = bv3FS;
    }

    public final void eLbhX59K(BitmapFactory.Options options, JQAVH jqavh) {
        Bitmap.Config configOsx7Pl0E = this.aXYSYCVY.osx7Pl0E();
        if (jqavh.aXYSYCVY() || SFMiYa.eszJ2B0a(jqavh)) {
            configOsx7Pl0E = coil.util.MY3jR.ivfTYNl(configOsx7Pl0E);
        }
        if (this.aXYSYCVY.zDWsfFRp() && configOsx7Pl0E == Bitmap.Config.ARGB_8888 && Intrinsics.areEqual(options.outMimeType, "image/jpeg")) {
            configOsx7Pl0E = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26 && options.outConfig == Bitmap.Config.RGBA_F16 && configOsx7Pl0E != Bitmap.Config.HARDWARE) {
            configOsx7Pl0E = Bitmap.Config.RGBA_F16;
        }
        options.inPreferredConfig = configOsx7Pl0E;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil.decode.HicDZW
    public Object eszJ2B0a(Continuation continuation) throws Throwable {
        C0803LNd998w c0803LNd998w;
        p349lb.GU39Hcg gU39Hcg;
        LNd998w lNd998w;
        p349lb.GU39Hcg gU39Hcg2;
        Throwable th2;
        if (continuation instanceof C0803LNd998w) {
            c0803LNd998w = (C0803LNd998w) continuation;
            int i10 = c0803LNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0803LNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                c0803LNd998w = new C0803LNd998w(continuation);
            }
        } else {
            c0803LNd998w = new C0803LNd998w(continuation);
        }
        Object obj = c0803LNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0803LNd998w.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                gU39Hcg = this.eLbhX59K;
                c0803LNd998w.L$0 = this;
                c0803LNd998w.L$1 = gU39Hcg;
                c0803LNd998w.label = 1;
                if (gU39Hcg.eLbhX59K(c0803LNd998w) != coroutine_suspended) {
                    lNd998w = this;
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gU39Hcg2 = (p349lb.GU39Hcg) c0803LNd998w.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
                    gU39Hcg2.release();
                    return w7Cnq5;
                } catch (Throwable th3) {
                    th2 = th3;
                    gU39Hcg2.release();
                    throw th2;
                }
            }
            p349lb.GU39Hcg gU39Hcg3 = (p349lb.GU39Hcg) c0803LNd998w.L$1;
            lNd998w = (LNd998w) c0803LNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            gU39Hcg = gU39Hcg3;
            N1vNRFSd n1vNRFSd = lNd998w.new N1vNRFSd();
            c0803LNd998w.L$0 = gU39Hcg;
            c0803LNd998w.L$1 = null;
            c0803LNd998w.label = 2;
            Object objELbhX59K = ANa7XE.eLbhX59K(null, n1vNRFSd, c0803LNd998w, 1, null);
            if (objELbhX59K != coroutine_suspended) {
                gU39Hcg2 = gU39Hcg;
                obj = objELbhX59K;
                W7Cnq5 w7Cnq6 = (W7Cnq5) obj;
                gU39Hcg2.release();
                return w7Cnq6;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            gU39Hcg2 = gU39Hcg;
            th2 = th4;
            gU39Hcg2.release();
            throw th2;
        }
    }

    public final W7Cnq5 ivfTYNl(BitmapFactory.Options options) throws Exception {
        AAnYcst aAnYcst = new AAnYcst(this.eszJ2B0a.source());
        p090cr.W7Cnq5 w7Cnq5ELbhX59K = ZKBAd.eLbhX59K(aAnYcst);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(w7Cnq5ELbhX59K.peek().cSLNcU(), null, options);
        Exception excEszJ2B0a = aAnYcst.eszJ2B0a();
        if (excEszJ2B0a != null) {
            throw excEszJ2B0a;
        }
        options.inJustDecodeBounds = false;
        VVpVRy vVpVRy = VVpVRy.eszJ2B0a;
        JQAVH jqavhEszJ2B0a = vVpVRy.eszJ2B0a(options.outMimeType, w7Cnq5ELbhX59K, this.zDWsfFRp);
        Exception excEszJ2B0a2 = aAnYcst.eszJ2B0a();
        if (excEszJ2B0a2 != null) {
            throw excEszJ2B0a2;
        }
        options.inMutable = false;
        if (Build.VERSION.SDK_INT >= 26 && this.aXYSYCVY.ivfTYNl() != null) {
            options.inPreferredColorSpace = this.aXYSYCVY.ivfTYNl();
        }
        options.inPremultiplied = this.aXYSYCVY.uTIfLNK0();
        eLbhX59K(options, jqavhEszJ2B0a);
        zDWsfFRp(options, jqavhEszJ2B0a);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(w7Cnq5ELbhX59K.cSLNcU(), null, options);
            CloseableKt.closeFinally(w7Cnq5ELbhX59K, null);
            Exception excEszJ2B0a3 = aAnYcst.eszJ2B0a();
            if (excEszJ2B0a3 != null) {
                throw excEszJ2B0a3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.aXYSYCVY.dUI84().getResources().getDisplayMetrics().densityDpi);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(this.aXYSYCVY.dUI84().getResources(), vVpVRy.aXYSYCVY(bitmapDecodeStream, jqavhEszJ2B0a));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new W7Cnq5(bitmapDrawable, z10);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(w7Cnq5ELbhX59K, th2);
                throw th3;
            }
        }
    }

    public final void zDWsfFRp(BitmapFactory.Options options, JQAVH jqavh) {
        VI3TfJlk.MY3jR mY3jREszJ2B0a = this.eszJ2B0a.eszJ2B0a();
        if ((mY3jREszJ2B0a instanceof NUIvmoc) && l2hxr7s.AAnYcst.eszJ2B0a(this.aXYSYCVY.yxejkub())) {
            options.inSampleSize = 1;
            options.inScaled = true;
            options.inDensity = ((NUIvmoc) mY3jREszJ2B0a).eszJ2B0a();
            options.inTargetDensity = this.aXYSYCVY.dUI84().getResources().getDisplayMetrics().densityDpi;
            return;
        }
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = SFMiYa.aXYSYCVY(jqavh) ? options.outHeight : options.outWidth;
        int i11 = SFMiYa.aXYSYCVY(jqavh) ? options.outWidth : options.outHeight;
        l2hxr7s.GU39Hcg gU39HcgYxejkub = this.aXYSYCVY.yxejkub();
        int iMK94T = l2hxr7s.AAnYcst.eszJ2B0a(gU39HcgYxejkub) ? i10 : coil.util.Lx1jI.mK94T(gU39HcgYxejkub.zDWsfFRp(), this.aXYSYCVY.uYRSwDm());
        l2hxr7s.GU39Hcg gU39HcgYxejkub2 = this.aXYSYCVY.yxejkub();
        int iMK94T2 = l2hxr7s.AAnYcst.eszJ2B0a(gU39HcgYxejkub2) ? i11 : coil.util.Lx1jI.mK94T(gU39HcgYxejkub2.eLbhX59K(), this.aXYSYCVY.uYRSwDm());
        int iEszJ2B0a = GU39Hcg.eszJ2B0a(i10, i11, iMK94T, iMK94T2, this.aXYSYCVY.uYRSwDm());
        options.inSampleSize = iEszJ2B0a;
        double dAXYSYCVY = GU39Hcg.aXYSYCVY(((double) i10) / ((double) iEszJ2B0a), ((double) i11) / ((double) iEszJ2B0a), iMK94T, iMK94T2, this.aXYSYCVY.uYRSwDm());
        if (this.aXYSYCVY.eLbhX59K()) {
            dAXYSYCVY = RangesKt.coerceAtMost(dAXYSYCVY, 1.0d);
        }
        boolean z10 = dAXYSYCVY == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dAXYSYCVY > 1.0d) {
            options.inDensity = MathKt.roundToInt(((double) IntCompanionObject.MAX_VALUE) / dAXYSYCVY);
            options.inTargetDensity = IntCompanionObject.MAX_VALUE;
        } else {
            options.inDensity = IntCompanionObject.MAX_VALUE;
            options.inTargetDensity = MathKt.roundToInt(((double) IntCompanionObject.MAX_VALUE) * dAXYSYCVY);
        }
    }
}
