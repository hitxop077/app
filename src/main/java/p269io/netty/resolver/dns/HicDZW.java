package p269io.netty.resolver.dns;

import java.util.List;
import net.one97.storefront.utils.SFConstants;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.RFQ3AA8;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW implements Gyx10a {
    public final int aXYSYCVY;
    public final N1vNRFSd eLbhX59K = new MY3jR();
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd {
        public MY3jR() {
        }

        @Override // p269io.netty.resolver.dns.N1vNRFSd
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public boolean oZ7qYn(String str) {
            return true;
        }

        @Override // p269io.netty.resolver.dns.N1vNRFSd
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public boolean osx7Pl0E(String str, String str2) {
            return RFQ3AA8.uYRSwDm(str, str2);
        }
    }

    public HicDZW(int i10, int i11) {
        int i12 = N1vNRFSd.zDWsfFRp;
        this.eszJ2B0a = Math.min(i12, VVpVRy.oZ7qYn(i10, "minTtl"));
        this.aXYSYCVY = Math.min(i12, VVpVRy.osx7Pl0E(i11, "maxTtl"));
        if (i10 <= i11) {
            return;
        }
        throw new IllegalArgumentException("minTtl: " + i10 + ", maxTtl: " + i11 + " (expected: 0 <= minTtl <= maxTtl)");
    }

    @Override // p269io.netty.resolver.dns.Gyx10a
    public void clear() {
        this.eLbhX59K.ivfTYNl();
    }

    @Override // p269io.netty.resolver.dns.Gyx10a
    public void eszJ2B0a(String str, String str2, long j10, QLaNltKD qLaNltKD) {
        VVpVRy.eLbhX59K(str, "hostname");
        VVpVRy.eLbhX59K(str2, "cname");
        VVpVRy.eLbhX59K(qLaNltKD, SFConstants.LOOP);
        this.eLbhX59K.zDWsfFRp(str, str2, Math.max(this.eszJ2B0a, (int) Math.min(this.aXYSYCVY, j10)), qLaNltKD);
    }

    @Override // p269io.netty.resolver.dns.Gyx10a
    public String get(String str) {
        List listDUI84 = this.eLbhX59K.dUI84((String) VVpVRy.eLbhX59K(str, "hostname"));
        if (listDUI84 == null || listDUI84.isEmpty()) {
            return null;
        }
        return (String) listDUI84.get(0);
    }
}
