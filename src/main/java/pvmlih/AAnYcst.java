package pvmlih;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface AAnYcst extends IInterface {
    public static final String ytuWpJ = "android$support$customtabs$trusted$ITrustedWebActivityService".replace(Typography.dollar, '.');

    Bundle aaT6EaG(Bundle bundle);

    Bundle bzHsCEa(Bundle bundle);

    int dQccS3();

    void hOufK(Bundle bundle);

    Bundle nCkWf(String str, Bundle bundle, IBinder iBinder);

    int osx7Pl0E();

    Bundle ueK9oLv();

    Bundle xtDvlagA();

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements AAnYcst {
        public MY3jR() {
            attachInterface(this, AAnYcst.ytuWpJ);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = AAnYcst.ytuWpJ;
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
            switch (i10) {
                case 2:
                    Bundle bundleBzHsCEa = bzHsCEa((Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(bundleBzHsCEa, 1);
                    return true;
                case 3:
                    hOufK((Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int iDQccS3 = dQccS3();
                    parcel2.writeNoException();
                    parcel2.writeInt(iDQccS3);
                    return true;
                case 5:
                    Bundle bundleUeK9oLv = ueK9oLv();
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(bundleUeK9oLv, 1);
                    return true;
                case 6:
                    Bundle bundleAaT6EaG = aaT6EaG((Bundle) parcel.readTypedObject(Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(bundleAaT6EaG, 1);
                    return true;
                case 7:
                    Bundle bundleXtDvlagA = xtDvlagA();
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(bundleXtDvlagA, 1);
                    return true;
                case 8:
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
                case 9:
                    Bundle bundleNCkWf = nCkWf(parcel.readString(), (Bundle) parcel.readTypedObject(Bundle.CREATOR), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(bundleNCkWf, 1);
                    return true;
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
