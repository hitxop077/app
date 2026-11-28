package ffhdx;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import com.bumptech.glide.integration.webp.WebpFrame;
import com.bumptech.glide.integration.webp.WebpImage;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW implements qxcom4.MY3jR {
    public WebpImage aXYSYCVY;
    public int dUI84;
    public final qxcom4.MY3jR.InterfaceC2212MY3jR eLbhX59K;
    public ByteBuffer eszJ2B0a;
    public final int[] ivfTYNl;
    public int oZ7qYn;
    public final com.bumptech.glide.integration.webp.MY3jR[] osx7Pl0E;
    public Bitmap.Config q1ORKN;
    public SFMiYa qLLw0g;
    public int rjljd6i;
    public final LruCache uTIfLNK0;
    public int zDWsfFRp;
    public final Paint zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends LruCache {
        public MY3jR(int i10) {
            super(i10);
        }

        @Override // android.util.LruCache
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void entryRemoved(boolean z10, Integer num, Bitmap bitmap, Bitmap bitmap2) {
            if (bitmap != null) {
                HicDZW.this.eLbhX59K.eLbhX59K(bitmap);
            }
        }
    }

    public HicDZW(qxcom4.MY3jR.InterfaceC2212MY3jR interfaceC2212MY3jR, WebpImage webpImage, ByteBuffer byteBuffer, int i10) {
        this(interfaceC2212MY3jR, webpImage, byteBuffer, i10, SFMiYa.eLbhX59K);
    }

    @Override // qxcom4.MY3jR
    public void aXYSYCVY() {
        this.zDWsfFRp = -1;
    }

    @Override // qxcom4.MY3jR
    public void clear() {
        this.aXYSYCVY.dispose();
        this.aXYSYCVY = null;
        this.uTIfLNK0.evictAll();
        this.eszJ2B0a = null;
    }

    @Override // qxcom4.MY3jR
    public int dUI84() {
        if (this.aXYSYCVY.getLoopCount() == 0) {
            return 0;
        }
        return this.aXYSYCVY.getLoopCount();
    }

    @Override // qxcom4.MY3jR
    public int eLbhX59K() {
        return this.zDWsfFRp;
    }

    @Override // qxcom4.MY3jR
    public void eszJ2B0a(Bitmap.Config config) {
        Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
        if (config == config2) {
            this.q1ORKN = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config2);
    }

    @Override // qxcom4.MY3jR
    public ByteBuffer getData() {
        return this.eszJ2B0a;
    }

    @Override // qxcom4.MY3jR
    public Bitmap getNextFrame() {
        Bitmap bitmap;
        int iELbhX59K = eLbhX59K();
        Bitmap bitmapAXYSYCVY = this.eLbhX59K.aXYSYCVY(this.rjljd6i, this.oZ7qYn, Bitmap.Config.ARGB_8888);
        bitmapAXYSYCVY.eraseColor(0);
        bitmapAXYSYCVY.setDensity(DisplayMetrics.DENSITY_DEVICE_STABLE);
        Canvas canvas = new Canvas(bitmapAXYSYCVY);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        if (!this.qLLw0g.eLbhX59K() && (bitmap = (Bitmap) this.uTIfLNK0.get(Integer.valueOf(iELbhX59K))) != null) {
            Log.isLoggable("WebpDecoder", 3);
            bitmap.setDensity(canvas.getDensity());
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return bitmapAXYSYCVY;
        }
        Log.isLoggable("WebpDecoder", 3);
        for (int iMTWLV = !yxejkub(iELbhX59K) ? mTWLV(iELbhX59K - 1, canvas) : iELbhX59K; iMTWLV < iELbhX59K; iMTWLV++) {
            com.bumptech.glide.integration.webp.MY3jR mY3jR = this.osx7Pl0E[iMTWLV];
            if (!mY3jR.dUI84) {
                qLLw0g(canvas, mY3jR);
            }
            rJCQt16(iMTWLV, canvas);
            Log.isLoggable("WebpDecoder", 3);
            if (mY3jR.oZ7qYn) {
                qLLw0g(canvas, mY3jR);
            }
        }
        com.bumptech.glide.integration.webp.MY3jR mY3jR2 = this.osx7Pl0E[iELbhX59K];
        if (!mY3jR2.dUI84) {
            qLLw0g(canvas, mY3jR2);
        }
        rJCQt16(iELbhX59K, canvas);
        Log.isLoggable("WebpDecoder", 3);
        zPJpxWz(iELbhX59K, bitmapAXYSYCVY);
        return bitmapAXYSYCVY;
    }

    @Override // qxcom4.MY3jR
    public void ivfTYNl() {
        this.zDWsfFRp = (this.zDWsfFRp + 1) % this.aXYSYCVY.getFrameCount();
    }

    public void jAM6dcNA(qxcom4.RFQ3AA8 rfq3aa8, ByteBuffer byteBuffer, int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
        }
        int iHighestOneBit = Integer.highestOneBit(i10);
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.eszJ2B0a = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.dUI84 = iHighestOneBit;
        this.rjljd6i = this.aXYSYCVY.getWidth() / iHighestOneBit;
        this.oZ7qYn = this.aXYSYCVY.getHeight() / iHighestOneBit;
    }

    public final int mTWLV(int i10, Canvas canvas) {
        while (i10 >= 0) {
            com.bumptech.glide.integration.webp.MY3jR mY3jR = this.osx7Pl0E[i10];
            if (mY3jR.oZ7qYn && uYRSwDm(mY3jR)) {
                return i10 + 1;
            }
            Bitmap bitmap = (Bitmap) this.uTIfLNK0.get(Integer.valueOf(i10));
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.setDensity(canvas.getDensity());
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                if (mY3jR.oZ7qYn) {
                    qLLw0g(canvas, mY3jR);
                }
                return i10 + 1;
            }
            if (yxejkub(i10)) {
                return i10;
            }
            i10--;
        }
        return 0;
    }

    @Override // qxcom4.MY3jR
    public int oZ7qYn() {
        int i10;
        if (this.ivfTYNl.length == 0 || (i10 = this.zDWsfFRp) < 0) {
            return 0;
        }
        return uTIfLNK0(i10);
    }

    @Override // qxcom4.MY3jR
    public int osx7Pl0E() {
        return this.aXYSYCVY.getFrameCount();
    }

    public SFMiYa q1ORKN() {
        return this.qLLw0g;
    }

    public final void qLLw0g(Canvas canvas, com.bumptech.glide.integration.webp.MY3jR mY3jR) {
        int i10 = mY3jR.aXYSYCVY;
        int i11 = this.dUI84;
        int i12 = mY3jR.eLbhX59K;
        canvas.drawRect(i10 / i11, i12 / i11, (i10 + mY3jR.zDWsfFRp) / i11, (i12 + mY3jR.ivfTYNl) / i11, this.zPJpxWz);
    }

    public final void rJCQt16(int i10, Canvas canvas) {
        com.bumptech.glide.integration.webp.MY3jR mY3jR = this.osx7Pl0E[i10];
        int i11 = mY3jR.zDWsfFRp;
        int i12 = this.dUI84;
        int i13 = i11 / i12;
        int i14 = mY3jR.ivfTYNl / i12;
        int i15 = mY3jR.aXYSYCVY / i12;
        int i16 = mY3jR.eLbhX59K / i12;
        if (i13 == 0 || i14 == 0) {
            return;
        }
        WebpFrame frame = this.aXYSYCVY.getFrame(i10);
        try {
            Bitmap bitmapAXYSYCVY = this.eLbhX59K.aXYSYCVY(i13, i14, this.q1ORKN);
            bitmapAXYSYCVY.eraseColor(0);
            bitmapAXYSYCVY.setDensity(canvas.getDensity());
            frame.renderFrame(i13, i14, bitmapAXYSYCVY);
            canvas.drawBitmap(bitmapAXYSYCVY, i15, i16, (Paint) null);
            this.eLbhX59K.eLbhX59K(bitmapAXYSYCVY);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        } finally {
            frame.dispose();
        }
    }

    public int uTIfLNK0(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int[] iArr = this.ivfTYNl;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    public final boolean uYRSwDm(com.bumptech.glide.integration.webp.MY3jR mY3jR) {
        return mY3jR.aXYSYCVY == 0 && mY3jR.eLbhX59K == 0 && mY3jR.zDWsfFRp == this.aXYSYCVY.getWidth() && mY3jR.ivfTYNl == this.aXYSYCVY.getHeight();
    }

    public final boolean yxejkub(int i10) {
        if (i10 == 0) {
            return true;
        }
        com.bumptech.glide.integration.webp.MY3jR[] mY3jRArr = this.osx7Pl0E;
        com.bumptech.glide.integration.webp.MY3jR mY3jR = mY3jRArr[i10];
        com.bumptech.glide.integration.webp.MY3jR mY3jR2 = mY3jRArr[i10 - 1];
        if (mY3jR.dUI84 || !uYRSwDm(mY3jR)) {
            return mY3jR2.oZ7qYn && uYRSwDm(mY3jR2);
        }
        return true;
    }

    @Override // qxcom4.MY3jR
    public int zDWsfFRp() {
        return this.aXYSYCVY.getSizeInBytes();
    }

    public final void zPJpxWz(int i10, Bitmap bitmap) {
        this.uTIfLNK0.remove(Integer.valueOf(i10));
        Bitmap bitmapAXYSYCVY = this.eLbhX59K.aXYSYCVY(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        bitmapAXYSYCVY.eraseColor(0);
        bitmapAXYSYCVY.setDensity(bitmap.getDensity());
        Canvas canvas = new Canvas(bitmapAXYSYCVY);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        this.uTIfLNK0.put(Integer.valueOf(i10), bitmapAXYSYCVY);
    }

    public HicDZW(qxcom4.MY3jR.InterfaceC2212MY3jR interfaceC2212MY3jR, WebpImage webpImage, ByteBuffer byteBuffer, int i10, SFMiYa sFMiYa) {
        this.zDWsfFRp = -1;
        this.q1ORKN = Bitmap.Config.ARGB_8888;
        this.eLbhX59K = interfaceC2212MY3jR;
        this.aXYSYCVY = webpImage;
        this.ivfTYNl = webpImage.getFrameDurations();
        this.osx7Pl0E = new com.bumptech.glide.integration.webp.MY3jR[webpImage.getFrameCount()];
        for (int i11 = 0; i11 < this.aXYSYCVY.getFrameCount(); i11++) {
            this.osx7Pl0E[i11] = this.aXYSYCVY.getFrameInfo(i11);
            if (Log.isLoggable("WebpDecoder", 3)) {
                this.osx7Pl0E[i11].toString();
            }
        }
        this.qLLw0g = sFMiYa;
        Paint paint = new Paint();
        this.zPJpxWz = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.uTIfLNK0 = new MY3jR(this.qLLw0g.eszJ2B0a() ? webpImage.getFrameCount() : Math.max(5, this.qLLw0g.aXYSYCVY()));
        jAM6dcNA(new qxcom4.RFQ3AA8(), byteBuffer, i10);
    }
}
