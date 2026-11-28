package bcbyb2;

import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class NDCqtK {
    public long aXYSYCVY;
    public final an89d.XbU7b eszJ2B0a;

    public NDCqtK(an89d.XbU7b xbU7b) {
        f5zilcb.VVpVRy.uTIfLNK0(xbU7b);
        this.eszJ2B0a = xbU7b;
    }

    public final boolean aXYSYCVY(long j10) {
        return this.aXYSYCVY == 0 || this.eszJ2B0a.eszJ2B0a() - this.aXYSYCVY >= BonusExtensionDefaults.MILLIS_PER_HOUR;
    }

    public final void eLbhX59K() {
        this.aXYSYCVY = this.eszJ2B0a.eszJ2B0a();
    }

    public final void eszJ2B0a() {
        this.aXYSYCVY = 0L;
    }
}
