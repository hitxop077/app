package p767za;

import Ia.Jg4Z0Io9;
import Ia.JmXmcSi;
import Ia.VVpVRy;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p269io.netty.channel.GU39Hcg;
import p269io.netty.channel.HicDZW;
import p269io.netty.channel.IMpOqqn;
import p269io.netty.channel.JQAVH;
import p269io.netty.channel.Lx1jI;
import p269io.netty.channel.N1vNRFSd;
import p269io.netty.channel.O5Z56VT6;
import p269io.netty.channel.RNKsLmd;
import p269io.netty.channel.YcaGN;
import p269io.netty.util.XbU7b;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.logging.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements Cloneable {
    public volatile Lx1jI fdmP9GD;
    public volatile SocketAddress gmzPK;
    public volatile YcaGN njNibPNp;
    public volatile N1vNRFSd vo5p9AUA;
    public volatile ClassLoader vskcqLTQ;
    public final Map xINpNt2d;
    public final Map zYD7SXW6;
    public static final boolean pz7TsV = LksRT6.zDWsfFRp("io.netty.bootstrap.closeOnSetOptionFailure", true);
    public static final Map.Entry[] dNE3s = new Map.Entry[0];
    public static final Map.Entry[] i2VlO = new Map.Entry[0];

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Runnable {
        public final /* synthetic */ SocketAddress gmzPK;
        public final /* synthetic */ HicDZW njNibPNp;
        public final /* synthetic */ N1vNRFSd vo5p9AUA;
        public final /* synthetic */ IMpOqqn zYD7SXW6;

        public AAnYcst(HicDZW hicDZW, N1vNRFSd n1vNRFSd, SocketAddress socketAddress, IMpOqqn iMpOqqn) {
            this.njNibPNp = hicDZW;
            this.vo5p9AUA = n1vNRFSd;
            this.gmzPK = socketAddress;
            this.zYD7SXW6 = iMpOqqn;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.njNibPNp.jAM6dcNA()) {
                this.vo5p9AUA.bind(this.gmzPK, this.zYD7SXW6).eszJ2B0a((JmXmcSi) JQAVH.aXYSYCVY);
            } else {
                this.zYD7SXW6.oZ7qYn(this.njNibPNp.osx7Pl0E());
            }
        }
    }

    /* JADX INFO: renamed from: za.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2394MY3jR implements JQAVH {
        public final /* synthetic */ SocketAddress dUI84;
        public final /* synthetic */ HicDZW ivfTYNl;
        public final /* synthetic */ N1vNRFSd osx7Pl0E;
        public final /* synthetic */ RFQ3AA8 zDWsfFRp;

        public C2394MY3jR(RFQ3AA8 rfq3aa8, HicDZW hicDZW, N1vNRFSd n1vNRFSd, SocketAddress socketAddress) {
            this.zDWsfFRp = rfq3aa8;
            this.ivfTYNl = hicDZW;
            this.osx7Pl0E = n1vNRFSd;
            this.dUI84 = socketAddress;
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(HicDZW hicDZW) {
            Throwable thOsx7Pl0E = hicDZW.osx7Pl0E();
            if (thOsx7Pl0E != null) {
                this.zDWsfFRp.oZ7qYn(thOsx7Pl0E);
            } else {
                this.zDWsfFRp.pXVfQS();
                MY3jR.mTWLV(this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.zDWsfFRp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends RNKsLmd {
        public volatile boolean sRtu3PUY;

        public RFQ3AA8(N1vNRFSd n1vNRFSd) {
            super(n1vNRFSd);
        }

        @Override // p269io.netty.channel.RNKsLmd, Ia.Lx1jI
        public VVpVRy d3penA() {
            return this.sRtu3PUY ? super.d3penA() : Jg4Z0Io9.lw3QOa;
        }

        public void pXVfQS() {
            this.sRtu3PUY = true;
        }
    }

    public MY3jR() {
        this.zYD7SXW6 = new LinkedHashMap();
        this.xINpNt2d = new ConcurrentHashMap();
    }

    public static void ceTXybVl(N1vNRFSd n1vNRFSd, O5Z56VT6 o5z56vt6, Object obj, LNd998w lNd998w) {
        try {
            if (n1vNRFSd.config().eLbhX59K(o5z56vt6, obj)) {
                return;
            }
            lNd998w.warn("Unknown channel option '{}' for channel '{}' of type '{}'", o5z56vt6, n1vNRFSd, n1vNRFSd.getClass());
        } catch (Throwable th2) {
            lNd998w.warn("Failed to set channel option '{}' with value '{}' for channel '{}' of type '{}'", o5z56vt6, obj, n1vNRFSd, n1vNRFSd.getClass(), th2);
            if (pz7TsV) {
                throw th2;
            }
        }
    }

    public static void d3penA(N1vNRFSd n1vNRFSd, Map.Entry[] entryArr, LNd998w lNd998w) {
        for (Map.Entry entry : entryArr) {
            ceTXybVl(n1vNRFSd, (O5Z56VT6) entry.getKey(), entry.getValue(), lNd998w);
        }
    }

    public static Map.Entry[] mK94T(Map map) {
        return (Map.Entry[]) map.entrySet().toArray(i2VlO);
    }

    public static void mTWLV(HicDZW hicDZW, N1vNRFSd n1vNRFSd, SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        n1vNRFSd.eventLoop().execute(new AAnYcst(hicDZW, n1vNRFSd, socketAddress, iMpOqqn));
    }

    public static Map.Entry[] nyeBEo(Map map) {
        Map.Entry[] entryArr;
        synchronized (map) {
            entryArr = (Map.Entry[]) new LinkedHashMap(map).entrySet().toArray(dNE3s);
        }
        return entryArr;
    }

    public static Map uTIfLNK0(Map map) {
        return map.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(map));
    }

    public static void z3luKc(N1vNRFSd n1vNRFSd, Map.Entry[] entryArr) {
        for (Map.Entry entry : entryArr) {
            n1vNRFSd.attr((XbU7b) entry.getKey()).set(entry.getValue());
        }
    }

    public MY3jR aXYSYCVY(XbU7b xbU7b, Object obj) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(xbU7b, "key");
        if (obj == null) {
            this.xINpNt2d.remove(xbU7b);
        } else {
            this.xINpNt2d.put(xbU7b, obj);
        }
        return fk0tr();
    }

    public abstract void bsO5Vo(N1vNRFSd n1vNRFSd);

    public final SocketAddress c1pvtY() {
        return this.gmzPK;
    }

    public final Map.Entry[] eImdmIyv() {
        return mK94T(zDWsfFRp());
    }

    public final Map eLbhX59K() {
        return uTIfLNK0(this.xINpNt2d);
    }

    public final Map.Entry[] eTQUrp() {
        return nyeBEo(this.zYD7SXW6);
    }

    public MY3jR f4bPf() {
        if (this.njNibPNp == null) {
            throw new IllegalStateException("group not set");
        }
        if (this.vo5p9AUA != null) {
            return fk0tr();
        }
        throw new IllegalStateException("channel or channelFactory not set");
    }

    public HicDZW gA0EO() {
        f4bPf();
        return sMxPLer();
    }

    public HicDZW ivfTYNl(SocketAddress socketAddress) {
        f4bPf();
        return uYRSwDm((SocketAddress) p269io.netty.util.internal.VVpVRy.eLbhX59K(socketAddress, "localAddress"));
    }

    public final YcaGN jAM6dcNA() {
        return this.njNibPNp;
    }

    public final Map jdF33N() {
        Map mapUTIfLNK0;
        synchronized (this.zYD7SXW6) {
            mapUTIfLNK0 = uTIfLNK0(this.zYD7SXW6);
        }
        return mapUTIfLNK0;
    }

    public MY3jR n84TFkA9(Lx1jI lx1jI) {
        this.fdmP9GD = (Lx1jI) p269io.netty.util.internal.VVpVRy.eLbhX59K(lx1jI, "handler");
        return fk0tr();
    }

    public MY3jR oZ7qYn(N1vNRFSd n1vNRFSd) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(n1vNRFSd, "channelFactory");
        if (this.vo5p9AUA != null) {
            throw new IllegalStateException("channelFactory set already");
        }
        this.vo5p9AUA = n1vNRFSd;
        return fk0tr();
    }

    public MY3jR osx7Pl0E(GU39Hcg gU39Hcg) {
        return oZ7qYn(gU39Hcg);
    }

    public final Lx1jI oyaOvpOs() {
        return this.fdmP9GD;
    }

    public Collection rJCQt16() {
        ClassLoader classLoader = this.vskcqLTQ;
        if (classLoader == null) {
            classLoader = getClass().getClassLoader();
        }
        return W7Cnq5.eLbhX59K().aXYSYCVY(classLoader);
    }

    public final N1vNRFSd rjljd6i() {
        return this.vo5p9AUA;
    }

    public MY3jR rtsRj(YcaGN ycaGN) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(ycaGN, "group");
        if (this.njNibPNp != null) {
            throw new IllegalStateException("group set already");
        }
        this.njNibPNp = ycaGN;
        return fk0tr();
    }

    public final HicDZW sMxPLer() {
        N1vNRFSd n1vNRFSdEszJ2B0a = null;
        try {
            n1vNRFSdEszJ2B0a = this.vo5p9AUA.eszJ2B0a();
            bsO5Vo(n1vNRFSdEszJ2B0a);
            HicDZW hicDZWEGN7m5 = zPJpxWz().eLbhX59K().eGN7m5(n1vNRFSdEszJ2B0a);
            if (hicDZWEGN7m5.osx7Pl0E() != null) {
                if (n1vNRFSdEszJ2B0a.isRegistered()) {
                    n1vNRFSdEszJ2B0a.close();
                    return hicDZWEGN7m5;
                }
                n1vNRFSdEszJ2B0a.unsafe().dUI84();
            }
            return hicDZWEGN7m5;
        } catch (Throwable th2) {
            if (n1vNRFSdEszJ2B0a == null) {
                return new RNKsLmd(new GU39Hcg(), Jg4Z0Io9.lw3QOa).oZ7qYn(th2);
            }
            n1vNRFSdEszJ2B0a.unsafe().dUI84();
            return new RNKsLmd(n1vNRFSdEszJ2B0a, Jg4Z0Io9.lw3QOa).oZ7qYn(th2);
        }
    }

    public String toString() {
        return H8UuVVi.rjljd6i(this) + '(' + zPJpxWz() + ')';
    }

    public final HicDZW uYRSwDm(SocketAddress socketAddress) {
        HicDZW hicDZWSMxPLer = sMxPLer();
        N1vNRFSd n1vNRFSdDUI84 = hicDZWSMxPLer.dUI84();
        if (hicDZWSMxPLer.osx7Pl0E() != null) {
            return hicDZWSMxPLer;
        }
        if (hicDZWSMxPLer.isDone()) {
            IMpOqqn iMpOqqnNewPromise = n1vNRFSdDUI84.newPromise();
            mTWLV(hicDZWSMxPLer, n1vNRFSdDUI84, socketAddress, iMpOqqnNewPromise);
            return iMpOqqnNewPromise;
        }
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(n1vNRFSdDUI84);
        hicDZWSMxPLer.eszJ2B0a((JmXmcSi) new C2394MY3jR(rfq3aa8, hicDZWSMxPLer, n1vNRFSdDUI84, socketAddress));
        return rfq3aa8;
    }

    public MY3jR wtGiK9b(O5Z56VT6 o5z56vt6, Object obj) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(o5z56vt6, "option");
        synchronized (this.zYD7SXW6) {
            try {
                if (obj == null) {
                    this.zYD7SXW6.remove(o5z56vt6);
                } else {
                    this.zYD7SXW6.put(o5z56vt6, obj);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fk0tr();
    }

    public final Map zDWsfFRp() {
        return this.xINpNt2d;
    }

    public abstract p767za.AAnYcst zPJpxWz();

    public MY3jR(MY3jR mY3jR) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zYD7SXW6 = linkedHashMap;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.xINpNt2d = concurrentHashMap;
        this.njNibPNp = mY3jR.njNibPNp;
        this.vo5p9AUA = mY3jR.vo5p9AUA;
        this.fdmP9GD = mY3jR.fdmP9GD;
        this.gmzPK = mY3jR.gmzPK;
        synchronized (mY3jR.zYD7SXW6) {
            linkedHashMap.putAll(mY3jR.zYD7SXW6);
        }
        concurrentHashMap.putAll(mY3jR.xINpNt2d);
        this.vskcqLTQ = mY3jR.vskcqLTQ;
    }

    public final MY3jR fk0tr() {
        return this;
    }
}
