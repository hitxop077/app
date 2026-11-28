package r6cky;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.auth.api.accounttransfer.zzw;
import java.util.HashSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        HashSet hashSet = new HashSet();
        int i10 = 0;
        String str = null;
        byte[] bArr = null;
        PendingIntent pendingIntent = null;
        DeviceMetaData deviceMetaData = null;
        int i11 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    int iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    hashSet.add(1);
                    i11 = iZ3luKc;
                    break;
                case 2:
                    String strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    hashSet.add(2);
                    str = strRJCQt16;
                    break;
                case 3:
                    int iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    hashSet.add(3);
                    i10 = iZ3luKc2;
                    break;
                case 4:
                    byte[] bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    hashSet.add(4);
                    bArr = bArrDUI84;
                    break;
                case 5:
                    PendingIntent pendingIntent2 = (PendingIntent) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, PendingIntent.CREATOR);
                    hashSet.add(5);
                    pendingIntent = pendingIntent2;
                    break;
                case 6:
                    DeviceMetaData deviceMetaData2 = (DeviceMetaData) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, DeviceMetaData.CREATOR);
                    hashSet.add(6);
                    deviceMetaData = deviceMetaData2;
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        if (parcel.dataPosition() == iANB31q) {
            return new zzw(hashSet, i11, str, i10, bArr, pendingIntent, deviceMetaData);
        }
        throw new yp21t1.MY3jR.C2365MY3jR("Overread allowed size end=" + iANB31q, parcel);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzw[i10];
    }
}
