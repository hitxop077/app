package p021ai.protectt.app.security;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class O3Ed implements AObltwY7 {
    public final IBinder ihueSqAL;

    public O3Ed(IBinder iBinder) {
        this.ihueSqAL = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ihueSqAL;
    }

    @Override // p021ai.protectt.app.security.AObltwY7
    public final boolean isMagiskPresent() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("ai.protectt.app.security.IIsolatedService");
            this.ihueSqAL.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
