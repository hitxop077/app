package pswdyn;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements ImageHeaderParser {
    public static final byte[] eszJ2B0a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] aXYSYCVY = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class AAnYcst {
        public final ByteBuffer eszJ2B0a;

        public AAnYcst(byte[] bArr, int i10) {
            this.eszJ2B0a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
        }

        public int aXYSYCVY(int i10) {
            if (eLbhX59K(i10, 4)) {
                return this.eszJ2B0a.getInt(i10);
            }
            return -1;
        }

        public final boolean eLbhX59K(int i10, int i11) {
            return this.eszJ2B0a.remaining() - i10 >= i11;
        }

        public short eszJ2B0a(int i10) {
            if (eLbhX59K(i10, 2)) {
                return this.eszJ2B0a.getShort(i10);
            }
            return (short) -1;
        }

        public void ivfTYNl(ByteOrder byteOrder) {
            this.eszJ2B0a.order(byteOrder);
        }

        public int zDWsfFRp() {
            return this.eszJ2B0a.remaining();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements RFQ3AA8 {
        public final InputStream eszJ2B0a;

        public LNd998w(InputStream inputStream) {
            this.eszJ2B0a = inputStream;
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public int aXYSYCVY(byte[] bArr, int i10) throws RFQ3AA8.MY3jR {
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10 && (i12 = this.eszJ2B0a.read(bArr, i11, i10 - i11)) != -1) {
                i11 += i12;
            }
            if (i11 == 0 && i12 == -1) {
                throw new RFQ3AA8.MY3jR();
            }
            return i11;
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public short eLbhX59K() throws IOException {
            int i10 = this.eszJ2B0a.read();
            if (i10 != -1) {
                return (short) i10;
            }
            throw new RFQ3AA8.MY3jR();
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public int eszJ2B0a() {
            return (eLbhX59K() << 8) | eLbhX59K();
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public long skip(long j10) throws IOException {
            if (j10 < 0) {
                return 0L;
            }
            long j11 = j10;
            while (j11 > 0) {
                long jSkip = this.eszJ2B0a.skip(j11);
                if (jSkip <= 0) {
                    if (this.eszJ2B0a.read() == -1) {
                        break;
                    }
                    jSkip = 1;
                }
                j11 -= jSkip;
            }
            return j10 - j11;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RFQ3AA8 {
        public final ByteBuffer eszJ2B0a;

        public MY3jR(ByteBuffer byteBuffer) {
            this.eszJ2B0a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public int aXYSYCVY(byte[] bArr, int i10) {
            int iMin = Math.min(i10, this.eszJ2B0a.remaining());
            if (iMin == 0) {
                return -1;
            }
            this.eszJ2B0a.get(bArr, 0, iMin);
            return iMin;
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public short eLbhX59K() throws RFQ3AA8.MY3jR {
            if (this.eszJ2B0a.remaining() >= 1) {
                return (short) (this.eszJ2B0a.get() & UByte.MAX_VALUE);
            }
            throw new RFQ3AA8.MY3jR();
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public int eszJ2B0a() {
            return (eLbhX59K() << 8) | eLbhX59K();
        }

        @Override // pswdyn.Bv3FS.RFQ3AA8
        public long skip(long j10) {
            int iMin = (int) Math.min(this.eszJ2B0a.remaining(), j10);
            ByteBuffer byteBuffer = this.eszJ2B0a;
            byteBuffer.position(byteBuffer.position() + iMin);
            return iMin;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface RFQ3AA8 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends IOException {
            private static final long serialVersionUID = 1;

            public MY3jR() {
                super("Unexpectedly reached end of a file");
            }
        }

        int aXYSYCVY(byte[] bArr, int i10);

        short eLbhX59K();

        int eszJ2B0a();

        long skip(long j10);
    }

    public static int ivfTYNl(int i10, int i11) {
        return i10 + 2 + (i11 * 12);
    }

    public static boolean oZ7qYn(int i10) {
        return (i10 & 65496) == 65496 || i10 == 19789 || i10 == 18761;
    }

    public static int qLLw0g(AAnYcst aAnYcst) {
        ByteOrder byteOrder;
        short sEszJ2B0a = aAnYcst.eszJ2B0a(6);
        if (sEszJ2B0a == 18761) {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        } else if (sEszJ2B0a != 19789) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.BIG_ENDIAN;
        }
        aAnYcst.ivfTYNl(byteOrder);
        int iAXYSYCVY = aAnYcst.aXYSYCVY(10) + 6;
        short sEszJ2B0a2 = aAnYcst.eszJ2B0a(iAXYSYCVY);
        for (int i10 = 0; i10 < sEszJ2B0a2; i10++) {
            int iIvfTYNl = ivfTYNl(iAXYSYCVY, i10);
            if (aAnYcst.eszJ2B0a(iIvfTYNl) == 274) {
                short sEszJ2B0a3 = aAnYcst.eszJ2B0a(iIvfTYNl + 2);
                if (sEszJ2B0a3 < 1 || sEszJ2B0a3 > 12) {
                    Log.isLoggable("DfltImageHeaderParser", 3);
                } else {
                    int iAXYSYCVY2 = aAnYcst.aXYSYCVY(iIvfTYNl + 4);
                    if (iAXYSYCVY2 < 0) {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                    } else {
                        Log.isLoggable("DfltImageHeaderParser", 3);
                        int i11 = iAXYSYCVY2 + aXYSYCVY[sEszJ2B0a3];
                        if (i11 > 4) {
                            Log.isLoggable("DfltImageHeaderParser", 3);
                        } else {
                            int i12 = iIvfTYNl + 8;
                            if (i12 < 0 || i12 > aAnYcst.zDWsfFRp()) {
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            } else {
                                if (i11 >= 0 && i11 + i12 <= aAnYcst.zDWsfFRp()) {
                                    return aAnYcst.eszJ2B0a(i12);
                                }
                                Log.isLoggable("DfltImageHeaderParser", 3);
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType aXYSYCVY(InputStream inputStream) {
        return dUI84(new LNd998w((InputStream) wjvz9nzo.Lx1jI.zDWsfFRp(inputStream)));
    }

    public final ImageHeaderParser.ImageType dUI84(RFQ3AA8 rfq3aa8) {
        try {
            int iEszJ2B0a = rfq3aa8.eszJ2B0a();
            if (iEszJ2B0a == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int iELbhX59K = (iEszJ2B0a << 8) | rfq3aa8.eLbhX59K();
            if (iELbhX59K == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int iELbhX59K2 = (iELbhX59K << 8) | rfq3aa8.eLbhX59K();
            if (iELbhX59K2 == -1991225785) {
                rfq3aa8.skip(21L);
                try {
                    return rfq3aa8.eLbhX59K() >= 3 ? ImageHeaderParser.ImageType.PNG_A : ImageHeaderParser.ImageType.PNG;
                } catch (RFQ3AA8.MY3jR unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            }
            if (iELbhX59K2 != 1380533830) {
                return uTIfLNK0(rfq3aa8, iELbhX59K2);
            }
            rfq3aa8.skip(4L);
            if (((rfq3aa8.eszJ2B0a() << 16) | rfq3aa8.eszJ2B0a()) != 1464156752) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int iEszJ2B0a2 = (rfq3aa8.eszJ2B0a() << 16) | rfq3aa8.eszJ2B0a();
            if ((iEszJ2B0a2 & (-256)) != 1448097792) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
            int i10 = iEszJ2B0a2 & 255;
            if (i10 != 88) {
                if (i10 != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                }
                rfq3aa8.skip(4L);
                return (rfq3aa8.eLbhX59K() & 8) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
            }
            rfq3aa8.skip(4L);
            short sELbhX59K = rfq3aa8.eLbhX59K();
            if ((sELbhX59K & 2) != 0) {
                return ImageHeaderParser.ImageType.ANIMATED_WEBP;
            }
            return (sELbhX59K & 16) != 0 ? ImageHeaderParser.ImageType.WEBP_A : ImageHeaderParser.ImageType.WEBP;
        } catch (RFQ3AA8.MY3jR unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int eLbhX59K(ByteBuffer byteBuffer, hw7y7j.AAnYcst aAnYcst) {
        return osx7Pl0E(new MY3jR((ByteBuffer) wjvz9nzo.Lx1jI.zDWsfFRp(byteBuffer)), (hw7y7j.AAnYcst) wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public int eszJ2B0a(InputStream inputStream, hw7y7j.AAnYcst aAnYcst) {
        return osx7Pl0E(new LNd998w((InputStream) wjvz9nzo.Lx1jI.zDWsfFRp(inputStream)), (hw7y7j.AAnYcst) wjvz9nzo.Lx1jI.zDWsfFRp(aAnYcst));
    }

    public final int osx7Pl0E(RFQ3AA8 rfq3aa8, hw7y7j.AAnYcst aAnYcst) {
        try {
            if (!oZ7qYn(rfq3aa8.eszJ2B0a())) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iZPJpxWz = zPJpxWz(rfq3aa8);
            if (iZPJpxWz == -1) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            byte[] bArr = (byte[]) aAnYcst.eLbhX59K(iZPJpxWz, byte[].class);
            try {
                return q1ORKN(rfq3aa8, bArr, iZPJpxWz);
            } finally {
                aAnYcst.put(bArr);
            }
        } catch (RFQ3AA8.MY3jR unused) {
            return -1;
        }
    }

    public final int q1ORKN(RFQ3AA8 rfq3aa8, byte[] bArr, int i10) {
        if (rfq3aa8.aXYSYCVY(bArr, i10) != i10) {
            Log.isLoggable("DfltImageHeaderParser", 3);
            return -1;
        }
        if (rjljd6i(bArr, i10)) {
            return qLLw0g(new AAnYcst(bArr, i10));
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }

    public final boolean rjljd6i(byte[] bArr, int i10) {
        boolean z10 = bArr != null && i10 > eszJ2B0a.length;
        if (z10) {
            int i11 = 0;
            while (true) {
                byte[] bArr2 = eszJ2B0a;
                if (i11 >= bArr2.length) {
                    break;
                }
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
                i11++;
            }
        }
        return z10;
    }

    public final ImageHeaderParser.ImageType uTIfLNK0(RFQ3AA8 rfq3aa8, int i10) {
        if (((rfq3aa8.eszJ2B0a() << 16) | rfq3aa8.eszJ2B0a()) != 1718909296) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int iEszJ2B0a = (rfq3aa8.eszJ2B0a() << 16) | rfq3aa8.eszJ2B0a();
        if (iEszJ2B0a == 1635150195) {
            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
        }
        int i11 = 0;
        boolean z10 = iEszJ2B0a == 1635150182;
        rfq3aa8.skip(4L);
        int i12 = i10 - 16;
        if (i12 % 4 == 0) {
            while (i11 < 5 && i12 > 0) {
                int iEszJ2B0a2 = (rfq3aa8.eszJ2B0a() << 16) | rfq3aa8.eszJ2B0a();
                if (iEszJ2B0a2 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                if (iEszJ2B0a2 == 1635150182) {
                    z10 = true;
                }
                i11++;
                i12 -= 4;
            }
        }
        return z10 ? ImageHeaderParser.ImageType.AVIF : ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public ImageHeaderParser.ImageType zDWsfFRp(ByteBuffer byteBuffer) {
        return dUI84(new MY3jR((ByteBuffer) wjvz9nzo.Lx1jI.zDWsfFRp(byteBuffer)));
    }

    public final int zPJpxWz(RFQ3AA8 rfq3aa8) {
        while (rfq3aa8.eLbhX59K() == 255) {
            short sELbhX59K = rfq3aa8.eLbhX59K();
            if (sELbhX59K == 218) {
                return -1;
            }
            if (sELbhX59K == 217) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
            int iEszJ2B0a = rfq3aa8.eszJ2B0a() - 2;
            if (sELbhX59K == 225) {
                return iEszJ2B0a;
            }
            long j10 = iEszJ2B0a;
            if (rfq3aa8.skip(j10) != j10) {
                Log.isLoggable("DfltImageHeaderParser", 3);
                return -1;
            }
        }
        Log.isLoggable("DfltImageHeaderParser", 3);
        return -1;
    }
}
