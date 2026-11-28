package Ea;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Lx1jI implements RkdvoZ {
    public static final Class[] aXYSYCVY = {Jg4Z0Io9.class, O5Z56VT6.class, Gyx10a.class, NUIvmoc.class, XR9Xco.class};

    @Override // Ea.RkdvoZ
    public final void aXYSYCVY(Jg4Z0Io9 jg4Z0Io9, Aa.Bv3FS bv3FS) {
        eLbhX59K(jg4Z0Io9.name(), bv3FS);
        bv3FS.writeShort(jg4Z0Io9.eszJ2B0a().osx7Pl0E());
        bv3FS.writeShort(jg4Z0Io9.zDWsfFRp());
    }

    public final void dUI84(H8UuVVi h8UuVVi, Aa.Bv3FS bv3FS) {
        eLbhX59K(h8UuVVi.name(), bv3FS);
        bv3FS.writeShort(h8UuVVi.eszJ2B0a().osx7Pl0E());
        bv3FS.writeShort(h8UuVVi.zDWsfFRp());
        bv3FS.writeInt((int) h8UuVVi.aXYSYCVY());
    }

    public void eLbhX59K(String str, Aa.Bv3FS bv3FS) {
        VVpVRy.eLbhX59K(str, bv3FS);
    }

    @Override // Ea.RkdvoZ
    public void eszJ2B0a(H8UuVVi h8UuVVi, Aa.Bv3FS bv3FS) {
        if (h8UuVVi instanceof Jg4Z0Io9) {
            aXYSYCVY((Jg4Z0Io9) h8UuVVi, bv3FS);
            return;
        }
        if (h8UuVVi instanceof O5Z56VT6) {
            ivfTYNl((O5Z56VT6) h8UuVVi, bv3FS);
        } else if (h8UuVVi instanceof NUIvmoc) {
            zDWsfFRp((NUIvmoc) h8UuVVi, bv3FS);
        } else {
            if (!(h8UuVVi instanceof XR9Xco)) {
                throw new Da.W7Cnq5(h8UuVVi, (Class<?>[]) aXYSYCVY);
            }
            osx7Pl0E((XR9Xco) h8UuVVi, bv3FS);
        }
    }

    public final void ivfTYNl(O5Z56VT6 o5z56vt6, Aa.Bv3FS bv3FS) {
        dUI84(o5z56vt6, bv3FS);
        int iWriterIndex = bv3FS.writerIndex();
        int i10 = iWriterIndex + 2;
        bv3FS.writerIndex(i10);
        eLbhX59K(o5z56vt6.eLbhX59K(), bv3FS);
        bv3FS.setShort(iWriterIndex, bv3FS.writerIndex() - i10);
    }

    public final void osx7Pl0E(XR9Xco xR9Xco, Aa.Bv3FS bv3FS) {
        dUI84(xR9Xco, bv3FS);
        Aa.Bv3FS bv3FSQ1ORKN = xR9Xco.q1ORKN();
        int i10 = bv3FSQ1ORKN.readableBytes();
        bv3FS.writeShort(i10);
        bv3FS.writeBytes(bv3FSQ1ORKN, bv3FSQ1ORKN.readerIndex(), i10);
    }

    public final void zDWsfFRp(NUIvmoc nUIvmoc, Aa.Bv3FS bv3FS) {
        dUI84(nUIvmoc, bv3FS);
        bv3FS.writeShort(0);
    }
}
