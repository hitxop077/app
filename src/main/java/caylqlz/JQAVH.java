package caylqlz;

import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements Bv3FS.AAnYcst {
    public boolean aXYSYCVY;
    public int eszJ2B0a = 0;
    public boolean eLbhX59K = true;

    @Override // caylqlz.Bv3FS.AAnYcst
    public Bv3FS eszJ2B0a(Bv3FS.MY3jR mY3jR) {
        int i10 = this.eszJ2B0a;
        if ((i10 != 1 || YcaGN.eszJ2B0a < 23) && (i10 != 0 || YcaGN.eszJ2B0a < 31)) {
            return new AliKj1I.AAnYcst().eszJ2B0a(mY3jR);
        }
        int iRjljd6i = t3jmd7k.XR9Xco.rjljd6i(mY3jR.eLbhX59K.ca3iT);
        String strValueOf = String.valueOf(YcaGN.zlPyDfl(iRjljd6i));
        t3jmd7k.O5Z56VT6.osx7Pl0E("DMCodecAdapterFactory", strValueOf.length() != 0 ? "Creating an asynchronous MediaCodec adapter for track type ".concat(strValueOf) : new String("Creating an asynchronous MediaCodec adapter for track type "));
        return new AAnYcst.C0785AAnYcst(iRjljd6i, this.aXYSYCVY, this.eLbhX59K).eszJ2B0a(mY3jR);
    }
}
