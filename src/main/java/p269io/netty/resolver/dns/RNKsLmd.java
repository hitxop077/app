package p269io.netty.resolver.dns;

import java.io.Serializable;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Comparator;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RNKsLmd implements Comparator, Serializable {
    private static final long serialVersionUID = 8372151874317596185L;
    private final Class<? extends InetAddress> preferredAddressType;

    public RNKsLmd(Class<? extends InetAddress> cls) {
        this.preferredAddressType = (Class) VVpVRy.eLbhX59K(cls, "preferredAddressType");
    }

    @Override // java.util.Comparator
    public int compare(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        if (inetSocketAddress.equals(inetSocketAddress2)) {
            return 0;
        }
        if (!inetSocketAddress.isUnresolved() && !inetSocketAddress2.isUnresolved()) {
            if (inetSocketAddress.getAddress().getClass() == inetSocketAddress2.getAddress().getClass()) {
                return 0;
            }
            return this.preferredAddressType.isAssignableFrom(inetSocketAddress.getAddress().getClass()) ? -1 : 1;
        }
        if (inetSocketAddress.isUnresolved() && inetSocketAddress2.isUnresolved()) {
            return 0;
        }
        return inetSocketAddress.isUnresolved() ? 1 : -1;
    }
}
