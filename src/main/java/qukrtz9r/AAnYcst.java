package qukrtz9r;

import com.google.android.exoplayer2.GAJbYy;
import com.google.android.exoplayer2.LzHtV;
import com.google.android.exoplayer2.U080F;
import java.nio.ByteBuffer;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends U080F {
    public final ZKBAd cOkM2;
    public long lw3QOa;
    public long sRtu3PUY;
    public final btej7.W7Cnq5 xnFvJEz;
    public MY3jR ytgMq;

    public AAnYcst() {
        super(6);
        this.xnFvJEz = new btej7.W7Cnq5(1);
        this.cOkM2 = new ZKBAd();
    }

    @Override // com.google.android.exoplayer2.U080F
    public void aNB31q() {
        wZvYQ();
    }

    @Override // com.google.android.exoplayer2.GAJbYy
    public int aXYSYCVY(LzHtV lzHtV) {
        return "application/x-camera-motion".equals(lzHtV.ca3iT) ? GAJbYy.oZ7qYn(4) : GAJbYy.oZ7qYn(0);
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eLbhX59K() {
        return zPJpxWz();
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public boolean eszJ2B0a() {
        return true;
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ, com.google.android.exoplayer2.GAJbYy
    public String getName() {
        return "CameraMotionRenderer";
    }

    public final float[] kOOHmYh(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.cOkM2.ydGaB1bU(byteBuffer.array(), byteBuffer.limit());
        this.cOkM2.fIz14cTt(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i10 = 0; i10 < 3; i10++) {
            fArr[i10] = Float.intBitsToFloat(this.cOkM2.rJCQt16());
        }
        return fArr;
    }

    @Override // com.google.android.exoplayer2.U080F, com.google.android.exoplayer2.ANdw3bYe.AAnYcst
    public void q1ORKN(int i10, Object obj) {
        if (i10 == 8) {
            this.ytgMq = (MY3jR) obj;
        } else {
            super.q1ORKN(i10, obj);
        }
    }

    @Override // com.google.android.exoplayer2.LV4CzgpJ
    public void rJCQt16(long j10, long j11) {
        while (!zPJpxWz() && this.lw3QOa < 100000 + j10) {
            this.xnFvJEz.zPJpxWz();
            if (gOqrBax(d3penA(), this.xnFvJEz, 0) != -4 || this.xnFvJEz.yxejkub()) {
                return;
            }
            btej7.W7Cnq5 w7Cnq5 = this.xnFvJEz;
            this.lw3QOa = w7Cnq5.xINpNt2d;
            if (this.ytgMq != null && !w7Cnq5.uYRSwDm()) {
                this.xnFvJEz.n84TFkA9();
                float[] fArrKOOHmYh = kOOHmYh((ByteBuffer) YcaGN.zPJpxWz(this.xnFvJEz.gmzPK));
                if (fArrKOOHmYh != null) {
                    ((MY3jR) YcaGN.zPJpxWz(this.ytgMq)).ivfTYNl(this.lw3QOa - this.sRtu3PUY, fArrKOOHmYh);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.U080F
    public void sVizei(long j10, boolean z10) {
        this.lw3QOa = Long.MIN_VALUE;
        wZvYQ();
    }

    public final void wZvYQ() {
        MY3jR mY3jR = this.ytgMq;
        if (mY3jR != null) {
            mY3jR.osx7Pl0E();
        }
    }

    @Override // com.google.android.exoplayer2.U080F
    public void yiLiUsMh(LzHtV[] lzHtVArr, long j10, long j11) {
        this.sRtu3PUY = j11;
    }
}
