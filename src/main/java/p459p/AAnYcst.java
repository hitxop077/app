package p459p;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import com.google.firebase.appindexing.internal.zzc;
import com.google.firebase.appindexing.internal.zzz;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        Thing[] thingArr = null;
        String[] strArrJAM6dcNA = null;
        String[] strArrJAM6dcNA2 = null;
        zzc zzcVar = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            switch (MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    thingArr = (Thing[]) MY3jR.oyaOvpOs(parcel, iGA0EO, Thing.CREATOR);
                    break;
                case 3:
                    strArrJAM6dcNA = MY3jR.jAM6dcNA(parcel, iGA0EO);
                    break;
                case 4:
                default:
                    MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
                case 5:
                    strArrJAM6dcNA2 = MY3jR.jAM6dcNA(parcel, iGA0EO);
                    break;
                case 6:
                    zzcVar = (zzc) MY3jR.mTWLV(parcel, iGA0EO, zzc.CREATOR);
                    break;
                case 7:
                    strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt17 = MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzz(iZ3luKc, thingArr, strArrJAM6dcNA, strArrJAM6dcNA2, zzcVar, strRJCQt16, strRJCQt17);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new zzz[i10];
    }
}
