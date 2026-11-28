package p269io.netty.channel;

import java.util.Map;
import p269io.netty.util.internal.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS implements Lx1jI {
    public boolean njNibPNp;

    public boolean dUI84() {
        Class<?> cls = getClass();
        Map mapOZ7qYn = W7Cnq5.ivfTYNl().oZ7qYn();
        Boolean boolValueOf = (Boolean) mapOZ7qYn.get(cls);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(cls.isAnnotationPresent(Lx1jI.MY3jR.class));
            mapOZ7qYn.put(cls, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }

    public void eLbhX59K() {
        if (dUI84()) {
            throw new IllegalStateException("ChannelHandler " + getClass().getName() + " is not allowed to be shared");
        }
    }

    @Override // p269io.netty.channel.Lx1jI
    public void uTIfLNK0(VVpVRy vVpVRy, Throwable th2) {
        vVpVRy.eTQUrp(th2);
    }

    @Override // p269io.netty.channel.Lx1jI
    public void q1ORKN(VVpVRy vVpVRy) {
    }

    @Override // p269io.netty.channel.Lx1jI
    public void uYRSwDm(VVpVRy vVpVRy) {
    }
}
