package g2e9ul;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class QLaNltKD extends com.google.android.gms.internal.identity.W7Cnq5 implements YcaGN {
    public static YcaGN ouycaSm(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.IDeviceOrientationListener");
        return iInterfaceQueryLocalInterface instanceof YcaGN ? (YcaGN) iInterfaceQueryLocalInterface : new O0DWnU(iBinder);
    }
}
