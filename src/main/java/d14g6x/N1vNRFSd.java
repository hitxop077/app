package d14g6x;

import java.io.File;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements t113bffj.MY3jR.AAnYcst {
    public final Object aXYSYCVY;
    public final wtq3v5k.HicDZW eLbhX59K;
    public final wtq3v5k.LNd998w eszJ2B0a;

    public N1vNRFSd(wtq3v5k.LNd998w lNd998w, Object obj, wtq3v5k.HicDZW hicDZW) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = obj;
        this.eLbhX59K = hicDZW;
    }

    @Override // t113bffj.MY3jR.AAnYcst
    public boolean eszJ2B0a(File file) {
        return this.eszJ2B0a.encode(this.aXYSYCVY, file, this.eLbhX59K);
    }
}
