package androidx.compose.foundation.text;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw {
    public static final MY3jR q1ORKN = new MY3jR(null);
    public final androidx.compose.ui.text.ZTkvew3 aXYSYCVY;
    public final fxz8mb.LNd998w dUI84;
    public final int eLbhX59K;
    public final androidx.compose.ui.text.LNd998w eszJ2B0a;
    public final boolean ivfTYNl;
    public final androidx.compose.ui.text.font.VI3TfJlk.AAnYcst oZ7qYn;
    public final int osx7Pl0E;
    public fxz8mb.AXWzg4r qLLw0g;
    public final List rjljd6i;
    public final int zDWsfFRp;
    public androidx.compose.ui.text.U080F zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ UjGBKKw(androidx.compose.ui.text.LNd998w lNd998w, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11, boolean z10, int i12, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, zTkvew3, i10, i11, z10, i12, lNd998w2, aAnYcst, list);
    }

    public final androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aXYSYCVY() {
        return this.oZ7qYn;
    }

    public final int dUI84() {
        return this.osx7Pl0E;
    }

    public final int eLbhX59K() {
        return QChIE25g.eszJ2B0a(osx7Pl0E().aXYSYCVY());
    }

    public final fxz8mb.LNd998w eszJ2B0a() {
        return this.dUI84;
    }

    public final int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final List oZ7qYn() {
        return this.rjljd6i;
    }

    public final androidx.compose.ui.text.U080F osx7Pl0E() {
        androidx.compose.ui.text.U080F u080f = this.zPJpxWz;
        if (u080f != null) {
            return u080f;
        }
        throw new IllegalStateException("layoutIntrinsics must be called first");
    }

    public final androidx.compose.ui.text.QLaNltKD q1ORKN(long j10, fxz8mb.AXWzg4r aXWzg4r, androidx.compose.ui.text.QLaNltKD qLaNltKD) {
        if (qLaNltKD != null && DrXCNOo9.eszJ2B0a(qLaNltKD, this.eszJ2B0a, this.aXYSYCVY, this.rjljd6i, this.eLbhX59K, this.ivfTYNl, this.osx7Pl0E, this.dUI84, aXWzg4r, this.oZ7qYn, j10)) {
            return qLaNltKD.eszJ2B0a(new androidx.compose.ui.text.O0DWnU(qLaNltKD.q1ORKN().zPJpxWz(), this.aXYSYCVY, qLaNltKD.q1ORKN().dUI84(), qLaNltKD.q1ORKN().ivfTYNl(), qLaNltKD.q1ORKN().oZ7qYn(), qLaNltKD.q1ORKN().osx7Pl0E(), qLaNltKD.q1ORKN().aXYSYCVY(), qLaNltKD.q1ORKN().zDWsfFRp(), qLaNltKD.q1ORKN().eLbhX59K(), j10, (DefaultConstructorMarker) null), fxz8mb.RFQ3AA8.osx7Pl0E(j10, fxz8mb.O5Z56VT6.eszJ2B0a(QChIE25g.eszJ2B0a(qLaNltKD.sMxPLer().eTQUrp()), QChIE25g.eszJ2B0a(qLaNltKD.sMxPLer().oZ7qYn()))));
        }
        androidx.compose.ui.text.SFMiYa sFMiYaUYRSwDm = uYRSwDm(j10, aXWzg4r);
        return new androidx.compose.ui.text.QLaNltKD(new androidx.compose.ui.text.O0DWnU(this.eszJ2B0a, this.aXYSYCVY, this.rjljd6i, this.eLbhX59K, this.ivfTYNl, this.osx7Pl0E, this.dUI84, aXWzg4r, this.oZ7qYn, j10, (DefaultConstructorMarker) null), sFMiYaUYRSwDm, fxz8mb.RFQ3AA8.osx7Pl0E(j10, fxz8mb.O5Z56VT6.eszJ2B0a(QChIE25g.eszJ2B0a(sFMiYaUYRSwDm.eTQUrp()), QChIE25g.eszJ2B0a(sFMiYaUYRSwDm.oZ7qYn()))), null);
    }

    public final androidx.compose.ui.text.LNd998w qLLw0g() {
        return this.eszJ2B0a;
    }

    public final boolean rjljd6i() {
        return this.ivfTYNl;
    }

    public final void uTIfLNK0(fxz8mb.AXWzg4r aXWzg4r) {
        androidx.compose.ui.text.U080F u080f = this.zPJpxWz;
        if (u080f == null || aXWzg4r != this.qLLw0g || u080f.eLbhX59K()) {
            this.qLLw0g = aXWzg4r;
            u080f = new androidx.compose.ui.text.U080F(this.eszJ2B0a, androidx.compose.ui.text.ZQB7k.zDWsfFRp(this.aXYSYCVY, aXWzg4r), this.rjljd6i, this.dUI84, this.oZ7qYn);
        }
        this.zPJpxWz = u080f;
    }

    public final androidx.compose.ui.text.SFMiYa uYRSwDm(long j10, fxz8mb.AXWzg4r aXWzg4r) {
        uTIfLNK0(aXWzg4r);
        int iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(j10);
        int iQ1ORKN = ((this.ivfTYNl || androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.osx7Pl0E, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY())) && fxz8mb.AAnYcst.oZ7qYn(j10)) ? fxz8mb.AAnYcst.q1ORKN(j10) : IntCompanionObject.MAX_VALUE;
        int i10 = (this.ivfTYNl || !androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.osx7Pl0E, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY())) ? this.eLbhX59K : 1;
        if (iUYRSwDm != iQ1ORKN) {
            iQ1ORKN = RangesKt.coerceIn(eLbhX59K(), iUYRSwDm, iQ1ORKN);
        }
        return new androidx.compose.ui.text.SFMiYa(osx7Pl0E(), fxz8mb.AAnYcst.aXYSYCVY.aXYSYCVY(0, iQ1ORKN, 0, fxz8mb.AAnYcst.qLLw0g(j10)), i10, androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(this.osx7Pl0E, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY()), null);
    }

    public final int zDWsfFRp() {
        return this.eLbhX59K;
    }

    public final androidx.compose.ui.text.ZTkvew3 zPJpxWz() {
        return this.aXYSYCVY;
    }

    public UjGBKKw(androidx.compose.ui.text.LNd998w lNd998w, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11, boolean z10, int i12, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, List list) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = zTkvew3;
        this.eLbhX59K = i10;
        this.zDWsfFRp = i11;
        this.ivfTYNl = z10;
        this.osx7Pl0E = i12;
        this.dUI84 = lNd998w2;
        this.oZ7qYn = aAnYcst;
        this.rjljd6i = list;
        if (i10 <= 0) {
            throw new IllegalArgumentException("no maxLines");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("no minLines");
        }
        if (i11 > i10) {
            throw new IllegalArgumentException("minLines greater than maxLines");
        }
    }

    public /* synthetic */ UjGBKKw(androidx.compose.ui.text.LNd998w lNd998w, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, int i11, boolean z10, int i12, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, List list, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, zTkvew3, (i13 & 4) != 0 ? Integer.MAX_VALUE : i10, (i13 & 8) != 0 ? 1 : i11, (i13 & 16) != 0 ? true : z10, (i13 & 32) != 0 ? androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a() : i12, lNd998w2, aAnYcst, (i13 & 256) != 0 ? CollectionsKt.emptyList() : list, null);
    }
}
