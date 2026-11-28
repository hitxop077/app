package jcwfs78;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CadWAic extends EfnyevO {
    public final Lx1jI.MY3jR eLbhX59K;

    public CadWAic(Lx1jI.MY3jR mY3jR, a4dh7ol.HicDZW hicDZW) {
        super(4, hicDZW);
        this.eLbhX59K = mY3jR;
    }

    @Override // jcwfs78.Wg91SLQ
    public final Feature[] dUI84(KpPYc30 kpPYc30) {
        HUwff hUwff = (HUwff) kpPYc30.n84TFkA9().get(this.eLbhX59K);
        if (hUwff == null) {
            return null;
        }
        return hUwff.eszJ2B0a.eLbhX59K();
    }

    @Override // jcwfs78.EfnyevO
    public final void oZ7qYn(KpPYc30 kpPYc30) {
        HUwff hUwff = (HUwff) kpPYc30.n84TFkA9().remove(this.eLbhX59K);
        if (hUwff == null) {
            this.aXYSYCVY.ivfTYNl(Boolean.FALSE);
            return;
        }
        hUwff.aXYSYCVY.aXYSYCVY(kpPYc30.rtsRj(), this.aXYSYCVY);
        hUwff.eszJ2B0a.eszJ2B0a();
    }

    @Override // jcwfs78.Wg91SLQ
    public final boolean osx7Pl0E(KpPYc30 kpPYc30) {
        HUwff hUwff = (HUwff) kpPYc30.n84TFkA9().get(this.eLbhX59K);
        return hUwff != null && hUwff.eszJ2B0a.osx7Pl0E();
    }

    @Override // jcwfs78.MkXy0K3
    public final /* bridge */ /* synthetic */ void zDWsfFRp(IMpOqqn iMpOqqn, boolean z10) {
    }
}
