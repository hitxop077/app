package r6cky;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.zzs;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        ArrayList arrayListRtsRj = null;
        ArrayList arrayListRtsRj2 = null;
        ArrayList arrayListRtsRj3 = null;
        ArrayList arrayListRtsRj4 = null;
        ArrayList arrayListRtsRj5 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 2:
                    arrayListRtsRj = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 3:
                    arrayListRtsRj2 = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 4:
                    arrayListRtsRj3 = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 5:
                    arrayListRtsRj4 = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                case 6:
                    arrayListRtsRj5 = yp21t1.MY3jR.rtsRj(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzs(iZ3luKc, arrayListRtsRj, arrayListRtsRj2, arrayListRtsRj3, arrayListRtsRj4, arrayListRtsRj5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzs[i10];
    }
}
