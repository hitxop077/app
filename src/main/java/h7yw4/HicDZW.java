package h7yw4;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;
import com.google.android.gms.fido.u2f.api.common.RegisteredKey;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        Integer numEgsKh = null;
        Double dNyeBEo = null;
        Uri uri = null;
        byte[] bArrDUI84 = null;
        ArrayList arrayListN84TFkA9 = null;
        ChannelIdValue channelIdValue = null;
        String strRJCQt16 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 2:
                    numEgsKh = yp21t1.MY3jR.egsKh(parcel, iGA0EO);
                    break;
                case 3:
                    dNyeBEo = yp21t1.MY3jR.nyeBEo(parcel, iGA0EO);
                    break;
                case 4:
                    uri = (Uri) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, Uri.CREATOR);
                    break;
                case 5:
                    bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
                    break;
                case 6:
                    arrayListN84TFkA9 = yp21t1.MY3jR.n84TFkA9(parcel, iGA0EO, RegisteredKey.CREATOR);
                    break;
                case 7:
                    channelIdValue = (ChannelIdValue) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, ChannelIdValue.CREATOR);
                    break;
                case 8:
                    strRJCQt16 = yp21t1.MY3jR.rJCQt16(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new SignRequestParams(numEgsKh, dNyeBEo, uri, bArrDUI84, arrayListN84TFkA9, channelIdValue, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignRequestParams[i10];
    }
}
