package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class JmXmcSi implements QLaNltKD, NUIvmoc {
    public final fxz8mb.AXWzg4r njNibPNp;
    public final /* synthetic */ NUIvmoc vo5p9AUA;

    public JmXmcSi(NUIvmoc nUIvmoc, fxz8mb.AXWzg4r aXWzg4r) {
        this.njNibPNp = aXWzg4r;
        this.vo5p9AUA = nUIvmoc;
    }

    @Override // fxz8mb.Bv3FS
    public float aNB31q(long j10) {
        return this.vo5p9AUA.aNB31q(j10);
    }

    @Override // fxz8mb.LNd998w
    public int e0iijGfH(float f10) {
        return this.vo5p9AUA.e0iijGfH(f10);
    }

    @Override // fxz8mb.Bv3FS
    public long elpzZmY(float f10) {
        return this.vo5p9AUA.elpzZmY(f10);
    }

    @Override // fxz8mb.LNd998w
    public float getDensity() {
        return this.vo5p9AUA.getDensity();
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public fxz8mb.AXWzg4r getLayoutDirection() {
        return this.njNibPNp;
    }

    @Override // fxz8mb.Bv3FS
    public float hdY4U1I() {
        return this.vo5p9AUA.hdY4U1I();
    }

    @Override // androidx.compose.ui.layout.QLaNltKD
    public O0DWnU i8UtiT(int i10, int i11, Map map, Function1 function1, Function1 function2) {
        boolean z10 = false;
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i10, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(i11, 0);
        if ((iCoerceAtLeast & p497q7.SFMiYa.QR_KEY_BLACK) == 0 && ((-16777216) & iCoerceAtLeast2) == 0) {
            z10 = true;
        }
        if (!z10) {
            hery3p.MY3jR.aXYSYCVY("Size(" + iCoerceAtLeast + " x " + iCoerceAtLeast2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new MY3jR(iCoerceAtLeast, iCoerceAtLeast2, map, function1);
    }

    @Override // fxz8mb.LNd998w
    public float n84TFkA9(int i10) {
        return this.vo5p9AUA.n84TFkA9(i10);
    }

    @Override // androidx.compose.ui.layout.NUIvmoc
    public boolean nCkWf() {
        return this.vo5p9AUA.nCkWf();
    }

    @Override // fxz8mb.LNd998w
    public float r1Qlf(long j10) {
        return this.vo5p9AUA.r1Qlf(j10);
    }

    @Override // fxz8mb.LNd998w
    public long r5PETn(long j10) {
        return this.vo5p9AUA.r5PETn(j10);
    }

    @Override // fxz8mb.LNd998w
    public long rrOpSI(float f10) {
        return this.vo5p9AUA.rrOpSI(f10);
    }

    @Override // fxz8mb.LNd998w
    public long sgXstV(long j10) {
        return this.vo5p9AUA.sgXstV(j10);
    }

    @Override // fxz8mb.LNd998w
    public float u4hrVG5i(float f10) {
        return this.vo5p9AUA.u4hrVG5i(f10);
    }

    @Override // fxz8mb.LNd998w
    public int vY04b(long j10) {
        return this.vo5p9AUA.vY04b(j10);
    }

    @Override // fxz8mb.LNd998w
    public float wsnPLH(float f10) {
        return this.vo5p9AUA.wsnPLH(f10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements O0DWnU {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ Map eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ Function1 zDWsfFRp;

        public MY3jR(int i10, int i11, Map map, Function1 function1) {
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
        public Function1 rtsRj() {
            return this.zDWsfFRp;
        }

        @Override // androidx.compose.ui.layout.O0DWnU
        public void oyaOvpOs() {
        }
    }
}
