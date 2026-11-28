package Ea;

import java.net.SocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class U080F {
    public static void aXYSYCVY(StringBuilder sb2, SFMiYa sFMiYa) {
        osx7Pl0E(sb2, sFMiYa, GMtmhHQ.QUESTION);
        osx7Pl0E(sb2, sFMiYa, GMtmhHQ.ANSWER);
        osx7Pl0E(sb2, sFMiYa, GMtmhHQ.AUTHORITY);
        osx7Pl0E(sb2, sFMiYa, GMtmhHQ.ADDITIONAL);
    }

    public static StringBuilder dUI84(StringBuilder sb2, PGzD6265 pGzD6265) {
        oZ7qYn(sb2, pGzD6265);
        aXYSYCVY(sb2, pGzD6265);
        return sb2;
    }

    public static StringBuilder eLbhX59K(StringBuilder sb2, AXWzg4r aXWzg4r) {
        zDWsfFRp(sb2, aXWzg4r);
        aXYSYCVY(sb2, aXWzg4r);
        return sb2;
    }

    public static StringBuilder eszJ2B0a(StringBuilder sb2, SFMiYa sFMiYa) {
        if (sFMiYa instanceof p269io.netty.channel.LNd998w) {
            p269io.netty.channel.LNd998w lNd998w = (p269io.netty.channel.LNd998w) sFMiYa;
            SocketAddress socketAddressEImdmIyv = lNd998w.eImdmIyv();
            if (socketAddressEImdmIyv != null) {
                sb2.append("from: ");
                sb2.append(socketAddressEImdmIyv);
                sb2.append(", ");
            }
            SocketAddress socketAddressYiLiUsMh = lNd998w.yiLiUsMh();
            if (socketAddressYiLiUsMh != null) {
                sb2.append("to: ");
                sb2.append(socketAddressYiLiUsMh);
                sb2.append(", ");
            }
        }
        return sb2;
    }

    public static StringBuilder ivfTYNl(StringBuilder sb2, int i10) {
        String str;
        int i11 = i10 & 65535;
        if (i11 == 1) {
            str = "IN";
        } else if (i11 == 2) {
            str = "CSNET";
        } else if (i11 == 3) {
            str = "CHAOS";
        } else if (i11 == 4) {
            str = "HESIOD";
        } else if (i11 != 254) {
            str = i11 != 255 ? null : "ANY";
        } else {
            str = "NONE";
        }
        if (str != null) {
            sb2.append(str);
            return sb2;
        }
        sb2.append("UNKNOWN(");
        sb2.append(i11);
        sb2.append(')');
        return sb2;
    }

    public static void oZ7qYn(StringBuilder sb2, PGzD6265 pGzD6265) {
        boolean z10;
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(pGzD6265));
        sb2.append('(');
        StringBuilder sbEszJ2B0a = eszJ2B0a(sb2, pGzD6265);
        sbEszJ2B0a.append("id: ");
        sbEszJ2B0a.append(pGzD6265.id());
        sbEszJ2B0a.append(", ");
        sbEszJ2B0a.append(pGzD6265.wtGiK9b());
        sbEszJ2B0a.append(", ");
        sbEszJ2B0a.append(pGzD6265.myMyVU());
        sbEszJ2B0a.append(',');
        boolean z11 = false;
        if (pGzD6265.ceTXybVl()) {
            sb2.append(" RD");
            z10 = false;
        } else {
            z10 = true;
        }
        if (pGzD6265.fk0tr()) {
            sb2.append(" AA");
            z10 = false;
        }
        if (pGzD6265.c1pvtY()) {
            sb2.append(" TC");
            z10 = false;
        }
        if (pGzD6265.sgXstV()) {
            sb2.append(" RA");
        } else {
            z11 = z10;
        }
        if (pGzD6265.qLLw0g() != 0) {
            if (!z11) {
                sb2.append(',');
            }
            sb2.append(" Z: ");
            sb2.append(pGzD6265.qLLw0g());
        }
        if (z11) {
            sb2.setCharAt(sb2.length() - 1, ')');
        } else {
            sb2.append(')');
        }
    }

    public static void osx7Pl0E(StringBuilder sb2, SFMiYa sFMiYa, GMtmhHQ gMtmhHQ) {
        int iFIz14cTt = sFMiYa.fIz14cTt(gMtmhHQ);
        for (int i10 = 0; i10 < iFIz14cTt; i10++) {
            sb2.append(p269io.netty.util.internal.H8UuVVi.eszJ2B0a);
            sb2.append('\t');
            sb2.append(sFMiYa.egsKh(gMtmhHQ, i10));
        }
    }

    public static void zDWsfFRp(StringBuilder sb2, AXWzg4r aXWzg4r) {
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(aXWzg4r));
        sb2.append('(');
        StringBuilder sbEszJ2B0a = eszJ2B0a(sb2, aXWzg4r);
        sbEszJ2B0a.append("id: ");
        sbEszJ2B0a.append(aXWzg4r.id());
        sbEszJ2B0a.append(", ");
        sbEszJ2B0a.append(aXWzg4r.wtGiK9b());
        if (aXWzg4r.ceTXybVl()) {
            sb2.append(", RD");
        }
        if (aXWzg4r.qLLw0g() != 0) {
            sb2.append(", Z: ");
            sb2.append(aXWzg4r.qLLw0g());
        }
        sb2.append(')');
    }
}
