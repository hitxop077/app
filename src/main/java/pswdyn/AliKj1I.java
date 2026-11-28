package pswdyn;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class AliKj1I extends N1vNRFSd {
    public static final byte[] eLbhX59K = "com.bumptech.glide.load.resource.bitmap.Rotate".getBytes(wtq3v5k.XbU7b.eszJ2B0a);
    public final int aXYSYCVY;

    public AliKj1I(int i10) {
        this.aXYSYCVY = i10;
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        messageDigest.update(eLbhX59K);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.aXYSYCVY).array());
    }

    @Override // pswdyn.N1vNRFSd
    public Bitmap eLbhX59K(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        return GMtmhHQ.uYRSwDm(bitmap, this.aXYSYCVY);
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        return (obj instanceof AliKj1I) && this.aXYSYCVY == ((AliKj1I) obj).aXYSYCVY;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return wjvz9nzo.Bv3FS.mTWLV(-950519196, wjvz9nzo.Bv3FS.yxejkub(this.aXYSYCVY));
    }
}
