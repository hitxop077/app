package p550s0;

import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements N1vNRFSd {
    public int aXYSYCVY;
    public byte[] eszJ2B0a;

    public MY3jR() {
        this(10);
    }

    @Override // p550s0.LNd998w
    public byte[] aXYSYCVY() {
        return this.eszJ2B0a;
    }

    @Override // p550s0.N1vNRFSd
    public void dUI84(long j10) {
        jAM6dcNA(this.aXYSYCVY, j10);
        this.aXYSYCVY += 8;
    }

    @Override // p550s0.N1vNRFSd
    public int eLbhX59K() {
        return this.aXYSYCVY;
    }

    @Override // p550s0.LNd998w
    public int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    @Override // p550s0.LNd998w
    public byte get(int i10) {
        return this.eszJ2B0a[i10];
    }

    @Override // p550s0.LNd998w
    public double getDouble(int i10) {
        return Double.longBitsToDouble(getLong(i10));
    }

    @Override // p550s0.LNd998w
    public float getFloat(int i10) {
        return Float.intBitsToFloat(getInt(i10));
    }

    @Override // p550s0.LNd998w
    public int getInt(int i10) {
        byte[] bArr = this.eszJ2B0a;
        return (bArr[i10] & UByte.MAX_VALUE) | (bArr[i10 + 3] << 24) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8);
    }

    @Override // p550s0.LNd998w
    public long getLong(int i10) {
        byte[] bArr = this.eszJ2B0a;
        int i11 = i10 + 6;
        return (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i11]) & 255) << 48) | (((long) bArr[i10 + 7]) << 56);
    }

    @Override // p550s0.LNd998w
    public short getShort(int i10) {
        byte[] bArr = this.eszJ2B0a;
        return (short) ((bArr[i10] & UByte.MAX_VALUE) | (bArr[i10 + 1] << 8));
    }

    @Override // p550s0.N1vNRFSd
    public void ivfTYNl(byte b10) {
        uTIfLNK0(this.aXYSYCVY, b10);
        this.aXYSYCVY++;
    }

    public void jAM6dcNA(int i10, long j10) {
        q1ORKN(i10 + 8);
        int i11 = (int) j10;
        byte[] bArr = this.eszJ2B0a;
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & 255);
        int i12 = (int) (j10 >> 32);
        bArr[i10 + 4] = (byte) (i12 & 255);
        bArr[i10 + 5] = (byte) ((i12 >> 8) & 255);
        bArr[i10 + 6] = (byte) ((i12 >> 16) & 255);
        bArr[i10 + 7] = (byte) ((i12 >> 24) & 255);
    }

    public void mTWLV(int i10, float f10) {
        q1ORKN(i10 + 4);
        int iFloatToRawIntBits = Float.floatToRawIntBits(f10);
        byte[] bArr = this.eszJ2B0a;
        bArr[i10] = (byte) (iFloatToRawIntBits & 255);
        bArr[i10 + 1] = (byte) ((iFloatToRawIntBits >> 8) & 255);
        bArr[i10 + 2] = (byte) ((iFloatToRawIntBits >> 16) & 255);
        bArr[i10 + 3] = (byte) ((iFloatToRawIntBits >> 24) & 255);
    }

    @Override // p550s0.N1vNRFSd
    public void oZ7qYn(double d10) {
        yxejkub(this.aXYSYCVY, d10);
        this.aXYSYCVY += 8;
    }

    @Override // p550s0.N1vNRFSd
    public void osx7Pl0E(int i10) {
        rJCQt16(this.aXYSYCVY, i10);
        this.aXYSYCVY += 4;
    }

    public boolean q1ORKN(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Capacity may not be negative (likely a previous int overflow)");
        }
        byte[] bArr = this.eszJ2B0a;
        if (bArr.length >= i10) {
            return true;
        }
        int length = bArr.length;
        int i11 = length + (length >> 1);
        if (i11 >= i10) {
            i10 = i11;
        }
        this.eszJ2B0a = Arrays.copyOf(bArr, i10);
        return true;
    }

    @Override // p550s0.N1vNRFSd
    public void qLLw0g(byte[] bArr, int i10, int i11) {
        uYRSwDm(this.aXYSYCVY, bArr, i10, i11);
        this.aXYSYCVY += i11;
    }

    public void rJCQt16(int i10, int i11) {
        q1ORKN(i10 + 4);
        byte[] bArr = this.eszJ2B0a;
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & 255);
    }

    @Override // p550s0.LNd998w
    public String rjljd6i(int i10, int i11) {
        return W7Cnq5.aXYSYCVY(this.eszJ2B0a, i10, i11);
    }

    public void rtsRj(int i10, short s10) {
        q1ORKN(i10 + 2);
        byte[] bArr = this.eszJ2B0a;
        bArr[i10] = (byte) (s10 & 255);
        bArr[i10 + 1] = (byte) ((s10 >> 8) & 255);
    }

    public void uTIfLNK0(int i10, byte b10) {
        q1ORKN(i10 + 1);
        this.eszJ2B0a[i10] = b10;
    }

    public void uYRSwDm(int i10, byte[] bArr, int i11, int i12) {
        q1ORKN((i12 - i11) + i10);
        System.arraycopy(bArr, i11, this.eszJ2B0a, i10, i12);
    }

    public void yxejkub(int i10, double d10) {
        q1ORKN(i10 + 8);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10);
        int i11 = (int) jDoubleToRawLongBits;
        byte[] bArr = this.eszJ2B0a;
        bArr[i10] = (byte) (i11 & 255);
        bArr[i10 + 1] = (byte) ((i11 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((i11 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((i11 >> 24) & 255);
        int i12 = (int) (jDoubleToRawLongBits >> 32);
        bArr[i10 + 4] = (byte) (i12 & 255);
        bArr[i10 + 5] = (byte) ((i12 >> 8) & 255);
        bArr[i10 + 6] = (byte) ((i12 >> 16) & 255);
        bArr[i10 + 7] = (byte) ((i12 >> 24) & 255);
    }

    @Override // p550s0.N1vNRFSd
    public void zDWsfFRp(float f10) {
        mTWLV(this.aXYSYCVY, f10);
        this.aXYSYCVY += 4;
    }

    @Override // p550s0.N1vNRFSd
    public void zPJpxWz(short s10) {
        rtsRj(this.aXYSYCVY, s10);
        this.aXYSYCVY += 2;
    }

    public MY3jR(int i10) {
        this(new byte[i10]);
    }

    public MY3jR(byte[] bArr) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = 0;
    }

    public MY3jR(byte[] bArr, int i10) {
        this.eszJ2B0a = bArr;
        this.aXYSYCVY = i10;
    }
}
