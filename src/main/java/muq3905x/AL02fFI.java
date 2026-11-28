package muq3905x;

import android.net.Uri;
import com.google.android.exoplayer2.FgkUs1;
import com.google.android.exoplayer2.HUx1xD;
import com.google.android.exoplayer2.LzHtV;
import com.google.common.collect.UhFXwfhx;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AL02fFI extends muq3905x.MY3jR {
    public ay2txtgj.I1KGSb0S mTWLV;
    public final ay2txtgj.NUIvmoc oZ7qYn;
    public final ay2txtgj.ItX6BnZf q1ORKN;
    public final long qLLw0g;
    public final ay2txtgj.SFMiYa.MY3jR rjljd6i;
    public final boolean uTIfLNK0;
    public final FgkUs1 uYRSwDm;
    public final HUx1xD yxejkub;
    public final LzHtV zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public ay2txtgj.ItX6BnZf aXYSYCVY = new ay2txtgj.RkdvoZ();
        public boolean eLbhX59K = true;
        public final ay2txtgj.SFMiYa.MY3jR eszJ2B0a;
        public String ivfTYNl;
        public Object zDWsfFRp;

        public AAnYcst(ay2txtgj.SFMiYa.MY3jR mY3jR) {
            this.eszJ2B0a = (ay2txtgj.SFMiYa.MY3jR) t3jmd7k.MY3jR.ivfTYNl(mY3jR);
        }

        public AAnYcst aXYSYCVY(ay2txtgj.ItX6BnZf itX6BnZf) {
            if (itX6BnZf == null) {
                itX6BnZf = new ay2txtgj.RkdvoZ();
            }
            this.aXYSYCVY = itX6BnZf;
            return this;
        }

        public AL02fFI eszJ2B0a(HUx1xD.Lx1jI lx1jI, long j10) {
            return new AL02fFI(this.ivfTYNl, lx1jI, this.eszJ2B0a, j10, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }
    }

    @Override // muq3905x.IMpOqqn
    public HUx1xD aXYSYCVY() {
        return this.yxejkub;
    }

    @Override // muq3905x.MY3jR
    public void c1pvtY(ay2txtgj.I1KGSb0S i1KGSb0S) {
        this.mTWLV = i1KGSb0S;
        eImdmIyv(this.uYRSwDm);
    }

    @Override // muq3905x.IMpOqqn
    public LksRT6 eszJ2B0a(IMpOqqn.AAnYcst aAnYcst, ay2txtgj.AAnYcst aAnYcst2, long j10) {
        return new ZQB7k(this.oZ7qYn, this.rjljd6i, this.mTWLV, this.zPJpxWz, this.qLLw0g, this.q1ORKN, rtsRj(aAnYcst), this.uTIfLNK0);
    }

    @Override // muq3905x.IMpOqqn
    public void oZ7qYn(LksRT6 lksRT6) {
        ((ZQB7k) lksRT6).rJCQt16();
    }

    public AL02fFI(String str, HUx1xD.Lx1jI lx1jI, ay2txtgj.SFMiYa.MY3jR mY3jR, long j10, ay2txtgj.ItX6BnZf itX6BnZf, boolean z10, Object obj) {
        this.rjljd6i = mY3jR;
        this.qLLw0g = j10;
        this.q1ORKN = itX6BnZf;
        this.uTIfLNK0 = z10;
        HUx1xD hUx1xDEszJ2B0a = new HUx1xD.RFQ3AA8().dUI84(Uri.EMPTY).zDWsfFRp(lx1jI.eszJ2B0a.toString()).ivfTYNl(UhFXwfhx.of(lx1jI)).osx7Pl0E(obj).eszJ2B0a();
        this.yxejkub = hUx1xDEszJ2B0a;
        LzHtV.AAnYcst aAnYcstYiLiUsMh = new LzHtV.AAnYcst().pXVfQS((String) com.google.common.base.Lx1jI.eszJ2B0a(lx1jI.aXYSYCVY, "text/x-unknown")).gOqrBax(lx1jI.eLbhX59K).zlPyDfl(lx1jI.zDWsfFRp).htsFy(lx1jI.ivfTYNl).yiLiUsMh(lx1jI.osx7Pl0E);
        String str2 = lx1jI.dUI84;
        this.zPJpxWz = aAnYcstYiLiUsMh.rrOpSI(str2 != null ? str2 : str).gA0EO();
        this.oZ7qYn = new ay2txtgj.NUIvmoc.AAnYcst().oZ7qYn(lx1jI.eszJ2B0a).aXYSYCVY(1).eszJ2B0a();
        this.uYRSwDm = new ZTkvew3(j10, true, false, false, null, hUx1xDEszJ2B0a);
    }

    @Override // muq3905x.MY3jR
    public void mK94T() {
    }

    @Override // muq3905x.IMpOqqn
    public void osx7Pl0E() {
    }
}
