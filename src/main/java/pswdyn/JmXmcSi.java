package pswdyn;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JmXmcSi extends N1vNRFSd {
    public static final byte[] aXYSYCVY = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(wtq3v5k.XbU7b.eszJ2B0a);

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        messageDigest.update(aXYSYCVY);
    }

    @Override // pswdyn.N1vNRFSd
    public Bitmap eLbhX59K(hw7y7j.LNd998w lNd998w, Bitmap bitmap, int i10, int i11) {
        return GMtmhHQ.osx7Pl0E(lNd998w, bitmap, i10, i11);
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        return obj instanceof JmXmcSi;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return 1572326941;
    }
}
