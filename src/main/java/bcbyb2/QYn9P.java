package bcbyb2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QYn9P implements Runnable {
    public final /* synthetic */ QFe8e fdmP9GD;
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ AtomicReference njNibPNp;
    public final /* synthetic */ String vo5p9AUA = null;
    public final /* synthetic */ boolean xINpNt2d;
    public final /* synthetic */ String zYD7SXW6;

    public QYn9P(QFe8e qFe8e, AtomicReference atomicReference, String str, String str2, String str3, boolean z10) {
        this.njNibPNp = atomicReference;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = z10;
        this.fdmP9GD = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.fdmP9GD.eszJ2B0a.egsKh().m7KrVcu(this.njNibPNp, null, this.gmzPK, this.zYD7SXW6, this.xINpNt2d);
    }
}
