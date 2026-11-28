package bcbyb2;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I6nB5EO implements Runnable {
    public final /* synthetic */ String gmzPK;
    public final /* synthetic */ AtomicReference njNibPNp;
    public final /* synthetic */ String vo5p9AUA = null;
    public final /* synthetic */ QFe8e xINpNt2d;
    public final /* synthetic */ String zYD7SXW6;

    public I6nB5EO(QFe8e qFe8e, AtomicReference atomicReference, String str, String str2, String str3) {
        this.njNibPNp = atomicReference;
        this.gmzPK = str2;
        this.zYD7SXW6 = str3;
        this.xINpNt2d = qFe8e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.xINpNt2d.eszJ2B0a.egsKh().sVizei(this.njNibPNp, null, this.gmzPK, this.zYD7SXW6);
    }
}
