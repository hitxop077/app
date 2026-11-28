package p767za;

import Ia.AXWzg4r;
import Ia.JmXmcSi;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Iterator;
import p269io.netty.channel.HicDZW;
import p269io.netty.channel.IMpOqqn;
import p269io.netty.channel.JQAVH;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class RFQ3AA8 extends p767za.MY3jR {
    public static final p269io.netty.util.internal.logging.LNd998w xnFvJEz = N1vNRFSd.aXYSYCVY(RFQ3AA8.class);
    public volatile SocketAddress bBHqyf;
    public volatile boolean ca3iT;
    public final p767za.LNd998w zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements JmXmcSi {
        public final /* synthetic */ IMpOqqn ivfTYNl;
        public final /* synthetic */ SocketAddress osx7Pl0E;
        public final /* synthetic */ p269io.netty.channel.N1vNRFSd zDWsfFRp;

        public AAnYcst(p269io.netty.channel.N1vNRFSd n1vNRFSd, IMpOqqn iMpOqqn, SocketAddress socketAddress) {
            this.zDWsfFRp = n1vNRFSd;
            this.ivfTYNl = iMpOqqn;
            this.osx7Pl0E = socketAddress;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (aXWzg4r.osx7Pl0E() == null) {
                RFQ3AA8.m7KrVcu((SocketAddress) aXWzg4r.bsO5Vo(), this.osx7Pl0E, this.ivfTYNl);
            } else {
                this.zDWsfFRp.close();
                this.ivfTYNl.oZ7qYn(aXWzg4r.osx7Pl0E());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static Ga.RFQ3AA8 eszJ2B0a(LNd998w lNd998w) {
            return Ga.LNd998w.zYD7SXW6;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JQAVH {
        public final /* synthetic */ SocketAddress dUI84;
        public final /* synthetic */ p269io.netty.channel.N1vNRFSd ivfTYNl;
        public final /* synthetic */ SocketAddress osx7Pl0E;
        public final /* synthetic */ za.MY3jR.RFQ3AA8 zDWsfFRp;

        public MY3jR(za.MY3jR.RFQ3AA8 rfq3aa8, p269io.netty.channel.N1vNRFSd n1vNRFSd, SocketAddress socketAddress, SocketAddress socketAddress2) {
            this.zDWsfFRp = rfq3aa8;
            this.ivfTYNl = n1vNRFSd;
            this.osx7Pl0E = socketAddress;
            this.dUI84 = socketAddress2;
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(HicDZW hicDZW) {
            Throwable thOsx7Pl0E = hicDZW.osx7Pl0E();
            if (thOsx7Pl0E != null) {
                this.zDWsfFRp.oZ7qYn(thOsx7Pl0E);
            } else {
                this.zDWsfFRp.pXVfQS();
                RFQ3AA8.this.hOK23P5(this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.zDWsfFRp);
            }
        }
    }

    /* JADX INFO: renamed from: za.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class RunnableC2395RFQ3AA8 implements Runnable {
        public final /* synthetic */ SocketAddress gmzPK;
        public final /* synthetic */ SocketAddress njNibPNp;
        public final /* synthetic */ p269io.netty.channel.N1vNRFSd vo5p9AUA;
        public final /* synthetic */ IMpOqqn zYD7SXW6;

        public RunnableC2395RFQ3AA8(SocketAddress socketAddress, p269io.netty.channel.N1vNRFSd n1vNRFSd, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
            this.njNibPNp = socketAddress;
            this.vo5p9AUA = n1vNRFSd;
            this.gmzPK = socketAddress2;
            this.zYD7SXW6 = iMpOqqn;
        }

        @Override // java.lang.Runnable
        public void run() {
            SocketAddress socketAddress = this.njNibPNp;
            if (socketAddress == null) {
                this.vo5p9AUA.connect(this.gmzPK, this.zYD7SXW6);
            } else {
                this.vo5p9AUA.connect(this.gmzPK, socketAddress, this.zYD7SXW6);
            }
            this.zYD7SXW6.eszJ2B0a((JmXmcSi) JQAVH.aXYSYCVY);
        }
    }

    public RFQ3AA8() {
        this.zigsCJW = new p767za.LNd998w(this);
    }

    public static void m7KrVcu(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
        p269io.netty.channel.N1vNRFSd n1vNRFSdDUI84 = iMpOqqn.dUI84();
        n1vNRFSdDUI84.eventLoop().execute(new RunnableC2395RFQ3AA8(socketAddress2, n1vNRFSdDUI84, socketAddress, iMpOqqn));
    }

    @Override // p767za.MY3jR
    /* JADX INFO: renamed from: aNB31q, reason: merged with bridge method [inline-methods] */
    public final p767za.LNd998w zPJpxWz() {
        return this.zigsCJW;
    }

    @Override // p767za.MY3jR
    public void bsO5Vo(p269io.netty.channel.N1vNRFSd n1vNRFSd) {
        n1vNRFSd.pipeline().iQPti(this.zigsCJW.zDWsfFRp());
        p767za.MY3jR.d3penA(n1vNRFSd, eTQUrp(), xnFvJEz);
        p767za.MY3jR.z3luKc(n1vNRFSd, eImdmIyv());
        Collection collectionRJCQt16 = rJCQt16();
        if (collectionRJCQt16.isEmpty()) {
            return;
        }
        Iterator it2 = collectionRJCQt16.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            try {
                throw null;
            } catch (Exception e10) {
                xnFvJEz.warn("Exception thrown from postInitializeClientChannel", (Throwable) e10);
            }
        }
    }

    @Override // p767za.MY3jR
    /* JADX INFO: renamed from: bzHsCEa, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 f4bPf() {
        super.f4bPf();
        if (this.zigsCJW.zDWsfFRp() != null) {
            return this;
        }
        throw new IllegalStateException("handler not set");
    }

    public final Ga.RFQ3AA8 gOqrBax() {
        if (this.ca3iT) {
            return null;
        }
        return LNd998w.eszJ2B0a(null);
    }

    public final HicDZW hOK23P5(p269io.netty.channel.N1vNRFSd n1vNRFSd, SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
        try {
            if (this.ca3iT) {
                m7KrVcu(socketAddress, socketAddress2, iMpOqqn);
                return iMpOqqn;
            }
            try {
                Ga.AAnYcst aAnYcstOsx7Pl0E = LNd998w.eszJ2B0a(null).osx7Pl0E(n1vNRFSd.eventLoop());
                if (aAnYcstOsx7Pl0E.xAepMXB(socketAddress) && !aAnYcstOsx7Pl0E.wbdsoq(socketAddress)) {
                    AXWzg4r aXWzg4rAJzbOa5L = aAnYcstOsx7Pl0E.aJzbOa5L(socketAddress);
                    if (!aXWzg4rAJzbOa5L.isDone()) {
                        aXWzg4rAJzbOa5L.eszJ2B0a(new AAnYcst(n1vNRFSd, iMpOqqn, socketAddress2));
                        return iMpOqqn;
                    }
                    Throwable thOsx7Pl0E = aXWzg4rAJzbOa5L.osx7Pl0E();
                    if (thOsx7Pl0E == null) {
                        m7KrVcu((SocketAddress) aXWzg4rAJzbOa5L.bsO5Vo(), socketAddress2, iMpOqqn);
                        return iMpOqqn;
                    }
                    n1vNRFSd.close();
                    iMpOqqn.oZ7qYn(thOsx7Pl0E);
                    return iMpOqqn;
                }
                m7KrVcu(socketAddress, socketAddress2, iMpOqqn);
                return iMpOqqn;
            } catch (Throwable th2) {
                n1vNRFSd.close();
                return iMpOqqn.oZ7qYn(th2);
            }
        } catch (Throwable th3) {
            iMpOqqn.oyaOvpOs(th3);
            return iMpOqqn;
        }
    }

    public final HicDZW rrOpSI(SocketAddress socketAddress, SocketAddress socketAddress2) {
        HicDZW hicDZWSMxPLer = sMxPLer();
        p269io.netty.channel.N1vNRFSd n1vNRFSdDUI84 = hicDZWSMxPLer.dUI84();
        if (hicDZWSMxPLer.isDone()) {
            return !hicDZWSMxPLer.jAM6dcNA() ? hicDZWSMxPLer : hOK23P5(n1vNRFSdDUI84, socketAddress, socketAddress2, n1vNRFSdDUI84.newPromise());
        }
        za.MY3jR.RFQ3AA8 rfq3aa8 = new za.MY3jR.RFQ3AA8(n1vNRFSdDUI84);
        hicDZWSMxPLer.eszJ2B0a((JmXmcSi) new MY3jR(rfq3aa8, n1vNRFSdDUI84, socketAddress, socketAddress2));
        return rfq3aa8;
    }

    public HicDZW sVizei(SocketAddress socketAddress) {
        VVpVRy.eLbhX59K(socketAddress, "remoteAddress");
        f4bPf();
        return rrOpSI(socketAddress, this.zigsCJW.ivfTYNl());
    }

    /* JADX INFO: renamed from: ydGaB1bU, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 clone() {
        return new RFQ3AA8(this);
    }

    public final SocketAddress yiLiUsMh() {
        return this.bBHqyf;
    }

    public RFQ3AA8(RFQ3AA8 rfq3aa8) {
        super(rfq3aa8);
        this.zigsCJW = new p767za.LNd998w(this);
        rfq3aa8.getClass();
        this.ca3iT = rfq3aa8.ca3iT;
        this.bBHqyf = rfq3aa8.bBHqyf;
    }
}
