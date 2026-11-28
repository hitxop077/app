package coil3.decode;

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
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.ANa7XE;
import p090cr.Kuh1mAB7;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements HicDZW {
    public static final MY3jR ivfTYNl = new MY3jR(null);
    public final aa9a0.SFMiYa aXYSYCVY;
    public final p349lb.GU39Hcg eLbhX59K;
    public final O5Z56VT6 eszJ2B0a;
    public final U080F zDWsfFRp;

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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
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
            return RFQ3AA8.this.eszJ2B0a(this);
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

    /* JADX INFO: renamed from: coil3.decode.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0814RFQ3AA8 implements HicDZW.MY3jR {
        public final U080F aXYSYCVY;
        public final p349lb.GU39Hcg eszJ2B0a;

        public C0814RFQ3AA8(p349lb.GU39Hcg gU39Hcg, U080F u080f) {
            this.eszJ2B0a = gU39Hcg;
            this.aXYSYCVY = u080f;
        }

        @Override // coil3.decode.HicDZW.MY3jR
        public HicDZW eszJ2B0a(giabc.U080F u080f, aa9a0.SFMiYa sFMiYa, coil3.NUIvmoc nUIvmoc) {
            return new RFQ3AA8(u080f.aXYSYCVY(), sFMiYa, this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    public RFQ3AA8(O5Z56VT6 o5z56vt6, aa9a0.SFMiYa sFMiYa, p349lb.GU39Hcg gU39Hcg, U080F u080f) {
        this.eszJ2B0a = o5z56vt6;
        this.aXYSYCVY = sFMiYa;
        this.eLbhX59K = gU39Hcg;
        this.zDWsfFRp = u080f;
    }

    public static final W7Cnq5 osx7Pl0E(RFQ3AA8 rfq3aa8) {
        return rfq3aa8.ivfTYNl(new BitmapFactory.Options());
    }

    public final void eLbhX59K(BitmapFactory.Options options, JQAVH jqavh) {
        Bitmap.Config configDUI84 = aa9a0.GU39Hcg.dUI84(this.aXYSYCVY);
        if (jqavh.aXYSYCVY() || Gyx10a.eszJ2B0a(jqavh)) {
            configDUI84 = coil3.util.AAnYcst.ivfTYNl(configDUI84);
        }
        if (aa9a0.GU39Hcg.ivfTYNl(this.aXYSYCVY) && configDUI84 == Bitmap.Config.ARGB_8888 && Intrinsics.areEqual(options.outMimeType, "image/jpeg")) {
            configDUI84 = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26 && options.outConfig == Bitmap.Config.RGBA_F16 && configDUI84 != Bitmap.Config.HARDWARE) {
            configDUI84 = Bitmap.Config.RGBA_F16;
        }
        options.inPreferredConfig = configDUI84;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil3.decode.HicDZW
    public Object eszJ2B0a(Continuation continuation) throws Throwable {
        LNd998w lNd998w;
        p349lb.GU39Hcg gU39Hcg;
        p349lb.GU39Hcg gU39Hcg2;
        Throwable th2;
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
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                gU39Hcg = this.eLbhX59K;
                lNd998w.L$0 = gU39Hcg;
                lNd998w.label = 1;
                if (gU39Hcg.eLbhX59K(lNd998w) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                gU39Hcg2 = (p349lb.GU39Hcg) lNd998w.L$0;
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
            p349lb.GU39Hcg gU39Hcg3 = (p349lb.GU39Hcg) lNd998w.L$0;
            ResultKt.throwOnFailure(obj);
            gU39Hcg = gU39Hcg3;
            Function0 function0 = new Function0() { // from class: coil3.decode.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RFQ3AA8.osx7Pl0E(this.njNibPNp);
                }
            };
            lNd998w.L$0 = gU39Hcg;
            lNd998w.label = 2;
            Object objELbhX59K = ANa7XE.eLbhX59K(null, function0, lNd998w, 1, null);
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
        p090cr.W7Cnq5 w7Cnq5ELbhX59K = p090cr.ZKBAd.eLbhX59K(aAnYcst);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(w7Cnq5ELbhX59K.peek().cSLNcU(), null, options);
        Exception excEszJ2B0a = aAnYcst.eszJ2B0a();
        if (excEszJ2B0a != null) {
            throw excEszJ2B0a;
        }
        options.inJustDecodeBounds = false;
        VI3TfJlk vI3TfJlk = VI3TfJlk.eszJ2B0a;
        JQAVH jqavhEszJ2B0a = vI3TfJlk.eszJ2B0a(options.outMimeType, w7Cnq5ELbhX59K, this.zDWsfFRp);
        Exception excEszJ2B0a2 = aAnYcst.eszJ2B0a();
        if (excEszJ2B0a2 != null) {
            throw excEszJ2B0a2;
        }
        options.inMutable = false;
        if (Build.VERSION.SDK_INT >= 26 && aa9a0.GU39Hcg.rjljd6i(this.aXYSYCVY) != null) {
            options.inPreferredColorSpace = aa9a0.GU39Hcg.rjljd6i(this.aXYSYCVY);
        }
        options.inPremultiplied = aa9a0.GU39Hcg.qLLw0g(this.aXYSYCVY);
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
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.aXYSYCVY.eLbhX59K().getResources().getDisplayMetrics().densityDpi);
            coil3.SFMiYa sFMiYaELbhX59K = coil3.JmXmcSi.eLbhX59K(new BitmapDrawable(this.aXYSYCVY.eLbhX59K().getResources(), vI3TfJlk.aXYSYCVY(bitmapDecodeStream, jqavhEszJ2B0a)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new W7Cnq5(sFMiYaELbhX59K, z10);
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
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = Gyx10a.aXYSYCVY(jqavh) ? options.outHeight : options.outWidth;
        int i11 = Gyx10a.aXYSYCVY(jqavh) ? options.outWidth : options.outHeight;
        long jAXYSYCVY = GU39Hcg.aXYSYCVY(i10, i11, this.aXYSYCVY.qLLw0g(), this.aXYSYCVY.zPJpxWz(), aa9a0.W7Cnq5.ivfTYNl(this.aXYSYCVY));
        int iELbhX59K = coil3.util.VI3TfJlk.eLbhX59K(jAXYSYCVY);
        int iZDWsfFRp = coil3.util.VI3TfJlk.zDWsfFRp(jAXYSYCVY);
        int iEszJ2B0a = GU39Hcg.eszJ2B0a(i10, i11, iELbhX59K, iZDWsfFRp, this.aXYSYCVY.zPJpxWz());
        options.inSampleSize = iEszJ2B0a;
        double dELbhX59K = GU39Hcg.eLbhX59K(((double) i10) / ((double) iEszJ2B0a), ((double) i11) / ((double) iEszJ2B0a), iELbhX59K, iZDWsfFRp, this.aXYSYCVY.zPJpxWz());
        if (this.aXYSYCVY.rjljd6i() == bk1xwvoq.RFQ3AA8.INEXACT) {
            dELbhX59K = RangesKt.coerceAtMost(dELbhX59K, 1.0d);
        }
        boolean z10 = dELbhX59K == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dELbhX59K > 1.0d) {
            options.inDensity = MathKt.roundToInt(((double) IntCompanionObject.MAX_VALUE) / dELbhX59K);
            options.inTargetDensity = IntCompanionObject.MAX_VALUE;
        } else {
            options.inDensity = IntCompanionObject.MAX_VALUE;
            options.inTargetDensity = MathKt.roundToInt(((double) IntCompanionObject.MAX_VALUE) * dELbhX59K);
        }
    }
}
