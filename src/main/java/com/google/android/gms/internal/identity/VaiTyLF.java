package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.location.DeviceOrientationRequest;
import java.util.List;
import yp21t1.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VaiTyLF implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iANB31q = MY3jR.aNB31q(parcel);
        DeviceOrientationRequest deviceOrientationRequest = zzh.xINpNt2d;
        List listN84TFkA9 = zzh.zYD7SXW6;
        String strRJCQt16 = null;
        while (parcel.dataPosition() < iANB31q) {
            int iGA0EO = MY3jR.gA0EO(parcel);
            int iSMxPLer = MY3jR.sMxPLer(iGA0EO);
            if (iSMxPLer == 1) {
                deviceOrientationRequest = (DeviceOrientationRequest) MY3jR.mTWLV(parcel, iGA0EO, DeviceOrientationRequest.CREATOR);
            } else if (iSMxPLer == 2) {
                listN84TFkA9 = MY3jR.n84TFkA9(parcel, iGA0EO, ClientIdentity.CREATOR);
            } else if (iSMxPLer != 3) {
                MY3jR.ydGaB1bU(parcel, iGA0EO);
            } else {
                strRJCQt16 = MY3jR.rJCQt16(parcel, iGA0EO);
            }
        }
        MY3jR.bsO5Vo(parcel, iANB31q);
        return new zzh(deviceOrientationRequest, listN84TFkA9, strRJCQt16);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzh[i10];
    }
}
