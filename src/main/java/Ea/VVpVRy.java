package Ea;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VVpVRy {
    public static Aa.Bv3FS aXYSYCVY(Aa.Bv3FS bv3FS) throws Throwable {
        String strEszJ2B0a = eszJ2B0a(bv3FS);
        Aa.Bv3FS bv3FSBuffer = bv3FS.alloc().buffer(strEszJ2B0a.length() << 1);
        try {
            eLbhX59K(strEszJ2B0a, bv3FSBuffer);
            return bv3FSBuffer;
        } catch (Throwable th2) {
            bv3FSBuffer.release();
            p269io.netty.util.internal.U080F.o2Yc6s8(th2);
            return bv3FSBuffer;
        }
    }

    public static void eLbhX59K(String str, Aa.Bv3FS bv3FS) {
        if (".".equals(str)) {
            bv3FS.writeByte(0);
            return;
        }
        String[] strArrSplit = str.split("\\.");
        int i10 = 0;
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            String str2 = strArrSplit[i11];
            int length = str2.length();
            if (length == 0) {
                if (i11 == strArrSplit.length - 1) {
                    break;
                }
                throw new IllegalArgumentException("DNS name contains empty label: " + str);
            }
            if (length > 63) {
                throw new IllegalArgumentException("DNS label length " + length + " exceeds maximum of 63: " + str);
            }
            int iIndexOf = str2.indexOf(0);
            if (iIndexOf != -1) {
                throw new IllegalArgumentException("DNS label contains null byte at index " + iIndexOf);
            }
            i10 += length + 1;
            if (i10 > 255) {
                throw new IllegalArgumentException("DNS name exceeds maximum length of 255: " + str);
            }
            bv3FS.writeByte(length);
            Aa.U080F.oyaOvpOs(bv3FS, str2);
        }
        bv3FS.writeByte(0);
    }

    public static String eszJ2B0a(Aa.Bv3FS bv3FS) {
        int iWriterIndex = bv3FS.writerIndex();
        int i10 = bv3FS.readableBytes();
        if (i10 == 0) {
            return ".";
        }
        StringBuilder sb2 = new StringBuilder(i10 << 1);
        int i11 = 0;
        int i12 = -1;
        while (bv3FS.isReadable()) {
            short unsignedByte = bv3FS.readUnsignedByte();
            if ((unsignedByte & 192) != 192) {
                if (unsignedByte == 0) {
                    break;
                }
                if (!bv3FS.isReadable(unsignedByte)) {
                    throw new Da.RFQ3AA8("truncated label in a name");
                }
                if (unsignedByte > 63) {
                    throw new Da.XbU7b("label must be <= 63 but was " + ((int) unsignedByte));
                }
                sb2.append(bv3FS.toString(bv3FS.readerIndex(), unsignedByte, p269io.netty.util.HicDZW.zDWsfFRp));
                sb2.append('.');
                bv3FS.skipBytes(unsignedByte);
                if (sb2.length() > 255) {
                    throw new Da.XbU7b("domain name must be <= 255 but was " + sb2.length());
                }
            } else {
                if (i12 == -1) {
                    i12 = bv3FS.readerIndex() + 1;
                }
                if (!bv3FS.isReadable()) {
                    throw new Da.RFQ3AA8("truncated pointer in a name");
                }
                int unsignedByte2 = ((unsignedByte & 63) << 8) | bv3FS.readUnsignedByte();
                if (unsignedByte2 >= iWriterIndex) {
                    throw new Da.RFQ3AA8("name has an out-of-range pointer");
                }
                bv3FS.readerIndex(unsignedByte2);
                i11 += 2;
                if (i11 >= iWriterIndex) {
                    throw new Da.RFQ3AA8("name contains a loop.");
                }
            }
        }
        if (i12 != -1) {
            bv3FS.readerIndex(i12);
        }
        if (sb2.length() == 0) {
            return ".";
        }
        if (sb2.charAt(sb2.length() - 1) != '.') {
            sb2.append('.');
        }
        return sb2.toString();
    }
}
