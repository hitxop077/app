package d14g6x;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XR9Xco implements XbU7b, com.bumptech.glide.load.data.LNd998w.MY3jR {
    public File dNE3s;
    public List fdmP9GD;
    public int gmzPK;
    public H8UuVVi i2VlO;
    public final XbU7b.MY3jR njNibPNp;
    public volatile com.bumptech.glide.load.model.AAnYcst.MY3jR pz7TsV;
    public final W7Cnq5 vo5p9AUA;
    public int vskcqLTQ;
    public wtq3v5k.XbU7b xINpNt2d;
    public int zYD7SXW6 = -1;

    public XR9Xco(W7Cnq5 w7Cnq5, XbU7b.MY3jR mY3jR) {
        this.vo5p9AUA = w7Cnq5;
        this.njNibPNp = mY3jR;
    }

    private boolean aXYSYCVY() {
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
        ujcld.AAnYcst.eszJ2B0a("ResourceCacheGenerator.startNext");
        try {
            List listELbhX59K = this.vo5p9AUA.eLbhX59K();
            boolean z10 = false;
            if (listELbhX59K.isEmpty()) {
                ujcld.AAnYcst.ivfTYNl();
                return false;
            }
            List listUTIfLNK0 = this.vo5p9AUA.uTIfLNK0();
            if (listUTIfLNK0.isEmpty()) {
                if (File.class.equals(this.vo5p9AUA.jAM6dcNA())) {
                    ujcld.AAnYcst.ivfTYNl();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.vo5p9AUA.rjljd6i() + " to " + this.vo5p9AUA.jAM6dcNA());
            }
            while (true) {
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
                if (i11 >= listUTIfLNK0.size()) {
                    int i12 = this.gmzPK + 1;
                    this.gmzPK = i12;
                    if (i12 >= listELbhX59K.size()) {
                        ujcld.AAnYcst.ivfTYNl();
                        return false;
                    }
                    this.zYD7SXW6 = 0;
                }
                wtq3v5k.XbU7b xbU7b = (wtq3v5k.XbU7b) listELbhX59K.get(this.gmzPK);
                Class cls = (Class) listUTIfLNK0.get(this.zYD7SXW6);
                this.i2VlO = new H8UuVVi(this.vo5p9AUA.aXYSYCVY(), xbU7b, this.vo5p9AUA.mTWLV(), this.vo5p9AUA.oyaOvpOs(), this.vo5p9AUA.osx7Pl0E(), this.vo5p9AUA.rtsRj(cls), cls, this.vo5p9AUA.qLLw0g());
                File fileAXYSYCVY = this.vo5p9AUA.zDWsfFRp().aXYSYCVY(this.i2VlO);
                this.dNE3s = fileAXYSYCVY;
                if (fileAXYSYCVY != null) {
                    this.xINpNt2d = xbU7b;
                    this.fdmP9GD = this.vo5p9AUA.zPJpxWz(fileAXYSYCVY);
                    this.vskcqLTQ = 0;
                }
            }
        } catch (Throwable th2) {
            ujcld.AAnYcst.ivfTYNl();
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
    public void ivfTYNl(Exception exc) {
        this.njNibPNp.dUI84(this.i2VlO, exc, this.pz7TsV.eLbhX59K, wtq3v5k.MY3jR.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.data.LNd998w.MY3jR
    public void zDWsfFRp(Object obj) {
        this.njNibPNp.oZ7qYn(this.xINpNt2d, obj, this.pz7TsV.eLbhX59K, wtq3v5k.MY3jR.RESOURCE_DISK_CACHE, this.i2VlO);
    }
}
