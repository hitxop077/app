package a9xhjro;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco extends AXWzg4r {
    public final /* synthetic */ AXWzg4r gmzPK;
    public final /* synthetic */ a4dh7ol.HicDZW vo5p9AUA;
    public final /* synthetic */ ItX6BnZf zYD7SXW6;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XR9Xco(ItX6BnZf itX6BnZf, a4dh7ol.HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2, AXWzg4r aXWzg4r) {
        super(hicDZW);
        this.zYD7SXW6 = itX6BnZf;
        this.vo5p9AUA = hicDZW2;
        this.gmzPK = aXWzg4r;
    }

    @Override // a9xhjro.AXWzg4r
    public final void eszJ2B0a() {
        synchronized (this.zYD7SXW6.osx7Pl0E) {
            try {
                ItX6BnZf.uYRSwDm(this.zYD7SXW6, this.vo5p9AUA);
                if (this.zYD7SXW6.qLLw0g.getAndIncrement() > 0) {
                    this.zYD7SXW6.aXYSYCVY.zDWsfFRp("Already connected to the service.", new Object[0]);
                }
                ItX6BnZf.mTWLV(this.zYD7SXW6, this.gmzPK);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
