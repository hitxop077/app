package caylqlz;

import android.media.MediaCodec;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd {
    public static final ArrayDeque dUI84 = new ArrayDeque();
    public static final Object oZ7qYn = new Object();
    public final HandlerThread aXYSYCVY;
    public Handler eLbhX59K;
    public final MediaCodec eszJ2B0a;
    public final t3jmd7k.W7Cnq5 ivfTYNl;
    public boolean osx7Pl0E;
    public final AtomicReference zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;
        public long ivfTYNl;
        public int osx7Pl0E;
        public final MediaCodec.CryptoInfo zDWsfFRp = new MediaCodec.CryptoInfo();

        public void eszJ2B0a(int i10, int i11, int i12, long j10, int i13) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
            this.ivfTYNl = j10;
            this.osx7Pl0E = i13;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Handler {
        public MY3jR(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            N1vNRFSd.this.osx7Pl0E(message);
        }
    }

    public N1vNRFSd(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new t3jmd7k.W7Cnq5());
    }

    public static void eLbhX59K(btej7.RFQ3AA8 rfq3aa8, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = rfq3aa8.osx7Pl0E;
        cryptoInfo.numBytesOfClearData = ivfTYNl(rfq3aa8.zDWsfFRp, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = ivfTYNl(rfq3aa8.ivfTYNl, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) t3jmd7k.MY3jR.ivfTYNl(zDWsfFRp(rfq3aa8.aXYSYCVY, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) t3jmd7k.MY3jR.ivfTYNl(zDWsfFRp(rfq3aa8.eszJ2B0a, cryptoInfo.iv));
        cryptoInfo.mode = rfq3aa8.eLbhX59K;
        if (YcaGN.eszJ2B0a >= 24) {
            cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(rfq3aa8.dUI84, rfq3aa8.oZ7qYn));
        }
    }

    public static int[] ivfTYNl(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    public static AAnYcst qLLw0g() {
        ArrayDeque arrayDeque = dUI84;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new AAnYcst();
                }
                return (AAnYcst) arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void yxejkub(AAnYcst aAnYcst) {
        ArrayDeque arrayDeque = dUI84;
        synchronized (arrayDeque) {
            arrayDeque.add(aAnYcst);
        }
    }

    public static byte[] zDWsfFRp(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public final void aXYSYCVY() {
        this.ivfTYNl.eLbhX59K();
        ((Handler) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).obtainMessage(2).sendToTarget();
        this.ivfTYNl.eszJ2B0a();
    }

    public final void dUI84(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.eszJ2B0a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            androidx.camera.view.H8UuVVi.eszJ2B0a(this.zDWsfFRp, null, e10);
        }
    }

    public void jAM6dcNA() {
        aXYSYCVY();
    }

    public void mTWLV() {
        if (this.osx7Pl0E) {
            rjljd6i();
            this.aXYSYCVY.quit();
        }
        this.osx7Pl0E = false;
    }

    public final void oZ7qYn(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (oZ7qYn) {
                this.eszJ2B0a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            androidx.camera.view.H8UuVVi.eszJ2B0a(this.zDWsfFRp, null, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004d  */
    /* JADX WARN: Code duplicated, block: B:16:? A[RETURN, SYNTHETIC] */
    public final void osx7Pl0E(Message message) {
        AAnYcst aAnYcst;
        AAnYcst aAnYcst2;
        int i10 = message.what;
        if (i10 != 0) {
            if (i10 != 1) {
                aAnYcst2 = null;
                if (i10 != 2) {
                    androidx.camera.view.H8UuVVi.eszJ2B0a(this.zDWsfFRp, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    this.ivfTYNl.ivfTYNl();
                }
            } else {
                aAnYcst = (AAnYcst) message.obj;
                oZ7qYn(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, aAnYcst.zDWsfFRp, aAnYcst.ivfTYNl, aAnYcst.osx7Pl0E);
            }
            if (aAnYcst2 != null) {
                yxejkub(aAnYcst2);
            }
        }
        aAnYcst = (AAnYcst) message.obj;
        dUI84(aAnYcst.eszJ2B0a, aAnYcst.aXYSYCVY, aAnYcst.eLbhX59K, aAnYcst.ivfTYNl, aAnYcst.osx7Pl0E);
        aAnYcst2 = aAnYcst;
        if (aAnYcst2 != null) {
            yxejkub(aAnYcst2);
        }
    }

    public final void q1ORKN() {
        RuntimeException runtimeException = (RuntimeException) this.zDWsfFRp.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    public void rJCQt16() {
        if (this.osx7Pl0E) {
            return;
        }
        this.aXYSYCVY.start();
        this.eLbhX59K = new MY3jR(this.aXYSYCVY.getLooper());
        this.osx7Pl0E = true;
    }

    public void rjljd6i() {
        if (this.osx7Pl0E) {
            try {
                zPJpxWz();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    public void uTIfLNK0(int i10, int i11, int i12, long j10, int i13) {
        q1ORKN();
        AAnYcst aAnYcstQLLw0g = qLLw0g();
        aAnYcstQLLw0g.eszJ2B0a(i10, i11, i12, j10, i13);
        ((Handler) YcaGN.zPJpxWz(this.eLbhX59K)).obtainMessage(0, aAnYcstQLLw0g).sendToTarget();
    }

    public void uYRSwDm(int i10, int i11, btej7.RFQ3AA8 rfq3aa8, long j10, int i12) {
        q1ORKN();
        AAnYcst aAnYcstQLLw0g = qLLw0g();
        aAnYcstQLLw0g.eszJ2B0a(i10, i11, 0, j10, i12);
        eLbhX59K(rfq3aa8, aAnYcstQLLw0g.zDWsfFRp);
        ((Handler) YcaGN.zPJpxWz(this.eLbhX59K)).obtainMessage(1, aAnYcstQLLw0g).sendToTarget();
    }

    public final void zPJpxWz() {
        ((Handler) t3jmd7k.MY3jR.ivfTYNl(this.eLbhX59K)).removeCallbacksAndMessages(null);
        aXYSYCVY();
    }

    public N1vNRFSd(MediaCodec mediaCodec, HandlerThread handlerThread, t3jmd7k.W7Cnq5 w7Cnq5) {
        this.eszJ2B0a = mediaCodec;
        this.aXYSYCVY = handlerThread;
        this.ivfTYNl = w7Cnq5;
        this.zDWsfFRp = new AtomicReference();
    }
}
