package n6gcj6;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NUIvmoc extends dklu2j7.W7Cnq5 implements O5Z56VT6 {
    public static O5Z56VT6 ouycaSm(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
        return iInterfaceQueryLocalInterface instanceof O5Z56VT6 ? (O5Z56VT6) iInterfaceQueryLocalInterface : new Gyx10a(iBinder);
    }
}
