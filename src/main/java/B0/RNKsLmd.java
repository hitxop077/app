package B0;

import java.io.Closeable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RNKsLmd implements Closeable, AutoCloseable {
    public final /* synthetic */ SFMiYa njNibPNp;

    public /* synthetic */ RNKsLmd(SFMiYa sFMiYa, AfGFIA afGFIA) {
        this.njNibPNp = sFMiYa;
        f5zilcb.VVpVRy.rJCQt16(((Thread) sFMiYa.zDWsfFRp.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.njNibPNp.zDWsfFRp.set(null);
        this.njNibPNp.zDWsfFRp();
    }
}
