package p021ai.protectt.app.security;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class NVYHbAY extends Binder implements AObltwY7 {
    static final int TRANSACTION_isMagiskPresent = 1;

    public NVYHbAY() {
        attachInterface(this, "ai.protectt.app.security.IIsolatedService");
    }

    public static AObltwY7 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("ai.protectt.app.security.IIsolatedService");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof AObltwY7)) ? new O3Ed(iBinder) : (AObltwY7) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface("ai.protectt.app.security.IIsolatedService");
        }
        if (i10 == 1598968902) {
            parcel2.writeString("ai.protectt.app.security.IIsolatedService");
            return true;
        }
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        boolean zIsMagiskPresent = isMagiskPresent();
        parcel2.writeNoException();
        parcel2.writeInt(zIsMagiskPresent ? 1 : 0);
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
