package p459p;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.icing.MY3jR;
import com.google.android.gms.internal.icing.Qq2TyU2J;
import com.google.firebase.appindexing.internal.zzg;
import com.google.firebase.appindexing.internal.zzz;
import jcwfs78.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco extends MY3jR implements IInterface {
    public XR9Xco(IBinder iBinder) {
        super(iBinder, "com.google.firebase.appindexing.internal.IAppIndexingService");
    }

    public final zzg ahxwvx7(W7Cnq5 w7Cnq5, zzz zzzVar) {
        Parcel parcelM8rcW6 = m8rcW6();
        Qq2TyU2J.eLbhX59K(parcelM8rcW6, w7Cnq5);
        Qq2TyU2J.aXYSYCVY(parcelM8rcW6, zzzVar);
        Parcel parcelOuycaSm = ouycaSm(8, parcelM8rcW6);
        zzg zzgVar = (zzg) Qq2TyU2J.eszJ2B0a(parcelOuycaSm, zzg.CREATOR);
        parcelOuycaSm.recycle();
        return zzgVar;
    }
}
