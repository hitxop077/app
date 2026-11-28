package p269io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Lx1jI extends ZKBAd {
    public final String aXYSYCVY;
    public final List eszJ2B0a;

    public Lx1jI(String str, List list) {
        this.eszJ2B0a = list;
        StringBuilder sb2 = new StringBuilder(str.length() + 2 + (list.size() * 16));
        sb2.append(str);
        sb2.append('(');
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            sb2.append((InetSocketAddress) it2.next());
            sb2.append(", ");
        }
        sb2.setLength(sb2.length() - 2);
        sb2.append(')');
        this.aXYSYCVY = sb2.toString();
    }

    public String toString() {
        return this.aXYSYCVY;
    }
}
