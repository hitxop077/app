package ljojwqbf;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS extends HicDZW implements VVpVRy {
    public Bv3FS() {
        super("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
    }

    @Override // ljojwqbf.HicDZW
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) JQAVH.eszJ2B0a(parcel, Status.CREATOR);
        JQAVH.aXYSYCVY(parcel);
        uTIfLNK0(status);
        return true;
    }
}
