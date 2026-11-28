package f5zilcb;

import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DrXCNOo9 extends ZIAa4n {
    public RFQ3AA8 njNibPNp;
    public final int vo5p9AUA;

    public DrXCNOo9(RFQ3AA8 rfq3aa8, int i10) {
        this.njNibPNp = rfq3aa8;
        this.vo5p9AUA = i10;
    }

    @Override // f5zilcb.GU39Hcg
    public final void ax4dV(int i10, IBinder iBinder, zzj zzjVar) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        VVpVRy.uYRSwDm(rfq3aa8, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        VVpVRy.uTIfLNK0(zzjVar);
        rfq3aa8.akPTh9t(zzjVar);
        fJF5ikJ(i10, iBinder, zzjVar.njNibPNp);
    }

    @Override // f5zilcb.GU39Hcg
    public final void fJF5ikJ(int i10, IBinder iBinder, Bundle bundle) {
        VVpVRy.uYRSwDm(this.njNibPNp, "onPostInitComplete can be called only once per call to getRemoteService");
        this.njNibPNp.rrOpSI(i10, iBinder, bundle, this.vo5p9AUA);
        this.njNibPNp = null;
    }

    @Override // f5zilcb.GU39Hcg
    public final void uYRSwDm(int i10, Bundle bundle) {
        new Exception();
    }
}
