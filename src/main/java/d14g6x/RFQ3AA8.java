package d14g6x;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 implements XbU7b, com.bumptech.glide.load.data.LNd998w.MY3jR {
    public File dNE3s;
    public List fdmP9GD;
    public final XbU7b.MY3jR gmzPK;
    public final List njNibPNp;
    public volatile com.bumptech.glide.load.model.AAnYcst.MY3jR pz7TsV;
    public final W7Cnq5 vo5p9AUA;
    public int vskcqLTQ;
    public wtq3v5k.XbU7b xINpNt2d;
    public int zYD7SXW6;

    public RFQ3AA8(W7Cnq5 w7Cnq5, XbU7b.MY3jR mY3jR) {
        this(w7Cnq5.eLbhX59K(), w7Cnq5, mY3jR);
    }

    public final boolean aXYSYCVY() {
        return this.vskcqLTQ < this.fdmP9GD.size();
    }

    @Override // d14g6x.XbU7b
    public void cancel() {
        com.bumptech.glide.load.model.AAnYcst.MY3jR mY3jR = this.pz7TsV;
        if (mY3jR != null) {
            mY3jR.eLbhX59K.cancel();
        }
    }

    @Override // d14g6x.XbU7b
    public boolean eszJ2B0a() {
        ujcld.AAnYcst.eszJ2B0a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z10 = false;
                if (this.fdmP9GD != null && aXYSYCVY()) {
                    this.pz7TsV = null;
                    while (!z10 && aXYSYCVY()) {
                        List list = this.fdmP9GD;
                        int i10 = this.vskcqLTQ;
                        this.vskcqLTQ = i10 + 1;
                        this.pz7TsV = ((com.bumptech.glide.load.model.AAnYcst) list.get(i10)).eszJ2B0a(this.dNE3s, this.vo5p9AUA.oyaOvpOs(), this.vo5p9AUA.osx7Pl0E(), this.vo5p9AUA.qLLw0g());
                        if (this.pz7TsV != null && this.vo5p9AUA.n84TFkA9(this.pz7TsV.eLbhX59K.eszJ2B0a())) {
                            this.pz7TsV.eLbhX59K.eLbhX59K(this.vo5p9AUA.q1ORKN(), this);
                            z10 = true;
                        }
                    }
                    ujcld.AAnYcst.ivfTYNl();
                    return z10;
                }
                int i11 = this.zYD7SXW6 + 1;
                this.zYD7SXW6 = i11;
                if (i11 >= this.njNibPNp.size()) {
                    ujcld.AAnYcst.ivfTYNl();
                    return false;
                }
                wtq3v5k.XbU7b xbU7b = (wtq3v5k.XbU7b) this.njNibPNp.get(this.zYD7SXW6);
                File fileAXYSYCVY = this.vo5p9AUA.zDWsfFRp().aXYSYCVY(new LNd998w(xbU7b, this.vo5p9AUA.mTWLV()));
                this.dNE3s = fileAXYSYCVY;
                if (fileAXYSYCVY != null) {
                    this.xINpNt2d = xbU7b;
                    this.fdmP9GD = this.vo5p9AUA.zPJpxWz(fileAXYSYCVY);
                    this.vskcqLTQ = 0;
                }
            } catch (Throwable th2) {
                ujcld.AAnYcst.ivfTYNl();
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
    public void ivfTYNl(Exception exc) {
        this.gmzPK.dUI84(this.xINpNt2d, exc, this.pz7TsV.eLbhX59K, wtq3v5k.MY3jR.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
    public void zDWsfFRp(Object obj) {
        this.gmzPK.oZ7qYn(this.xINpNt2d, obj, this.pz7TsV.eLbhX59K, wtq3v5k.MY3jR.DATA_DISK_CACHE, this.xINpNt2d);
    }

    public RFQ3AA8(List list, W7Cnq5 w7Cnq5, XbU7b.MY3jR mY3jR) {
        this.zYD7SXW6 = -1;
        this.njNibPNp = list;
        this.vo5p9AUA = w7Cnq5;
        this.gmzPK = mY3jR;
    }
}
