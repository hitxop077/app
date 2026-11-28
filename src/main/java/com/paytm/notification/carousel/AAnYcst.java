package com.paytm.notification.carousel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class AAnYcst implements Runnable {
    public final /* synthetic */ int njNibPNp;
    public final /* synthetic */ boolean vo5p9AUA;

    public /* synthetic */ AAnYcst(int i10, boolean z10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PaytmCarouselImageClickReceiver.aXYSYCVY(this.njNibPNp, this.vo5p9AUA);
    }
}
