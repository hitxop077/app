package pswdyn;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW extends N1vNRFSd {
    public static final byte[] aXYSYCVY = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(wtq3v5k.XbU7b.eszJ2B0a);

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        messageDigest.update(aXYSYCVY);
    }

    @Override // pswdyn.N1vNRFSd
    public Bitmap eLbhX59K(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        return GMtmhHQ.aXYSYCVY(lNd998w, bitmap, i10, i11);
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        return obj instanceof HicDZW;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return -599754482;
    }
}
