package pswdyn;

import android.graphics.drawable.Drawable;
import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PGzD6265 implements wtq3v5k.Lx1jI {
    public final hw7y7j.LNd998w aXYSYCVY;
    public final soch7u.VVpVRy eszJ2B0a;

    public PGzD6265(soch7u.VVpVRy vVpVRy, hw7y7j.LNd998w lNd998w) {
        this.eszJ2B0a = vVpVRy;
        this.aXYSYCVY = lNd998w;
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public d14g6x.Jg4Z0Io9 aXYSYCVY(Uri uri, int i10, int i11, wtq3v5k.HicDZW hicDZW) {
        d14g6x.Jg4Z0Io9 jg4Z0Io9AXYSYCVY = this.eszJ2B0a.aXYSYCVY(uri, i10, i11, hicDZW);
        if (jg4Z0Io9AXYSYCVY == null) {
            return null;
        }
        return NUIvmoc.eszJ2B0a(this.aXYSYCVY, (Drawable) jg4Z0Io9AXYSYCVY.get(), i10, i11);
    }

    @Override // wtq3v5k.Lx1jI
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(Uri uri, wtq3v5k.HicDZW hicDZW) {
        return "android.resource".equals(uri.getScheme());
    }
}
