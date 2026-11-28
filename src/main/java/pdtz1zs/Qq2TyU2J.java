package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.AdBreakStatus;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaLiveSeekableRange;
import com.google.android.gms.cast.MediaQueueData;
import com.google.android.gms.cast.MediaQueueItem;
import com.google.android.gms.cast.MediaStatus;
import com.google.android.gms.cast.VideoInfo;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Qq2TyU2J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        MediaInfo mediaInfo = null;
        long[] jArrUTIfLNK0 = null;
        String strRJCQt16 = null;
        ArrayList arrayListN84TFkA9 = null;
        AdBreakStatus adBreakStatus = null;
        VideoInfo videoInfo = null;
        MediaLiveSeekableRange mediaLiveSeekableRange = null;
        MediaQueueData mediaQueueData = null;
        long jD3penA = 0;
        long jD3penA2 = 0;
        long jD3penA3 = 0;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        boolean zC1pvtY = false;
        int iZ3luKc4 = 0;
        int iZ3luKc5 = 0;
        int iZ3luKc6 = 0;
        boolean zC1pvtY2 = false;
        double dETQUrp = 0.0d;
        double dETQUrp2 = 0.0d;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    mediaInfo = (MediaInfo) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaInfo.CREATOR);
                    break;
                case 3:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 4:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 5:
                    dETQUrp = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 6:
                    iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 7:
                    iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 8:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 9:
                    jD3penA3 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 10:
                    dETQUrp2 = yp21t1.MY3jR.eTQUrp(parcel, iGA0EO);
                    break;
                case 11:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 12:
                    jArrUTIfLNK0 = yp21t1.MY3jR.uTIfLNK0(parcel, iGA0EO);
                    break;
                case 13:
                    iZ3luKc4 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 14:
                    iZ3luKc5 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 15:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 16:
                    iZ3luKc6 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 17:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, MediaQueueItem.CREATOR);
                    break;
                case 18:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 19:
                    adBreakStatus = (AdBreakStatus) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, AdBreakStatus.CREATOR);
                    break;
                case 20:
                    videoInfo = (VideoInfo) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, VideoInfo.CREATOR);
                    break;
                case 21:
                    mediaLiveSeekableRange = (MediaLiveSeekableRange) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaLiveSeekableRange.CREATOR);
                    break;
                case 22:
                    mediaQueueData = (MediaQueueData) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaQueueData.CREATOR);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new MediaStatus(mediaInfo, jD3penA, iZ3luKc, dETQUrp, iZ3luKc2, iZ3luKc3, jD3penA2, jD3penA3, dETQUrp2, zC1pvtY, jArrUTIfLNK0, iZ3luKc4, iZ3luKc5, strRJCQt16, iZ3luKc6, arrayListN84TFkA9, zC1pvtY2, adBreakStatus, videoInfo, mediaLiveSeekableRange, mediaQueueData);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaStatus[i10];
    }
}
