package p269io.netty.channel;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import p269io.netty.channel.N1vNRFSd;
import p269io.netty.util.internal.logging.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Lx1jI.MY3jR
public abstract class ChannelInitializer<C extends N1vNRFSd> extends Gyx10a {
    public static final LNd998w gmzPK = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(ChannelInitializer.class);
    public final Set vo5p9AUA = Collections.newSetFromMap(new ConcurrentHashMap());

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ VVpVRy njNibPNp;

        public MY3jR(VVpVRy vVpVRy) {
            this.njNibPNp = vVpVRy;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChannelInitializer.this.vo5p9AUA.remove(this.njNibPNp);
        }
    }

    public abstract void bsO5Vo(N1vNRFSd n1vNRFSd);

    public final boolean c1pvtY(VVpVRy vVpVRy) {
        boolean zYdGaB1bU;
        if (!this.vo5p9AUA.add(vVpVRy)) {
            return false;
        }
        try {
            bsO5Vo(vVpVRy.dUI84());
            if (vVpVRy.ydGaB1bU()) {
                return true;
            }
        } catch (Throwable th2) {
            try {
                uTIfLNK0(vVpVRy, th2);
                if (zYdGaB1bU) {
                    return true;
                }
            } finally {
                if (!vVpVRy.ydGaB1bU()) {
                    vVpVRy.pipeline().pwNLHN6(this);
                }
            }
        }
        return true;
    }

    public final void eImdmIyv(VVpVRy vVpVRy) {
        if (vVpVRy.ydGaB1bU()) {
            this.vo5p9AUA.remove(vVpVRy);
        } else {
            vVpVRy.aNB31q().execute(new MY3jR(vVpVRy));
        }
    }

    @Override // p269io.netty.channel.Bv3FS, p269io.netty.channel.Lx1jI
    public void q1ORKN(VVpVRy vVpVRy) {
        this.vo5p9AUA.remove(vVpVRy);
    }

    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.Bv3FS, p269io.netty.channel.Lx1jI
    public void uTIfLNK0(VVpVRy vVpVRy, Throwable th2) {
        LNd998w lNd998w = gmzPK;
        if (lNd998w.isWarnEnabled()) {
            lNd998w.warn("Failed to initialize a channel. Closing: " + vVpVRy.dUI84(), th2);
        }
        vVpVRy.close();
    }

    @Override // p269io.netty.channel.Bv3FS, p269io.netty.channel.Lx1jI
    public void uYRSwDm(VVpVRy vVpVRy) {
        if (vVpVRy.dUI84().isRegistered() && c1pvtY(vVpVRy)) {
            eImdmIyv(vVpVRy);
        }
    }

    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
    public final void yxejkub(VVpVRy vVpVRy) {
        if (!c1pvtY(vVpVRy)) {
            vVpVRy.oyaOvpOs();
        } else {
            vVpVRy.pipeline().oyaOvpOs();
            eImdmIyv(vVpVRy);
        }
    }
}
