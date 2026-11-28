package a9xhjro;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class VVpVRy extends GU39Hcg implements SFMiYa {
    public VVpVRy() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // a9xhjro.GU39Hcg
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            Bundle bundle = (Bundle) HicDZW.eszJ2B0a(parcel, Bundle.CREATOR);
            HicDZW.aXYSYCVY(parcel);
            yxejkub(bundle);
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        Bundle bundle2 = (Bundle) HicDZW.eszJ2B0a(parcel, Bundle.CREATOR);
        HicDZW.aXYSYCVY(parcel);
        rJCQt16(bundle2);
        return true;
    }
}
