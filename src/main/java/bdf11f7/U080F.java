package bdf11f7;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class U080F extends W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends j87p84j.RFQ3AA8 {
        public final /* synthetic */ j87p84j.RFQ3AA8 ivfTYNl;
        public final /* synthetic */ h7sblt.AAnYcst osx7Pl0E;
        public final /* synthetic */ j87p84j.AAnYcst zDWsfFRp;

        public MY3jR(j87p84j.AAnYcst aAnYcst, j87p84j.RFQ3AA8 rfq3aa8, h7sblt.AAnYcst aAnYcst2) {
            this.zDWsfFRp = aAnYcst;
            this.ivfTYNl = rfq3aa8;
            this.osx7Pl0E = aAnYcst2;
        }

        @Override // j87p84j.RFQ3AA8
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public h7sblt.AAnYcst eszJ2B0a(j87p84j.AAnYcst aAnYcst) {
            this.zDWsfFRp.oZ7qYn(aAnYcst.osx7Pl0E(), aAnYcst.eszJ2B0a(), ((h7sblt.AAnYcst) aAnYcst.dUI84()).eszJ2B0a, ((h7sblt.AAnYcst) aAnYcst.aXYSYCVY()).eszJ2B0a, aAnYcst.zDWsfFRp(), aAnYcst.eLbhX59K(), aAnYcst.ivfTYNl());
            String str = (String) this.ivfTYNl.eszJ2B0a(this.zDWsfFRp);
            h7sblt.AAnYcst aAnYcst2 = (h7sblt.AAnYcst) (aAnYcst.eLbhX59K() == 1.0f ? aAnYcst.aXYSYCVY() : aAnYcst.dUI84());
            this.osx7Pl0E.eszJ2B0a(str, aAnYcst2.aXYSYCVY, aAnYcst2.eLbhX59K, aAnYcst2.zDWsfFRp, aAnYcst2.ivfTYNl, aAnYcst2.osx7Pl0E, aAnYcst2.dUI84, aAnYcst2.oZ7qYn, aAnYcst2.rjljd6i, aAnYcst2.zPJpxWz, aAnYcst2.qLLw0g, aAnYcst2.q1ORKN, aAnYcst2.uTIfLNK0);
            return this.osx7Pl0E;
        }
    }

    public U080F(List list) {
        super(list);
    }

    public void jAM6dcNA(j87p84j.RFQ3AA8 rfq3aa8) {
        super.yxejkub(new MY3jR(new j87p84j.AAnYcst(), rfq3aa8, new h7sblt.AAnYcst()));
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public h7sblt.AAnYcst rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        Object obj;
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 == null) {
            return (f10 != 1.0f || (obj = mY3jR.eLbhX59K) == null) ? (h7sblt.AAnYcst) mY3jR.aXYSYCVY : (h7sblt.AAnYcst) obj;
        }
        float f11 = mY3jR.dUI84;
        Float f12 = mY3jR.oZ7qYn;
        float fFloatValue = f12 == null ? Float.MAX_VALUE : f12.floatValue();
        Object obj2 = mY3jR.aXYSYCVY;
        h7sblt.AAnYcst aAnYcst = (h7sblt.AAnYcst) obj2;
        Object obj3 = mY3jR.eLbhX59K;
        return (h7sblt.AAnYcst) rfq3aa8.aXYSYCVY(f11, fFloatValue, aAnYcst, obj3 == null ? (h7sblt.AAnYcst) obj2 : (h7sblt.AAnYcst) obj3, f10, zDWsfFRp(), osx7Pl0E());
    }
}
