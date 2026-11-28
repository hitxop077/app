package Ga;

import Ia.AXWzg4r;
import Ia.PGzD6265;
import java.net.SocketAddress;
import java.nio.channels.UnsupportedAddressTypeException;
import p269io.netty.util.internal.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements AAnYcst {
    public final Ia.VVpVRy njNibPNp;
    public final AliKj1I vo5p9AUA;

    public MY3jR(Ia.VVpVRy vVpVRy, Class cls) {
        this.njNibPNp = (Ia.VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "executor");
        this.vo5p9AUA = AliKj1I.zDWsfFRp(cls);
    }

    @Override // Ga.AAnYcst
    public final AXWzg4r aJzbOa5L(SocketAddress socketAddress) {
        if (!xAepMXB((SocketAddress) p269io.netty.util.internal.VVpVRy.eLbhX59K(socketAddress, "address"))) {
            return osx7Pl0E().newFailedFuture(new UnsupportedAddressTypeException());
        }
        if (wbdsoq(socketAddress)) {
            return this.njNibPNp.htsFy(socketAddress);
        }
        try {
            PGzD6265 pGzD6265NewPromise = osx7Pl0E().newPromise();
            ivfTYNl(socketAddress, pGzD6265NewPromise);
            return pGzD6265NewPromise;
        } catch (Exception e10) {
            return osx7Pl0E().newFailedFuture(e10);
        }
    }

    public abstract boolean eszJ2B0a(SocketAddress socketAddress);

    public abstract void ivfTYNl(SocketAddress socketAddress, PGzD6265 pGzD6265);

    public Ia.VVpVRy osx7Pl0E() {
        return this.njNibPNp;
    }

    @Override // Ga.AAnYcst
    public final boolean wbdsoq(SocketAddress socketAddress) {
        if (xAepMXB(socketAddress)) {
            return eszJ2B0a(socketAddress);
        }
        throw new UnsupportedAddressTypeException();
    }

    @Override // Ga.AAnYcst
    public boolean xAepMXB(SocketAddress socketAddress) {
        return this.vo5p9AUA.ivfTYNl(socketAddress);
    }
}
