package f5zilcb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.internal.zax;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd extends ir9vwy.MY3jR implements IInterface {
    public ZKBAd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ISignInButtonCreator");
    }

    public final i19vi2zz.AAnYcst mnnFu(i19vi2zz.AAnYcst aAnYcst, zax zaxVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, aAnYcst);
        ir9vwy.RFQ3AA8.eLbhX59K(parcelM8rcW6, zaxVar);
        Parcel parcelOuycaSm = ouycaSm(2, parcelM8rcW6);
        i19vi2zz.AAnYcst aAnYcstOuycaSm = i19vi2zz.AAnYcst.MY3jR.ouycaSm(parcelOuycaSm.readStrongBinder());
        parcelOuycaSm.recycle();
        return aAnYcstOuycaSm;
    }
}
