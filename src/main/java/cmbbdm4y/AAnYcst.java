package cmbbdm4y;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import kotlin.text.Typography;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AAnYcst extends IInterface {
    public static final String uYRSwDm = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportService".replace(Typography.dollar, '.');

    void sgXstV(cmbbdm4y.MY3jR mY3jR);

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR extends Binder implements AAnYcst {
        public MY3jR() {
            attachInterface(this, AAnYcst.uYRSwDm);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
            String str = AAnYcst.uYRSwDm;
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
            sgXstV(cmbbdm4y.MY3jR.AbstractBinderC0789MY3jR.m8rcW6(parcel.readStrongBinder()));
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
