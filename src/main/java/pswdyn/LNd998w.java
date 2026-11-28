package pswdyn;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w implements d14g6x.Jg4Z0Io9, d14g6x.NUIvmoc {
    public final Bitmap njNibPNp;
    public final hw7y7j.LNd998w vo5p9AUA;

    public LNd998w(Bitmap bitmap, hw7y7j.LNd998w lNd998w) {
        this.njNibPNp = (Bitmap) wjvz9nzo.Lx1jI.ivfTYNl(bitmap, "Bitmap must not be null");
        this.vo5p9AUA = (hw7y7j.LNd998w) wjvz9nzo.Lx1jI.ivfTYNl(lNd998w, "BitmapPool must not be null");
    }

    public static LNd998w ivfTYNl(Bitmap bitmap, hw7y7j.LNd998w lNd998w) {
        if (bitmap == null) {
            return null;
        }
        return new LNd998w(bitmap, lNd998w);
    }

    @Override // d14g6x.Jg4Z0Io9
    public int aXYSYCVY() {
        return wjvz9nzo.Bv3FS.rjljd6i(this.njNibPNp);
    }

    @Override // d14g6x.Jg4Z0Io9
    public Class eLbhX59K() {
        return Bitmap.class;
    }

    @Override // d14g6x.Jg4Z0Io9
    public void eszJ2B0a() {
        this.vo5p9AUA.eLbhX59K(this.njNibPNp);
    }

    @Override // d14g6x.NUIvmoc
    public void initialize() {
        this.njNibPNp.prepareToDraw();
    }

    @Override // d14g6x.Jg4Z0Io9
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.njNibPNp;
    }
}
