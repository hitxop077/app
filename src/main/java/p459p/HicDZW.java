package p459p;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.zzg;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            if (MY3jR.sMxPLer(iGA0EO) != 1) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                iZ3luKc = MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzg(iZ3luKc);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i10) {
        return new zzg[i10];
    }
}
