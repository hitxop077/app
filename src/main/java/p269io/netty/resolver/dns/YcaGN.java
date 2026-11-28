package p269io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class YcaGN implements AliKj1I {
    public int aXYSYCVY;
    public final List eszJ2B0a;

    public YcaGN(List list, int i10) {
        this.eszJ2B0a = list;
        this.aXYSYCVY = i10;
    }

    public static String eLbhX59K(String str, int i10, Collection collection) {
        StringBuilder sb2 = new StringBuilder(str.length() + 2 + (collection.size() * 16));
        sb2.append(str);
        sb2.append("(index: ");
        sb2.append(i10);
        sb2.append(", addrs: (");
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            sb2.append((InetSocketAddress) it2.next());
            sb2.append(", ");
        }
        sb2.setLength(sb2.length() - 2);
        sb2.append("))");
        return sb2.toString();
    }

    @Override // p269io.netty.resolver.dns.AliKj1I
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public YcaGN eszJ2B0a() {
        return new YcaGN(this.eszJ2B0a, this.aXYSYCVY);
    }

    @Override // p269io.netty.resolver.dns.AliKj1I
    public InetSocketAddress next() {
        int i10 = this.aXYSYCVY;
        InetSocketAddress inetSocketAddress = (InetSocketAddress) this.eszJ2B0a.get(i10);
        int i11 = i10 + 1;
        if (i11 < this.eszJ2B0a.size()) {
            this.aXYSYCVY = i11;
            return inetSocketAddress;
        }
        this.aXYSYCVY = 0;
        return inetSocketAddress;
    }

    @Override // p269io.netty.resolver.dns.AliKj1I
    public int size() {
        return this.eszJ2B0a.size();
    }

    public String toString() {
        return eLbhX59K("sequential", this.aXYSYCVY, this.eszJ2B0a);
    }
}
