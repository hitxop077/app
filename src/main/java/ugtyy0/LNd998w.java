package ugtyy0;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.places.internal.zzal;
import com.google.android.gms.location.places.internal.zzan;
import com.google.android.gms.location.places.internal.zzao;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        ArrayList arrayListN84TFkA9 = null;
        ArrayList arrayListN84TFkA10 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzao.CREATOR);
            } else if (iSMxPLer != 2) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                arrayListN84TFkA10 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzan.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzal(arrayListN84TFkA9, arrayListN84TFkA10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzal[i10];
    }
}
