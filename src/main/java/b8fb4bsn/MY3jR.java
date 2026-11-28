package b8fb4bsn;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR implements IInterface {
    public final IBinder njNibPNp;
    public final String vo5p9AUA = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    public MY3jR(IBinder iBinder, String str) {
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
            this.njNibPNp.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
