package r6cky;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.zzu;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int i10;
        int iGA0EO;
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        HashSet hashSet = new HashSet();
        int iZ3luKc = 0;
        zzw zzwVar = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        loop0: while (true) {
            i10 = iZ3luKc;
            while (true) {
                if (parcel.dataPosition() >= iANB31q) {
                    break loop0;
                }
                iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
                int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
                if (iSMxPLer != 1) {
                    if (iSMxPLer == 2) {
                        zzw zzwVar2 = (zzw) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, zzw.CREATOR);
                        hashSet.add(2);
                        zzwVar = zzwVar2;
                    } else if (iSMxPLer == 3) {
                        String strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        hashSet.add(3);
                        str = strRJCQt16;
                    } else if (iSMxPLer == 4) {
                        String strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        hashSet.add(4);
                        str2 = strRJCQt17;
                    } else if (iSMxPLer != 5) {
                        yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    } else {
                        String strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                        hashSet.add(5);
                        str3 = strRJCQt18;
                    }
                }
            }
            iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            hashSet.add(1);
        }
        if (parcel.dataPosition() == iANB31q) {
            return new zzu(hashSet, i10, zzwVar, str, str2, str3);
        }
        throw new yp21t1.MY3jR.C2365MY3jR("Overread allowed size end=" + iANB31q, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzu[i10];
    }
}
