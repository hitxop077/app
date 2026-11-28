package mo6arccs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.ApplicationMetadata;
import com.google.android.gms.cast.internal.zzy;
import com.google.android.gms.cast.zzar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        double dETQUrp = 0.0d;
        double dETQUrp2 = 0.0d;
        boolean zC1pvtY = false;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        ApplicationMetadata applicationMetadata = null;
        zzar zzarVar = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    dETQUrp = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 3:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    applicationMetadata = (ApplicationMetadata) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, ApplicationMetadata.CREATOR);
                    break;
                case 6:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    zzarVar = (zzar) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzar.CREATOR);
                    break;
                case 8:
                    dETQUrp2 = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzy(dETQUrp, zC1pvtY, iZ3luKc, applicationMetadata, iZ3luKc2, zzarVar, dETQUrp2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzy[i10];
    }
}
