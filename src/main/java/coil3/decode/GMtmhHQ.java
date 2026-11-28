package coil3.decode;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.ImageDecoder$OnHeaderDecodedListener;
import android.graphics.ImageDecoder$OnPartialImageListener;
import android.util.Size;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GMtmhHQ implements HicDZW {
    public final AutoCloseable aXYSYCVY;
    public final aa9a0.SFMiYa eLbhX59K;
    public final ImageDecoder.Source eszJ2B0a;
    public final p349lb.GU39Hcg zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GMtmhHQ.this.eszJ2B0a(this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements HicDZW.MY3jR {
        public final p349lb.GU39Hcg eszJ2B0a;

        public MY3jR(p349lb.GU39Hcg gU39Hcg) {
            this.eszJ2B0a = gU39Hcg;
        }

        public final boolean aXYSYCVY(aa9a0.SFMiYa sFMiYa) {
            Bitmap.Config configDUI84 = aa9a0.GU39Hcg.dUI84(sFMiYa);
            return configDUI84 == Bitmap.Config.ARGB_8888 || configDUI84 == Bitmap.Config.HARDWARE;
        }

        @Override // coil3.decode.HicDZW.MY3jR
        public HicDZW eszJ2B0a(giabc.U080F u080f, aa9a0.SFMiYa sFMiYa, coil3.NUIvmoc nUIvmoc) {
            ImageDecoder.Source sourceAXYSYCVY;
            if (aXYSYCVY(sFMiYa) && (sourceAXYSYCVY = UvR31Td.aXYSYCVY(u080f.aXYSYCVY(), sFMiYa, false)) != null) {
                return new GMtmhHQ(sourceAXYSYCVY, u080f.aXYSYCVY(), sFMiYa, this.eszJ2B0a);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ImageDecoder$OnHeaderDecodedListener {
        public final /* synthetic */ Ref.BooleanRef aXYSYCVY;

        public RFQ3AA8(Ref.BooleanRef booleanRef) {
            this.aXYSYCVY = booleanRef;
        }

        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
            Size size = imageInfo.getSize();
            int width = size.getWidth();
            int height = size.getHeight();
            long jAXYSYCVY = GU39Hcg.aXYSYCVY(width, height, GMtmhHQ.this.eLbhX59K.qLLw0g(), GMtmhHQ.this.eLbhX59K.zPJpxWz(), aa9a0.W7Cnq5.ivfTYNl(GMtmhHQ.this.eLbhX59K));
            int iELbhX59K = coil3.util.VI3TfJlk.eLbhX59K(jAXYSYCVY);
            int iZDWsfFRp = coil3.util.VI3TfJlk.zDWsfFRp(jAXYSYCVY);
            if (width > 0 && height > 0 && (width != iELbhX59K || height != iZDWsfFRp)) {
                double dZDWsfFRp = GU39Hcg.zDWsfFRp(width, height, iELbhX59K, iZDWsfFRp, GMtmhHQ.this.eLbhX59K.zPJpxWz());
                Ref.BooleanRef booleanRef = this.aXYSYCVY;
                boolean z10 = dZDWsfFRp < 1.0d;
                booleanRef.element = z10;
                if (z10 || GMtmhHQ.this.eLbhX59K.rjljd6i() == bk1xwvoq.RFQ3AA8.EXACT) {
                    imageDecoder.setTargetSize(MathKt.roundToInt(((double) width) * dZDWsfFRp), MathKt.roundToInt(dZDWsfFRp * ((double) height)));
                }
            }
            GMtmhHQ.this.ivfTYNl(imageDecoder);
        }
    }

    public GMtmhHQ(ImageDecoder.Source source, AutoCloseable autoCloseable, aa9a0.SFMiYa sFMiYa, p349lb.GU39Hcg gU39Hcg) {
        this.eszJ2B0a = source;
        this.aXYSYCVY = autoCloseable;
        this.eLbhX59K = sFMiYa;
        this.zDWsfFRp = gU39Hcg;
    }

    public static final boolean osx7Pl0E(ImageDecoder.DecodeException decodeException) {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // coil3.decode.HicDZW
    public Object eszJ2B0a(Continuation continuation) {
        AAnYcst aAnYcst;
        p349lb.GU39Hcg gU39Hcg;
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
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            p349lb.GU39Hcg gU39Hcg2 = this.zDWsfFRp;
            aAnYcst.L$0 = gU39Hcg2;
            aAnYcst.label = 1;
            if (gU39Hcg2.eLbhX59K(aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
            gU39Hcg = gU39Hcg2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gU39Hcg = (p349lb.GU39Hcg) aAnYcst.L$0;
            ResultKt.throwOnFailure(obj);
        }
        try {
            AutoCloseable autoCloseable = this.aXYSYCVY;
            try {
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                W7Cnq5 w7Cnq5 = new W7Cnq5(coil3.JmXmcSi.zDWsfFRp(ImageDecoder.decodeBitmap(this.eszJ2B0a, XR9Xco.eszJ2B0a(new RFQ3AA8(booleanRef))), false, 1, null), booleanRef.element);
                AutoCloseableKt.closeFinally(autoCloseable, null);
                gU39Hcg.release();
                return w7Cnq5;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    AutoCloseableKt.closeFinally(autoCloseable, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            gU39Hcg.release();
            throw th4;
        }
    }

    public final void ivfTYNl(ImageDecoder imageDecoder) {
        imageDecoder.setOnPartialImageListener(new ImageDecoder$OnPartialImageListener() { // from class: coil3.decode.ItX6BnZf
            public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
                return GMtmhHQ.osx7Pl0E(decodeException);
            }
        });
        imageDecoder.setAllocator(coil3.util.AAnYcst.zDWsfFRp(aa9a0.GU39Hcg.dUI84(this.eLbhX59K)) ? 3 : 1);
        imageDecoder.setMemorySizePolicy(!aa9a0.GU39Hcg.ivfTYNl(this.eLbhX59K) ? 1 : 0);
        if (aa9a0.GU39Hcg.rjljd6i(this.eLbhX59K) != null) {
            imageDecoder.setTargetColorSpace(aa9a0.GU39Hcg.rjljd6i(this.eLbhX59K));
        }
        imageDecoder.setUnpremultipliedRequired(!aa9a0.GU39Hcg.qLLw0g(this.eLbhX59K));
    }
}
