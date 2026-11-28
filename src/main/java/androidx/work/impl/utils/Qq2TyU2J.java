package androidx.work.impl.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J implements Runnable {
    public final boolean gmzPK;
    public final androidx.work.impl.AXWzg4r njNibPNp;
    public final androidx.work.impl.RkdvoZ vo5p9AUA;
    public final int zYD7SXW6;

    public Qq2TyU2J(androidx.work.impl.AXWzg4r processor, androidx.work.impl.RkdvoZ token, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(token, "token");
        this.njNibPNp = processor;
        this.vo5p9AUA = token;
        this.gmzPK = z10;
        this.zYD7SXW6 = i10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zRtsRj = this.gmzPK ? this.njNibPNp.rtsRj(this.vo5p9AUA, this.zYD7SXW6) : this.njNibPNp.oyaOvpOs(this.vo5p9AUA, this.zYD7SXW6);
        androidx.work.H8UuVVi.ivfTYNl().eszJ2B0a(androidx.work.H8UuVVi.rjljd6i("StopWorkRunnable"), "StopWorkRunnable for " + this.vo5p9AUA.eszJ2B0a().aXYSYCVY() + "; Processor.stopWork = " + zRtsRj);
    }
}
