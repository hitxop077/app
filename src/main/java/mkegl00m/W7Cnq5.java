package mkegl00m;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        String[] strArrJAM6dcNA = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleOsx7Pl0E = null;
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                strArrJAM6dcNA = yp21t1.MY3jR.jAM6dcNA(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                cursorWindowArr = (CursorWindow[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, CursorWindow.CREATOR);
            } else if (iSMxPLer == 3) {
                iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                bundleOsx7Pl0E = yp21t1.MY3jR.osx7Pl0E(parcel, iGA0EO);
            } else if (iSMxPLer != 1000) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        DataHolder dataHolder = new DataHolder(iZ3luKc, strArrJAM6dcNA, cursorWindowArr, iZ3luKc2, bundleOsx7Pl0E);
        dataHolder.fIz14cTt();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new DataHolder[i10];
    }
}
