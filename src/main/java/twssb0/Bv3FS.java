package twssb0;

import java.nio.ByteBuffer;
import java.util.UUID;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public final int aXYSYCVY;
        public final byte[] eLbhX59K;
        public final UUID eszJ2B0a;

        public MY3jR(UUID uuid, int i10, byte[] bArr) {
            this.eszJ2B0a = uuid;
            this.aXYSYCVY = i10;
            this.eLbhX59K = bArr;
        }
    }

    public static byte[] aXYSYCVY(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    public static int dUI84(byte[] bArr) {
        MY3jR mY3jRZDWsfFRp = zDWsfFRp(bArr);
        if (mY3jRZDWsfFRp == null) {
            return -1;
        }
        return mY3jRZDWsfFRp.aXYSYCVY;
    }

    public static boolean eLbhX59K(byte[] bArr) {
        return zDWsfFRp(bArr) != null;
    }

    public static byte[] eszJ2B0a(UUID uuid, byte[] bArr) {
        return aXYSYCVY(uuid, null, bArr);
    }

    public static byte[] ivfTYNl(byte[] bArr, UUID uuid) {
        MY3jR mY3jRZDWsfFRp = zDWsfFRp(bArr);
        if (mY3jRZDWsfFRp == null) {
            return null;
        }
        if (uuid.equals(mY3jRZDWsfFRp.eszJ2B0a)) {
            return mY3jRZDWsfFRp.eLbhX59K;
        }
        String strValueOf = String.valueOf(uuid);
        String strValueOf2 = String.valueOf(mY3jRZDWsfFRp.eszJ2B0a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 33 + strValueOf2.length());
        sb2.append("UUID mismatch. Expected: ");
        sb2.append(strValueOf);
        sb2.append(", got: ");
        sb2.append(strValueOf2);
        sb2.append(".");
        O5Z56VT6.rjljd6i("PsshAtomUtil", sb2.toString());
        return null;
    }

    public static UUID osx7Pl0E(byte[] bArr) {
        MY3jR mY3jRZDWsfFRp = zDWsfFRp(bArr);
        if (mY3jRZDWsfFRp == null) {
            return null;
        }
        return mY3jRZDWsfFRp.eszJ2B0a;
    }

    public static MY3jR zDWsfFRp(byte[] bArr) {
        ZKBAd zKBAd = new ZKBAd(bArr);
        if (zKBAd.osx7Pl0E() < 32) {
            return null;
        }
        zKBAd.fIz14cTt(0);
        if (zKBAd.uYRSwDm() != zKBAd.eszJ2B0a() + 4 || zKBAd.uYRSwDm() != 1886614376) {
            return null;
        }
        int iELbhX59K = twssb0.MY3jR.eLbhX59K(zKBAd.uYRSwDm());
        if (iELbhX59K > 1) {
            StringBuilder sb2 = new StringBuilder(37);
            sb2.append("Unsupported pssh version: ");
            sb2.append(iELbhX59K);
            O5Z56VT6.rjljd6i("PsshAtomUtil", sb2.toString());
            return null;
        }
        UUID uuid = new UUID(zKBAd.sMxPLer(), zKBAd.sMxPLer());
        if (iELbhX59K == 1) {
            zKBAd.sVizei(zKBAd.egsKh() * 16);
        }
        int iEgsKh = zKBAd.egsKh();
        if (iEgsKh != zKBAd.eszJ2B0a()) {
            return null;
        }
        byte[] bArr2 = new byte[iEgsKh];
        zKBAd.zPJpxWz(bArr2, 0, iEgsKh);
        return new MY3jR(uuid, iELbhX59K, bArr2);
    }
}
