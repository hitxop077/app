package t113bffj;

import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w implements t113bffj.MY3jR.InterfaceC2253MY3jR {
    public final MY3jR aXYSYCVY;
    public final long eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        File eszJ2B0a();
    }

    public LNd998w(MY3jR mY3jR, long j10) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = mY3jR;
    }

    @Override // t113bffj.MY3jR.InterfaceC2253MY3jR
    public t113bffj.MY3jR build() {
        File fileEszJ2B0a = this.aXYSYCVY.eszJ2B0a();
        if (fileEszJ2B0a == null) {
            return null;
        }
        if (fileEszJ2B0a.isDirectory() || fileEszJ2B0a.mkdirs()) {
            return N1vNRFSd.eLbhX59K(fileEszJ2B0a, this.eszJ2B0a);
        }
        return null;
    }
}
