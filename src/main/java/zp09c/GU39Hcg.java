package zp09c;

import android.media.MediaCodec;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class GU39Hcg implements XbU7b {
    public final androidx.concurrent.futures.RFQ3AA8.MY3jR fdmP9GD;
    public final int gmzPK;
    public final MediaCodec njNibPNp;
    public final MediaCodec.BufferInfo vo5p9AUA;
    public final AtomicBoolean vskcqLTQ = new AtomicBoolean(false);
    public final kh5243.N1vNRFSd xINpNt2d;
    public final ByteBuffer zYD7SXW6;

    public GU39Hcg(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        this.njNibPNp = (MediaCodec) wodoxfe.HicDZW.dUI84(mediaCodec);
        this.gmzPK = i10;
        this.zYD7SXW6 = mediaCodec.getOutputBuffer(i10);
        this.vo5p9AUA = (MediaCodec.BufferInfo) wodoxfe.HicDZW.dUI84(bufferInfo);
        final AtomicReference atomicReference = new AtomicReference();
        this.xINpNt2d = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8() { // from class: zp09c.W7Cnq5
            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public final Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                return GU39Hcg.eszJ2B0a(atomicReference, mY3jR);
            }
        });
        this.fdmP9GD = (androidx.concurrent.futures.RFQ3AA8.MY3jR) wodoxfe.HicDZW.dUI84((androidx.concurrent.futures.RFQ3AA8.MY3jR) atomicReference.get());
    }

    public static /* synthetic */ Object eszJ2B0a(AtomicReference atomicReference, androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
        atomicReference.set(mY3jR);
        return "Data closed";
    }

    @Override // zp09c.XbU7b, java.lang.AutoCloseable
    public void close() {
        if (this.vskcqLTQ.getAndSet(true)) {
            return;
        }
        try {
            this.njNibPNp.releaseOutputBuffer(this.gmzPK, false);
            this.fdmP9GD.eLbhX59K(null);
        } catch (IllegalStateException e10) {
            this.fdmP9GD.osx7Pl0E(e10);
        }
    }

    @Override // zp09c.XbU7b
    public ByteBuffer fxjjp3L() {
        osx7Pl0E();
        this.zYD7SXW6.position(this.vo5p9AUA.offset);
        ByteBuffer byteBuffer = this.zYD7SXW6;
        MediaCodec.BufferInfo bufferInfo = this.vo5p9AUA;
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        return this.zYD7SXW6;
    }

    public kh5243.N1vNRFSd ivfTYNl() {
        return z4yzqcs.SFMiYa.rtsRj(this.xINpNt2d);
    }

    @Override // zp09c.XbU7b
    public MediaCodec.BufferInfo oqgjooY() {
        return this.vo5p9AUA;
    }

    public final void osx7Pl0E() {
        if (this.vskcqLTQ.get()) {
            throw new IllegalStateException("encoded data is closed.");
        }
    }

    @Override // zp09c.XbU7b
    public boolean pXVfQS() {
        return (this.vo5p9AUA.flags & 1) != 0;
    }

    @Override // zp09c.XbU7b
    public long rCZ0V() {
        return this.vo5p9AUA.presentationTimeUs;
    }

    @Override // zp09c.XbU7b
    public long size() {
        return this.vo5p9AUA.size;
    }
}
