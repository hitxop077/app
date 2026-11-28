package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UvR31Td extends RNKsLmd {
    public final Qq2TyU2J aXYSYCVY;

    public UvR31Td(Class cls, int i10) {
        super(cls);
        this.aXYSYCVY = Qq2TyU2J.eszJ2B0a(0, i10);
    }

    public final RkdvoZ aXYSYCVY(byte[] bArr) {
        return eszJ2B0a(RkdvoZ.sMxPLer(bArr));
    }

    public RkdvoZ eLbhX59K(AliKj1I aliKj1I) {
        throw new IllegalStateException("unexpected implicit constructed encoding");
    }

    public final RkdvoZ eszJ2B0a(RkdvoZ rkdvoZ) {
        if (this.eszJ2B0a.isInstance(rkdvoZ)) {
            return rkdvoZ;
        }
        throw new IllegalStateException("unexpected object: " + rkdvoZ.getClass().getName());
    }

    public final RkdvoZ ivfTYNl(AfGFIA afGFIA, boolean z10) {
        return eszJ2B0a(QLaNltKD.eszJ2B0a(afGFIA).ydGaB1bU(z10, this));
    }

    public RkdvoZ zDWsfFRp(BcXKTU bcXKTU) {
        throw new IllegalStateException("unexpected implicit primitive encoding");
    }
}
