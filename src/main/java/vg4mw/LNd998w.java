package vg4mw;

import aa9a0.HicDZW;
import aa9a0.NUIvmoc;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements N1vNRFSd {
    public final HicDZW aXYSYCVY;
    public final XbU7b eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd.MY3jR {
        @Override // vg4mw.N1vNRFSd.MY3jR
        public N1vNRFSd eszJ2B0a(XbU7b xbU7b, HicDZW hicDZW) {
            return new LNd998w(xbU7b, hicDZW);
        }
    }

    public LNd998w(XbU7b xbU7b, HicDZW hicDZW) {
        this.eszJ2B0a = xbU7b;
        this.aXYSYCVY = hicDZW;
    }

    @Override // vg4mw.N1vNRFSd
    public void eszJ2B0a() {
        HicDZW hicDZW = this.aXYSYCVY;
        if (hicDZW instanceof NUIvmoc) {
            this.eszJ2B0a.eLbhX59K(((NUIvmoc) hicDZW).sgXstV());
        } else {
            if (!(hicDZW instanceof aa9a0.N1vNRFSd)) {
                throw new NoWhenBranchMatchedException();
            }
            this.eszJ2B0a.zDWsfFRp(((aa9a0.N1vNRFSd) hicDZW).sgXstV());
        }
    }
}
