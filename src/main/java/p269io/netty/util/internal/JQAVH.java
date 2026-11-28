package p269io.netty.util.internal;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.UByte;
import p269io.netty.util.Gyx10a;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class JQAVH {
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(JQAVH.class);

    public static int aXYSYCVY(InetAddress inetAddress, InetAddress inetAddress2) {
        return dUI84(inetAddress) - dUI84(inetAddress2);
    }

    public static int dUI84(InetAddress inetAddress) {
        if (inetAddress.isAnyLocalAddress() || inetAddress.isLoopbackAddress()) {
            return 0;
        }
        if (inetAddress.isMulticastAddress()) {
            return 1;
        }
        if (inetAddress.isLinkLocalAddress()) {
            return 2;
        }
        return inetAddress.isSiteLocalAddress() ? 3 : 4;
    }

    public static int eLbhX59K(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null && bArr2.length >= 6) {
            for (byte b10 : bArr2) {
                if (b10 != 0 && b10 != 1) {
                    byte b11 = bArr2[0];
                    if ((b11 & 1) != 0) {
                        return 1;
                    }
                    if ((b11 & 2) == 0) {
                        return (bArr.length == 0 || (bArr[0] & 2) != 0) ? -1 : 0;
                    }
                    return (bArr.length == 0 || (bArr[0] & 2) != 0) ? 0 : 1;
                }
            }
        }
        return 1;
    }

    public static byte[] eszJ2B0a() {
        int iAXYSYCVY;
        byte[] bArr = XbU7b.aXYSYCVY;
        InetAddress inetAddress = Gyx10a.eszJ2B0a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (NetworkInterface networkInterface : Gyx10a.ivfTYNl) {
            Enumeration enumerationAXYSYCVY = XR9Xco.aXYSYCVY(networkInterface);
            if (enumerationAXYSYCVY.hasMoreElements()) {
                InetAddress inetAddress2 = (InetAddress) enumerationAXYSYCVY.nextElement();
                if (!inetAddress2.isLoopbackAddress()) {
                    linkedHashMap.put(networkInterface, inetAddress2);
                }
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            NetworkInterface networkInterface2 = (NetworkInterface) entry.getKey();
            InetAddress inetAddress3 = (InetAddress) entry.getValue();
            if (!networkInterface2.isVirtual()) {
                try {
                    byte[] bArrOsx7Pl0E = XR9Xco.osx7Pl0E(networkInterface2);
                    int iELbhX59K = eLbhX59K(bArr, bArrOsx7Pl0E);
                    if (iELbhX59K < 0 || (iELbhX59K == 0 && ((iAXYSYCVY = aXYSYCVY(inetAddress, inetAddress3)) < 0 || (iAXYSYCVY == 0 && bArr.length < bArrOsx7Pl0E.length)))) {
                        inetAddress = inetAddress3;
                        bArr = bArrOsx7Pl0E;
                    }
                } catch (SocketException e10) {
                    eszJ2B0a.debug("Failed to get the hardware address of a network interface: {}", networkInterface2, e10);
                }
            }
        }
        if (bArr == XbU7b.aXYSYCVY) {
            return null;
        }
        if (bArr.length != 6) {
            return Arrays.copyOf(bArr, 8);
        }
        byte[] bArr2 = new byte[8];
        System.arraycopy(bArr, 0, bArr2, 0, 3);
        bArr2[3] = -1;
        bArr2[4] = -2;
        System.arraycopy(bArr, 3, bArr2, 5, 3);
        return bArr2;
    }

    public static String ivfTYNl(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(24);
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x:", Integer.valueOf(b10 & UByte.MAX_VALUE)));
        }
        return sb2.substring(0, sb2.length() - 1);
    }

    public static void oZ7qYn(char c10) {
        if (c10 == ':' || c10 == '-') {
            return;
        }
        throw new IllegalArgumentException("unsupported separator: " + c10 + " (expected: [:-])");
    }

    public static byte[] osx7Pl0E(String str) {
        char cCharAt;
        byte[] bArr;
        int length = str.length();
        if (length == 17) {
            cCharAt = str.charAt(2);
            oZ7qYn(cCharAt);
            bArr = new byte[6];
        } else {
            if (length != 23) {
                throw new IllegalArgumentException("value is not supported [MAC-48, EUI-48, EUI-64]");
            }
            cCharAt = str.charAt(2);
            oZ7qYn(cCharAt);
            bArr = new byte[8];
        }
        int length2 = bArr.length - 1;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length2) {
            int i12 = i11 + 2;
            bArr[i10] = H8UuVVi.aXYSYCVY(str, i11);
            if (str.charAt(i12) != cCharAt) {
                throw new IllegalArgumentException("expected separator '" + cCharAt + " but got '" + str.charAt(i12) + "' at index: " + i12);
            }
            i10++;
            i11 += 3;
        }
        bArr[length2] = H8UuVVi.aXYSYCVY(str, i11);
        return bArr;
    }

    public static byte[] zDWsfFRp() {
        byte[] bArrEszJ2B0a = eszJ2B0a();
        if (bArrEszJ2B0a != null) {
            return bArrEszJ2B0a;
        }
        byte[] bArr = new byte[8];
        U080F.pfHToxF().nextBytes(bArr);
        eszJ2B0a.warn("Failed to find a usable hardware address from the network interfaces; using random bytes: {}", ivfTYNl(bArr));
        return bArr;
    }
}
