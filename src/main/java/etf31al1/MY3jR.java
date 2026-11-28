package etf31al1;

import com.bumptech.glide.load.data.N1vNRFSd;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MY3jR implements N1vNRFSd {
    public final ByteBuffer eszJ2B0a;

    /* JADX INFO: renamed from: etf31al1.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1353MY3jR implements N1vNRFSd.MY3jR {
        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public N1vNRFSd aXYSYCVY(ByteBuffer byteBuffer) {
            return new MY3jR(byteBuffer);
        }

        @Override // com.bumptech.glide.load.data.N1vNRFSd.MY3jR
        public Class eszJ2B0a() {
            return ByteBuffer.class;
        }
    }

    public MY3jR(ByteBuffer byteBuffer) {
        this.eszJ2B0a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.N1vNRFSd
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ByteBuffer eszJ2B0a() {
        this.eszJ2B0a.position(0);
        return this.eszJ2B0a;
    }

    @Override // com.bumptech.glide.load.data.N1vNRFSd
    public void cleanup() {
    }
}
