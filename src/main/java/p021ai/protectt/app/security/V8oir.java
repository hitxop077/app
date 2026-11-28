package p021ai.protectt.app.security;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class V8oir extends Binder implements Fo9J {
    static final int TRANSACTION_getResult = 1;

    public V8oir() {
        attachInterface(this, "ai.protectt.app.security.IDeviceStateService");
    }

    public static Fo9J asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("ai.protectt.app.security.IDeviceStateService");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof Fo9J)) ? new YEvqLi(iBinder) : (Fo9J) iInterfaceQueryLocalInterface;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 >= 1 && i10 <= 16777215) {
            parcel.enforceInterface("ai.protectt.app.security.IDeviceStateService");
        }
        if (i10 == 1598968902) {
            parcel2.writeString("ai.protectt.app.security.IDeviceStateService");
            return true;
        }
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        String result = getResult();
        parcel2.writeNoException();
        parcel2.writeString(result);
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
