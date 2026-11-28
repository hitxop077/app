package m75fde;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        PendingIntent pendingIntent = null;
        Bundle bundleOsx7Pl0E = null;
        byte[] bArrDUI84 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                pendingIntent = (PendingIntent) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, PendingIntent.CREATOR);
            } else if (iSMxPLer == 3) {
                iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                bundleOsx7Pl0E = yp21t1.MY3jR.osx7Pl0E(parcel, iGA0EO);
            } else if (iSMxPLer == 5) {
                bArrDUI84 = yp21t1.MY3jR.dUI84(parcel, iGA0EO);
            } else if (iSMxPLer != 1000) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new ProxyResponse(iZ3luKc, iZ3luKc2, pendingIntent, iZ3luKc3, bundleOsx7Pl0E, bArrDUI84);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ProxyResponse[i10];
    }
}
