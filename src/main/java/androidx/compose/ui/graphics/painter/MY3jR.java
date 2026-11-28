package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.JyjRhy;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.graphics.drawscope.XbU7b;
import fu36n3.VVpVRy;
import fxz8mb.NUIvmoc;
import fxz8mb.O5Z56VT6;
import fxz8mb.SFMiYa;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR extends LNd998w {
    public CpUzy bBHqyf;
    public float ca3iT;
    public final long dNE3s;
    public int i2VlO;
    public final long pz7TsV;
    public final ZwLPSrZ vskcqLTQ;
    public final long zigsCJW;

    public /* synthetic */ MY3jR(ZwLPSrZ zwLPSrZ, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(zwLPSrZ, j10, j11);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean aXYSYCVY(CpUzy cpUzy) {
        this.bBHqyf = cpUzy;
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.vskcqLTQ, mY3jR.vskcqLTQ) && SFMiYa.rjljd6i(this.pz7TsV, mY3jR.pz7TsV) && NUIvmoc.ivfTYNl(this.dNE3s, mY3jR.dNE3s) && JyjRhy.zDWsfFRp(this.i2VlO, mY3jR.i2VlO);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eszJ2B0a(float f10) {
        this.ca3iT = f10;
        return true;
    }

    public int hashCode() {
        return (((((this.vskcqLTQ.hashCode() * 31) + SFMiYa.q1ORKN(this.pz7TsV)) * 31) + NUIvmoc.oZ7qYn(this.dNE3s)) * 31) + JyjRhy.ivfTYNl(this.i2VlO);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        return O5Z56VT6.ivfTYNl(this.zigsCJW);
    }

    public final long q1ORKN(long j10, long j11) {
        if (SFMiYa.zPJpxWz(j10) < 0 || SFMiYa.qLLw0g(j10) < 0 || NUIvmoc.dUI84(j11) < 0 || NUIvmoc.osx7Pl0E(j11) < 0 || NUIvmoc.dUI84(j11) > this.vskcqLTQ.getWidth() || NUIvmoc.osx7Pl0E(j11) > this.vskcqLTQ.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return j11;
    }

    public final void qLLw0g(int i10) {
        this.i2VlO = i10;
    }

    public String toString() {
        return "BitmapPainter(image=" + this.vskcqLTQ + ", srcOffset=" + ((Object) SFMiYa.yxejkub(this.pz7TsV)) + ", srcSize=" + ((Object) NUIvmoc.rjljd6i(this.dNE3s)) + ", filterQuality=" + ((Object) JyjRhy.osx7Pl0E(this.i2VlO)) + ')';
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(XbU7b xbU7b) {
        XbU7b.myMyVU(xbU7b, this.vskcqLTQ, this.pz7TsV, this.dNE3s, 0L, O5Z56VT6.eszJ2B0a(Math.round(VVpVRy.rjljd6i(xbU7b.eszJ2B0a())), Math.round(VVpVRy.dUI84(xbU7b.eszJ2B0a()))), this.ca3iT, null, this.bBHqyf, 0, this.i2VlO, 328, null);
    }

    public /* synthetic */ MY3jR(ZwLPSrZ zwLPSrZ, long j10, long j11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(zwLPSrZ, (i10 & 2) != 0 ? SFMiYa.aXYSYCVY.eszJ2B0a() : j10, (i10 & 4) != 0 ? O5Z56VT6.eszJ2B0a(zwLPSrZ.getWidth(), zwLPSrZ.getHeight()) : j11, null);
    }

    public MY3jR(ZwLPSrZ zwLPSrZ, long j10, long j11) {
        this.vskcqLTQ = zwLPSrZ;
        this.pz7TsV = j10;
        this.dNE3s = j11;
        this.i2VlO = JyjRhy.eszJ2B0a.eszJ2B0a();
        this.zigsCJW = q1ORKN(j10, j11);
        this.ca3iT = 1.0f;
    }
}
