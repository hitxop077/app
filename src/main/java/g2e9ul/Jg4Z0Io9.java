package g2e9ul;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.SleepSegmentEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Jg4Z0Io9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        int iZ3luKc = 0;
        int iZ3luKc2 = 0;
        int iZ3luKc3 = 0;
        long jD3penA = 0;
        long jD3penA2 = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                jD3penA = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                jD3penA2 = yp21t1.MY3jR.d3penA(parcel, iGA0EO);
            } else if (iSMxPLer == 3) {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer == 4) {
                iZ3luKc2 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer != 5) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                iZ3luKc3 = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new SleepSegmentEvent(jD3penA, jD3penA2, iZ3luKc, iZ3luKc2, iZ3luKc3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SleepSegmentEvent[i10];
    }
}
