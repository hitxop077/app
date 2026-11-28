package uqx8msff;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public interface MY3jR extends IInterface {

    /* JADX INFO: renamed from: uqx8msff.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractBinderC2287MY3jR extends Binder implements MY3jR {

        /* JADX INFO: renamed from: uqx8msff.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C2288MY3jR implements MY3jR {
            public static MY3jR vo5p9AUA;
            public IBinder njNibPNp;

            public C2288MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }

            @Override // uqx8msff.MY3jR
            public int hFmLjv(Bundle bundle) {
                int iHFmLjv;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.facebook.ppml.receiver.IReceiverService");
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (this.njNibPNp.transact(1, parcelObtain, parcelObtain2, 0) || AbstractBinderC2287MY3jR.ouycaSm() == null) {
                        parcelObtain2.readException();
                        iHFmLjv = parcelObtain2.readInt();
                    } else {
                        iHFmLjv = AbstractBinderC2287MY3jR.ouycaSm().hFmLjv(bundle);
                    }
                    return iHFmLjv;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        public static MY3jR m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.facebook.ppml.receiver.IReceiverService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof MY3jR)) ? new C2288MY3jR(iBinder) : (MY3jR) iInterfaceQueryLocalInterface;
        }

        public static MY3jR ouycaSm() {
            return C2288MY3jR.vo5p9AUA;
        }
    }

    int hFmLjv(Bundle bundle);
}
