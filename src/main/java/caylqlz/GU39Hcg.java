package caylqlz;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg extends btej7.W7Cnq5 {
    public long dNE3s;
    public int i2VlO;
    public int zigsCJW;

    public GU39Hcg() {
        super(2);
        this.zigsCJW = 32;
    }

    public final boolean eTQUrp(btej7.W7Cnq5 w7Cnq5) {
        ByteBuffer byteBuffer;
        if (!gA0EO()) {
            return true;
        }
        if (this.i2VlO >= this.zigsCJW || w7Cnq5.uYRSwDm() != uYRSwDm()) {
            return false;
        }
        ByteBuffer byteBuffer2 = w7Cnq5.gmzPK;
        return byteBuffer2 == null || (byteBuffer = this.gmzPK) == null || byteBuffer.position() + byteBuffer2.remaining() <= 3072000;
    }

    public void fk0tr(int i10) {
        t3jmd7k.MY3jR.eszJ2B0a(i10 > 0);
        this.zigsCJW = i10;
    }

    public boolean gA0EO() {
        return this.i2VlO > 0;
    }

    public int jdF33N() {
        return this.i2VlO;
    }

    public boolean mK94T(btej7.W7Cnq5 w7Cnq5) {
        t3jmd7k.MY3jR.eszJ2B0a(!w7Cnq5.bsO5Vo());
        t3jmd7k.MY3jR.eszJ2B0a(!w7Cnq5.uTIfLNK0());
        t3jmd7k.MY3jR.eszJ2B0a(!w7Cnq5.yxejkub());
        if (!eTQUrp(w7Cnq5)) {
            return false;
        }
        int i10 = this.i2VlO;
        this.i2VlO = i10 + 1;
        if (i10 == 0) {
            this.xINpNt2d = w7Cnq5.xINpNt2d;
            if (w7Cnq5.rJCQt16()) {
                jAM6dcNA(1);
            }
        }
        if (w7Cnq5.uYRSwDm()) {
            jAM6dcNA(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer = w7Cnq5.gmzPK;
        if (byteBuffer != null) {
            oyaOvpOs(byteBuffer.remaining());
            this.gmzPK.put(byteBuffer);
        }
        this.dNE3s = w7Cnq5.xINpNt2d;
        return true;
    }

    public long nyeBEo() {
        return this.xINpNt2d;
    }

    public long wtGiK9b() {
        return this.dNE3s;
    }

    @Override // btej7.W7Cnq5, btej7.MY3jR
    public void zPJpxWz() {
        super.zPJpxWz();
        this.i2VlO = 0;
    }
}
