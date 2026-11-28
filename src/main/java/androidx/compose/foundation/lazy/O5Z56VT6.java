package androidx.compose.foundation.lazy;

import androidx.compose.ui.layout.O0DWnU;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 implements Gyx10a, O0DWnU {
    public int aXYSYCVY;
    public final QLaNltKD dUI84;
    public boolean eLbhX59K;
    public final AXWzg4r eszJ2B0a;
    public final float ivfTYNl;
    public final /* synthetic */ O0DWnU jAM6dcNA;
    public final int mTWLV;
    public final fxz8mb.LNd998w oZ7qYn;
    public final boolean osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final int rJCQt16;
    public final long rjljd6i;
    public final int uTIfLNK0;
    public final boolean uYRSwDm;
    public final androidx.compose.foundation.gestures.AliKj1I yxejkub;
    public float zDWsfFRp;
    public final List zPJpxWz;

    public /* synthetic */ O5Z56VT6(AXWzg4r aXWzg4r, int i10, boolean z10, float f10, O0DWnU o0DWnU, float f11, boolean z11, QLaNltKD qLaNltKD, fxz8mb.LNd998w lNd998w, long j10, List list, int i11, int i12, int i13, boolean z12, androidx.compose.foundation.gestures.AliKj1I aliKj1I, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(aXWzg4r, i10, z10, f10, o0DWnU, f11, z11, qLaNltKD, lNd998w, j10, list, i11, i12, i13, z12, aliKj1I, i14, i15);
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public long aXYSYCVY() {
        return fxz8mb.O5Z56VT6.eszJ2B0a(getWidth(), getHeight());
    }

    public final boolean bsO5Vo(int i10, boolean z10) {
        AXWzg4r aXWzg4r;
        if (!this.osx7Pl0E && !rjljd6i().isEmpty() && (aXWzg4r = this.eszJ2B0a) != null) {
            int iQLLw0g = aXWzg4r.qLLw0g();
            int i11 = this.aXYSYCVY - i10;
            if (i11 >= 0 && i11 < iQLLw0g) {
                AXWzg4r aXWzg4r2 = (AXWzg4r) CollectionsKt.first(rjljd6i());
                AXWzg4r aXWzg4r3 = (AXWzg4r) CollectionsKt.last(rjljd6i());
                if (!aXWzg4r2.rJCQt16() && !aXWzg4r3.rJCQt16() && (i10 >= 0 ? Math.min(zDWsfFRp() - aXWzg4r2.eszJ2B0a(), ivfTYNl() - aXWzg4r3.eszJ2B0a()) > i10 : Math.min((aXWzg4r2.eszJ2B0a() + aXWzg4r2.qLLw0g()) - zDWsfFRp(), (aXWzg4r3.eszJ2B0a() + aXWzg4r3.qLLw0g()) - ivfTYNl()) > (-i10))) {
                    this.aXYSYCVY -= i10;
                    List listRjljd6i = rjljd6i();
                    int size = listRjljd6i.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        ((AXWzg4r) listRjljd6i.get(i12)).oZ7qYn(i10, z10);
                    }
                    this.zDWsfFRp = i10;
                    if (!this.eLbhX59K && i10 > 0) {
                        this.eLbhX59K = true;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public int dUI84() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public int eLbhX59K() {
        return this.mTWLV;
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public androidx.compose.foundation.gestures.AliKj1I eszJ2B0a() {
        return this.yxejkub;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public int getHeight() {
        return this.jAM6dcNA.getHeight();
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public int getWidth() {
        return this.jAM6dcNA.getWidth();
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public int ivfTYNl() {
        return this.q1ORKN;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public Map jAM6dcNA() {
        return this.jAM6dcNA.jAM6dcNA();
    }

    public final AXWzg4r mTWLV() {
        return this.eszJ2B0a;
    }

    public final float n84TFkA9() {
        return this.ivfTYNl;
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public int oZ7qYn() {
        return this.rJCQt16;
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public int osx7Pl0E() {
        return -zDWsfFRp();
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public void oyaOvpOs() {
        this.jAM6dcNA.oyaOvpOs();
    }

    public final long q1ORKN() {
        return this.rjljd6i;
    }

    public final boolean qLLw0g() {
        return this.eLbhX59K;
    }

    public final int rJCQt16() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public List rjljd6i() {
        return this.zPJpxWz;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public Function1 rtsRj() {
        return this.jAM6dcNA.rtsRj();
    }

    public final float uTIfLNK0() {
        return this.zDWsfFRp;
    }

    public final QLaNltKD uYRSwDm() {
        return this.dUI84;
    }

    public final fxz8mb.LNd998w yxejkub() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.foundation.lazy.Gyx10a
    public int zDWsfFRp() {
        return this.qLLw0g;
    }

    public final boolean zPJpxWz() {
        AXWzg4r aXWzg4r = this.eszJ2B0a;
        return ((aXWzg4r != null ? aXWzg4r.getIndex() : 0) == 0 && this.aXYSYCVY == 0) ? false : true;
    }

    public O5Z56VT6(AXWzg4r aXWzg4r, int i10, boolean z10, float f10, O0DWnU o0DWnU, float f11, boolean z11, QLaNltKD qLaNltKD, fxz8mb.LNd998w lNd998w, long j10, List list, int i11, int i12, int i13, boolean z12, androidx.compose.foundation.gestures.AliKj1I aliKj1I, int i14, int i15) {
        this.eszJ2B0a = aXWzg4r;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = f10;
        this.ivfTYNl = f11;
        this.osx7Pl0E = z11;
        this.dUI84 = qLaNltKD;
        this.oZ7qYn = lNd998w;
        this.rjljd6i = j10;
        this.zPJpxWz = list;
        this.qLLw0g = i11;
        this.q1ORKN = i12;
        this.uTIfLNK0 = i13;
        this.uYRSwDm = z12;
        this.yxejkub = aliKj1I;
        this.mTWLV = i14;
        this.rJCQt16 = i15;
        this.jAM6dcNA = o0DWnU;
    }
}
