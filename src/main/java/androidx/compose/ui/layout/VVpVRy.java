package androidx.compose.ui.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy implements QChIE25g {
    public final AXWzg4r gmzPK;
    public final Gyx10a njNibPNp;
    public final O5Z56VT6 vo5p9AUA;

    public VVpVRy(Gyx10a gyx10a, O5Z56VT6 o5z56vt6, AXWzg4r aXWzg4r) {
        this.njNibPNp = gyx10a;
        this.vo5p9AUA = o5z56vt6;
        this.gmzPK = aXWzg4r;
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int ax4dV(int i10) {
        return this.njNibPNp.ax4dV(i10);
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int gOqrBax(int i10) {
        return this.njNibPNp.gOqrBax(i10);
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int oFBLnx7(int i10) {
        return this.njNibPNp.oFBLnx7(i10);
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public Object osx7Pl0E() {
        return this.njNibPNp.osx7Pl0E();
    }

    @Override // androidx.compose.ui.layout.QChIE25g
    public CuakH3s9 pIeOLUO0(long j10) {
        if (this.gmzPK == AXWzg4r.Width) {
            return new U080F(this.vo5p9AUA == O5Z56VT6.Max ? this.njNibPNp.ax4dV(fxz8mb.AAnYcst.qLLw0g(j10)) : this.njNibPNp.zgyCN88q(fxz8mb.AAnYcst.qLLw0g(j10)), fxz8mb.AAnYcst.dUI84(j10) ? fxz8mb.AAnYcst.qLLw0g(j10) : 32767);
        }
        return new U080F(fxz8mb.AAnYcst.oZ7qYn(j10) ? fxz8mb.AAnYcst.q1ORKN(j10) : 32767, this.vo5p9AUA == O5Z56VT6.Max ? this.njNibPNp.gOqrBax(fxz8mb.AAnYcst.q1ORKN(j10)) : this.njNibPNp.oFBLnx7(fxz8mb.AAnYcst.q1ORKN(j10)));
    }

    @Override // androidx.compose.ui.layout.Gyx10a
    public int zgyCN88q(int i10) {
        return this.njNibPNp.zgyCN88q(i10);
    }
}
