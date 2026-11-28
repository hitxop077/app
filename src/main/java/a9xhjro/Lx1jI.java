package a9xhjro;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI extends GU39Hcg implements Bv3FS {
    public static Bv3FS ouycaSm(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.appupdate.protocol.IAppUpdateService");
        return iInterfaceQueryLocalInterface instanceof Bv3FS ? (Bv3FS) iInterfaceQueryLocalInterface : new JQAVH(iBinder);
    }
}
