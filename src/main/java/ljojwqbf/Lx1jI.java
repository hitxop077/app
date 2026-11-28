package ljojwqbf;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends MY3jR implements IInterface {
    public Lx1jI(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    public final void ahxwvx7(String str, VVpVRy vVpVRy) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeString(str);
        JQAVH.eLbhX59K(parcelM8rcW6, vVpVRy);
        ouycaSm(2, parcelM8rcW6);
    }

    public final void jcL6PiUV(VVpVRy vVpVRy) {
        Parcel parcelM8rcW6 = m8rcW6();
        JQAVH.eLbhX59K(parcelM8rcW6, vVpVRy);
        ouycaSm(1, parcelM8rcW6);
    }
}
