package ia9oex;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR implements IInterface {
    public final IBinder njNibPNp;
    public final String vo5p9AUA = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    public MY3jR(IBinder iBinder) {
        this.njNibPNp = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.njNibPNp;
    }

    public final Parcel m8rcW6() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.vo5p9AUA);
        return parcelObtain;
    }

    public final Parcel ouycaSm(Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.njNibPNp.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }
}
