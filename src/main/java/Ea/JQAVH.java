package Ea;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JQAVH implements LksRT6 {
    public static String eLbhX59K(Aa.Bv3FS bv3FS) {
        return VVpVRy.eszJ2B0a(bv3FS);
    }

    @Override // Ea.LksRT6
    public final Jg4Z0Io9 aXYSYCVY(Aa.Bv3FS bv3FS) {
        return new GU39Hcg(eLbhX59K(bv3FS), IMpOqqn.oZ7qYn(bv3FS.readUnsignedShort()), bv3FS.readUnsignedShort());
    }

    @Override // Ea.LksRT6
    public final H8UuVVi eszJ2B0a(Aa.Bv3FS bv3FS) throws Throwable {
        int i10 = bv3FS.readerIndex();
        String strELbhX59K = eLbhX59K(bv3FS);
        int iWriterIndex = bv3FS.writerIndex();
        if (iWriterIndex - bv3FS.readerIndex() < 10) {
            bv3FS.readerIndex(i10);
            return null;
        }
        IMpOqqn iMpOqqnOZ7qYn = IMpOqqn.oZ7qYn(bv3FS.readUnsignedShort());
        int unsignedShort = bv3FS.readUnsignedShort();
        long unsignedInt = bv3FS.readUnsignedInt();
        int unsignedShort2 = bv3FS.readUnsignedShort();
        int i11 = bv3FS.readerIndex();
        if (iWriterIndex - i11 < unsignedShort2) {
            bv3FS.readerIndex(i10);
            return null;
        }
        H8UuVVi h8UuVViIvfTYNl = ivfTYNl(strELbhX59K, iMpOqqnOZ7qYn, unsignedShort, unsignedInt, bv3FS, i11, unsignedShort2);
        bv3FS.readerIndex(i11 + unsignedShort2);
        return h8UuVViIvfTYNl;
    }

    public H8UuVVi ivfTYNl(String str, IMpOqqn iMpOqqn, int i10, long j10, Aa.Bv3FS bv3FS, int i11, int i12) throws Throwable {
        Throwable th2;
        Aa.Bv3FS bv3FSBuffer;
        if (iMpOqqn == IMpOqqn.pz7TsV) {
            return new XbU7b(str, i10, j10, zDWsfFRp(bv3FS.duplicate().setIndex(i11, i12 + i11)));
        }
        if (iMpOqqn == IMpOqqn.fdmP9GD || iMpOqqn == IMpOqqn.xINpNt2d) {
            Aa.Bv3FS bv3FSAXYSYCVY = VVpVRy.aXYSYCVY(bv3FS.duplicate().setIndex(i11, i11 + i12));
            try {
                return new HicDZW(str, iMpOqqn, i10, j10, bv3FSAXYSYCVY);
            } catch (Throwable th3) {
                if (bv3FSAXYSYCVY == null) {
                    throw th3;
                }
                bv3FSAXYSYCVY.release();
                throw th3;
            }
        }
        if (iMpOqqn != IMpOqqn.dNE3s) {
            Aa.Bv3FS bv3FSRetainedDuplicate = bv3FS.retainedDuplicate();
            try {
                bv3FSRetainedDuplicate.setIndex(i11, i12 + i11);
                return new HicDZW(str, iMpOqqn, i10, j10, bv3FSRetainedDuplicate);
            } catch (Throwable th4) {
                if (bv3FSRetainedDuplicate == null) {
                    throw th4;
                }
                bv3FSRetainedDuplicate.release();
                throw th4;
            }
        }
        if (i12 < 3) {
            throw new Da.RFQ3AA8("MX record RDATA is too short: " + i12);
        }
        int unsignedShort = bv3FS.getUnsignedShort(i11);
        Aa.Bv3FS bv3FS2 = null;
        try {
            Aa.Bv3FS bv3FSAXYSYCVY2 = VVpVRy.aXYSYCVY(bv3FS.duplicate().setIndex(i11 + 2, i11 + i12));
            try {
                bv3FSBuffer = bv3FS.alloc().buffer(bv3FSAXYSYCVY2.readableBytes() + 2);
                try {
                    bv3FSBuffer.writeShort(unsignedShort);
                    bv3FSBuffer.writeBytes(bv3FSAXYSYCVY2);
                    HicDZW hicDZW = new HicDZW(str, iMpOqqn, i10, j10, bv3FSBuffer);
                    bv3FSAXYSYCVY2.release();
                    return hicDZW;
                } catch (Throwable th5) {
                    th2 = th5;
                    bv3FS2 = bv3FSAXYSYCVY2;
                    if (bv3FS2 != null) {
                        bv3FS2.release();
                    }
                    if (bv3FSBuffer == null) {
                        throw th2;
                    }
                    bv3FSBuffer.release();
                    throw th2;
                }
            } catch (Throwable th6) {
                th2 = th6;
                bv3FSBuffer = null;
            }
        } catch (Throwable th7) {
            th2 = th7;
            bv3FSBuffer = null;
        }
    }

    public String zDWsfFRp(Aa.Bv3FS bv3FS) {
        return eLbhX59K(bv3FS);
    }
}
