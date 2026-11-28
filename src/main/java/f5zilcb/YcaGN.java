package f5zilcb;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.GetServiceRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class YcaGN implements HicDZW {
    public final IBinder njNibPNp;

    public YcaGN(IBinder iBinder) {
        this.njNibPNp = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.njNibPNp;
    }

    @Override // f5zilcb.HicDZW
    public final void eGN7m5(GU39Hcg gU39Hcg, GetServiceRequest getServiceRequest) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(gU39Hcg != null ? gU39Hcg.asBinder() : null);
            if (getServiceRequest != null) {
                parcelObtain.writeInt(1);
                D4KLUvX.eszJ2B0a(getServiceRequest, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.njNibPNp.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
