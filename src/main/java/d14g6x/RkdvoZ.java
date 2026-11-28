package d14g6x;

import android.util.Log;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RkdvoZ implements XbU7b, XbU7b.MY3jR {
    public volatile com.bumptech.glide.load.model.AAnYcst.MY3jR fdmP9GD;
    public volatile int gmzPK;
    public final W7Cnq5 njNibPNp;
    public final XbU7b.MY3jR vo5p9AUA;
    public volatile LNd998w vskcqLTQ;
    public volatile Object xINpNt2d;
    public volatile RFQ3AA8 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements com.bumptech.glide.load.data.LNd998w.MY3jR {
        public final /* synthetic */ com.bumptech.glide.load.model.AAnYcst.MY3jR njNibPNp;

        public MY3jR(com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
        public void ivfTYNl(Exception exc) {
            if (RkdvoZ.this.zDWsfFRp(this.njNibPNp)) {
                RkdvoZ.this.osx7Pl0E(this.njNibPNp, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
        public void zDWsfFRp(Object obj) {
            if (RkdvoZ.this.zDWsfFRp(this.njNibPNp)) {
                RkdvoZ.this.ivfTYNl(this.njNibPNp, obj);
            }
        }
    }

    public RkdvoZ(W7Cnq5 w7Cnq5, XbU7b.MY3jR mY3jR) {
        this.njNibPNp = w7Cnq5;
        this.vo5p9AUA = mY3jR;
    }

    private boolean eLbhX59K() {
        return this.gmzPK < this.njNibPNp.dUI84().size();
    }

    public final boolean aXYSYCVY(Object obj) throws Throwable {
        Throwable th2;
        long jAXYSYCVY = wjvz9nzo.W7Cnq5.aXYSYCVY();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.N1vNRFSd n1vNRFSdYxejkub = this.njNibPNp.yxejkub(obj);
            Object objEszJ2B0a = n1vNRFSdYxejkub.eszJ2B0a();
            wtq3v5k.LNd998w lNd998wRJCQt16 = this.njNibPNp.rJCQt16(objEszJ2B0a);
            N1vNRFSd n1vNRFSd = new N1vNRFSd(lNd998wRJCQt16, objEszJ2B0a, this.njNibPNp.qLLw0g());
            LNd998w lNd998w = new LNd998w(this.fdmP9GD.eszJ2B0a, this.njNibPNp.mTWLV());
            t113bffj.MY3jR mY3jRZDWsfFRp = this.njNibPNp.zDWsfFRp();
            mY3jRZDWsfFRp.eszJ2B0a(lNd998w, n1vNRFSd);
            if (Log.isLoggable("SourceGenerator", 2)) {
                lNd998w.toString();
                Objects.toString(obj);
                Objects.toString(lNd998wRJCQt16);
                wjvz9nzo.W7Cnq5.eszJ2B0a(jAXYSYCVY);
            }
            if (mY3jRZDWsfFRp.aXYSYCVY(lNd998w) != null) {
                this.vskcqLTQ = lNd998w;
                this.zYD7SXW6 = new RFQ3AA8(Collections.singletonList(this.fdmP9GD.eszJ2B0a), this.njNibPNp, this);
                this.fdmP9GD.eLbhX59K.cleanup();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.vskcqLTQ);
                Objects.toString(obj);
            }
            try {
                this.vo5p9AUA.oZ7qYn(this.fdmP9GD.eszJ2B0a, n1vNRFSdYxejkub.eszJ2B0a(), this.fdmP9GD.eLbhX59K, this.fdmP9GD.eLbhX59K.aXYSYCVY(), this.fdmP9GD.eszJ2B0a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z10 = true;
                if (z10) {
                    throw th2;
                }
                this.fdmP9GD.eLbhX59K.cleanup();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    @Override // d14g6x.XbU7b
    public void cancel() {
        com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR = this.fdmP9GD;
        if (mY3jR != null) {
            mY3jR.eLbhX59K.cancel();
        }
    }

    @Override // d14g6x.XbU7b.MY3jR
    public void dUI84(wtq3v5k.XbU7b xbU7b, Exception exc, com.bumptech.glide.load.data.LNd998w lNd998w, wtq3v5k.MY3jR mY3jR) {
        this.vo5p9AUA.dUI84(xbU7b, exc, lNd998w, this.fdmP9GD.eLbhX59K.aXYSYCVY());
    }

    @Override // d14g6x.XbU7b
    public boolean eszJ2B0a() {
        if (this.xINpNt2d != null) {
            Object obj = this.xINpNt2d;
            this.xINpNt2d = null;
            try {
                if (!aXYSYCVY(obj)) {
                    return true;
                }
            } catch (IOException unused) {
                Log.isLoggable("SourceGenerator", 3);
            }
        }
        if (this.zYD7SXW6 != null && this.zYD7SXW6.eszJ2B0a()) {
            return true;
        }
        this.zYD7SXW6 = null;
        this.fdmP9GD = null;
        boolean z10 = false;
        while (!z10 && eLbhX59K()) {
            List listDUI84 = this.njNibPNp.dUI84();
            int i10 = this.gmzPK;
            this.gmzPK = i10 + 1;
            this.fdmP9GD = (com.bumptech.glide.load.model.AAnYcst.MY3jR) listDUI84.get(i10);
            if (this.fdmP9GD != null && (this.njNibPNp.ivfTYNl().eLbhX59K(this.fdmP9GD.eLbhX59K.aXYSYCVY()) || this.njNibPNp.n84TFkA9(this.fdmP9GD.eLbhX59K.eszJ2B0a()))) {
                zPJpxWz(this.fdmP9GD);
                z10 = true;
            }
        }
        return z10;
    }

    public void ivfTYNl(com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR, Object obj) {
        JQAVH jqavhIvfTYNl = this.njNibPNp.ivfTYNl();
        if (obj != null && jqavhIvfTYNl.eLbhX59K(mY3jR.eLbhX59K.aXYSYCVY())) {
            this.xINpNt2d = obj;
            this.vo5p9AUA.rjljd6i();
        } else {
            XbU7b.MY3jR mY3jR2 = this.vo5p9AUA;
            wtq3v5k.XbU7b xbU7b = mY3jR.eszJ2B0a;
            com.bumptech.glide.load.data.LNd998w lNd998w = mY3jR.eLbhX59K;
            mY3jR2.oZ7qYn(xbU7b, obj, lNd998w, lNd998w.aXYSYCVY(), this.vskcqLTQ);
        }
    }

    @Override // d14g6x.XbU7b.MY3jR
    public void oZ7qYn(wtq3v5k.XbU7b xbU7b, Object obj, com.bumptech.glide.load.data.LNd998w lNd998w, wtq3v5k.MY3jR mY3jR, wtq3v5k.XbU7b xbU7b2) {
        this.vo5p9AUA.oZ7qYn(xbU7b, obj, lNd998w, this.fdmP9GD.eLbhX59K.aXYSYCVY(), xbU7b);
    }

    public void osx7Pl0E(com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR, Exception exc) {
        XbU7b.MY3jR mY3jR2 = this.vo5p9AUA;
        LNd998w lNd998w = this.vskcqLTQ;
        com.bumptech.glide.load.data.LNd998w lNd998w2 = mY3jR.eLbhX59K;
        mY3jR2.dUI84(lNd998w, exc, lNd998w2, lNd998w2.aXYSYCVY());
    }

    @Override // d14g6x.XbU7b.MY3jR
    public void rjljd6i() {
        throw new UnsupportedOperationException();
    }

    public boolean zDWsfFRp(com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR) {
        com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR2 = this.fdmP9GD;
        return mY3jR2 != null && mY3jR2 == mY3jR;
    }

    public final void zPJpxWz(com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR) {
        this.fdmP9GD.eLbhX59K.eLbhX59K(this.njNibPNp.q1ORKN(), new MY3jR(mY3jR));
    }
}
