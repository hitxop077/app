package p767za;

import Ga.RFQ3AA8;
import java.net.SocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w extends AAnYcst {
    public LNd998w(RFQ3AA8 rfq3aa8) {
        super(rfq3aa8);
    }

    public SocketAddress dUI84() {
        return ((RFQ3AA8) this.eszJ2B0a).yiLiUsMh();
    }

    public RFQ3AA8 oZ7qYn() {
        return ((RFQ3AA8) this.eszJ2B0a).gOqrBax();
    }

    @Override // p767za.AAnYcst
    public String toString() {
        StringBuilder sb2 = new StringBuilder(super.toString());
        sb2.setLength(sb2.length() - 1);
        RFQ3AA8 rfq3aa8OZ7qYn = oZ7qYn();
        if (rfq3aa8OZ7qYn != null) {
            sb2.append(", resolver: ");
            sb2.append(rfq3aa8OZ7qYn);
        }
        SocketAddress socketAddressDUI84 = dUI84();
        if (socketAddressDUI84 != null) {
            sb2.append(", remoteAddress: ");
            sb2.append(socketAddressDUI84);
        }
        sb2.append(')');
        return sb2.toString();
    }
}
