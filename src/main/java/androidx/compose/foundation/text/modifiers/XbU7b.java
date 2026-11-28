package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.QChIE25g;
import androidx.compose.ui.text.H8UuVVi;
import androidx.compose.ui.text.Jg4Z0Io9;
import androidx.compose.ui.text.O0DWnU;
import androidx.compose.ui.text.O5Z56VT6;
import androidx.compose.ui.text.QLaNltKD;
import androidx.compose.ui.text.U080F;
import androidx.compose.ui.text.XR9Xco;
import androidx.compose.ui.text.ZQB7k;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.VI3TfJlk;
import fxz8mb.AXWzg4r;
import fxz8mb.NUIvmoc;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public ZTkvew3 aXYSYCVY;
    public int dUI84;
    public VI3TfJlk.AAnYcst eLbhX59K;
    public String eszJ2B0a;
    public boolean ivfTYNl;
    public int jAM6dcNA;
    public long mTWLV;
    public long oZ7qYn;
    public int osx7Pl0E;
    public long q1ORKN;
    public boolean qLLw0g;
    public int rJCQt16;
    public fxz8mb.LNd998w rjljd6i;
    public RFQ3AA8 uTIfLNK0;
    public Jg4Z0Io9 uYRSwDm;
    public AXWzg4r yxejkub;
    public int zDWsfFRp;
    public O5Z56VT6 zPJpxWz;

    public /* synthetic */ XbU7b(String str, ZTkvew3 zTkvew3, VI3TfJlk.AAnYcst aAnYcst, int i10, boolean z10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, zTkvew3, aAnYcst, i10, z10, i11, i12);
    }

    public final boolean aXYSYCVY() {
        return this.qLLw0g;
    }

    public final O5Z56VT6 dUI84(long j10, AXWzg4r aXWzg4r) {
        Jg4Z0Io9 jg4Z0Io9UYRSwDm = uYRSwDm(aXWzg4r);
        return H8UuVVi.eLbhX59K(jg4Z0Io9UYRSwDm, AAnYcst.eszJ2B0a(j10, this.ivfTYNl, this.zDWsfFRp, jg4Z0Io9UYRSwDm.aXYSYCVY()), AAnYcst.aXYSYCVY(this.ivfTYNl, this.zDWsfFRp, this.osx7Pl0E), androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.zDWsfFRp, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY()));
    }

    public final long eLbhX59K() {
        return this.q1ORKN;
    }

    public final fxz8mb.LNd998w eszJ2B0a() {
        return this.rjljd6i;
    }

    public final O5Z56VT6 ivfTYNl() {
        return this.zPJpxWz;
    }

    public final void mTWLV(String str, ZTkvew3 zTkvew3, VI3TfJlk.AAnYcst aAnYcst, int i10, boolean z10, int i11, int i12) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = zTkvew3;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = i10;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i11;
        this.dUI84 = i12;
        rjljd6i();
    }

    public final boolean oZ7qYn(long j10, AXWzg4r aXWzg4r) {
        AXWzg4r aXWzg4r2;
        boolean z10 = true;
        if (this.dUI84 > 1) {
            RFQ3AA8.MY3jR mY3jR = RFQ3AA8.oZ7qYn;
            RFQ3AA8 rfq3aa8 = this.uTIfLNK0;
            ZTkvew3 zTkvew3 = this.aXYSYCVY;
            fxz8mb.LNd998w lNd998w = this.rjljd6i;
            Intrinsics.checkNotNull(lNd998w);
            aXWzg4r2 = aXWzg4r;
            RFQ3AA8 rfq3aa8EszJ2B0a = mY3jR.eszJ2B0a(rfq3aa8, aXWzg4r2, zTkvew3, lNd998w, this.eLbhX59K);
            this.uTIfLNK0 = rfq3aa8EszJ2B0a;
            j10 = rfq3aa8EszJ2B0a.eLbhX59K(j10, this.dUI84);
        } else {
            aXWzg4r2 = aXWzg4r;
        }
        boolean z11 = false;
        if (q1ORKN(j10, aXWzg4r2)) {
            O5Z56VT6 o5z56vt6DUI84 = dUI84(j10, aXWzg4r2);
            this.mTWLV = j10;
            long jOsx7Pl0E = fxz8mb.RFQ3AA8.osx7Pl0E(j10, fxz8mb.O5Z56VT6.eszJ2B0a(QChIE25g.eszJ2B0a(o5z56vt6DUI84.getWidth()), QChIE25g.eszJ2B0a(o5z56vt6DUI84.getHeight())));
            this.q1ORKN = jOsx7Pl0E;
            if (!androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.zDWsfFRp, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eLbhX59K()) && (NUIvmoc.dUI84(jOsx7Pl0E) < o5z56vt6DUI84.getWidth() || NUIvmoc.osx7Pl0E(jOsx7Pl0E) < o5z56vt6DUI84.getHeight())) {
                z11 = true;
            }
            this.qLLw0g = z11;
            this.zPJpxWz = o5z56vt6DUI84;
            return true;
        }
        if (!fxz8mb.AAnYcst.osx7Pl0E(j10, this.mTWLV)) {
            O5Z56VT6 o5z56vt6 = this.zPJpxWz;
            Intrinsics.checkNotNull(o5z56vt6);
            long jOsx7Pl0E2 = fxz8mb.RFQ3AA8.osx7Pl0E(j10, fxz8mb.O5Z56VT6.eszJ2B0a(QChIE25g.eszJ2B0a(Math.min(o5z56vt6.aXYSYCVY(), o5z56vt6.getWidth())), QChIE25g.eszJ2B0a(o5z56vt6.getHeight())));
            this.q1ORKN = jOsx7Pl0E2;
            if (androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.zDWsfFRp, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eLbhX59K()) || (NUIvmoc.dUI84(jOsx7Pl0E2) >= o5z56vt6.getWidth() && NUIvmoc.osx7Pl0E(jOsx7Pl0E2) >= o5z56vt6.getHeight())) {
                z10 = false;
            }
            this.qLLw0g = z10;
            this.mTWLV = j10;
        }
        return false;
    }

    public final int osx7Pl0E(int i10, AXWzg4r aXWzg4r) {
        int i11 = this.rJCQt16;
        int i12 = this.jAM6dcNA;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        int iEszJ2B0a = QChIE25g.eszJ2B0a(dUI84(fxz8mb.RFQ3AA8.eszJ2B0a(0, i10, 0, IntCompanionObject.MAX_VALUE), aXWzg4r).getHeight());
        this.rJCQt16 = i10;
        this.jAM6dcNA = iEszJ2B0a;
        return iEszJ2B0a;
    }

    public final boolean q1ORKN(long j10, AXWzg4r aXWzg4r) {
        Jg4Z0Io9 jg4Z0Io9;
        O5Z56VT6 o5z56vt6 = this.zPJpxWz;
        if (o5z56vt6 == null || (jg4Z0Io9 = this.uYRSwDm) == null || jg4Z0Io9.eLbhX59K() || aXWzg4r != this.yxejkub) {
            return true;
        }
        if (fxz8mb.AAnYcst.osx7Pl0E(j10, this.mTWLV)) {
            return false;
        }
        return fxz8mb.AAnYcst.q1ORKN(j10) != fxz8mb.AAnYcst.q1ORKN(this.mTWLV) || ((float) fxz8mb.AAnYcst.qLLw0g(j10)) < o5z56vt6.getHeight() || o5z56vt6.n84TFkA9();
    }

    public final int qLLw0g(AXWzg4r aXWzg4r) {
        return QChIE25g.eszJ2B0a(uYRSwDm(aXWzg4r).eszJ2B0a());
    }

    public final void rjljd6i() {
        this.zPJpxWz = null;
        this.uYRSwDm = null;
        this.yxejkub = null;
        this.rJCQt16 = -1;
        this.jAM6dcNA = -1;
        this.mTWLV = fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(0, 0);
        this.q1ORKN = fxz8mb.O5Z56VT6.eszJ2B0a(0, 0);
        this.qLLw0g = false;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ParagraphLayoutCache(paragraph=");
        sb2.append(this.zPJpxWz != null ? "<paragraph>" : SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        sb2.append(", lastDensity=");
        sb2.append((Object) MY3jR.oZ7qYn(this.oZ7qYn));
        sb2.append(')');
        return sb2.toString();
    }

    public final void uTIfLNK0(fxz8mb.LNd998w lNd998w) {
        fxz8mb.LNd998w lNd998w2 = this.rjljd6i;
        long jZDWsfFRp = lNd998w != null ? MY3jR.zDWsfFRp(lNd998w) : MY3jR.eszJ2B0a.eszJ2B0a();
        if (lNd998w2 == null) {
            this.rjljd6i = lNd998w;
            this.oZ7qYn = jZDWsfFRp;
        } else if (lNd998w == null || !MY3jR.ivfTYNl(this.oZ7qYn, jZDWsfFRp)) {
            this.rjljd6i = lNd998w;
            this.oZ7qYn = jZDWsfFRp;
            rjljd6i();
        }
    }

    public final Jg4Z0Io9 uYRSwDm(AXWzg4r aXWzg4r) {
        Jg4Z0Io9 jg4Z0Io9AXYSYCVY = this.uYRSwDm;
        if (jg4Z0Io9AXYSYCVY == null || aXWzg4r != this.yxejkub || jg4Z0Io9AXYSYCVY.eLbhX59K()) {
            this.yxejkub = aXWzg4r;
            String str = this.eszJ2B0a;
            ZTkvew3 zTkvew3ZDWsfFRp = ZQB7k.zDWsfFRp(this.aXYSYCVY, aXWzg4r);
            fxz8mb.LNd998w lNd998w = this.rjljd6i;
            Intrinsics.checkNotNull(lNd998w);
            jg4Z0Io9AXYSYCVY = XR9Xco.aXYSYCVY(str, zTkvew3ZDWsfFRp, null, null, lNd998w, this.eLbhX59K, 12, null);
        }
        this.uYRSwDm = jg4Z0Io9AXYSYCVY;
        return jg4Z0Io9AXYSYCVY;
    }

    public final QLaNltKD yxejkub(ZTkvew3 zTkvew3) {
        fxz8mb.LNd998w lNd998w;
        AXWzg4r aXWzg4r = this.yxejkub;
        if (aXWzg4r == null || (lNd998w = this.rjljd6i) == null) {
            return null;
        }
        androidx.compose.ui.text.LNd998w lNd998w2 = new androidx.compose.ui.text.LNd998w(this.eszJ2B0a, null, null, 6, null);
        if (this.zPJpxWz == null || this.uYRSwDm == null) {
            return null;
        }
        long jZDWsfFRp = fxz8mb.AAnYcst.zDWsfFRp(this.mTWLV, 0, 0, 0, 0, 10, null);
        return new QLaNltKD(new O0DWnU(lNd998w2, zTkvew3, CollectionsKt.emptyList(), this.osx7Pl0E, this.ivfTYNl, this.zDWsfFRp, lNd998w, aXWzg4r, this.eLbhX59K, jZDWsfFRp, (DefaultConstructorMarker) null), new androidx.compose.ui.text.SFMiYa(new U080F(lNd998w2, zTkvew3, CollectionsKt.emptyList(), lNd998w, this.eLbhX59K), jZDWsfFRp, this.osx7Pl0E, androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.zDWsfFRp, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY()), null), this.q1ORKN, null);
    }

    public final Unit zDWsfFRp() {
        Jg4Z0Io9 jg4Z0Io9 = this.uYRSwDm;
        if (jg4Z0Io9 != null) {
            jg4Z0Io9.eLbhX59K();
        }
        return Unit.INSTANCE;
    }

    public final int zPJpxWz(AXWzg4r aXWzg4r) {
        return QChIE25g.eszJ2B0a(uYRSwDm(aXWzg4r).aXYSYCVY());
    }

    public XbU7b(String str, ZTkvew3 zTkvew3, VI3TfJlk.AAnYcst aAnYcst, int i10, boolean z10, int i11, int i12) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = zTkvew3;
        this.eLbhX59K = aAnYcst;
        this.zDWsfFRp = i10;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i11;
        this.dUI84 = i12;
        this.oZ7qYn = MY3jR.eszJ2B0a.eszJ2B0a();
        this.q1ORKN = fxz8mb.O5Z56VT6.eszJ2B0a(0, 0);
        this.mTWLV = fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(0, 0);
        this.rJCQt16 = -1;
        this.jAM6dcNA = -1;
    }
}
