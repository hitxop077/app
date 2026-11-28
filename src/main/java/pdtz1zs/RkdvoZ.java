package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaLoadRequestData;
import com.google.android.gms.cast.MediaQueueData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RkdvoZ implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        MediaInfo mediaInfo = null;
        MediaQueueData mediaQueueData = null;
        Boolean boolEImdmIyv = null;
        long[] jArrUTIfLNK0 = null;
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        String strRJCQt18 = null;
        String strRJCQt19 = null;
        String strRJCQt110 = null;
        long jD3penA = 0;
        long jD3penA2 = 0;
        double dETQUrp = 0.0d;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    mediaInfo = (MediaInfo) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaInfo.CREATOR);
                    break;
                case 3:
                    mediaQueueData = (MediaQueueData) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaQueueData.CREATOR);
                    break;
                case 4:
                    boolEImdmIyv = yp21t1.MY3jR.eImdmIyv(parcel, iGA0EO);
                    break;
                case 5:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 6:
                    dETQUrp = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 7:
                    jArrUTIfLNK0 = yp21t1.MY3jR.uTIfLNK0(parcel, iGA0EO);
                    break;
                case 8:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 9:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 10:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 11:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 12:
                    strRJCQt110 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 13:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new MediaLoadRequestData(mediaInfo, mediaQueueData, boolEImdmIyv, jD3penA, dETQUrp, jArrUTIfLNK0, strRJCQt16, strRJCQt17, strRJCQt18, strRJCQt19, strRJCQt110, jD3penA2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaLoadRequestData[i10];
    }
}
