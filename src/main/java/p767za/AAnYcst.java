package p767za;

import java.net.SocketAddress;
import java.util.Map;
import p269io.netty.channel.Lx1jI;
import p269io.netty.channel.YcaGN;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public final MY3jR eszJ2B0a;

    public AAnYcst(MY3jR mY3jR) {
        this.eszJ2B0a = (MY3jR) VVpVRy.eLbhX59K(mY3jR, "bootstrap");
    }

    public final N1vNRFSd aXYSYCVY() {
        return this.eszJ2B0a.rjljd6i();
    }

    public final YcaGN eLbhX59K() {
        return this.eszJ2B0a.jAM6dcNA();
    }

    public final Map eszJ2B0a() {
        return this.eszJ2B0a.eLbhX59K();
    }

    public final SocketAddress ivfTYNl() {
        return this.eszJ2B0a.c1pvtY();
    }

    public final Map osx7Pl0E() {
        return this.eszJ2B0a.jdF33N();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(H8UuVVi.rjljd6i(this));
        sb2.append('(');
        YcaGN ycaGNELbhX59K = eLbhX59K();
        if (ycaGNELbhX59K != null) {
            sb2.append("group: ");
            sb2.append(H8UuVVi.rjljd6i(ycaGNELbhX59K));
            sb2.append(", ");
        }
        N1vNRFSd n1vNRFSdAXYSYCVY = aXYSYCVY();
        if (n1vNRFSdAXYSYCVY != null) {
            sb2.append("channelFactory: ");
            sb2.append(n1vNRFSdAXYSYCVY);
            sb2.append(", ");
        }
        SocketAddress socketAddressIvfTYNl = ivfTYNl();
        if (socketAddressIvfTYNl != null) {
            sb2.append("localAddress: ");
            sb2.append(socketAddressIvfTYNl);
            sb2.append(", ");
        }
        Map mapOsx7Pl0E = osx7Pl0E();
        if (!mapOsx7Pl0E.isEmpty()) {
            sb2.append("options: ");
            sb2.append(mapOsx7Pl0E);
            sb2.append(", ");
        }
        Map mapEszJ2B0a = eszJ2B0a();
        if (!mapEszJ2B0a.isEmpty()) {
            sb2.append("attrs: ");
            sb2.append(mapEszJ2B0a);
            sb2.append(", ");
        }
        Lx1jI lx1jIZDWsfFRp = zDWsfFRp();
        if (lx1jIZDWsfFRp != null) {
            sb2.append("handler: ");
            sb2.append(lx1jIZDWsfFRp);
            sb2.append(", ");
        }
        if (sb2.charAt(sb2.length() - 1) == '(') {
            sb2.append(')');
        } else {
            sb2.setCharAt(sb2.length() - 2, ')');
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public final Lx1jI zDWsfFRp() {
        return this.eszJ2B0a.oyaOvpOs();
    }
}
