package qizah8z;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 extends N1vNRFSd implements LNd998w {
    public static LNd998w m8rcW6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ITileProviderDelegate");
        return iInterfaceQueryLocalInterface instanceof LNd998w ? (LNd998w) iInterfaceQueryLocalInterface : new AAnYcst(iBinder);
    }
}
