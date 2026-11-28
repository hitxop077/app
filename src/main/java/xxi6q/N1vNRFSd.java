package xxi6q;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface N1vNRFSd extends IInterface {
    public static final String rq4qoQ = "android$support$customtabs$IPostMessageService".replace(Typography.dollar, '.');

    void kwniG(AAnYcst aAnYcst, String str, Bundle bundle);

    void mdZSo(AAnYcst aAnYcst, Bundle bundle);

    int osx7Pl0E();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements N1vNRFSd {
        public MY3jR() {
            attachInterface(this, N1vNRFSd.rq4qoQ);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = N1vNRFSd.rq4qoQ;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 == 16777215) {
                parcel2.writeNoException();
                parcel2.writeInt(osx7Pl0E());
                return true;
            }
            if (i10 == 2) {
                mdZSo(AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                parcel2.writeNoException();
            } else {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                kwniG(AAnYcst.MY3jR.m8rcW6(parcel.readStrongBinder()), parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                parcel2.writeNoException();
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
