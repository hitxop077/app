package p269io.netty.resolver.dns;

import Ea.Jg4Z0Io9;
import java.net.InetSocketAddress;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class JmXmcSi extends RuntimeException {
    private static final long serialVersionUID = -8826717909627131850L;
    private final Jg4Z0Io9 question;
    private final InetSocketAddress remoteAddress;

    public JmXmcSi(InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9, String str) {
        super(str);
        this.remoteAddress = validateRemoteAddress(inetSocketAddress);
        this.question = validateQuestion(jg4Z0Io9);
    }

    private static Jg4Z0Io9 validateQuestion(Jg4Z0Io9 jg4Z0Io9) {
        return (Jg4Z0Io9) VVpVRy.eLbhX59K(jg4Z0Io9, "question");
    }

    private static InetSocketAddress validateRemoteAddress(InetSocketAddress inetSocketAddress) {
        return (InetSocketAddress) VVpVRy.eLbhX59K(inetSocketAddress, "remoteAddress");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(XbU7b.oZ7qYn);
        return this;
    }

    public Jg4Z0Io9 question() {
        return this.question;
    }

    public InetSocketAddress remoteAddress() {
        return this.remoteAddress;
    }

    public JmXmcSi(InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9, String str, Throwable th2) {
        super(str, th2);
        this.remoteAddress = validateRemoteAddress(inetSocketAddress);
        this.question = validateQuestion(jg4Z0Io9);
    }
}
