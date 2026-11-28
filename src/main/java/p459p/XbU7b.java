package p459p;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.zzb;
import com.google.firebase.appindexing.internal.zzc;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        String strRJCQt19 = null;
        zzb zzbVar = null;
        String strRJCQt110 = null;
        Bundle bundleOsx7Pl0E = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            switch (MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 2:
                    strRJCQt17 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt18 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt19 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    zzbVar = (zzb) MY3jR.mTWLV(parcel, iGA0EO, zzb.CREATOR);
                    break;
                case 6:
                    strRJCQt110 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 7:
                    bundleOsx7Pl0E = MY3jR.osx7Pl0E(parcel, iGA0EO);
                    break;
                default:
                    MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzc(strRJCQt16, strRJCQt17, strRJCQt18, strRJCQt19, zzbVar, strRJCQt110, bundleOsx7Pl0E);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new zzc[i10];
    }
}
