package arfdww15;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class UvR31Td extends PNhZ1c implements O0DWnU {
    public static O0DWnU ouycaSm(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.splitinstall.protocol.ISplitInstallService");
        return iInterfaceQueryLocalInterface instanceof O0DWnU ? (O0DWnU) iInterfaceQueryLocalInterface : new QChIE25g(iBinder);
    }
}
