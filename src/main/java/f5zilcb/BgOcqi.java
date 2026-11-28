package f5zilcb;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BgOcqi extends com.google.android.gms.internal.common.SFMiYa implements FsJiNjAN {
    public static FsJiNjAN ouycaSm(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return iInterfaceQueryLocalInterface instanceof FsJiNjAN ? (FsJiNjAN) iInterfaceQueryLocalInterface : new CWlPQz9u(iBinder);
    }
}
