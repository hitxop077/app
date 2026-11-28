package Ga;

import Ia.AXWzg4r;
import Ia.JmXmcSi;
import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 implements Closeable, AutoCloseable {
    public static final p269io.netty.util.internal.logging.LNd998w gmzPK = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(RFQ3AA8.class);
    public final Map njNibPNp = new IdentityHashMap();
    public final Map vo5p9AUA = new IdentityHashMap();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JmXmcSi {
        public final /* synthetic */ AAnYcst ivfTYNl;
        public final /* synthetic */ Ia.VVpVRy zDWsfFRp;

        public MY3jR(Ia.VVpVRy vVpVRy, AAnYcst aAnYcst) {
            this.zDWsfFRp = vVpVRy;
            this.ivfTYNl = aAnYcst;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            synchronized (RFQ3AA8.this.njNibPNp) {
                RFQ3AA8.this.njNibPNp.remove(this.zDWsfFRp);
                RFQ3AA8.this.vo5p9AUA.remove(this.zDWsfFRp);
            }
            this.ivfTYNl.close();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i10;
        AAnYcst[] aAnYcstArr;
        Map.Entry[] entryArr;
        synchronized (this.njNibPNp) {
            aAnYcstArr = (AAnYcst[]) this.njNibPNp.values().toArray(new AAnYcst[0]);
            this.njNibPNp.clear();
            entryArr = (Map.Entry[]) this.vo5p9AUA.entrySet().toArray(new Map.Entry[0]);
            this.vo5p9AUA.clear();
        }
        for (Map.Entry entry : entryArr) {
            ((Ia.VVpVRy) entry.getKey()).m7KrVcu().uTIfLNK0((JmXmcSi) entry.getValue());
        }
        for (AAnYcst aAnYcst : aAnYcstArr) {
            try {
                aAnYcst.close();
            } catch (Throwable th2) {
                gmzPK.warn("Failed to close a resolver:", th2);
            }
        }
    }

    public abstract AAnYcst dUI84(Ia.VVpVRy vVpVRy);

    public AAnYcst osx7Pl0E(Ia.VVpVRy vVpVRy) {
        AAnYcst aAnYcstDUI84;
        p269io.netty.util.internal.VVpVRy.eLbhX59K(vVpVRy, "executor");
        if (vVpVRy.jwHWK()) {
            throw new IllegalStateException("executor not accepting a task");
        }
        synchronized (this.njNibPNp) {
            try {
                aAnYcstDUI84 = (AAnYcst) this.njNibPNp.get(vVpVRy);
                if (aAnYcstDUI84 == null) {
                    try {
                        aAnYcstDUI84 = dUI84(vVpVRy);
                        this.njNibPNp.put(vVpVRy, aAnYcstDUI84);
                        MY3jR mY3jR = new MY3jR(vVpVRy, aAnYcstDUI84);
                        this.vo5p9AUA.put(vVpVRy, mY3jR);
                        vVpVRy.m7KrVcu().eszJ2B0a(mY3jR);
                    } catch (Exception e10) {
                        throw new IllegalStateException("failed to create a new resolver", e10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcstDUI84;
    }
}
