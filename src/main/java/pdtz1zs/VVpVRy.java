package pdtz1zs;

import com.google.android.gms.cast.CastRemoteDisplayLocalService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VVpVRy implements Runnable {
    public final /* synthetic */ CastRemoteDisplayLocalService njNibPNp;

    public VVpVRy(CastRemoteDisplayLocalService castRemoteDisplayLocalService) {
        this.njNibPNp = castRemoteDisplayLocalService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CastRemoteDisplayLocalService castRemoteDisplayLocalService = this.njNibPNp;
        boolean z10 = castRemoteDisplayLocalService.i2VlO;
        StringBuilder sb2 = new StringBuilder(59);
        sb2.append("onCreate after delay. The local service been started: ");
        sb2.append(z10);
        castRemoteDisplayLocalService.zPJpxWz(sb2.toString());
        if (this.njNibPNp.i2VlO) {
            return;
        }
        CastRemoteDisplayLocalService.xnFvJEz.eLbhX59K("[Instance: %s] %s", this.njNibPNp, "The local service has not been been started, stopping it");
        this.njNibPNp.stopSelf();
    }
}
