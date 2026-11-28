package hd07qwtb;

import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Gyx10a implements qszy7qz.JQAVH {
    public final VI3TfJlk aXYSYCVY;
    public final AXWzg4r eLbhX59K;
    public final Set eszJ2B0a;

    public Gyx10a(Set set, VI3TfJlk vI3TfJlk, AXWzg4r aXWzg4r) {
        this.eszJ2B0a = set;
        this.aXYSYCVY = vI3TfJlk;
        this.eLbhX59K = aXWzg4r;
    }

    @Override // qszy7qz.JQAVH
    public qszy7qz.HicDZW eszJ2B0a(String str, Class cls, qszy7qz.RFQ3AA8 rfq3aa8, qszy7qz.GU39Hcg gU39Hcg) {
        if (this.eszJ2B0a.contains(rfq3aa8)) {
            return new O5Z56VT6(this.aXYSYCVY, str, rfq3aa8, gU39Hcg, this.eLbhX59K);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", rfq3aa8, this.eszJ2B0a));
    }
}
