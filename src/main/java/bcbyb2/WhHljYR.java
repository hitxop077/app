package bcbyb2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class WhHljYR implements Runnable {
    public final /* synthetic */ QFe8e dNE3s;
    public final /* synthetic */ boolean fdmP9GD;
    public final /* synthetic */ long gmzPK;
    public final /* synthetic */ String njNibPNp;
    public final /* synthetic */ String pz7TsV;
    public final /* synthetic */ String vo5p9AUA;
    public final /* synthetic */ boolean vskcqLTQ;
    public final /* synthetic */ boolean xINpNt2d;
    public final /* synthetic */ Bundle zYD7SXW6;

    public WhHljYR(QFe8e qFe8e, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12, String str3) {
        this.njNibPNp = str;
        this.vo5p9AUA = str2;
        this.gmzPK = j10;
        this.zYD7SXW6 = bundle;
        this.xINpNt2d = z10;
        this.fdmP9GD = z11;
        this.vskcqLTQ = z12;
        this.pz7TsV = str3;
        this.dNE3s = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.dNE3s.dhljW(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ, this.pz7TsV);
    }
}
