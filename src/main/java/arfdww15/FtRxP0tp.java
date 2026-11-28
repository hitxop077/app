package arfdww15;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class FtRxP0tp implements IInterface {
    public final IBinder njNibPNp;
    public final String vo5p9AUA = "com.google.android.play.core.splitinstall.protocol.ISplitInstallService";

    public FtRxP0tp(IBinder iBinder, String str) {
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

    public final void ouycaSm(int i10, Parcel parcel) {
        try {
            this.njNibPNp.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
