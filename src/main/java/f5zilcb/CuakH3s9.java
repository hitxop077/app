package f5zilcb;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class CuakH3s9 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        Bundle bundleOsx7Pl0E = null;
        ConnectionTelemetryConfiguration connectionTelemetryConfiguration = null;
        int iZ3luKc = 0;
        Feature[] featureArr = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            int iSMxPLer = yp21t1.MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                bundleOsx7Pl0E = yp21t1.MY3jR.osx7Pl0E(parcel, iGA0EO);
            } else if (iSMxPLer == 2) {
                featureArr = (Feature[]) yp21t1.MY3jR.oyaOvpOs(parcel, iGA0EO, Feature.CREATOR);
            } else if (iSMxPLer == 3) {
                iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
            } else if (iSMxPLer != 4) {
                yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                connectionTelemetryConfiguration = (ConnectionTelemetryConfiguration) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, ConnectionTelemetryConfiguration.CREATOR);
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzj(bundleOsx7Pl0E, featureArr, iZ3luKc, connectionTelemetryConfiguration);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzj[i10];
    }
}
