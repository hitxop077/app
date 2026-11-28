package t1e0723;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW extends f5zilcb.N1vNRFSd {
    public final Bundle mmRtg;

    public HicDZW(Context context, Looper looper, yhxg440f.Bv3FS bv3FS, f5zilcb.LNd998w lNd998w, jcwfs78.N1vNRFSd n1vNRFSd, jcwfs78.SFMiYa sFMiYa) {
        super(context, looper, p497q7.SFMiYa.REQUEST_CODE_CAMERA_UPLOAD, lNd998w, n1vNRFSd, sFMiYa);
        this.mmRtg = new Bundle();
    }

    @Override // f5zilcb.RFQ3AA8
    public final /* synthetic */ IInterface c1pvtY(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof LNd998w ? (LNd998w) iInterfaceQueryLocalInterface : new LNd998w(iBinder);
    }

    @Override // f5zilcb.RFQ3AA8
    public final String d3penA() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Feature[] eTQUrp() {
        return Lx1jI.rjljd6i;
    }

    @Override // f5zilcb.RFQ3AA8
    public final String f4bPf() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // f5zilcb.RFQ3AA8
    public final Bundle fk0tr() {
        return this.mmRtg;
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean jNLC3lHE() {
        return true;
    }

    @Override // f5zilcb.RFQ3AA8
    public final int q1ORKN() {
        return 17895000;
    }

    @Override // f5zilcb.RFQ3AA8
    public final boolean ydGaB1bU() {
        return true;
    }
}
