package pdtz1zs;

import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.cast.CastRemoteDisplayLocalService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends androidx.mediarouter.media.W7Cnq5.AAnYcst {
    public final /* synthetic */ CastRemoteDisplayLocalService eszJ2B0a;

    public Bv3FS(CastRemoteDisplayLocalService castRemoteDisplayLocalService) {
        this.eszJ2B0a = castRemoteDisplayLocalService;
    }

    @Override // androidx.mediarouter.media.W7Cnq5.AAnYcst
    public final void qLLw0g(androidx.mediarouter.media.W7Cnq5 w7Cnq5, androidx.mediarouter.media.W7Cnq5.HicDZW hicDZW) {
        this.eszJ2B0a.zPJpxWz("onRouteUnselected");
        if (this.eszJ2B0a.zYD7SXW6 == null) {
            this.eszJ2B0a.zPJpxWz("onRouteUnselected, no device was selected");
            return;
        }
        CastDevice castDeviceEgsKh = CastDevice.egsKh(hicDZW.rjljd6i());
        if (castDeviceEgsKh == null || !castDeviceEgsKh.qLLw0g().equals(this.eszJ2B0a.zYD7SXW6.qLLw0g())) {
            this.eszJ2B0a.zPJpxWz("onRouteUnselected, device does not match");
        } else {
            CastRemoteDisplayLocalService.aXYSYCVY();
        }
    }
}
