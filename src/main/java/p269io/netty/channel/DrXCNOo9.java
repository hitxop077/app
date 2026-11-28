package p269io.netty.channel;

import Ia.RNKsLmd;
import Ia.ZKBAd;
import java.util.Queue;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.paytm.homepage.fragment.CP.aOrlEQzSQza;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class DrXCNOo9 extends RNKsLmd implements QLaNltKD {
    public static final int tsE7SX = Math.max(16, LksRT6.ivfTYNl(aOrlEQzSQza.ezHpRdoOqzttl, IntCompanionObject.MAX_VALUE));
    public final Queue vzUOf;

    public DrXCNOo9(YcaGN ycaGN, Executor executor, boolean z10, Queue queue, Queue queue2, ZKBAd zKBAd) {
        super(ycaGN, executor, z10, queue, zKBAd);
        this.vzUOf = (Queue) VVpVRy.eLbhX59K(queue2, "tailTaskQueue");
    }

    @Override // p269io.netty.channel.YcaGN
    public HicDZW eGN7m5(N1vNRFSd n1vNRFSd) {
        return vvJ24K(new RNKsLmd(n1vNRFSd, this));
    }

    @Override // Ia.RNKsLmd
    public boolean hLnhOuCL() {
        return super.hLnhOuCL() || !this.vzUOf.isEmpty();
    }

    @Override // Ia.RNKsLmd
    public void hOufK() {
        sgsBv(this.vzUOf);
    }

    public HicDZW vvJ24K(IMpOqqn iMpOqqn) {
        VVpVRy.eLbhX59K(iMpOqqn, "promise");
        iMpOqqn.dUI84().unsafe().osx7Pl0E(this, iMpOqqn);
        return iMpOqqn;
    }

    @Override // Ia.MY3jR, Ia.U080F
    public QLaNltKD next() {
        return (QLaNltKD) super.next();
    }
}
