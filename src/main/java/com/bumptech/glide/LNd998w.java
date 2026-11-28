package com.bumptech.glide;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import plbwg9.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w {
    public i050z.MY3jR dUI84;
    public d14g6x.Lx1jI eLbhX59K;
    public hw7y7j.AAnYcst ivfTYNl;
    public boolean mTWLV;
    public i050z.MY3jR oZ7qYn;
    public t113bffj.GU39Hcg osx7Pl0E;
    public plbwg9.RFQ3AA8 qLLw0g;
    public List rJCQt16;
    public t113bffj.MY3jR.InterfaceC2253MY3jR rjljd6i;
    public U080F.AAnYcst uYRSwDm;
    public i050z.MY3jR yxejkub;
    public hw7y7j.LNd998w zDWsfFRp;
    public t113bffj.HicDZW zPJpxWz;
    public final Map eszJ2B0a = new androidx.collection.MY3jR();
    public final XbU7b.MY3jR aXYSYCVY = new XbU7b.MY3jR();
    public int q1ORKN = 4;
    public com.bumptech.glide.RFQ3AA8.MY3jR uTIfLNK0 = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements com.bumptech.glide.RFQ3AA8.MY3jR {
        public MY3jR() {
        }

        @Override // com.bumptech.glide.RFQ3AA8.MY3jR
        public m4vzy.GU39Hcg build() {
            return new m4vzy.GU39Hcg();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class RFQ3AA8 {
    }

    public LNd998w aXYSYCVY(i050z.MY3jR mY3jR) {
        this.oZ7qYn = mY3jR;
        return this;
    }

    public void eLbhX59K(U080F.AAnYcst aAnYcst) {
        this.uYRSwDm = aAnYcst;
    }

    public com.bumptech.glide.RFQ3AA8 eszJ2B0a(Context context, List list, x74g5hxs.MY3jR mY3jR) {
        if (this.dUI84 == null) {
            this.dUI84 = i050z.MY3jR.q1ORKN();
        }
        if (this.oZ7qYn == null) {
            this.oZ7qYn = i050z.MY3jR.rjljd6i();
        }
        if (this.yxejkub == null) {
            this.yxejkub = i050z.MY3jR.dUI84();
        }
        if (this.zPJpxWz == null) {
            this.zPJpxWz = new t113bffj.HicDZW.MY3jR(context).eszJ2B0a();
        }
        if (this.qLLw0g == null) {
            this.qLLw0g = new plbwg9.N1vNRFSd();
        }
        if (this.zDWsfFRp == null) {
            int iAXYSYCVY = this.zPJpxWz.aXYSYCVY();
            if (iAXYSYCVY > 0) {
                this.zDWsfFRp = new hw7y7j.JQAVH(iAXYSYCVY);
            } else {
                this.zDWsfFRp = new hw7y7j.N1vNRFSd();
            }
        }
        if (this.ivfTYNl == null) {
            this.ivfTYNl = new hw7y7j.HicDZW(this.zPJpxWz.eszJ2B0a());
        }
        if (this.osx7Pl0E == null) {
            this.osx7Pl0E = new t113bffj.W7Cnq5(this.zPJpxWz.zDWsfFRp());
        }
        if (this.rjljd6i == null) {
            this.rjljd6i = new t113bffj.XbU7b(context);
        }
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new d14g6x.Lx1jI(this.osx7Pl0E, this.rjljd6i, this.oZ7qYn, this.dUI84, i050z.MY3jR.uTIfLNK0(), this.yxejkub, this.mTWLV);
        }
        List list2 = this.rJCQt16;
        if (list2 == null) {
            this.rJCQt16 = Collections.EMPTY_LIST;
        } else {
            this.rJCQt16 = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.RFQ3AA8(context, this.eLbhX59K, this.osx7Pl0E, this.zDWsfFRp, this.ivfTYNl, new U080F(this.uYRSwDm), this.qLLw0g, this.q1ORKN, this.uTIfLNK0, this.eszJ2B0a, this.rJCQt16, list, mY3jR, this.aXYSYCVY.aXYSYCVY());
    }
}
