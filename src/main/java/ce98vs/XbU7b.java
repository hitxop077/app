package ce98vs;

import com.paytm.network.utils.RedirectTrail;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b extends btej7.JQAVH implements GU39Hcg {
    public final String uYRSwDm;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends VVpVRy {
        public MY3jR() {
        }

        @Override // btej7.GU39Hcg
        public void rtsRj() {
            XbU7b.this.jAM6dcNA(this);
        }
    }

    public XbU7b(String str) {
        super(new Bv3FS[2], new VVpVRy[2]);
        this.uYRSwDm = str;
        n84TFkA9(RedirectTrail.MAX_SERIALIZED_LEN);
    }

    @Override // btej7.JQAVH
    /* JADX INFO: renamed from: c1pvtY, reason: merged with bridge method [inline-methods] */
    public final VVpVRy oZ7qYn() {
        return new MY3jR();
    }

    @Override // btej7.JQAVH
    /* JADX INFO: renamed from: eImdmIyv, reason: merged with bridge method [inline-methods] */
    public final HicDZW rjljd6i(Throwable th2) {
        return new HicDZW("Unexpected decode error", th2);
    }

    @Override // btej7.JQAVH
    /* JADX INFO: renamed from: eTQUrp, reason: merged with bridge method [inline-methods] */
    public final HicDZW zPJpxWz(Bv3FS bv3FS, VVpVRy vVpVRy, boolean z10) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) t3jmd7k.MY3jR.ivfTYNl(bv3FS.gmzPK);
            vVpVRy.oyaOvpOs(bv3FS.xINpNt2d, mK94T(byteBuffer.array(), byteBuffer.limit(), z10), bv3FS.dNE3s);
            vVpVRy.qLLw0g(Integer.MIN_VALUE);
            return null;
        } catch (HicDZW e10) {
            return e10;
        }
    }

    public abstract W7Cnq5 mK94T(byte[] bArr, int i10, boolean z10);

    @Override // btej7.JQAVH
    /* JADX INFO: renamed from: sMxPLer, reason: merged with bridge method [inline-methods] */
    public final Bv3FS dUI84() {
        return new Bv3FS();
    }

    @Override // ce98vs.GU39Hcg
    public void aXYSYCVY(long j10) {
    }
}
