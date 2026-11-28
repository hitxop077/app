package dklu2j7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements IInterface {
    public final IBinder njNibPNp;
    public final String vo5p9AUA;

    public MY3jR(IBinder iBinder, String str) {
        this.njNibPNp = iBinder;
        this.vo5p9AUA = str;
    }

    public final void ahxwvx7(int i10, Parcel parcel) {
        try {
            this.njNibPNp.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.njNibPNp;
    }

    public final void jcL6PiUV(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.njNibPNp.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    public final Parcel m8rcW6() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.vo5p9AUA);
        return parcelObtain;
    }

    public final Parcel ouycaSm(int i10, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.njNibPNp.transact(i10, parcel, parcelObtain, 0);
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
