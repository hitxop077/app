package f5zilcb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AjKBk extends com.google.android.gms.internal.common.SFMiYa implements Wg91SLQ {
    public AjKBk() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static Wg91SLQ ouycaSm(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof Wg91SLQ ? (Wg91SLQ) iInterfaceQueryLocalInterface : new BcXKTU(iBinder);
    }

    @Override // com.google.android.gms.internal.common.SFMiYa
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            i19vi2zz.AAnYcst aAnYcstAXYSYCVY = aXYSYCVY();
            parcel2.writeNoException();
            com.google.android.gms.internal.common.U080F.zDWsfFRp(parcel2, aAnYcstAXYSYCVY);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iELbhX59K = eLbhX59K();
            parcel2.writeNoException();
            parcel2.writeInt(iELbhX59K);
        }
        return true;
    }
}
