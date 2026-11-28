package zp09c;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class B7egvu implements ZnYtB8l {
    public final int aXYSYCVY;
    public final ByteBuffer eLbhX59K;
    public final MediaCodec eszJ2B0a;
    public final androidx.concurrent.futures.RFQ3AA8.MY3jR ivfTYNl;
    public final kh5243.N1vNRFSd zDWsfFRp;
    public final AtomicBoolean osx7Pl0E = new AtomicBoolean(false);
    public long dUI84 = 0;
    public boolean oZ7qYn = false;

    public B7egvu(MediaCodec mediaCodec, int i10) {
        this.eszJ2B0a = (MediaCodec) wodoxfe.HicDZW.dUI84(mediaCodec);
        this.aXYSYCVY = wodoxfe.HicDZW.zDWsfFRp(i10);
        this.eLbhX59K = mediaCodec.getInputBuffer(i10);
        final AtomicReference atomicReference = new AtomicReference();
        this.zDWsfFRp = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: zp09c.DrXCNOo9
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return B7egvu.ivfTYNl(atomicReference, mY3jR);
            }
        });
        this.ivfTYNl = (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference.get());
    }

    public static /* synthetic */ Object ivfTYNl(AtomicReference atomicReference, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        atomicReference.set(mY3jR);
        return "Terminate InputBuffer";
    }

    @Override // zp09c.ZnYtB8l
    public boolean aXYSYCVY() {
        if (this.osx7Pl0E.getAndSet(true)) {
            return false;
        }
        try {
            this.eszJ2B0a.queueInputBuffer(this.aXYSYCVY, this.eLbhX59K.position(), this.eLbhX59K.limit(), this.dUI84, this.oZ7qYn ? 4 : 0);
            this.ivfTYNl.eLbhX59K(null);
            return true;
        } catch (IllegalStateException e10) {
            this.ivfTYNl.osx7Pl0E(e10);
            return false;
        }
    }

    public final void dUI84() {
        if (this.osx7Pl0E.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
    }

    @Override // zp09c.ZnYtB8l
    public kh5243.N1vNRFSd eLbhX59K() {
        return z4yzqcs.SFMiYa.rtsRj(this.zDWsfFRp);
    }

    @Override // zp09c.ZnYtB8l
    public void eszJ2B0a(boolean z10) {
        dUI84();
        this.oZ7qYn = z10;
    }

    public boolean osx7Pl0E() {
        if (this.osx7Pl0E.getAndSet(true)) {
            return false;
        }
        try {
            this.eszJ2B0a.queueInputBuffer(this.aXYSYCVY, 0, 0, 0L, 0);
            this.ivfTYNl.eLbhX59K(null);
        } catch (IllegalStateException e10) {
            this.ivfTYNl.osx7Pl0E(e10);
        }
        return true;
    }

    @Override // zp09c.ZnYtB8l
    public void zDWsfFRp(long j10) {
        dUI84();
        wodoxfe.HicDZW.eszJ2B0a(j10 >= 0);
        this.dUI84 = j10;
    }
}
