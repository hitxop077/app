package uchv3v;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.zzp;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        boolean zC1pvtY3 = false;
        boolean zC1pvtY4 = false;
        boolean zC1pvtY5 = false;
        String strRJCQt16 = null;
        IBinder iBinderFk0tr = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 2:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 3:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 4:
                    iBinderFk0tr = yp21t1.MY3jR.fk0tr(parcel, iGA0EO);
                    break;
                case 5:
                    zC1pvtY3 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 6:
                    zC1pvtY4 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 7:
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 8:
                    zC1pvtY5 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzp(strRJCQt16, zC1pvtY, zC1pvtY2, iBinderFk0tr, zC1pvtY3, zC1pvtY4, zC1pvtY5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzp[i10];
    }
}
