package btej7;

import com.google.android.exoplayer2.OhhnIqrf;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 extends btej7.MY3jR {
    public ByteBuffer fdmP9GD;
    public ByteBuffer gmzPK;
    public final int pz7TsV;
    public final RFQ3AA8 vo5p9AUA;
    public final int vskcqLTQ;
    public long xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends IllegalStateException {
        public final int currentCapacity;
        public final int requiredCapacity;

        public MY3jR(int i10, int i11) {
            StringBuilder sb2 = new StringBuilder(44);
            sb2.append("Buffer too small (");
            sb2.append(i10);
            sb2.append(" < ");
            sb2.append(i11);
            sb2.append(")");
            super(sb2.toString());
            this.currentCapacity = i10;
            this.requiredCapacity = i11;
        }
    }

    static {
        OhhnIqrf.eszJ2B0a("goog.exo.decoder");
    }

    public W7Cnq5(int i10) {
        this(i10, 0);
    }

    public static W7Cnq5 c1pvtY() {
        return new W7Cnq5(0);
    }

    public final boolean bsO5Vo() {
        return q1ORKN(1073741824);
    }

    public void eImdmIyv(int i10) {
        ByteBuffer byteBuffer = this.fdmP9GD;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.fdmP9GD = ByteBuffer.allocate(i10);
        } else {
            this.fdmP9GD.clear();
        }
    }

    public final void n84TFkA9() {
        ByteBuffer byteBuffer = this.gmzPK;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.fdmP9GD;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public void oyaOvpOs(int i10) {
        int i11 = i10 + this.pz7TsV;
        ByteBuffer byteBuffer = this.gmzPK;
        if (byteBuffer == null) {
            this.gmzPK = rtsRj(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.gmzPK = byteBuffer;
            return;
        }
        ByteBuffer byteBufferRtsRj = rtsRj(i12);
        byteBufferRtsRj.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferRtsRj.put(byteBuffer);
        }
        this.gmzPK = byteBufferRtsRj;
    }

    public final ByteBuffer rtsRj(int i10) {
        int i11 = this.vskcqLTQ;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.gmzPK;
        throw new MY3jR(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    @Override // btej7.MY3jR
    public void zPJpxWz() {
        super.zPJpxWz();
        ByteBuffer byteBuffer = this.gmzPK;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.fdmP9GD;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.zYD7SXW6 = false;
    }

    public W7Cnq5(int i10, int i11) {
        this.vo5p9AUA = new RFQ3AA8();
        this.vskcqLTQ = i10;
        this.pz7TsV = i11;
    }
}
