package p269io.netty.channel;

import java.nio.channels.ClosedChannelException;
import p269io.netty.util.internal.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class B7egvu extends ClosedChannelException {
    private static final long serialVersionUID = -2214806025529435136L;

    private B7egvu() {
    }

    public static B7egvu newInstance(Class<?> cls, String str) {
        return (B7egvu) PGzD6265.zDWsfFRp(new B7egvu(), cls, str);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
