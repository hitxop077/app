package p269io.netty.resolver.dns;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class BgOcqi extends ZKBAd {
    public final AliKj1I aXYSYCVY = new MY3jR();
    public final InetSocketAddress eszJ2B0a;

    public BgOcqi(InetSocketAddress inetSocketAddress) {
        this.eszJ2B0a = inetSocketAddress;
    }

    @Override // p269io.netty.resolver.dns.ZKBAd
    public AliKj1I dUI84() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "singleton(" + this.eszJ2B0a + ")";
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AliKj1I {
        public MY3jR() {
        }

        @Override // p269io.netty.resolver.dns.AliKj1I
        public InetSocketAddress next() {
            return BgOcqi.this.eszJ2B0a;
        }

        @Override // p269io.netty.resolver.dns.AliKj1I
        public int size() {
            return 1;
        }

        public String toString() {
            return BgOcqi.this.toString();
        }

        @Override // p269io.netty.resolver.dns.AliKj1I
        public AliKj1I eszJ2B0a() {
            return this;
        }
    }
}
