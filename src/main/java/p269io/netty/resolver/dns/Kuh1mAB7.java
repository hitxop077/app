package p269io.netty.resolver.dns;

import Ia.Gyx10a;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Kuh1mAB7 implements AliKj1I {
    public final ItX6BnZf aXYSYCVY;
    public final Gyx10a eLbhX59K;
    public final String eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Gyx10a {
        public MY3jR() {
        }

        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public AliKj1I ivfTYNl() {
            return Kuh1mAB7.this.aXYSYCVY.eszJ2B0a(Kuh1mAB7.this.eszJ2B0a);
        }
    }

    public Kuh1mAB7(ItX6BnZf itX6BnZf) {
        this(itX6BnZf, "");
    }

    @Override // p269io.netty.resolver.dns.AliKj1I
    public AliKj1I eszJ2B0a() {
        return new Kuh1mAB7(this.aXYSYCVY, this.eszJ2B0a);
    }

    @Override // p269io.netty.resolver.dns.AliKj1I
    public InetSocketAddress next() {
        return ((AliKj1I) this.eLbhX59K.aXYSYCVY()).next();
    }

    @Override // p269io.netty.resolver.dns.AliKj1I
    public int size() {
        return ((AliKj1I) this.eLbhX59K.aXYSYCVY()).size();
    }

    public Kuh1mAB7(ItX6BnZf itX6BnZf, String str) {
        this.eLbhX59K = new MY3jR();
        this.aXYSYCVY = itX6BnZf;
        this.eszJ2B0a = str;
    }
}
