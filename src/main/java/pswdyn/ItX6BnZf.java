package pswdyn;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ItX6BnZf implements wtq3v5k.Lx1jI {
    public final hw7y7j.AAnYcst aXYSYCVY;
    public final Gyx10a eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Gyx10a.AAnYcst {
        public final wjvz9nzo.LNd998w aXYSYCVY;
        public final IMpOqqn eszJ2B0a;

        public MY3jR(IMpOqqn iMpOqqn, wjvz9nzo.LNd998w lNd998w) {
            this.eszJ2B0a = iMpOqqn;
            this.aXYSYCVY = lNd998w;
        }

        @Override // pswdyn.Gyx10a.AAnYcst
        public void aXYSYCVY(hw7y7j.LNd998w lNd998w, Bitmap bitmap) throws IOException {
            IOException iOExceptionEszJ2B0a = this.aXYSYCVY.eszJ2B0a();
            if (iOExceptionEszJ2B0a != null) {
                if (bitmap == null) {
                    throw iOExceptionEszJ2B0a;
                }
                lNd998w.eLbhX59K(bitmap);
                throw iOExceptionEszJ2B0a;
            }
        }

        @Override // pswdyn.Gyx10a.AAnYcst
        public void eszJ2B0a() {
            this.eszJ2B0a.ivfTYNl();
        }
    }

    public ItX6BnZf(Gyx10a gyx10a, hw7y7j.AAnYcst aAnYcst) {
        this.eszJ2B0a = gyx10a;
        this.aXYSYCVY = aAnYcst;
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public d14g6x.Jg4Z0Io9 aXYSYCVY(InputStream inputStream, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        boolean z10;
        IMpOqqn iMpOqqn;
        if (inputStream instanceof IMpOqqn) {
            iMpOqqn = (IMpOqqn) inputStream;
            z10 = false;
        } else {
            z10 = true;
            iMpOqqn = new IMpOqqn(inputStream, this.aXYSYCVY);
        }
        wjvz9nzo.LNd998w lNd998wIvfTYNl = wjvz9nzo.LNd998w.ivfTYNl(iMpOqqn);
        try {
            return this.eszJ2B0a.ivfTYNl(new wjvz9nzo.HicDZW(lNd998wIvfTYNl), i10, i11, hicDZW, new MY3jR(iMpOqqn, lNd998wIvfTYNl));
        } finally {
            lNd998wIvfTYNl.osx7Pl0E();
            if (z10) {
                iMpOqqn.osx7Pl0E();
            }
        }
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(InputStream inputStream, wtq3v5k.HicDZW hicDZW) {
        return this.eszJ2B0a.mTWLV(inputStream);
    }
}
