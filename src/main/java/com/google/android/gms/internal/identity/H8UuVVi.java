package com.google.android.gms.internal.identity;

import com.google.android.gms.common.api.Bv3FS;
import com.google.android.gms.common.api.N1vNRFSd;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.MY3jR;
import com.google.android.gms.location.LocationSettingsResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class H8UuVVi extends MY3jR {
    public H8UuVVi(N1vNRFSd n1vNRFSd) {
        super(U080F.q1ORKN, n1vNRFSd);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Bv3FS dUI84(Status status) {
        return new LocationSettingsResult(status, null);
    }

    @Override // jcwfs78.LNd998w
    public final /* bridge */ /* synthetic */ void eszJ2B0a(Object obj) {
        super.qLLw0g((Bv3FS) obj);
    }
}
