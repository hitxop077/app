package bcbyb2;

import android.os.Bundle;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class M9pTPo implements Runnable {
    public final /* synthetic */ ZNtCTIY gmzPK;
    public final /* synthetic */ Bundle njNibPNp;
    public final /* synthetic */ ZNtCTIY vo5p9AUA;
    public final /* synthetic */ LQxb1W8 xINpNt2d;
    public final /* synthetic */ long zYD7SXW6;

    public M9pTPo(LQxb1W8 lQxb1W8, Bundle bundle, ZNtCTIY zNtCTIY, ZNtCTIY zNtCTIY2, long j10) {
        this.njNibPNp = bundle;
        this.vo5p9AUA = zNtCTIY;
        this.gmzPK = zNtCTIY2;
        this.zYD7SXW6 = j10;
        this.xINpNt2d = lQxb1W8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LQxb1W8.egsKh(this.xINpNt2d, this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }
}
