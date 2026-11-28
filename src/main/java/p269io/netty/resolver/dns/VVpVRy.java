package p269io.netty.resolver.dns;

import Aa.Bv3FS;
import Aa.SFMiYa;
import Ea.H8UuVVi;
import Ea.XR9Xco;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VVpVRy {
    public static InetAddress eszJ2B0a(H8UuVVi h8UuVVi, String str, boolean z10) {
        if (!(h8UuVVi instanceof XR9Xco)) {
            return null;
        }
        Bv3FS bv3FSQ1ORKN = ((SFMiYa) h8UuVVi).q1ORKN();
        int i10 = bv3FSQ1ORKN.readableBytes();
        if (i10 != 4 && i10 != 16) {
            return null;
        }
        byte[] bArr = new byte[i10];
        bv3FSQ1ORKN.getBytes(bv3FSQ1ORKN.readerIndex(), bArr);
        if (z10) {
            try {
                str = IDN.toUnicode(str);
            } catch (UnknownHostException e10) {
                throw new Error(e10);
            }
        }
        return InetAddress.getByAddress(str, bArr);
    }
}
