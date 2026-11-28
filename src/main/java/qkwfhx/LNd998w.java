package qkwfhx;

import android.os.Parcel;
import com.google.android.gms.signin.internal.zak;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w extends ir9vwy.AAnYcst implements N1vNRFSd {
    public LNd998w() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // ir9vwy.AAnYcst
    public final boolean ouycaSm(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case 3:
                ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
                break;
            case 4:
                ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
                break;
            case 7:
                ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
                break;
            case 8:
                zak zakVar = (zak) ir9vwy.RFQ3AA8.eszJ2B0a(parcel, zak.CREATOR);
                ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
                k85yoboL(zakVar);
                break;
            case 9:
                ir9vwy.RFQ3AA8.aXYSYCVY(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
