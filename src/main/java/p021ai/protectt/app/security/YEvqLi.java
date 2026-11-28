package p021ai.protectt.app.security;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class YEvqLi implements Fo9J {
    public final IBinder ihueSqAL;

    public YEvqLi(IBinder iBinder) {
        this.ihueSqAL = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.ihueSqAL;
    }

    @Override // p021ai.protectt.app.security.Fo9J
    public final String getResult() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("ai.protectt.app.security.IDeviceStateService");
            this.ihueSqAL.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return parcelObtain2.readString();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
