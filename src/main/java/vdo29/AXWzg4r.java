package vdo29;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AXWzg4r extends t1e0723.MY3jR implements IInterface {
    public AXWzg4r(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void ahxwvx7(O5Z56VT6 o5z56vt6, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelM8rcW6 = m8rcW6();
        t1e0723.SFMiYa.zDWsfFRp(parcelM8rcW6, o5z56vt6);
        t1e0723.SFMiYa.eLbhX59K(parcelM8rcW6, googleSignInOptions);
        ouycaSm(102, parcelM8rcW6);
    }

    public final void jcL6PiUV(O5Z56VT6 o5z56vt6, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelM8rcW6 = m8rcW6();
        t1e0723.SFMiYa.zDWsfFRp(parcelM8rcW6, o5z56vt6);
        t1e0723.SFMiYa.eLbhX59K(parcelM8rcW6, googleSignInOptions);
        ouycaSm(103, parcelM8rcW6);
    }
}
