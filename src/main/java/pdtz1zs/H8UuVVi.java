package pdtz1zs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.AdBreakClipInfo;
import com.google.android.gms.cast.AdBreakInfo;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaMetadata;
import com.google.android.gms.cast.MediaTrack;
import com.google.android.gms.cast.TextTrackStyle;
import com.google.android.gms.cast.VastAdsRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String strRJCQt16 = null;
        String strRJCQt17 = null;
        MediaMetadata mediaMetadata = null;
        ArrayList arrayListN84TFkA9 = null;
        TextTrackStyle textTrackStyle = null;
        String strRJCQt18 = null;
        ArrayList arrayListN84TFkA10 = null;
        ArrayList arrayListN84TFkA11 = null;
        String strRJCQt19 = null;
        VastAdsRequest vastAdsRequest = null;
        String strRJCQt110 = null;
        String strRJCQt111 = null;
        String strRJCQt112 = null;
        String strRJCQt113 = null;
        int iZ3luKc = 0;
        long jD3penA = 0;
        long jD3penA2 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 3:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 4:
                    strRJCQt17 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 5:
                    mediaMetadata = (MediaMetadata) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, MediaMetadata.CREATOR);
                    break;
                case 6:
                    jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 7:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, MediaTrack.CREATOR);
                    break;
                case 8:
                    textTrackStyle = (TextTrackStyle) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, TextTrackStyle.CREATOR);
                    break;
                case 9:
                    strRJCQt18 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 10:
                    arrayListN84TFkA10 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, AdBreakInfo.CREATOR);
                    break;
                case 11:
                    arrayListN84TFkA11 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, AdBreakClipInfo.CREATOR);
                    break;
                case 12:
                    strRJCQt19 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 13:
                    vastAdsRequest = (VastAdsRequest) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, VastAdsRequest.CREATOR);
                    break;
                case 14:
                    jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
                    break;
                case 15:
                    strRJCQt110 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 16:
                    strRJCQt111 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 17:
                    strRJCQt112 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                case 18:
                    strRJCQt113 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new MediaInfo(strRJCQt16, iZ3luKc, strRJCQt17, mediaMetadata, jD3penA, arrayListN84TFkA9, textTrackStyle, strRJCQt18, arrayListN84TFkA10, arrayListN84TFkA11, strRJCQt19, vastAdsRequest, jD3penA2, strRJCQt110, strRJCQt111, strRJCQt112, strRJCQt113);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new MediaInfo[i10];
    }
}
