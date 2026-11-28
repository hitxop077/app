package Ga;

import Ia.AXWzg4r;
import Ia.JmXmcSi;
import Ia.PGzD6265;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JQAVH extends Ga.MY3jR {
    public final Lx1jI gmzPK;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JmXmcSi {
        public final /* synthetic */ InetSocketAddress ivfTYNl;
        public final /* synthetic */ PGzD6265 zDWsfFRp;

        public MY3jR(PGzD6265 pGzD6265, InetSocketAddress inetSocketAddress) {
            this.zDWsfFRp = pGzD6265;
            this.ivfTYNl = inetSocketAddress;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (aXWzg4r.jAM6dcNA()) {
                this.zDWsfFRp.eImdmIyv(new InetSocketAddress((InetAddress) aXWzg4r.bsO5Vo(), this.ivfTYNl.getPort()));
            } else {
                this.zDWsfFRp.oZ7qYn(aXWzg4r.osx7Pl0E());
            }
        }
    }

    public JQAVH(Ia.VVpVRy vVpVRy, Lx1jI lx1jI) {
        super(vVpVRy, InetSocketAddress.class);
        this.gmzPK = lx1jI;
    }

    @Override // Ga.AAnYcst, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.gmzPK.close();
    }

    @Override // Ga.MY3jR
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public boolean eszJ2B0a(InetSocketAddress inetSocketAddress) {
        return !inetSocketAddress.isUnresolved();
    }

    @Override // Ga.MY3jR
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public void ivfTYNl(InetSocketAddress inetSocketAddress, PGzD6265 pGzD6265) {
        this.gmzPK.resolve(inetSocketAddress.getHostName()).eszJ2B0a(new MY3jR(pGzD6265, inetSocketAddress));
    }
}
