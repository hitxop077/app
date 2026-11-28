package p269io.netty.resolver.dns;

import Ea.H8UuVVi;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;
import kotlin.concurrent.internal.IXFl.pdEt;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst implements MY3jR {
    public static final H8UuVVi[] aXYSYCVY = new H8UuVVi[0];
    public final U080F eszJ2B0a;

    @Override // p269io.netty.resolver.dns.MY3jR
    public void clear() {
        this.eszJ2B0a.clear();
    }

    @Override // p269io.netty.resolver.dns.MY3jR
    public void eszJ2B0a(String str, InetSocketAddress inetSocketAddress, long j10, QLaNltKD qLaNltKD) {
        if (inetSocketAddress.isUnresolved()) {
            return;
        }
        this.eszJ2B0a.aXYSYCVY(str, aXYSYCVY, inetSocketAddress.getAddress(), j10, qLaNltKD);
    }

    @Override // p269io.netty.resolver.dns.MY3jR
    public AliKj1I get(String str) {
        List listELbhX59K = this.eszJ2B0a.eLbhX59K(str, aXYSYCVY);
        if (listELbhX59K == null || listELbhX59K.isEmpty() || ((VI3TfJlk) listELbhX59K.get(0)).osx7Pl0E() != null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listELbhX59K.size());
        int i10 = 0;
        do {
            arrayList.add(new InetSocketAddress(((VI3TfJlk) listELbhX59K.get(i10)).eszJ2B0a(), 53));
            i10++;
        } while (i10 < listELbhX59K.size());
        return new YcaGN(arrayList, 0);
    }

    public AAnYcst(U080F u080f) {
        this.eszJ2B0a = (U080F) VVpVRy.eLbhX59K(u080f, pdEt.pSWdloWZwB);
    }
}
