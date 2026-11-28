package r6cky;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.zzo;
import com.google.android.gms.auth.api.accounttransfer.zzs;
import com.google.android.gms.auth.api.accounttransfer.zzu;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        HashSet hashSet = new HashSet();
        int i10 = 0;
        ArrayList arrayList = null;
        zzs zzsVar = null;
        int i11 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                int iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                hashSet.add(1);
                i11 = iZ3luKc;
            } else if (iSMxPLer == 2) {
                ArrayList arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, zzu.CREATOR);
                hashSet.add(2);
                arrayList = arrayListN84TFkA9;
            } else if (iSMxPLer == 3) {
                int iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                hashSet.add(3);
                i10 = iZ3luKc2;
            } else if (iSMxPLer != 4) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                zzs zzsVar2 = (zzs) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzs.CREATOR);
                hashSet.add(4);
                zzsVar = zzsVar2;
            }
        }
        if (parcel.dataPosition() == iANB31q) {
            return new zzo(hashSet, i11, arrayList, i10, zzsVar);
        }
        throw new yp21t1.MY3jR.C2365MY3jR("Overread allowed size end=" + iANB31q, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzo[i10];
    }
}
