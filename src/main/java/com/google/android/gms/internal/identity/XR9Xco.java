package com.google.android.gms.internal.identity;

import com.google.android.gms.common.api.MY3jR;
import com.google.android.gms.common.api.N1vNRFSd;
import com.google.android.gms.location.LocationSettingsRequest;
import f5zilcb.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class XR9Xco extends H8UuVVi {
    public final /* synthetic */ LocationSettingsRequest rJCQt16;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(LksRT6 lksRT6, N1vNRFSd n1vNRFSd, LocationSettingsRequest locationSettingsRequest, String str) {
        super(n1vNRFSd);
        this.rJCQt16 = locationSettingsRequest;
    }

    @Override // com.google.android.gms.common.api.internal.MY3jR
    public final /* synthetic */ void rtsRj(MY3jR.AAnYcst aAnYcst) {
        LocationSettingsRequest locationSettingsRequest = this.rJCQt16;
        VVpVRy.aXYSYCVY(locationSettingsRequest != null, "locationSettingsRequest can't be null");
        ((FjjWA4N) ((CWlPQz9u) aAnYcst).ceTXybVl()).r5PETn(locationSettingsRequest, new GMtmhHQ(this), null);
    }
}
