package dklu2j7;

import android.os.Parcel;
import android.view.Surface;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class H8UuVVi extends W7Cnq5 implements LksRT6 {
    public H8UuVVi() {
        super("com.google.android.gms.cast.remote_display.ICastRemoteDisplayCallbacks");
    }

    @Override // dklu2j7.W7Cnq5
    public final boolean m8rcW6(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            cNOKsX(parcel.readInt(), parcel.readInt(), (Surface) JmXmcSi.eszJ2B0a(parcel, Surface.CREATOR));
        } else if (i10 == 2) {
            rtsRj(parcel.readInt());
        } else if (i10 == 3) {
            zDWsfFRp();
        } else if (i10 == 4) {
            eszJ2B0a();
        } else {
            if (i10 != 5) {
                return false;
            }
            qLLw0g(JmXmcSi.ivfTYNl(parcel));
        }
        parcel2.writeNoException();
        return true;
    }
}
