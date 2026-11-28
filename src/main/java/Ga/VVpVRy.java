package Ga;

import Ia.AXWzg4r;
import Ia.PGzD6265;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VVpVRy implements Lx1jI {
    private final Ia.VVpVRy executor;

    public VVpVRy(Ia.VVpVRy vVpVRy) {
        this.executor = (Ia.VVpVRy) p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "executor");
    }

    public abstract void doResolve(String str, PGzD6265 pGzD6265);

    public abstract void doResolveAll(String str, PGzD6265 pGzD6265);

    public Ia.VVpVRy executor() {
        return this.executor;
    }

    @Override // Ga.Lx1jI
    public final AXWzg4r resolve(String str) {
        return resolve(str, executor().newPromise());
    }

    public final AXWzg4r resolveAll(String str) {
        return resolveAll(str, executor().newPromise());
    }

    public AXWzg4r resolve(String str, PGzD6265 pGzD6265) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265, "promise");
        try {
            doResolve(str, pGzD6265);
            return pGzD6265;
        } catch (Exception e10) {
            return pGzD6265.oZ7qYn(e10);
        }
    }

    public AXWzg4r resolveAll(String str, PGzD6265 pGzD6265) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265, "promise");
        try {
            doResolveAll(str, pGzD6265);
            return pGzD6265;
        } catch (Exception e10) {
            return pGzD6265.oZ7qYn(e10);
        }
    }

    @Override // Ga.Lx1jI, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
