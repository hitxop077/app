package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaQueueItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class ZKBAd implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        MediaInfo mediaInfo = null;
        long[] jArrUTIfLNK0 = null;
        String strRJCQt16 = null;
        int iZ3luKc = 0;
        boolean zC1pvtY = false;
        double dETQUrp = 0.0d;
        double dETQUrp2 = 0.0d;
        double dETQUrp3 = 0.0d;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    mediaInfo = (MediaInfo) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaInfo.CREATOR);
                    break;
                case 3:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 4:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 5:
                    dETQUrp = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 6:
                    dETQUrp2 = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 7:
                    dETQUrp3 = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 8:
                    jArrUTIfLNK0 = yp21t1.MY3jR.uTIfLNK0(parcel, iGA0EO);
                    break;
                case 9:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new MediaQueueItem(mediaInfo, iZ3luKc, zC1pvtY, dETQUrp, dETQUrp2, dETQUrp3, jArrUTIfLNK0, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaQueueItem[i10];
    }
}
