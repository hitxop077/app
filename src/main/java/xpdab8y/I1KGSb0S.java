package xpdab8y;

import com.google.android.exoplayer2.LzHtV;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class I1KGSb0S {
    public final l1vhbl.LksRT6[] aXYSYCVY;
    public final List eszJ2B0a;

    public I1KGSb0S(List list) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = new l1vhbl.LksRT6[list.size()];
    }

    public void aXYSYCVY(l1vhbl.JQAVH jqavh, AfGFIA.LNd998w lNd998w) {
        for (int i10 = 0; i10 < this.aXYSYCVY.length; i10++) {
            lNd998w.eszJ2B0a();
            l1vhbl.LksRT6 lksRT6RJCQt16 = jqavh.rJCQt16(lNd998w.eLbhX59K(), 3);
            LzHtV lzHtV = (LzHtV) this.eszJ2B0a.get(i10);
            String str = lzHtV.ca3iT;
            boolean z10 = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String strValueOf = String.valueOf(str);
            t3jmd7k.MY3jR.aXYSYCVY(z10, strValueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(strValueOf) : new String("Invalid closed caption mime type provided: "));
            lksRT6RJCQt16.aXYSYCVY(new LzHtV.AAnYcst().rrOpSI(lNd998w.aXYSYCVY()).pXVfQS(str).zlPyDfl(lzHtV.zYD7SXW6).gOqrBax(lzHtV.gmzPK).fk0tr(lzHtV.tEbMphw).hOK23P5(lzHtV.xnFvJEz).gA0EO());
            this.aXYSYCVY[i10] = lksRT6RJCQt16;
        }
    }

    public void eszJ2B0a(long j10, t3jmd7k.ZKBAd zKBAd) {
        if (zKBAd.eszJ2B0a() < 9) {
            return;
        }
        int iUYRSwDm = zKBAd.uYRSwDm();
        int iUYRSwDm2 = zKBAd.uYRSwDm();
        int iJdF33N = zKBAd.jdF33N();
        if (iUYRSwDm == 434 && iUYRSwDm2 == 1195456820 && iJdF33N == 3) {
            l1vhbl.AAnYcst.aXYSYCVY(j10, zKBAd, this.aXYSYCVY);
        }
    }
}
