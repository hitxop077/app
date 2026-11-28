package irvr1b;

import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.UShort;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW extends FilterOutputStream {
    public static final byte[] vskcqLTQ = "Exif\u0000\u0000".getBytes(W7Cnq5.ivfTYNl);
    public int fdmP9GD;
    public final ByteBuffer gmzPK;
    public final GU39Hcg njNibPNp;
    public final byte[] vo5p9AUA;
    public int xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static boolean eszJ2B0a(short s10) {
            return (s10 < -64 || s10 > -49 || s10 == -60 || s10 == -56 || s10 == -52) ? false : true;
        }
    }

    public HicDZW(OutputStream outputStream, GU39Hcg gU39Hcg) {
        super(new BufferedOutputStream(outputStream, 65536));
        this.vo5p9AUA = new byte[1];
        this.gmzPK = ByteBuffer.allocate(4);
        this.zYD7SXW6 = 0;
        this.njNibPNp = gU39Hcg;
    }

    public final int eszJ2B0a(int i10, byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, i10 - this.gmzPK.position());
        this.gmzPK.put(bArr, i11, iMin);
        return iMin;
    }

    public final void ivfTYNl(AAnYcst aAnYcst) throws IOException {
        JQAVH[][] jqavhArr = GU39Hcg.rjljd6i;
        int[] iArr = new int[jqavhArr.length];
        int[] iArr2 = new int[jqavhArr.length];
        for (JQAVH jqavh : GU39Hcg.dUI84) {
            for (int i10 = 0; i10 < GU39Hcg.rjljd6i.length; i10++) {
                this.njNibPNp.zDWsfFRp(i10).remove(jqavh.aXYSYCVY);
            }
        }
        if (!this.njNibPNp.zDWsfFRp(1).isEmpty()) {
            this.njNibPNp.zDWsfFRp(0).put(GU39Hcg.dUI84[1].aXYSYCVY, W7Cnq5.osx7Pl0E(0L, this.njNibPNp.ivfTYNl()));
        }
        if (!this.njNibPNp.zDWsfFRp(2).isEmpty()) {
            this.njNibPNp.zDWsfFRp(0).put(GU39Hcg.dUI84[2].aXYSYCVY, W7Cnq5.osx7Pl0E(0L, this.njNibPNp.ivfTYNl()));
        }
        if (!this.njNibPNp.zDWsfFRp(3).isEmpty()) {
            this.njNibPNp.zDWsfFRp(1).put(GU39Hcg.dUI84[3].aXYSYCVY, W7Cnq5.osx7Pl0E(0L, this.njNibPNp.ivfTYNl()));
        }
        for (int i11 = 0; i11 < GU39Hcg.rjljd6i.length; i11++) {
            Iterator it2 = this.njNibPNp.zDWsfFRp(i11).entrySet().iterator();
            int i12 = 0;
            while (it2.hasNext()) {
                int iZPJpxWz = ((W7Cnq5) ((Map.Entry) it2.next()).getValue()).zPJpxWz();
                if (iZPJpxWz > 4) {
                    i12 += iZPJpxWz;
                }
            }
            iArr2[i11] = iArr2[i11] + i12;
        }
        int size = 8;
        for (int i13 = 0; i13 < GU39Hcg.rjljd6i.length; i13++) {
            if (!this.njNibPNp.zDWsfFRp(i13).isEmpty()) {
                iArr[i13] = size;
                size += (this.njNibPNp.zDWsfFRp(i13).size() * 12) + 6 + iArr2[i13];
            }
        }
        int i14 = size + 8;
        if (!this.njNibPNp.zDWsfFRp(1).isEmpty()) {
            this.njNibPNp.zDWsfFRp(0).put(GU39Hcg.dUI84[1].aXYSYCVY, W7Cnq5.osx7Pl0E(iArr[1], this.njNibPNp.ivfTYNl()));
        }
        if (!this.njNibPNp.zDWsfFRp(2).isEmpty()) {
            this.njNibPNp.zDWsfFRp(0).put(GU39Hcg.dUI84[2].aXYSYCVY, W7Cnq5.osx7Pl0E(iArr[2], this.njNibPNp.ivfTYNl()));
        }
        if (!this.njNibPNp.zDWsfFRp(3).isEmpty()) {
            this.njNibPNp.zDWsfFRp(1).put(GU39Hcg.dUI84[3].aXYSYCVY, W7Cnq5.osx7Pl0E(iArr[3], this.njNibPNp.ivfTYNl()));
        }
        aAnYcst.rjljd6i(i14);
        aAnYcst.write(vskcqLTQ);
        aAnYcst.dUI84(this.njNibPNp.ivfTYNl() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        aAnYcst.eszJ2B0a(this.njNibPNp.ivfTYNl());
        aAnYcst.rjljd6i(42);
        aAnYcst.oZ7qYn(8L);
        for (int i15 = 0; i15 < GU39Hcg.rjljd6i.length; i15++) {
            if (!this.njNibPNp.zDWsfFRp(i15).isEmpty()) {
                aAnYcst.rjljd6i(this.njNibPNp.zDWsfFRp(i15).size());
                int size2 = iArr[i15] + 2 + (this.njNibPNp.zDWsfFRp(i15).size() * 12) + 4;
                for (Map.Entry entry : this.njNibPNp.zDWsfFRp(i15).entrySet()) {
                    int i16 = ((JQAVH) wodoxfe.HicDZW.oZ7qYn((JQAVH) ((HashMap) GU39Hcg.AAnYcst.osx7Pl0E.get(i15)).get(entry.getKey()), "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.")).eszJ2B0a;
                    W7Cnq5 w7Cnq5 = (W7Cnq5) entry.getValue();
                    int iZPJpxWz2 = w7Cnq5.zPJpxWz();
                    aAnYcst.rjljd6i(i16);
                    aAnYcst.rjljd6i(w7Cnq5.eszJ2B0a);
                    aAnYcst.osx7Pl0E(w7Cnq5.aXYSYCVY);
                    if (iZPJpxWz2 > 4) {
                        aAnYcst.oZ7qYn(size2);
                        size2 += iZPJpxWz2;
                    } else {
                        aAnYcst.write(w7Cnq5.zDWsfFRp);
                        if (iZPJpxWz2 < 4) {
                            while (iZPJpxWz2 < 4) {
                                aAnYcst.ivfTYNl(0);
                                iZPJpxWz2++;
                            }
                        }
                    }
                }
                aAnYcst.oZ7qYn(0L);
                Iterator it3 = this.njNibPNp.zDWsfFRp(i15).entrySet().iterator();
                while (it3.hasNext()) {
                    byte[] bArr = ((W7Cnq5) ((Map.Entry) it3.next()).getValue()).zDWsfFRp;
                    if (bArr.length > 4) {
                        aAnYcst.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        aAnYcst.eszJ2B0a(ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        while (true) {
            int i12 = this.xINpNt2d;
            if ((i12 <= 0 && this.fdmP9GD <= 0 && this.zYD7SXW6 == 2) || i11 <= 0) {
                break;
            }
            if (i12 > 0) {
                int iMin = Math.min(i11, i12);
                i11 -= iMin;
                this.xINpNt2d -= iMin;
                i10 += iMin;
            }
            int i13 = this.fdmP9GD;
            if (i13 > 0) {
                int iMin2 = Math.min(i11, i13);
                ((FilterOutputStream) this).out.write(bArr, i10, iMin2);
                i11 -= iMin2;
                this.fdmP9GD -= iMin2;
                i10 += iMin2;
            }
            if (i11 == 0) {
                return;
            }
            int i14 = this.zYD7SXW6;
            if (i14 == 0) {
                int iEszJ2B0a = eszJ2B0a(2, bArr, i10, i11);
                i10 += iEszJ2B0a;
                i11 -= iEszJ2B0a;
                if (this.gmzPK.position() < 2) {
                    return;
                }
                this.gmzPK.rewind();
                if (this.gmzPK.getShort() != -40) {
                    throw new IOException("Not a valid jpeg image, cannot write exif");
                }
                ((FilterOutputStream) this).out.write(this.gmzPK.array(), 0, 2);
                this.zYD7SXW6 = 1;
                this.gmzPK.rewind();
                AAnYcst aAnYcst = new AAnYcst(((FilterOutputStream) this).out, ByteOrder.BIG_ENDIAN);
                aAnYcst.dUI84((short) -31);
                ivfTYNl(aAnYcst);
            } else if (i14 != 1) {
                continue;
            } else {
                int iEszJ2B0a2 = eszJ2B0a(4, bArr, i10, i11);
                i10 += iEszJ2B0a2;
                i11 -= iEszJ2B0a2;
                if (this.gmzPK.position() == 2 && this.gmzPK.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(this.gmzPK.array(), 0, 2);
                    this.gmzPK.rewind();
                }
                if (this.gmzPK.position() < 4) {
                    return;
                }
                this.gmzPK.rewind();
                short s10 = this.gmzPK.getShort();
                if (s10 == -31) {
                    this.xINpNt2d = (this.gmzPK.getShort() & UShort.MAX_VALUE) - 2;
                    this.zYD7SXW6 = 2;
                } else if (MY3jR.eszJ2B0a(s10)) {
                    ((FilterOutputStream) this).out.write(this.gmzPK.array(), 0, 4);
                    this.zYD7SXW6 = 2;
                } else {
                    ((FilterOutputStream) this).out.write(this.gmzPK.array(), 0, 4);
                    this.fdmP9GD = (this.gmzPK.getShort() & UShort.MAX_VALUE) - 2;
                }
                this.gmzPK.rewind();
            }
        }
        if (i11 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i10, i11);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.vo5p9AUA;
        bArr[0] = (byte) (i10 & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
