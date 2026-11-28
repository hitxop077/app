package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.layout.O0DWnU;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements O5Z56VT6, O0DWnU {
    public int aXYSYCVY;
    public final fxz8mb.LNd998w dUI84;
    public boolean eLbhX59K;
    public final H8UuVVi eszJ2B0a;
    public final boolean ivfTYNl;
    public final /* synthetic */ O0DWnU jAM6dcNA;
    public final int mTWLV;
    public final int oZ7qYn;
    public final QLaNltKD osx7Pl0E;
    public final int q1ORKN;
    public final int qLLw0g;
    public final int rJCQt16;
    public final Function1 rjljd6i;
    public final int uTIfLNK0;
    public final boolean uYRSwDm;
    public final androidx.compose.foundation.gestures.AliKj1I yxejkub;
    public float zDWsfFRp;
    public final List zPJpxWz;

    public JmXmcSi(H8UuVVi h8UuVVi, int i10, boolean z10, float f10, O0DWnU o0DWnU, boolean z11, QLaNltKD qLaNltKD, fxz8mb.LNd998w lNd998w, int i11, Function1 function1, List list, int i12, int i13, int i14, boolean z12, androidx.compose.foundation.gestures.AliKj1I aliKj1I, int i15, int i16) {
        this.eszJ2B0a = h8UuVVi;
        this.aXYSYCVY = i10;
        this.eLbhX59K = z10;
        this.zDWsfFRp = f10;
        this.ivfTYNl = z11;
        this.osx7Pl0E = qLaNltKD;
        this.dUI84 = lNd998w;
        this.oZ7qYn = i11;
        this.rjljd6i = function1;
        this.zPJpxWz = list;
        this.qLLw0g = i12;
        this.q1ORKN = i13;
        this.uTIfLNK0 = i14;
        this.uYRSwDm = z12;
        this.yxejkub = aliKj1I;
        this.mTWLV = i15;
        this.rJCQt16 = i16;
        this.jAM6dcNA = o0DWnU;
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public long aXYSYCVY() {
        return fxz8mb.O5Z56VT6.eszJ2B0a(getWidth(), getHeight());
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public int dUI84() {
        return this.uTIfLNK0;
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public int eLbhX59K() {
        return this.mTWLV;
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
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

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public int ivfTYNl() {
        return this.q1ORKN;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public Map jAM6dcNA() {
        return this.jAM6dcNA.jAM6dcNA();
    }

    public final Function1 mTWLV() {
        return this.rjljd6i;
    }

    public final boolean n84TFkA9(int i10) {
        H8UuVVi h8UuVVi;
        boolean z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        z10 = false;
        if (!this.ivfTYNl && !rjljd6i().isEmpty() && (h8UuVVi = this.eszJ2B0a) != null) {
            int iZDWsfFRp = h8UuVVi.zDWsfFRp();
            int i11 = this.aXYSYCVY - i10;
            if (i11 >= 0 && i11 < iZDWsfFRp) {
                Jg4Z0Io9 jg4Z0Io9 = (Jg4Z0Io9) CollectionsKt.first(rjljd6i());
                Jg4Z0Io9 jg4Z0Io10 = (Jg4Z0Io9) CollectionsKt.last(rjljd6i());
                if (!jg4Z0Io9.rtsRj() && !jg4Z0Io10.rtsRj() && (i10 >= 0 ? Math.min(zDWsfFRp() - androidx.compose.foundation.gestures.snapping.N1vNRFSd.eszJ2B0a(jg4Z0Io9, eszJ2B0a()), ivfTYNl() - androidx.compose.foundation.gestures.snapping.N1vNRFSd.eszJ2B0a(jg4Z0Io10, eszJ2B0a())) > i10 : Math.min((androidx.compose.foundation.gestures.snapping.N1vNRFSd.eszJ2B0a(jg4Z0Io9, eszJ2B0a()) + jg4Z0Io9.qLLw0g()) - zDWsfFRp(), (androidx.compose.foundation.gestures.snapping.N1vNRFSd.eszJ2B0a(jg4Z0Io10, eszJ2B0a()) + jg4Z0Io10.qLLw0g()) - ivfTYNl()) > (-i10))) {
                    this.aXYSYCVY -= i10;
                    List listRjljd6i = rjljd6i();
                    int size = listRjljd6i.size();
                    for (int i12 = 0; i12 < size; i12++) {
                        ((Jg4Z0Io9) listRjljd6i.get(i12)).yxejkub(i10);
                    }
                    this.zDWsfFRp = i10;
                    z10 = true;
                    z10 = true;
                    z10 = true;
                    if (!this.eLbhX59K && i10 > 0) {
                        this.eLbhX59K = true;
                    }
                }
            }
        }
        return z10;
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public int oZ7qYn() {
        return this.rJCQt16;
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public int osx7Pl0E() {
        return -zDWsfFRp();
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public void oyaOvpOs() {
        this.jAM6dcNA.oyaOvpOs();
    }

    public final float q1ORKN() {
        return this.zDWsfFRp;
    }

    public final boolean qLLw0g() {
        return this.eLbhX59K;
    }

    public final int rJCQt16() {
        return this.oZ7qYn;
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public List rjljd6i() {
        return this.zPJpxWz;
    }

    @Override // androidx.compose.ui.layout.O0DWnU
    public Function1 rtsRj() {
        return this.jAM6dcNA.rtsRj();
    }

    public final fxz8mb.LNd998w uTIfLNK0() {
        return this.dUI84;
    }

    public final H8UuVVi uYRSwDm() {
        return this.eszJ2B0a;
    }

    public final int yxejkub() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.foundation.lazy.grid.O5Z56VT6
    public int zDWsfFRp() {
        return this.qLLw0g;
    }

    public final boolean zPJpxWz() {
        H8UuVVi h8UuVVi = this.eszJ2B0a;
        return ((h8UuVVi != null ? h8UuVVi.eszJ2B0a() : 0) == 0 && this.aXYSYCVY == 0) ? false : true;
    }
}
