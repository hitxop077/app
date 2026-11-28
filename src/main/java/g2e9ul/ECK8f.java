package g2e9ul;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ECK8f extends com.google.android.gms.internal.identity.W7Cnq5 implements ZTkvew3 {
    public ECK8f() {
        super("com.google.android.gms.location.ILocationListener");
    }

    public static ZTkvew3 ouycaSm(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        return iInterfaceQueryLocalInterface instanceof ZTkvew3 ? (ZTkvew3) iInterfaceQueryLocalInterface : new Kuh1mAB7(iBinder);
    }

    @Override // com.google.android.gms.internal.identity.W7Cnq5
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            Location location = (Location) com.google.android.gms.internal.identity.AXWzg4r.eszJ2B0a(parcel, Location.CREATOR);
            com.google.android.gms.internal.identity.AXWzg4r.zDWsfFRp(parcel);
            n84TFkA9(location);
        } else {
            if (i10 != 2) {
                return false;
            }
            eLbhX59K();
        }
        return true;
    }
}
