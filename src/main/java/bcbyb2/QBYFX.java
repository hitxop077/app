package bcbyb2;

import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QBYFX implements Runnable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ boolean njNibPNp;
    public final /* synthetic */ Uri vo5p9AUA;
    public final /* synthetic */ ZDPWXd xINpNt2d;
    public final /* synthetic */ String zYD7SXW6;

    public QBYFX(ZDPWXd zDPWXd, boolean z10, Uri uri, String str, String str2) {
        this.njNibPNp = z10;
        this.vo5p9AUA = uri;
        this.gmzPK = str;
        this.zYD7SXW6 = str2;
        this.xINpNt2d = zDPWXd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ZDPWXd.zDWsfFRp(this.xINpNt2d, this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
    }
}
