package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.drawscope.XbU7b;
import fu36n3.VVpVRy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 extends LNd998w {
    public CpUzy dNE3s;
    public final long i2VlO;
    public float pz7TsV;
    public final long vskcqLTQ;

    public /* synthetic */ RFQ3AA8(long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean aXYSYCVY(CpUzy cpUzy) {
        this.dNE3s = cpUzy;
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RFQ3AA8) && ANa7XE.yxejkub(this.vskcqLTQ, ((RFQ3AA8) obj).vskcqLTQ);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public boolean eszJ2B0a(float f10) {
        this.pz7TsV = f10;
        return true;
    }

    public int hashCode() {
        return ANa7XE.n84TFkA9(this.vskcqLTQ);
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        return this.i2VlO;
    }

    public String toString() {
        return "ColorPainter(color=" + ((Object) ANa7XE.bsO5Vo(this.vskcqLTQ)) + ')';
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(XbU7b xbU7b) {
        XbU7b.rE2D9ww(xbU7b, this.vskcqLTQ, 0L, 0L, this.pz7TsV, null, this.dNE3s, 0, 86, null);
    }

    public RFQ3AA8(long j10) {
        this.vskcqLTQ = j10;
        this.pz7TsV = 1.0f;
        this.i2VlO = VVpVRy.aXYSYCVY.eszJ2B0a();
    }
}
