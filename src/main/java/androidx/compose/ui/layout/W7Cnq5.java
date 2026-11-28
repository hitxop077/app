package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 implements XbU7b, QLaNltKD, RNKsLmd {
    public boolean gmzPK;
    public final androidx.compose.ui.node.AliKj1I njNibPNp;
    public N1vNRFSd vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O0DWnU {
        public final int aXYSYCVY;
        public final Map eLbhX59K;
        public final int eszJ2B0a;
        public final /* synthetic */ Function1 ivfTYNl;
        public final /* synthetic */ W7Cnq5 osx7Pl0E;
        public final Function1 zDWsfFRp;

        public MY3jR(int i10, int i11, Map map, Function1 function1, Function1 function2, W7Cnq5 w7Cnq5) {
            this.ivfTYNl = function2;
            this.osx7Pl0E = w7Cnq5;
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = map;
            this.zDWsfFRp = function1;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getHeight() {
            return this.aXYSYCVY;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public int getWidth() {
            return this.eszJ2B0a;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Map jAM6dcNA() {
            return this.eLbhX59K;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public void oyaOvpOs() {
            this.ivfTYNl.invoke(this.osx7Pl0E.gA0EO().vZ7b2());
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public Function1 rtsRj() {
            return this.zDWsfFRp;
        }
    }

    public W7Cnq5(androidx.compose.ui.node.AliKj1I aliKj1I, N1vNRFSd n1vNRFSd) {
        this.njNibPNp = aliKj1I;
        this.vo5p9AUA = n1vNRFSd;
    }

    @Override // fxz8mb.Bv3FS
    public float aNB31q(long j10) {
        return this.njNibPNp.aNB31q(j10);
    }

    @Override // fxz8mb.LNd998w
    public int e0iijGfH(float f10) {
        return this.njNibPNp.e0iijGfH(f10);
    }

    public final boolean eImdmIyv() {
        return this.gmzPK;
    }

    public final void egsKh(boolean z10) {
        this.gmzPK = z10;
    }

    @Override // fxz8mb.Bv3FS
    public long elpzZmY(float f10) {
        return this.njNibPNp.elpzZmY(f10);
    }

    public final void f4bPf(N1vNRFSd n1vNRFSd) {
        this.vo5p9AUA = n1vNRFSd;
    }

    public long fk0tr() {
        androidx.compose.ui.node.YcaGN ycaGNLfkSI = this.njNibPNp.lfkSI();
        Intrinsics.checkNotNull(ycaGNLfkSI);
        O0DWnU o0DWnUMdZSo = ycaGNLfkSI.mdZSo();
        return fxz8mb.O5Z56VT6.eszJ2B0a(o0DWnUMdZSo.getWidth(), o0DWnUMdZSo.getHeight());
    }

    public final androidx.compose.ui.node.AliKj1I gA0EO() {
        return this.njNibPNp;
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.njNibPNp.getDensity();
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return this.njNibPNp.getLayoutDirection();
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.njNibPNp.hdY4U1I();
    }

    @Override // androidx.compose.ui.layout.QLaNltKD
    public O0DWnU i8UtiT(int i10, int i11, Map map, Function1 function1, Function1 function2) {
        if (!((i10 & p497q7.SFMiYa.QR_KEY_BLACK) == 0 && ((-16777216) & i11) == 0)) {
            hery3p.MY3jR.aXYSYCVY("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new MY3jR(i10, i11, map, function1, function2, this);
    }

    @Override // fxz8mb.LNd998w
    public float n84TFkA9(int i10) {
        return this.njNibPNp.n84TFkA9(i10);
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public boolean nCkWf() {
        return false;
    }

    @Override // androidx.compose.ui.layout.QLaNltKD
    public O0DWnU qTUhfZ(int i10, int i11, Map map, Function1 function1) {
        return this.njNibPNp.qTUhfZ(i10, i11, map, function1);
    }

    @Override // fxz8mb.LNd998w
    public float r1Qlf(long j10) {
        return this.njNibPNp.r1Qlf(j10);
    }

    @Override // fxz8mb.LNd998w
    public long r5PETn(long j10) {
        return this.njNibPNp.r5PETn(j10);
    }

    @Override // fxz8mb.LNd998w
    public long rrOpSI(float f10) {
        return this.njNibPNp.rrOpSI(f10);
    }

    @Override // fxz8mb.LNd998w
    public long sgXstV(long j10) {
        return this.njNibPNp.sgXstV(j10);
    }

    @Override // fxz8mb.LNd998w
    public float u4hrVG5i(float f10) {
        return this.njNibPNp.u4hrVG5i(f10);
    }

    @Override // fxz8mb.LNd998w
    public int vY04b(long j10) {
        return this.njNibPNp.vY04b(j10);
    }

    @Override // fxz8mb.LNd998w
    public float wsnPLH(float f10) {
        return this.njNibPNp.wsnPLH(f10);
    }

    public final N1vNRFSd wtGiK9b() {
        return this.vo5p9AUA;
    }

    @Override // androidx.compose.ui.layout.RNKsLmd
    public Jg4Z0Io9 yxejkub(Jg4Z0Io9 jg4Z0Io9) {
        Qq2TyU2J qq2TyU2JNTsRtF9;
        if (jg4Z0Io9 instanceof Qq2TyU2J) {
            return jg4Z0Io9;
        }
        if (jg4Z0Io9 instanceof androidx.compose.ui.node.DrXCNOo9) {
            androidx.compose.ui.node.YcaGN ycaGNLfkSI = ((androidx.compose.ui.node.DrXCNOo9) jg4Z0Io9).lfkSI();
            return (ycaGNLfkSI == null || (qq2TyU2JNTsRtF9 = ycaGNLfkSI.nTsRtF9()) == null) ? jg4Z0Io9 : qq2TyU2JNTsRtF9;
        }
        throw new IllegalArgumentException("Unsupported LayoutCoordinates: " + jg4Z0Io9);
    }
}
