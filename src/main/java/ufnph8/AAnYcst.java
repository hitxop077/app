package ufnph8;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements qxcom4.MY3jR.InterfaceC2212MY3jR {
    public final hw7y7j.AAnYcst aXYSYCVY;
    public final hw7y7j.LNd998w eszJ2B0a;

    public AAnYcst(hw7y7j.LNd998w lNd998w, hw7y7j.AAnYcst aAnYcst) {
        this.eszJ2B0a = lNd998w;
        this.aXYSYCVY = aAnYcst;
    }

    @Override // qxcom4.MY3jR.InterfaceC2212MY3jR
    public Bitmap aXYSYCVY(int i10, int i11, Bitmap.Config config) {
        return this.eszJ2B0a.ivfTYNl(i10, i11, config);
    }

    @Override // qxcom4.MY3jR.InterfaceC2212MY3jR
    public void eLbhX59K(Bitmap bitmap) {
        this.eszJ2B0a.eLbhX59K(bitmap);
    }

    @Override // qxcom4.MY3jR.InterfaceC2212MY3jR
    public byte[] eszJ2B0a(int i10) {
        hw7y7j.AAnYcst aAnYcst = this.aXYSYCVY;
        return aAnYcst == null ? new byte[i10] : (byte[]) aAnYcst.eLbhX59K(i10, byte[].class);
    }

    @Override // qxcom4.MY3jR.InterfaceC2212MY3jR
    public void ivfTYNl(byte[] bArr) {
        hw7y7j.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst == null) {
            return;
        }
        aAnYcst.put(bArr);
    }

    @Override // qxcom4.MY3jR.InterfaceC2212MY3jR
    public void osx7Pl0E(int[] iArr) {
        hw7y7j.AAnYcst aAnYcst = this.aXYSYCVY;
        if (aAnYcst == null) {
            return;
        }
        aAnYcst.put(iArr);
    }

    @Override // qxcom4.MY3jR.InterfaceC2212MY3jR
    public int[] zDWsfFRp(int i10) {
        hw7y7j.AAnYcst aAnYcst = this.aXYSYCVY;
        return aAnYcst == null ? new int[i10] : (int[]) aAnYcst.eLbhX59K(i10, int[].class);
    }
}
