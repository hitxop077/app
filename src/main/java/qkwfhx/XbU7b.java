package qkwfhx;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.signin.internal.zai;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b extends ir9vwy.MY3jR implements IInterface {
    public XbU7b(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void aJzbOa5L(zai zaiVar, N1vNRFSd n1vNRFSd) {
        Parcel parcelM8rcW6 = m8rcW6();
        ir9vwy.RFQ3AA8.eLbhX59K(parcelM8rcW6, zaiVar);
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, n1vNRFSd);
        jcL6PiUV(12, parcelM8rcW6);
    }

    public final void mbqfW(com.google.android.gms.common.internal.AAnYcst aAnYcst, int i10, boolean z10) {
        Parcel parcelM8rcW6 = m8rcW6();
        ir9vwy.RFQ3AA8.zDWsfFRp(parcelM8rcW6, aAnYcst);
        parcelM8rcW6.writeInt(i10);
        parcelM8rcW6.writeInt(z10 ? 1 : 0);
        jcL6PiUV(9, parcelM8rcW6);
    }

    public final void mnnFu(int i10) {
        Parcel parcelM8rcW6 = m8rcW6();
        parcelM8rcW6.writeInt(i10);
        jcL6PiUV(7, parcelM8rcW6);
    }
}
