package yyn8q;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        byte[] bArrDUI84 = null;
        byte[] bArrDUI85 = null;
        byte[] bArrDUI86 = null;
        byte[] bArrDUI87 = null;
        byte[] bArrDUI88 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 2) {
                bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                bArrDUI85 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                bArrDUI86 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
            } else if (iSMxPLer == 5) {
                bArrDUI87 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
            } else if (iSMxPLer != 6) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                bArrDUI88 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new AuthenticatorAssertionResponse(bArrDUI84, bArrDUI85, bArrDUI86, bArrDUI87, bArrDUI88);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new AuthenticatorAssertionResponse[i10];
    }
}
