package qxcom4;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.jvm.internal.IntCompanionObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public ByteBuffer aXYSYCVY;
    public RFQ3AA8 eLbhX59K;
    public final byte[] eszJ2B0a = new byte[256];
    public int zDWsfFRp = 0;

    public final boolean aXYSYCVY() {
        return this.eLbhX59K.aXYSYCVY != 0;
    }

    public final int[] dUI84(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.aXYSYCVY.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & UByte.MAX_VALUE;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & UByte.MAX_VALUE;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | SFMiYa.QR_KEY_BLACK | (bArr[i14] & UByte.MAX_VALUE);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.eLbhX59K.aXYSYCVY = 1;
            return iArr;
        }
    }

    public RFQ3AA8 eLbhX59K() {
        if (this.aXYSYCVY == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (aXYSYCVY()) {
            return this.eLbhX59K;
        }
        qLLw0g();
        if (!aXYSYCVY()) {
            oZ7qYn();
            RFQ3AA8 rfq3aa8 = this.eLbhX59K;
            if (rfq3aa8.eLbhX59K < 0) {
                rfq3aa8.aXYSYCVY = 1;
            }
        }
        return this.eLbhX59K;
    }

    public void eszJ2B0a() {
        this.aXYSYCVY = null;
        this.eLbhX59K = null;
    }

    public final void ivfTYNl() {
        this.eLbhX59K.zDWsfFRp.eszJ2B0a = uYRSwDm();
        this.eLbhX59K.zDWsfFRp.aXYSYCVY = uYRSwDm();
        this.eLbhX59K.zDWsfFRp.eLbhX59K = uYRSwDm();
        this.eLbhX59K.zDWsfFRp.zDWsfFRp = uYRSwDm();
        int iZDWsfFRp = zDWsfFRp();
        boolean z10 = (iZDWsfFRp & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iZDWsfFRp & 7) + 1);
        AAnYcst aAnYcst = this.eLbhX59K.zDWsfFRp;
        aAnYcst.ivfTYNl = (iZDWsfFRp & 64) != 0;
        if (z10) {
            aAnYcst.qLLw0g = dUI84(iPow);
        } else {
            aAnYcst.qLLw0g = null;
        }
        this.eLbhX59K.zDWsfFRp.zPJpxWz = this.aXYSYCVY.position();
        jAM6dcNA();
        if (aXYSYCVY()) {
            return;
        }
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        rfq3aa8.eLbhX59K++;
        rfq3aa8.ivfTYNl.add(rfq3aa8.zDWsfFRp);
    }

    public final void jAM6dcNA() {
        zDWsfFRp();
        rJCQt16();
    }

    public LNd998w mTWLV(ByteBuffer byteBuffer) {
        yxejkub();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.aXYSYCVY = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.aXYSYCVY.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    public final void oZ7qYn() {
        rjljd6i(IntCompanionObject.MAX_VALUE);
    }

    public final void osx7Pl0E() {
        int iZDWsfFRp = zDWsfFRp();
        this.zDWsfFRp = iZDWsfFRp;
        if (iZDWsfFRp <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.zDWsfFRp;
                if (i10 >= i11) {
                    return;
                }
                int i12 = i11 - i10;
                this.aXYSYCVY.get(this.eszJ2B0a, i10, i12);
                i10 += i12;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.eLbhX59K.aXYSYCVY = 1;
                return;
            }
        }
    }

    public final void q1ORKN() {
        this.eLbhX59K.osx7Pl0E = uYRSwDm();
        this.eLbhX59K.dUI84 = uYRSwDm();
        int iZDWsfFRp = zDWsfFRp();
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        rfq3aa8.oZ7qYn = (iZDWsfFRp & 128) != 0;
        rfq3aa8.rjljd6i = (int) Math.pow(2.0d, (iZDWsfFRp & 7) + 1);
        this.eLbhX59K.zPJpxWz = zDWsfFRp();
        this.eLbhX59K.qLLw0g = zDWsfFRp();
    }

    public final void qLLw0g() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) zDWsfFRp());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.eLbhX59K.aXYSYCVY = 1;
            return;
        }
        q1ORKN();
        if (!this.eLbhX59K.oZ7qYn || aXYSYCVY()) {
            return;
        }
        RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        rfq3aa8.eszJ2B0a = dUI84(rfq3aa8.rjljd6i);
        RFQ3AA8 rfq3aa9 = this.eLbhX59K;
        rfq3aa9.q1ORKN = rfq3aa9.eszJ2B0a[rfq3aa9.zPJpxWz];
    }

    public final void rJCQt16() {
        int iZDWsfFRp;
        do {
            iZDWsfFRp = zDWsfFRp();
            this.aXYSYCVY.position(Math.min(this.aXYSYCVY.position() + iZDWsfFRp, this.aXYSYCVY.limit()));
        } while (iZDWsfFRp > 0);
    }

    public final void rjljd6i(int i10) {
        boolean z10 = false;
        while (!z10 && !aXYSYCVY() && this.eLbhX59K.eLbhX59K <= i10) {
            int iZDWsfFRp = zDWsfFRp();
            if (iZDWsfFRp == 33) {
                int iZDWsfFRp2 = zDWsfFRp();
                if (iZDWsfFRp2 == 1) {
                    rJCQt16();
                } else if (iZDWsfFRp2 == 249) {
                    this.eLbhX59K.zDWsfFRp = new AAnYcst();
                    zPJpxWz();
                } else if (iZDWsfFRp2 == 254) {
                    rJCQt16();
                } else if (iZDWsfFRp2 != 255) {
                    rJCQt16();
                } else {
                    osx7Pl0E();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i11 = 0; i11 < 11; i11++) {
                        sb2.append((char) this.eszJ2B0a[i11]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        uTIfLNK0();
                    } else {
                        rJCQt16();
                    }
                }
            } else if (iZDWsfFRp == 44) {
                RFQ3AA8 rfq3aa8 = this.eLbhX59K;
                if (rfq3aa8.zDWsfFRp == null) {
                    rfq3aa8.zDWsfFRp = new AAnYcst();
                }
                ivfTYNl();
            } else if (iZDWsfFRp != 59) {
                this.eLbhX59K.aXYSYCVY = 1;
            } else {
                z10 = true;
            }
        }
    }

    public final void uTIfLNK0() {
        do {
            osx7Pl0E();
            byte[] bArr = this.eszJ2B0a;
            if (bArr[0] == 1) {
                this.eLbhX59K.uTIfLNK0 = ((bArr[2] & UByte.MAX_VALUE) << 8) | (bArr[1] & UByte.MAX_VALUE);
            }
            if (this.zDWsfFRp <= 0) {
                return;
            }
        } while (!aXYSYCVY());
    }

    public final int uYRSwDm() {
        return this.aXYSYCVY.getShort();
    }

    public final void yxejkub() {
        this.aXYSYCVY = null;
        Arrays.fill(this.eszJ2B0a, (byte) 0);
        this.eLbhX59K = new RFQ3AA8();
        this.zDWsfFRp = 0;
    }

    public final int zDWsfFRp() {
        try {
            return this.aXYSYCVY.get() & UByte.MAX_VALUE;
        } catch (Exception unused) {
            this.eLbhX59K.aXYSYCVY = 1;
            return 0;
        }
    }

    public final void zPJpxWz() {
        zDWsfFRp();
        int iZDWsfFRp = zDWsfFRp();
        AAnYcst aAnYcst = this.eLbhX59K.zDWsfFRp;
        int i10 = (iZDWsfFRp & 28) >> 2;
        aAnYcst.dUI84 = i10;
        if (i10 == 0) {
            aAnYcst.dUI84 = 1;
        }
        aAnYcst.osx7Pl0E = (iZDWsfFRp & 1) != 0;
        int iUYRSwDm = uYRSwDm();
        if (iUYRSwDm < 2) {
            iUYRSwDm = 10;
        }
        AAnYcst aAnYcst2 = this.eLbhX59K.zDWsfFRp;
        aAnYcst2.rjljd6i = iUYRSwDm * 10;
        aAnYcst2.oZ7qYn = zDWsfFRp();
        zDWsfFRp();
    }
}
