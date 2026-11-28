package p269io.netty.channel;

import Ia.Gyx10a;
import Ia.U080F;
import Ia.VVpVRy;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p269io.netty.util.Jg4Z0Io9;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.H8UuVVi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Qq2TyU2J implements H8UuVVi {
    public final p269io.netty.channel.N1vNRFSd gmzPK;
    public JQAVH i2VlO;
    public final GU39Hcg njNibPNp;
    public volatile ECK8f.MY3jR pz7TsV;
    public final Bv3FS vo5p9AUA;
    public Map vskcqLTQ;
    public final TPlO3 xINpNt2d;
    public final p269io.netty.channel.HicDZW zYD7SXW6;
    public boolean zigsCJW;
    public static final p269io.netty.util.internal.logging.LNd998w ca3iT = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(Qq2TyU2J.class);
    public static final String bBHqyf = u4hrVG5i(GU39Hcg.class);
    public static final String xnFvJEz = u4hrVG5i(Bv3FS.class);
    public static final Gyx10a cOkM2 = new MY3jR();
    public static final AtomicReferenceFieldUpdater sRtu3PUY = AtomicReferenceFieldUpdater.newUpdater(Qq2TyU2J.class, ECK8f.MY3jR.class, "pz7TsV");
    public final boolean fdmP9GD = Jg4Z0Io9.oZ7qYn();
    public boolean dNE3s = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ p269io.netty.channel.AAnYcst njNibPNp;

        public AAnYcst(p269io.netty.channel.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // java.lang.Runnable
        public void run() {
            Qq2TyU2J.this.kOOHmYh(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class HicDZW extends JQAVH {
        public HicDZW(p269io.netty.channel.AAnYcst aAnYcst) {
            super(aAnYcst);
        }

        @Override // io.netty.channel.Qq2TyU2J.JQAVH
        public void eszJ2B0a() {
            VVpVRy vVpVRyANB31q = this.njNibPNp.aNB31q();
            if (vVpVRyANB31q.jNLC3lHE()) {
                Qq2TyU2J.this.sVizei(this.njNibPNp);
                return;
            }
            try {
                vVpVRyANB31q.execute(this);
            } catch (RejectedExecutionException e10) {
                if (Qq2TyU2J.ca3iT.isWarnEnabled()) {
                    Qq2TyU2J.ca3iT.warn("Can't invoke handlerAdded() as the EventExecutor {} rejected it, removing handler {}.", vVpVRyANB31q, this.njNibPNp.rD35B(), e10);
                }
                Qq2TyU2J.this.ceTXybVl(this.njNibPNp);
                this.njNibPNp.hFmLjv();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Qq2TyU2J.this.sVizei(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class JQAVH implements Runnable {
        public final p269io.netty.channel.AAnYcst njNibPNp;
        public JQAVH vo5p9AUA;

        public JQAVH(p269io.netty.channel.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        public abstract void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public final /* synthetic */ p269io.netty.channel.AAnYcst njNibPNp;

        public LNd998w(p269io.netty.channel.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // java.lang.Runnable
        public void run() {
            Qq2TyU2J.this.qCP0O(Thread.currentThread(), this.njNibPNp, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Lx1jI extends JQAVH {
        public Lx1jI(p269io.netty.channel.AAnYcst aAnYcst) {
            super(aAnYcst);
        }

        @Override // io.netty.channel.Qq2TyU2J.JQAVH
        public void eszJ2B0a() {
            VVpVRy vVpVRyANB31q = this.njNibPNp.aNB31q();
            if (vVpVRyANB31q.jNLC3lHE()) {
                Qq2TyU2J.this.kOOHmYh(this.njNibPNp);
                return;
            }
            try {
                vVpVRyANB31q.execute(this);
            } catch (RejectedExecutionException e10) {
                if (Qq2TyU2J.ca3iT.isWarnEnabled()) {
                    Qq2TyU2J.ca3iT.warn("Can't invoke handlerRemoved() as the EventExecutor {} rejected it, removing handler {}.", vVpVRyANB31q, this.njNibPNp.rD35B(), e10);
                }
                this.njNibPNp.hFmLjv();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Qq2TyU2J.this.kOOHmYh(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends Gyx10a {
        @Override // Ia.Gyx10a
        /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
        public Map ivfTYNl() {
            return new WeakHashMap();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Runnable {
        public final /* synthetic */ p269io.netty.channel.AAnYcst njNibPNp;

        public N1vNRFSd(p269io.netty.channel.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // java.lang.Runnable
        public void run() {
            Qq2TyU2J.this.sVizei(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ p269io.netty.channel.AAnYcst njNibPNp;

        public RFQ3AA8(p269io.netty.channel.AAnYcst aAnYcst) {
            this.njNibPNp = aAnYcst;
        }

        @Override // java.lang.Runnable
        public void run() {
            Qq2TyU2J.this.e13FQ6(this.njNibPNp, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum W7Cnq5 {
        ADD_FIRST,
        ADD_LAST,
        ADD_BEFORE,
        ADD_AFTER
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class XbU7b {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[W7Cnq5.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[W7Cnq5.ADD_FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[W7Cnq5.ADD_LAST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[W7Cnq5.ADD_BEFORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[W7Cnq5.ADD_AFTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Qq2TyU2J(p269io.netty.channel.N1vNRFSd n1vNRFSd) {
        this.gmzPK = (p269io.netty.channel.N1vNRFSd) p269io.netty.util.internal.VVpVRy.eLbhX59K(n1vNRFSd, "channel");
        this.zYD7SXW6 = new Db8eU7XV(n1vNRFSd, null);
        this.xINpNt2d = new TPlO3(n1vNRFSd, true);
        Bv3FS bv3FS = new Bv3FS(this);
        this.vo5p9AUA = bv3FS;
        GU39Hcg gU39Hcg = new GU39Hcg(this);
        this.njNibPNp = gU39Hcg;
        gU39Hcg.njNibPNp = bv3FS;
        bv3FS.vo5p9AUA = gU39Hcg;
    }

    public static void akPTh9t(p269io.netty.channel.Lx1jI lx1jI) {
        if (lx1jI instanceof p269io.netty.channel.Bv3FS) {
            p269io.netty.channel.Bv3FS bv3FS = (p269io.netty.channel.Bv3FS) lx1jI;
            if (bv3FS.dUI84() || !bv3FS.njNibPNp) {
                bv3FS.njNibPNp = true;
                return;
            }
            throw new LksRT6(bv3FS.getClass().getName() + " is not a @Sharable handler, so can't be added or removed multiple times.");
        }
    }

    public static void c1pvtY(p269io.netty.channel.AAnYcst aAnYcst, p269io.netty.channel.AAnYcst aAnYcst2) {
        aAnYcst2.vo5p9AUA = aAnYcst;
        aAnYcst2.njNibPNp = aAnYcst.njNibPNp;
        aAnYcst.njNibPNp.vo5p9AUA = aAnYcst2;
        aAnYcst.njNibPNp = aAnYcst2;
    }

    public static void eImdmIyv(p269io.netty.channel.AAnYcst aAnYcst, p269io.netty.channel.AAnYcst aAnYcst2) {
        aAnYcst2.vo5p9AUA = aAnYcst.vo5p9AUA;
        aAnYcst2.njNibPNp = aAnYcst;
        aAnYcst.vo5p9AUA.njNibPNp = aAnYcst2;
        aAnYcst.vo5p9AUA = aAnYcst2;
    }

    public static String u4hrVG5i(Class cls) {
        return H8UuVVi.oZ7qYn(cls) + "#0";
    }

    public final p269io.netty.channel.AAnYcst aB0u11(p269io.netty.channel.Lx1jI lx1jI) {
        p269io.netty.channel.AAnYcst aAnYcst = (p269io.netty.channel.AAnYcst) baBvqf(lx1jI);
        if (aAnYcst != null) {
            return aAnYcst;
        }
        throw new NoSuchElementException(lx1jI.getClass().getName());
    }

    public final H8UuVVi asrpyB() {
        this.vo5p9AUA.flush();
        return this;
    }

    public final H8UuVVi ax4dV() {
        p269io.netty.channel.AAnYcst.asrpyB(this.njNibPNp);
        return this;
    }

    public final VVpVRy baBvqf(p269io.netty.channel.Lx1jI lx1jI) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(lx1jI, "handler");
        for (p269io.netty.channel.AAnYcst aAnYcst = this.njNibPNp.njNibPNp; aAnYcst != null; aAnYcst = aAnYcst.njNibPNp) {
            if (aAnYcst.sgXstV() == lx1jI) {
                return aAnYcst;
            }
        }
        return null;
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW bind(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.bind(socketAddress, iMpOqqn);
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi bsO5Vo(Object obj) {
        p269io.netty.channel.AAnYcst.e13FQ6(this.njNibPNp, obj);
        return this;
    }

    public final void bzHsCEa(p269io.netty.channel.AAnYcst aAnYcst, boolean z10) {
        JQAVH hicDZW = z10 ? new HicDZW(aAnYcst) : new Lx1jI(aAnYcst);
        JQAVH jqavh = this.i2VlO;
        if (jqavh == null) {
            this.i2VlO = hicDZW;
            return;
        }
        while (true) {
            JQAVH jqavh2 = jqavh.vo5p9AUA;
            if (jqavh2 == null) {
                jqavh.vo5p9AUA = hicDZW;
                return;
            }
            jqavh = jqavh2;
        }
    }

    public final String cNOKsX(p269io.netty.channel.Lx1jI lx1jI) {
        Map map = (Map) cOkM2.aXYSYCVY();
        Class<?> cls = lx1jI.getClass();
        String strU4hrVG5i = (String) map.get(cls);
        if (strU4hrVG5i == null) {
            strU4hrVG5i = u4hrVG5i(cls);
            map.put(cls, strU4hrVG5i);
        }
        if (oFBLnx7(strU4hrVG5i) == null) {
            return strU4hrVG5i;
        }
        int i10 = 1;
        String strSubstring = strU4hrVG5i.substring(0, strU4hrVG5i.length() - 1);
        while (true) {
            String str = strSubstring + i10;
            if (oFBLnx7(str) == null) {
                return str;
            }
            i10++;
        }
    }

    public final synchronized void ceTXybVl(p269io.netty.channel.AAnYcst aAnYcst) {
        p269io.netty.channel.AAnYcst aAnYcst2 = aAnYcst.vo5p9AUA;
        p269io.netty.channel.AAnYcst aAnYcst3 = aAnYcst.njNibPNp;
        aAnYcst2.njNibPNp = aAnYcst3;
        aAnYcst3.vo5p9AUA = aAnYcst2;
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW close() {
        return this.vo5p9AUA.close();
    }

    public final synchronized void cn2fu() {
        e13FQ6(this.njNibPNp.njNibPNp, false);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW connect(SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.connect(socketAddress, iMpOqqn);
    }

    public final p269io.netty.channel.HicDZW d3penA(SocketAddress socketAddress) {
        return this.vo5p9AUA.kOOHmYh(socketAddress);
    }

    public final p269io.netty.channel.N1vNRFSd dUI84() {
        return this.gmzPK;
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW deregister(IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.deregister(iMpOqqn);
    }

    public final p269io.netty.channel.HicDZW dhljW(SocketAddress socketAddress) {
        return this.vo5p9AUA.oqgjooY(socketAddress);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW disconnect(IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.disconnect(iMpOqqn);
    }

    public final void e13FQ6(p269io.netty.channel.AAnYcst aAnYcst, boolean z10) {
        Thread threadCurrentThread = Thread.currentThread();
        Bv3FS bv3FS = this.vo5p9AUA;
        while (aAnYcst != bv3FS) {
            VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
            if (!z10 && !vVpVRyANB31q.jcL6PiUV(threadCurrentThread)) {
                vVpVRyANB31q.execute(new RFQ3AA8(aAnYcst));
                return;
            } else {
                aAnYcst = aAnYcst.njNibPNp;
                z10 = false;
            }
        }
        qCP0O(threadCurrentThread, bv3FS.vo5p9AUA, z10);
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi eTQUrp(Throwable th2) {
        p269io.netty.channel.AAnYcst.pv6OM(this.njNibPNp, th2);
        return this;
    }

    public final void egsKh(p269io.netty.channel.AAnYcst aAnYcst) {
        p269io.netty.channel.AAnYcst aAnYcst2 = this.vo5p9AUA.vo5p9AUA;
        aAnYcst.vo5p9AUA = aAnYcst2;
        aAnYcst.njNibPNp = this.vo5p9AUA;
        aAnYcst2.njNibPNp = aAnYcst;
        this.vo5p9AUA.vo5p9AUA = aAnYcst;
    }

    public void elpzZmY(Object obj) {
        ReferenceCountUtil.release(obj);
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi f4bPf(Object obj) {
        p269io.netty.channel.AAnYcst.r5PETn(this.njNibPNp, obj);
        return this;
    }

    public final H8UuVVi fk0tr(U080F u080f, p269io.netty.channel.Lx1jI... lx1jIArr) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(lx1jIArr, "handlers");
        for (p269io.netty.channel.Lx1jI lx1jI : lx1jIArr) {
            if (lx1jI == null) {
                break;
            }
            wtGiK9b(u080f, null, lx1jI);
        }
        return this;
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi gA0EO() {
        p269io.netty.channel.AAnYcst.rCZ0V(this.njNibPNp);
        return this;
    }

    public final RkdvoZ gGesuy64() {
        return new AfGFIA(this.gmzPK);
    }

    public void gbFHS2(long j10) {
        AXWzg4r aXWzg4rAXYSYCVY = this.gmzPK.unsafe().aXYSYCVY();
        if (aXWzg4rAXYSYCVY != null) {
            aXWzg4rAXYSYCVY.rjljd6i(j10);
        }
    }

    public void h50zL1N(Throwable th2) {
        try {
            ca3iT.warn("An exceptionCaught() event was fired, and it reached at the tail of the pipeline. It usually means the last handler in the pipeline did not handle the exception.", th2);
        } finally {
            ReferenceCountUtil.release(th2);
        }
    }

    public final void hOK23P5() {
        JQAVH jqavh;
        synchronized (this) {
            this.zigsCJW = true;
            this.i2VlO = null;
        }
        for (jqavh = this.i2VlO; jqavh != null; jqavh = jqavh.vo5p9AUA) {
            jqavh.eszJ2B0a();
        }
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi iQPti(p269io.netty.channel.Lx1jI... lx1jIArr) {
        return fk0tr(null, lx1jIArr);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return k85yoboL().entrySet().iterator();
    }

    public final p269io.netty.channel.HicDZW ixFdeR(Object obj) {
        return this.vo5p9AUA.jQ1un5PA(obj);
    }

    public final p269io.netty.channel.AAnYcst jQ1un5PA(p269io.netty.channel.AAnYcst aAnYcst) {
        synchronized (this) {
            try {
                ceTXybVl(aAnYcst);
                if (!this.zigsCJW) {
                    bzHsCEa(aAnYcst, false);
                    return aAnYcst;
                }
                VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
                if (vVpVRyANB31q.jNLC3lHE()) {
                    kOOHmYh(aAnYcst);
                    return aAnYcst;
                }
                vVpVRyANB31q.execute(new AAnYcst(aAnYcst));
                return aAnYcst;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi jdF33N() {
        p269io.netty.channel.AAnYcst.pIeOLUO0(this.njNibPNp);
        return this;
    }

    public final Map k85yoboL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (p269io.netty.channel.AAnYcst aAnYcst = this.njNibPNp.njNibPNp; aAnYcst != this.vo5p9AUA; aAnYcst = aAnYcst.njNibPNp) {
            linkedHashMap.put(aAnYcst.rD35B(), aAnYcst.sgXstV());
        }
        return linkedHashMap;
    }

    public final void kOOHmYh(p269io.netty.channel.AAnYcst aAnYcst) {
        try {
            aAnYcst.akPTh9t();
        } catch (Throwable th2) {
            eTQUrp(new LksRT6(aAnYcst.sgXstV().getClass().getName() + ".handlerRemoved() has thrown an exception.", th2));
        }
    }

    public final H8UuVVi nZaGFW(U080F u080f, String str, p269io.netty.channel.Lx1jI lx1jI, String str2, W7Cnq5 w7Cnq5) {
        synchronized (this) {
            try {
                akPTh9t(lx1jI);
                p269io.netty.channel.AAnYcst aAnYcstOG3PNj = oG3PNj(u080f, pGHyP(str, lx1jI), lx1jI);
                int i10 = XbU7b.eszJ2B0a[w7Cnq5.ordinal()];
                if (i10 == 1) {
                    nyeBEo(aAnYcstOG3PNj);
                } else if (i10 == 2) {
                    egsKh(aAnYcstOG3PNj);
                } else if (i10 == 3) {
                    eImdmIyv(sgCXktTD(str2), aAnYcstOG3PNj);
                } else {
                    if (i10 != 4) {
                        throw new IllegalArgumentException("unknown add strategy: " + w7Cnq5);
                    }
                    c1pvtY(sgCXktTD(str2), aAnYcstOG3PNj);
                }
                if (!this.zigsCJW) {
                    aAnYcstOG3PNj.sxIF4R1();
                    bzHsCEa(aAnYcstOG3PNj, true);
                    return this;
                }
                VVpVRy vVpVRyANB31q = aAnYcstOG3PNj.aNB31q();
                if (vVpVRyANB31q.jNLC3lHE()) {
                    sVizei(aAnYcstOG3PNj);
                    return this;
                }
                yiLiUsMh(aAnYcstOG3PNj, vVpVRyANB31q);
                return this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final List names() {
        ArrayList arrayList = new ArrayList();
        for (p269io.netty.channel.AAnYcst aAnYcst = this.njNibPNp.njNibPNp; aAnYcst != null; aAnYcst = aAnYcst.njNibPNp) {
            arrayList.add(aAnYcst.rD35B());
        }
        return arrayList;
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW newFailedFuture(Throwable th2) {
        return new BgOcqi(this.gmzPK, null, th2);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final IMpOqqn newPromise() {
        return new RNKsLmd(this.gmzPK);
    }

    public final void nyeBEo(p269io.netty.channel.AAnYcst aAnYcst) {
        p269io.netty.channel.AAnYcst aAnYcst2 = this.njNibPNp.njNibPNp;
        aAnYcst.vo5p9AUA = this.njNibPNp;
        aAnYcst.njNibPNp = aAnYcst2;
        this.njNibPNp.njNibPNp = aAnYcst;
        aAnYcst2.vo5p9AUA = aAnYcst;
    }

    public final p269io.netty.channel.AAnYcst oFBLnx7(String str) {
        for (p269io.netty.channel.AAnYcst aAnYcst = this.njNibPNp.njNibPNp; aAnYcst != this.vo5p9AUA; aAnYcst = aAnYcst.njNibPNp) {
            if (aAnYcst.rD35B().equals(str)) {
                return aAnYcst;
            }
        }
        return null;
    }

    public final p269io.netty.channel.AAnYcst oG3PNj(U080F u080f, String str, p269io.netty.channel.Lx1jI lx1jI) {
        return new ZKBAd(this, oqgjooY(u080f), str, lx1jI);
    }

    public final VVpVRy oqgjooY(U080F u080f) {
        if (u080f == null) {
            return null;
        }
        Boolean bool = (Boolean) this.gmzPK.config().zDWsfFRp(O5Z56VT6.iAc5tE);
        if (bool != null && !bool.booleanValue()) {
            return u080f.next();
        }
        Map identityHashMap = this.vskcqLTQ;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap(4);
            this.vskcqLTQ = identityHashMap;
        }
        VVpVRy vVpVRy = (VVpVRy) identityHashMap.get(u080f);
        if (vVpVRy != null) {
            return vVpVRy;
        }
        VVpVRy next = u080f.next();
        identityHashMap.put(u080f, next);
        return next;
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi oyaOvpOs() {
        p269io.netty.channel.AAnYcst.zgyCN88q(this.njNibPNp);
        return this;
    }

    public final String pGHyP(String str, p269io.netty.channel.Lx1jI lx1jI) {
        if (str == null) {
            return cNOKsX(lx1jI);
        }
        wZvYQ(str);
        return str;
    }

    public final p269io.netty.channel.HicDZW pXVfQS(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return this.vo5p9AUA.htsFy(socketAddress, socketAddress2);
    }

    public final p269io.netty.channel.HicDZW pfHToxF() {
        return this.zYD7SXW6;
    }

    public final Object pjLCAo(Object obj, p269io.netty.channel.AAnYcst aAnYcst) {
        return this.fdmP9GD ? ReferenceCountUtil.touch(obj, aAnYcst) : obj;
    }

    public void pv6OM(long j10) {
        AXWzg4r aXWzg4rAXYSYCVY = this.gmzPK.unsafe().aXYSYCVY();
        if (aXWzg4rAXYSYCVY != null) {
            aXWzg4rAXYSYCVY.uTIfLNK0(j10);
        }
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi pwNLHN6(p269io.netty.channel.Lx1jI lx1jI) {
        jQ1un5PA(aB0u11(lx1jI));
        return this;
    }

    public final void qCP0O(Thread thread, p269io.netty.channel.AAnYcst aAnYcst, boolean z10) {
        GU39Hcg gU39Hcg = this.njNibPNp;
        while (aAnYcst != gU39Hcg) {
            VVpVRy vVpVRyANB31q = aAnYcst.aNB31q();
            if (!z10 && !vVpVRyANB31q.jcL6PiUV(thread)) {
                vVpVRyANB31q.execute(new LNd998w(aAnYcst));
                return;
            }
            ceTXybVl(aAnYcst);
            kOOHmYh(aAnYcst);
            aAnYcst = aAnYcst.vo5p9AUA;
            z10 = false;
        }
    }

    public final ECK8f.MY3jR rCZ0V() {
        ECK8f.MY3jR mY3jR = this.pz7TsV;
        if (mY3jR != null) {
            return mY3jR;
        }
        ECK8f.MY3jR mY3jREszJ2B0a = this.gmzPK.config().q1ORKN().eszJ2B0a();
        return !androidx.concurrent.futures.AAnYcst.eszJ2B0a(sRtu3PUY, this, null, mY3jREszJ2B0a) ? this.pz7TsV : mY3jREszJ2B0a;
    }

    public final void rE2D9ww() {
        if (this.dNE3s) {
            this.dNE3s = false;
            hOK23P5();
        }
    }

    public final H8UuVVi rxiMtKDl() {
        this.vo5p9AUA.read();
        return this;
    }

    public final void sVizei(p269io.netty.channel.AAnYcst aAnYcst) {
        try {
            aAnYcst.wZvYQ();
        } catch (Throwable th2) {
            try {
                ceTXybVl(aAnYcst);
                aAnYcst.akPTh9t();
                eTQUrp(new LksRT6(aAnYcst.sgXstV().getClass().getName() + ".handlerAdded() has thrown an exception; removed.", th2));
            } catch (Throwable th3) {
                p269io.netty.util.internal.logging.LNd998w lNd998w = ca3iT;
                if (lNd998w.isWarnEnabled()) {
                    lNd998w.warn("Failed to remove a handler: " + aAnYcst.rD35B(), th3);
                }
                eTQUrp(new LksRT6(aAnYcst.sgXstV().getClass().getName() + ".handlerAdded() has thrown an exception; also failed to remove.", th2));
            }
        }
    }

    public final p269io.netty.channel.AAnYcst sgCXktTD(String str) {
        p269io.netty.channel.AAnYcst aAnYcst = (p269io.netty.channel.AAnYcst) zlPyDfl(str);
        if (aAnYcst != null) {
            return aAnYcst;
        }
        throw new NoSuchElementException(str);
    }

    public final p269io.netty.channel.HicDZW supclA() {
        return this.vo5p9AUA.dhljW();
    }

    public void tV9jQB5(Object obj) {
        try {
            ca3iT.debug("Discarded inbound message {} that reached at the tail of the pipeline. Please check your pipeline configuration.", obj);
        } finally {
            ReferenceCountUtil.release(obj);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(H8UuVVi.rjljd6i(this));
        sb2.append('{');
        p269io.netty.channel.AAnYcst aAnYcst = this.njNibPNp.njNibPNp;
        while (aAnYcst != this.vo5p9AUA) {
            sb2.append('(');
            sb2.append(aAnYcst.rD35B());
            sb2.append(" = ");
            sb2.append(aAnYcst.sgXstV().getClass().getName());
            sb2.append(')');
            aAnYcst = aAnYcst.njNibPNp;
            if (aAnYcst == this.vo5p9AUA) {
                break;
            }
            sb2.append(", ");
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // p269io.netty.channel.XR9Xco
    public final IMpOqqn voidPromise() {
        return this.xINpNt2d;
    }

    public final void wZvYQ(String str) {
        if (oFBLnx7(str) == null) {
            return;
        }
        throw new IllegalArgumentException("Duplicate handler name: " + str);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW write(Object obj) {
        return this.vo5p9AUA.write(obj);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW writeAndFlush(Object obj, IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.writeAndFlush(obj, iMpOqqn);
    }

    public final H8UuVVi wtGiK9b(U080F u080f, String str, p269io.netty.channel.Lx1jI lx1jI) {
        return nZaGFW(u080f, str, lx1jI, null, W7Cnq5.ADD_LAST);
    }

    public void xAepMXB(VVpVRy vVpVRy, Object obj) {
        tV9jQB5(obj);
        p269io.netty.util.internal.logging.LNd998w lNd998w = ca3iT;
        if (lNd998w.isDebugEnabled()) {
            lNd998w.debug("Discarded message pipeline : {}. Channel : {}.", vVpVRy.pipeline().names(), vVpVRy.dUI84());
        }
    }

    public final p269io.netty.channel.HicDZW yRhi0ouT() {
        return this.vo5p9AUA.pXVfQS();
    }

    public final void yiLiUsMh(p269io.netty.channel.AAnYcst aAnYcst, VVpVRy vVpVRy) {
        aAnYcst.sxIF4R1();
        vVpVRy.execute(new N1vNRFSd(aAnYcst));
    }

    @Override // p269io.netty.channel.H8UuVVi
    public final H8UuVVi z3luKc() {
        p269io.netty.channel.AAnYcst.supclA(this.njNibPNp);
        return this;
    }

    public final H8UuVVi zgyCN88q() {
        p269io.netty.channel.AAnYcst.qCP0O(this.njNibPNp);
        return this;
    }

    public final VVpVRy zlPyDfl(String str) {
        return oFBLnx7((String) p269io.netty.util.internal.VVpVRy.eLbhX59K(str, "name"));
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW close(IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.close(iMpOqqn);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW connect(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.connect(socketAddress, socketAddress2, iMpOqqn);
    }

    @Override // p269io.netty.channel.XR9Xco
    public final p269io.netty.channel.HicDZW write(Object obj, IMpOqqn iMpOqqn) {
        return this.vo5p9AUA.write(obj, iMpOqqn);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class Bv3FS extends p269io.netty.channel.AAnYcst implements VI3TfJlk {
        public Bv3FS(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J, null, Qq2TyU2J.xnFvJEz, Bv3FS.class);
            tV9jQB5();
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void aXYSYCVY(VVpVRy vVpVRy) {
            Qq2TyU2J.this.oZuW0();
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void mTWLV(VVpVRy vVpVRy) {
            Qq2TyU2J.this.bJd1xA();
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void n84TFkA9(VVpVRy vVpVRy) {
            Qq2TyU2J.this.o2Yc6s8();
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void osx7Pl0E(VVpVRy vVpVRy, Object obj) {
            Qq2TyU2J.this.xAepMXB(vVpVRy, obj);
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void sMxPLer(VVpVRy vVpVRy, Object obj) {
            Qq2TyU2J.this.elpzZmY(obj);
        }

        @Override // p269io.netty.channel.Lx1jI
        public void uTIfLNK0(VVpVRy vVpVRy, Throwable th2) {
            Qq2TyU2J.this.h50zL1N(th2);
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void zDWsfFRp(VVpVRy vVpVRy) {
            Qq2TyU2J.this.cSo0B();
        }

        @Override // p269io.netty.channel.VVpVRy
        public p269io.netty.channel.Lx1jI sgXstV() {
            return this;
        }

        @Override // p269io.netty.channel.Lx1jI
        public void q1ORKN(VVpVRy vVpVRy) {
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void qLLw0g(VVpVRy vVpVRy) {
        }

        @Override // p269io.netty.channel.Lx1jI
        public void uYRSwDm(VVpVRy vVpVRy) {
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void yxejkub(VVpVRy vVpVRy) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class GU39Hcg extends p269io.netty.channel.AAnYcst implements JmXmcSi, VI3TfJlk {
        public final io.netty.channel.N1vNRFSd.MY3jR ca3iT;

        public GU39Hcg(Qq2TyU2J qq2TyU2J) {
            super(qq2TyU2J, null, Qq2TyU2J.bBHqyf, GU39Hcg.class);
            this.ca3iT = qq2TyU2J.dUI84().unsafe();
            tV9jQB5();
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void aXYSYCVY(VVpVRy vVpVRy) {
            vVpVRy.gA0EO();
            k85yoboL();
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void eszJ2B0a(VVpVRy vVpVRy, IMpOqqn iMpOqqn) {
            this.ca3iT.deregister(iMpOqqn);
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void ivfTYNl(VVpVRy vVpVRy, IMpOqqn iMpOqqn) {
            this.ca3iT.disconnect(iMpOqqn);
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void jAM6dcNA(VVpVRy vVpVRy) {
            this.ca3iT.eLbhX59K();
        }

        public final void k85yoboL() {
            if (Qq2TyU2J.this.gmzPK.config().dUI84()) {
                Qq2TyU2J.this.gmzPK.read();
            }
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void mTWLV(VVpVRy vVpVRy) {
            vVpVRy.fIz14cTt();
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void n84TFkA9(VVpVRy vVpVRy) {
            vVpVRy.jdF33N();
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void oZ7qYn(VVpVRy vVpVRy, SocketAddress socketAddress, IMpOqqn iMpOqqn) {
            this.ca3iT.bind(socketAddress, iMpOqqn);
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void osx7Pl0E(VVpVRy vVpVRy, Object obj) {
            vVpVRy.bsO5Vo(obj);
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void qLLw0g(VVpVRy vVpVRy) {
            vVpVRy.myMyVU();
            if (Qq2TyU2J.this.gmzPK.isOpen()) {
                return;
            }
            Qq2TyU2J.this.cn2fu();
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void rJCQt16(VVpVRy vVpVRy, SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
            this.ca3iT.connect(socketAddress, socketAddress2, iMpOqqn);
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void rjljd6i(VVpVRy vVpVRy, Object obj, IMpOqqn iMpOqqn) {
            this.ca3iT.write(obj, iMpOqqn);
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void rtsRj(VVpVRy vVpVRy, IMpOqqn iMpOqqn) {
            this.ca3iT.close(iMpOqqn);
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void sMxPLer(VVpVRy vVpVRy, Object obj) {
            vVpVRy.f4bPf(obj);
        }

        @Override // p269io.netty.channel.Lx1jI
        public void uTIfLNK0(VVpVRy vVpVRy, Throwable th2) {
            vVpVRy.eTQUrp(th2);
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void yxejkub(VVpVRy vVpVRy) {
            Qq2TyU2J.this.rE2D9ww();
            vVpVRy.oyaOvpOs();
        }

        @Override // p269io.netty.channel.VI3TfJlk
        public void zDWsfFRp(VVpVRy vVpVRy) {
            vVpVRy.z3luKc();
            k85yoboL();
        }

        @Override // p269io.netty.channel.JmXmcSi
        public void zPJpxWz(VVpVRy vVpVRy) {
            this.ca3iT.flush();
        }

        @Override // p269io.netty.channel.VVpVRy
        public p269io.netty.channel.Lx1jI sgXstV() {
            return this;
        }

        @Override // p269io.netty.channel.Lx1jI
        public void q1ORKN(VVpVRy vVpVRy) {
        }

        @Override // p269io.netty.channel.Lx1jI
        public void uYRSwDm(VVpVRy vVpVRy) {
        }
    }

    public void bJd1xA() {
    }

    public void cSo0B() {
    }

    public void o2Yc6s8() {
    }

    public void oZuW0() {
    }
}
