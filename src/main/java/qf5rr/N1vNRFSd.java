package qf5rr;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd extends AAnYcst implements XbU7b {
    public static XbU7b m8rcW6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterfaceQueryLocalInterface instanceof XbU7b ? (XbU7b) iInterfaceQueryLocalInterface : new LNd998w(iBinder);
    }
}
