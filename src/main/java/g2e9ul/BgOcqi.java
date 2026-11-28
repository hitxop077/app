package g2e9ul;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class BgOcqi extends com.google.android.gms.internal.identity.W7Cnq5 implements FsJiNjAN {
    public BgOcqi() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static FsJiNjAN ouycaSm(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof FsJiNjAN ? (FsJiNjAN) iInterfaceQueryLocalInterface : new CWlPQz9u(iBinder);
    }

    @Override // com.google.android.gms.internal.identity.W7Cnq5
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            LocationResult locationResult = (LocationResult) com.google.android.gms.internal.identity.AXWzg4r.eszJ2B0a(parcel, LocationResult.CREATOR);
            com.google.android.gms.internal.identity.AXWzg4r.zDWsfFRp(parcel);
            pRC4y(locationResult);
        } else if (i10 == 2) {
            LocationAvailability locationAvailability = (LocationAvailability) com.google.android.gms.internal.identity.AXWzg4r.eszJ2B0a(parcel, LocationAvailability.CREATOR);
            com.google.android.gms.internal.identity.AXWzg4r.zDWsfFRp(parcel);
            ydGaB1bU(locationAvailability);
        } else {
            if (i10 != 3) {
                return false;
            }
            zDWsfFRp();
        }
        return true;
    }
}
