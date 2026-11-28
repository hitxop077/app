package coil3.compose;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Bv3FS extends androidx.compose.ui.graphics.painter.LNd998w {
    public final coil3.SFMiYa vskcqLTQ;

    public Bv3FS(coil3.SFMiYa sFMiYa) {
        this.vskcqLTQ = sFMiYa;
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public long oZ7qYn() {
        int width = this.vskcqLTQ.getWidth();
        float f10 = width > 0 ? width : Float.NaN;
        int height = this.vskcqLTQ.getHeight();
        return fu36n3.VVpVRy.zDWsfFRp((((long) Float.floatToRawIntBits(height > 0 ? height : Float.NaN)) & 4294967295L) | (((long) Float.floatToRawIntBits(f10)) << 32));
    }

    @Override // androidx.compose.ui.graphics.painter.LNd998w
    public void zPJpxWz(androidx.compose.ui.graphics.drawscope.XbU7b xbU7b) {
        int width = this.vskcqLTQ.getWidth();
        float fIntBitsToFloat = width > 0 ? Float.intBitsToFloat((int) (xbU7b.eszJ2B0a() >> 32)) / width : 1.0f;
        int height = this.vskcqLTQ.getHeight();
        float fIntBitsToFloat2 = height > 0 ? Float.intBitsToFloat((int) (xbU7b.eszJ2B0a() & 4294967295L)) / height : 1.0f;
        long jELbhX59K = fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
        androidx.compose.ui.graphics.drawscope.LNd998w lNd998wOG3PNj = xbU7b.oG3PNj();
        long jEszJ2B0a = lNd998wOG3PNj.eszJ2B0a();
        lNd998wOG3PNj.zDWsfFRp().c1pvtY();
        try {
            lNd998wOG3PNj.dUI84().osx7Pl0E(fIntBitsToFloat, fIntBitsToFloat2, jELbhX59K);
            this.vskcqLTQ.eLbhX59K(VVpVRy.eLbhX59K(xbU7b.oG3PNj().zDWsfFRp()));
        } finally {
            lNd998wOG3PNj.zDWsfFRp().rJCQt16();
            lNd998wOG3PNj.ivfTYNl(jEszJ2B0a);
        }
    }
}
