package bcbyb2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzbh;
import com.google.android.gms.measurement.internal.zzok;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XbU7b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        zzok zzokVar = null;
        String strRJCQt18 = null;
        zzbh zzbhVar = null;
        zzbh zzbhVar2 = null;
        zzbh zzbhVar3 = null;
        long jD3penA = 0;
        long jD3penA2 = 0;
        long jD3penA3 = 0;
        boolean zC1pvtY = false;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 4:
                    zzokVar = (zzok) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzok.CREATOR);
                    break;
                case 5:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 6:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 7:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 8:
                    zzbhVar = (zzbh) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzbh.CREATOR);
                    break;
                case 9:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 10:
                    zzbhVar2 = (zzbh) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzbh.CREATOR);
                    break;
                case 11:
                    jD3penA3 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 12:
                    zzbhVar3 = (zzbh) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzbh.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzaf(strRJCQt16, strRJCQt17, zzokVar, jD3penA, zC1pvtY, strRJCQt18, zzbhVar, jD3penA2, zzbhVar2, jD3penA3, zzbhVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzaf[i10];
    }
}
