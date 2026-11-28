package arfdww15;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LzHtV extends OhhnIqrf {
    public final /* synthetic */ OhhnIqrf gmzPK;
    public final /* synthetic */ a4dh7ol.HicDZW vo5p9AUA;
    public final /* synthetic */ W7Cnq5 zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LzHtV(W7Cnq5 w7Cnq5, a4dh7ol.HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2, OhhnIqrf ohhnIqrf) {
        super(hicDZW);
        this.zYD7SXW6 = w7Cnq5;
        this.vo5p9AUA = hicDZW2;
        this.gmzPK = ohhnIqrf;
    }

    @Override // arfdww15.OhhnIqrf
    public final void eLbhX59K() {
        synchronized (this.zYD7SXW6.osx7Pl0E) {
            try {
                W7Cnq5.uYRSwDm(this.zYD7SXW6, this.vo5p9AUA);
                if (this.zYD7SXW6.qLLw0g.getAndIncrement() > 0) {
                    this.zYD7SXW6.aXYSYCVY.zDWsfFRp("Already connected to the service.", new Object[0]);
                }
                W7Cnq5.mTWLV(this.zYD7SXW6, this.gmzPK);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
