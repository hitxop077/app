package p459p;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.zzb;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        byte[] bArrDUI84 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            switch (MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    zC1pvtY = MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt17 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    bArrDUI84 = MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 6:
                    zC1pvtY2 = MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                default:
                    MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzb(iZ3luKc, zC1pvtY, strRJCQt16, strRJCQt17, bArrDUI84, zC1pvtY2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new zzb[i10];
    }
}
