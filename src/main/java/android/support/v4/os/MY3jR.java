package android.support.v4.os;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface MY3jR extends IInterface {
    public static final String eszJ2B0a = "android$support$v4$os$IResultReceiver".replace(Typography.dollar, '.');

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Object eLbhX59K(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void zDWsfFRp(Parcel parcel, Parcelable parcelable, int i10) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i10);
            }
        }
    }

    void akPTh9t(int i10, Bundle bundle);

    /* JADX INFO: renamed from: android.support.v4.os.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractBinderC0281MY3jR extends Binder implements MY3jR {

        /* JADX INFO: renamed from: android.support.v4.os.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static class C0282MY3jR implements MY3jR {
            public IBinder njNibPNp;

            public C0282MY3jR(IBinder iBinder) {
                this.njNibPNp = iBinder;
            }

            @Override // android.support.v4.os.MY3jR
            public void akPTh9t(int i10, Bundle bundle) {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(MY3jR.eszJ2B0a);
                    parcelObtain.writeInt(i10);
                    AAnYcst.zDWsfFRp(parcelObtain, bundle, 0);
                    this.njNibPNp.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.njNibPNp;
            }
        }

        public AbstractBinderC0281MY3jR() {
            attachInterface(this, MY3jR.eszJ2B0a);
        }

        public static MY3jR m8rcW6(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(MY3jR.eszJ2B0a);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof MY3jR)) ? new C0282MY3jR(iBinder) : (MY3jR) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = MY3jR.eszJ2B0a;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            akPTh9t(parcel.readInt(), (Bundle) AAnYcst.eLbhX59K(parcel, Bundle.CREATOR));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
