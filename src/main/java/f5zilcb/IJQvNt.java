package f5zilcb;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IJQvNt implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = yp21t1.MY3jR.aNB31q(parcel);
        RootTelemetryConfiguration rootTelemetryConfiguration = null;
        int[] iArrQLLw0g = null;
        int[] iArrQLLw0g2 = null;
        boolean zC1pvtY = false;
        boolean zC1pvtY2 = false;
        int iZ3luKc = 0;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = yp21t1.MY3jR.gA0EO(parcel);
            switch (yp21t1.MY3jR.sMxPLer(iGA0EO)) {
                case 1:
                    rootTelemetryConfiguration = (RootTelemetryConfiguration) yp21t1.MY3jR.mTWLV(parcel, iGA0EO, RootTelemetryConfiguration.CREATOR);
                    break;
                case 2:
                    zC1pvtY = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 3:
                    zC1pvtY2 = yp21t1.MY3jR.c1pvtY(parcel, iGA0EO);
                    break;
                case 4:
                    iArrQLLw0g = yp21t1.MY3jR.qLLw0g(parcel, iGA0EO);
                    break;
                case 5:
                    iZ3luKc = yp21t1.MY3jR.z3luKc(parcel, iGA0EO);
                    break;
                case 6:
                    iArrQLLw0g2 = yp21t1.MY3jR.qLLw0g(parcel, iGA0EO);
                    break;
                default:
                    yp21t1.MY3jR.ydGaB1bU(parcel, iGA0EO);
                    break;
            }
        }
        yp21t1.MY3jR.bsO5Vo(parcel, iANB31q);
        return new ConnectionTelemetryConfiguration(rootTelemetryConfiguration, zC1pvtY, zC1pvtY2, iArrQLLw0g, iZ3luKc, iArrQLLw0g2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ConnectionTelemetryConfiguration[i10];
    }
}
