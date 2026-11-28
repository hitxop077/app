package androidx.compose.ui.text;

import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final fxz8mb.LNd998w aXYSYCVY;
    public final fxz8mb.AXWzg4r eLbhX59K;
    public final androidx.compose.ui.text.font.VI3TfJlk.AAnYcst eszJ2B0a;
    public final UvR31Td ivfTYNl;
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final QLaNltKD aXYSYCVY(O0DWnU o0DWnU) {
            U080F u080f = new U080F(o0DWnU.zPJpxWz(), ZQB7k.zDWsfFRp(o0DWnU.rjljd6i(), o0DWnU.zDWsfFRp()), o0DWnU.dUI84(), o0DWnU.aXYSYCVY(), o0DWnU.eLbhX59K());
            int iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(o0DWnU.eszJ2B0a());
            int iQ1ORKN = ((o0DWnU.oZ7qYn() || androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(o0DWnU.osx7Pl0E(), androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY())) && fxz8mb.AAnYcst.oZ7qYn(o0DWnU.eszJ2B0a())) ? fxz8mb.AAnYcst.q1ORKN(o0DWnU.eszJ2B0a()) : IntCompanionObject.MAX_VALUE;
            int iIvfTYNl = (o0DWnU.oZ7qYn() || !androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(o0DWnU.osx7Pl0E(), androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY())) ? o0DWnU.ivfTYNl() : 1;
            if (iUYRSwDm != iQ1ORKN) {
                iQ1ORKN = RangesKt.coerceIn(H8UuVVi.zDWsfFRp(u080f.aXYSYCVY()), iUYRSwDm, iQ1ORKN);
            }
            SFMiYa sFMiYa = new SFMiYa(u080f, fxz8mb.AAnYcst.aXYSYCVY.aXYSYCVY(0, iQ1ORKN, 0, fxz8mb.AAnYcst.qLLw0g(o0DWnU.eszJ2B0a())), iIvfTYNl, androidx.compose.ui.text.style.AXWzg4r.ivfTYNl(o0DWnU.osx7Pl0E(), androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY()), null);
            return new QLaNltKD(o0DWnU, sFMiYa, fxz8mb.RFQ3AA8.osx7Pl0E(o0DWnU.eszJ2B0a(), fxz8mb.O5Z56VT6.eszJ2B0a((int) Math.ceil(sFMiYa.eTQUrp()), (int) Math.ceil(sFMiYa.oZ7qYn()))), null);
        }

        public MY3jR() {
        }
    }

    public CWlPQz9u(androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r, int i10) {
        this.eszJ2B0a = aAnYcst;
        this.aXYSYCVY = lNd998w;
        this.eLbhX59K = aXWzg4r;
        this.zDWsfFRp = i10;
        this.ivfTYNl = i10 > 0 ? new UvR31Td(i10) : null;
    }

    public static /* synthetic */ QLaNltKD aXYSYCVY(CWlPQz9u cWlPQz9u, String str, ZTkvew3 zTkvew3, int i10, boolean z10, int i11, long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            zTkvew3 = ZTkvew3.zDWsfFRp.eszJ2B0a();
        }
        ZTkvew3 zTkvew4 = zTkvew3;
        if ((i12 & 4) != 0) {
            i10 = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
        }
        return cWlPQz9u.eszJ2B0a(str, zTkvew4, i10, (i12 & 8) != 0 ? true : z10, (i12 & 16) != 0 ? Integer.MAX_VALUE : i11, (i12 & 32) != 0 ? fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null) : j10, (i12 & 64) != 0 ? cWlPQz9u.eLbhX59K : aXWzg4r, (i12 & 128) != 0 ? cWlPQz9u.aXYSYCVY : lNd998w, (i12 & 256) != 0 ? cWlPQz9u.eszJ2B0a : aAnYcst, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z11);
    }

    public static /* synthetic */ QLaNltKD zDWsfFRp(CWlPQz9u cWlPQz9u, LNd998w lNd998w, ZTkvew3 zTkvew3, int i10, boolean z10, int i11, List list, long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            zTkvew3 = ZTkvew3.zDWsfFRp.eszJ2B0a();
        }
        return cWlPQz9u.eLbhX59K(lNd998w, zTkvew3, (i12 & 4) != 0 ? androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a() : i10, (i12 & 8) != 0 ? true : z10, (i12 & 16) != 0 ? Integer.MAX_VALUE : i11, (i12 & 32) != 0 ? CollectionsKt.emptyList() : list, (i12 & 64) != 0 ? fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null) : j10, (i12 & 128) != 0 ? cWlPQz9u.eLbhX59K : aXWzg4r, (i12 & 256) != 0 ? cWlPQz9u.aXYSYCVY : lNd998w2, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? cWlPQz9u.eszJ2B0a : aAnYcst, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z11);
    }

    public final QLaNltKD eLbhX59K(LNd998w lNd998w, ZTkvew3 zTkvew3, int i10, boolean z10, int i11, List list, long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w2, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, boolean z11) {
        UvR31Td uvR31Td;
        O0DWnU o0DWnU = new O0DWnU(lNd998w, zTkvew3, list, i11, z10, i10, lNd998w2, aXWzg4r, aAnYcst, j10, (DefaultConstructorMarker) null);
        QLaNltKD qLaNltKDEszJ2B0a = (z11 || (uvR31Td = this.ivfTYNl) == null) ? null : uvR31Td.eszJ2B0a(o0DWnU);
        if (qLaNltKDEszJ2B0a != null) {
            return qLaNltKDEszJ2B0a.eszJ2B0a(o0DWnU, fxz8mb.RFQ3AA8.osx7Pl0E(j10, fxz8mb.O5Z56VT6.eszJ2B0a(H8UuVVi.zDWsfFRp(qLaNltKDEszJ2B0a.sMxPLer().eTQUrp()), H8UuVVi.zDWsfFRp(qLaNltKDEszJ2B0a.sMxPLer().oZ7qYn()))));
        }
        QLaNltKD qLaNltKDAXYSYCVY = osx7Pl0E.aXYSYCVY(o0DWnU);
        UvR31Td uvR31Td2 = this.ivfTYNl;
        if (uvR31Td2 != null) {
            uvR31Td2.aXYSYCVY(o0DWnU, qLaNltKDAXYSYCVY);
        }
        return qLaNltKDAXYSYCVY;
    }

    public final QLaNltKD eszJ2B0a(String str, ZTkvew3 zTkvew3, int i10, boolean z10, int i11, long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w, androidx.compose.ui.text.font.VI3TfJlk.AAnYcst aAnYcst, boolean z11) {
        return zDWsfFRp(this, new LNd998w(str, null, null, 6, null), zTkvew3, i10, z10, i11, null, j10, aXWzg4r, lNd998w, aAnYcst, z11, 32, null);
    }
}
