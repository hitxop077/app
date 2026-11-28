package p269io.netty.resolver.dns;

import Ea.GMtmhHQ;
import Ea.H8UuVVi;
import Ea.IMpOqqn;
import Ea.Jg4Z0Io9;
import Ia.AXWzg4r;
import Ia.JmXmcSi;
import Ia.PGzD6265;
import java.net.InetSocketAddress;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import p269io.netty.channel.Gyx10a;
import p269io.netty.channel.HicDZW;
import p269io.netty.channel.JQAVH;
import p269io.netty.handler.codec.dns.TcpDnsQueryEncoder;
import p269io.netty.handler.codec.dns.TcpDnsResponseDecoder;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class DnsQueryContext {
    public static final TcpDnsQueryEncoder mTWLV;
    public static final p269io.netty.util.internal.logging.LNd998w uYRSwDm;
    public static final long yxejkub;
    public final InetSocketAddress aXYSYCVY;
    public final H8UuVVi dUI84;
    public final XR9Xco eLbhX59K;
    public final p269io.netty.channel.N1vNRFSd eszJ2B0a;
    public final Jg4Z0Io9 ivfTYNl;
    public final boolean oZ7qYn;
    public final H8UuVVi[] osx7Pl0E;
    public volatile AXWzg4r q1ORKN;
    public final long qLLw0g;
    public final p767za.RFQ3AA8 rjljd6i;
    public int uTIfLNK0 = Integer.MIN_VALUE;
    public final PGzD6265 zDWsfFRp;
    public final boolean zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements JmXmcSi {

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Runnable {
            public MY3jR() {
            }

            @Override // java.lang.Runnable
            public void run() {
                DnsQueryContext dnsQueryContext = DnsQueryContext.this;
                dnsQueryContext.mK94T(dnsQueryContext.aXYSYCVY);
            }
        }

        public AAnYcst() {
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            AXWzg4r aXWzg4r2 = DnsQueryContext.this.q1ORKN;
            if (aXWzg4r2 != null) {
                DnsQueryContext.this.q1ORKN = null;
                aXWzg4r2.cancel(false);
            }
            Throwable thOsx7Pl0E = aXWzg4r.osx7Pl0E();
            if ((thOsx7Pl0E instanceof Jg4Z0Io9) || (thOsx7Pl0E instanceof CancellationException)) {
                DnsQueryContext.this.eszJ2B0a.eventLoop().schedule((Runnable) new MY3jR(), DnsQueryContext.yxejkub, TimeUnit.MILLISECONDS);
            } else {
                DnsQueryContext dnsQueryContext = DnsQueryContext.this;
                dnsQueryContext.mK94T(dnsQueryContext.aXYSYCVY);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public final /* synthetic */ long njNibPNp;

        public LNd998w(long j10) {
            this.njNibPNp = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (DnsQueryContext.this.zDWsfFRp.isDone()) {
                return;
            }
            DnsQueryContext.this.rJCQt16("query '" + DnsQueryContext.this.uTIfLNK0 + "' via " + DnsQueryContext.this.c1pvtY() + " timed out after " + this.njNibPNp + " milliseconds", null, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends Ea.AAnYcst {
        public MY3jR(int i10, int i11, int i12) {
            super(i10, i11, i12);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements p269io.netty.channel.LNd998w {
        public final Ea.PGzD6265 gmzPK;
        public final InetSocketAddress njNibPNp;
        public final InetSocketAddress vo5p9AUA;

        public N1vNRFSd(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, Ea.PGzD6265 pGzD6265) {
            this.njNibPNp = inetSocketAddress;
            this.vo5p9AUA = inetSocketAddress2;
            this.gmzPK = pGzD6265;
        }

        @Override // p269io.netty.channel.LNd998w
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public InetSocketAddress yiLiUsMh() {
            return this.vo5p9AUA;
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public p269io.netty.channel.LNd998w retain() {
            this.gmzPK.retain();
            return this;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p269io.netty.channel.LNd998w)) {
                return false;
            }
            p269io.netty.channel.LNd998w lNd998w = (p269io.netty.channel.LNd998w) obj;
            if (eImdmIyv() == null) {
                if (lNd998w.eImdmIyv() != null) {
                    return false;
                }
            } else if (!eImdmIyv().equals(lNd998w.eImdmIyv())) {
                return false;
            }
            if (yiLiUsMh() == null) {
                if (lNd998w.yiLiUsMh() != null) {
                    return false;
                }
            } else if (!yiLiUsMh().equals(lNd998w.yiLiUsMh())) {
                return false;
            }
            return this.gmzPK.equals(obj);
        }

        @Override // p269io.netty.channel.LNd998w, Aa.SFMiYa
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Ea.PGzD6265 q1ORKN() {
            return this.gmzPK;
        }

        public int hashCode() {
            int iHashCode = this.gmzPK.hashCode();
            if (eImdmIyv() != null) {
                iHashCode = (iHashCode * 31) + eImdmIyv().hashCode();
            }
            return yiLiUsMh() != null ? (iHashCode * 31) + yiLiUsMh().hashCode() : iHashCode;
        }

        @Override // p269io.netty.channel.LNd998w
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public InetSocketAddress eImdmIyv() {
            return this.njNibPNp;
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
        public p269io.netty.channel.LNd998w touch(Object obj) {
            this.gmzPK.touch(obj);
            return this;
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
        public p269io.netty.channel.LNd998w touch() {
            this.gmzPK.touch();
            return this;
        }

        @Override // p269io.netty.util.JmXmcSi
        public int refCnt() {
            return this.gmzPK.refCnt();
        }

        @Override // p269io.netty.util.JmXmcSi
        public boolean release() {
            return this.gmzPK.release();
        }

        @Override // p269io.netty.util.JmXmcSi
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public p269io.netty.channel.LNd998w retain(int i10) {
            this.gmzPK.retain(i10);
            return this;
        }

        @Override // p269io.netty.util.JmXmcSi
        public boolean release(int i10) {
            return this.gmzPK.release(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements JQAVH {
        public final /* synthetic */ HicDZW zDWsfFRp;

        public RFQ3AA8(HicDZW hicDZW) {
            this.zDWsfFRp = hicDZW;
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(HicDZW hicDZW) {
            DnsQueryContext dnsQueryContext = DnsQueryContext.this;
            dnsQueryContext.sMxPLer(dnsQueryContext.qLLw0g, this.zDWsfFRp);
        }
    }

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(DnsQueryContext.class);
        uYRSwDm = lNd998wAXYSYCVY;
        long jOsx7Pl0E = LksRT6.osx7Pl0E("io.netty.resolver.dns.idReuseOnTimeoutDelayMillis", 10000L);
        yxejkub = jOsx7Pl0E;
        lNd998wAXYSYCVY.debug("-Dio.netty.resolver.dns.idReuseOnTimeoutDelayMillis: {}", Long.valueOf(jOsx7Pl0E));
        mTWLV = new TcpDnsQueryEncoder();
    }

    public DnsQueryContext(p269io.netty.channel.N1vNRFSd n1vNRFSd, InetSocketAddress inetSocketAddress, XR9Xco xR9Xco, int i10, boolean z10, long j10, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, p767za.RFQ3AA8 rfq3aa8, boolean z11) {
        this.eszJ2B0a = (p269io.netty.channel.N1vNRFSd) VVpVRy.eLbhX59K(n1vNRFSd, "channel");
        this.eLbhX59K = (XR9Xco) VVpVRy.eLbhX59K(xR9Xco, "queryContextManager");
        this.aXYSYCVY = (InetSocketAddress) VVpVRy.eLbhX59K(inetSocketAddress, "nameServerAddr");
        this.ivfTYNl = (Jg4Z0Io9) VVpVRy.eLbhX59K(jg4Z0Io9, "question");
        this.osx7Pl0E = (H8UuVVi[]) VVpVRy.eLbhX59K(h8UuVViArr, "additionals");
        this.zDWsfFRp = (PGzD6265) VVpVRy.eLbhX59K(pGzD6265, "promise");
        this.oZ7qYn = z10;
        this.qLLw0g = j10;
        this.rjljd6i = rfq3aa8;
        this.zPJpxWz = z11;
        if (i10 <= 0 || oyaOvpOs(h8UuVViArr)) {
            this.dUI84 = null;
        } else {
            this.dUI84 = new MY3jR(i10, 0, 0);
        }
    }

    public static boolean oyaOvpOs(H8UuVVi[] h8UuVViArr) {
        if (h8UuVViArr != null && h8UuVViArr.length > 0) {
            for (H8UuVVi h8UuVVi : h8UuVViArr) {
                if (h8UuVVi.eszJ2B0a() == IMpOqqn.gzG2nSGx) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract Ea.AXWzg4r bsO5Vo(int i10, InetSocketAddress inetSocketAddress);

    public abstract String c1pvtY();

    public final Jg4Z0Io9 eImdmIyv() {
        return this.ivfTYNl;
    }

    public final boolean eTQUrp(final Object obj) {
        p767za.RFQ3AA8 rfq3aa8 = this.rjljd6i;
        if (rfq3aa8 == null) {
            return false;
        }
        rfq3aa8.sVizei(this.aXYSYCVY).eszJ2B0a((JmXmcSi) new JQAVH() { // from class: io.netty.resolver.dns.DnsQueryContext.5

            /* JADX INFO: renamed from: io.netty.resolver.dns.DnsQueryContext$5$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public class MY3jR implements JmXmcSi {
                public final /* synthetic */ p269io.netty.channel.N1vNRFSd zDWsfFRp;

                public MY3jR(p269io.netty.channel.N1vNRFSd n1vNRFSd) {
                    this.zDWsfFRp = n1vNRFSd;
                }

                @Override // Ia.JmXmcSi
                public void eszJ2B0a(AXWzg4r aXWzg4r) {
                    if (aXWzg4r.jAM6dcNA()) {
                        DnsQueryContext.this.rtsRj((p269io.netty.channel.LNd998w) aXWzg4r.bsO5Vo(), false);
                        ReferenceCountUtil.release(obj);
                    } else {
                        AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                        DnsQueryContext.this.jAM6dcNA(obj, aXWzg4r);
                    }
                    this.zDWsfFRp.close();
                }
            }

            @Override // Ia.JmXmcSi
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public void eszJ2B0a(HicDZW hicDZW) {
                if (!hicDZW.jAM6dcNA()) {
                    DnsQueryContext.uYRSwDm.debug("{} Unable to fallback to TCP [{}: {}]", hicDZW.dUI84(), Integer.valueOf(DnsQueryContext.this.uTIfLNK0), DnsQueryContext.this.aXYSYCVY, hicDZW.osx7Pl0E());
                    DnsQueryContext.this.jAM6dcNA(obj, hicDZW);
                    return;
                }
                p269io.netty.channel.N1vNRFSd n1vNRFSdDUI84 = hicDZW.dUI84();
                PGzD6265 pGzD6265NewPromise = n1vNRFSdDUI84.eventLoop().newPromise();
                final FsJiNjAN fsJiNjAN = new FsJiNjAN(n1vNRFSdDUI84, (InetSocketAddress) n1vNRFSdDUI84.remoteAddress(), DnsQueryContext.this.eLbhX59K, 0, DnsQueryContext.this.oZ7qYn, DnsQueryContext.this.qLLw0g, DnsQueryContext.this.eImdmIyv(), DnsQueryContext.this.osx7Pl0E, pGzD6265NewPromise);
                n1vNRFSdDUI84.pipeline().iQPti(DnsQueryContext.mTWLV);
                n1vNRFSdDUI84.pipeline().iQPti(new TcpDnsResponseDecoder());
                n1vNRFSdDUI84.pipeline().iQPti(new Gyx10a() { // from class: io.netty.resolver.dns.DnsQueryContext.5.1
                    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
                    public void osx7Pl0E(p269io.netty.channel.VVpVRy vVpVRy, Object obj2) {
                        p269io.netty.channel.N1vNRFSd n1vNRFSdDUI85 = vVpVRy.dUI84();
                        Ea.PGzD6265 pGzD6265 = (Ea.PGzD6265) obj2;
                        int iId = pGzD6265.id();
                        if (DnsQueryContext.uYRSwDm.isDebugEnabled()) {
                            DnsQueryContext.uYRSwDm.debug("{} RECEIVED: TCP [{}: {}], {}", n1vNRFSdDUI85, Integer.valueOf(iId), n1vNRFSdDUI85.remoteAddress(), pGzD6265);
                        }
                        DnsQueryContext dnsQueryContextAXYSYCVY = DnsQueryContext.this.eLbhX59K.aXYSYCVY(DnsQueryContext.this.aXYSYCVY, iId);
                        if (dnsQueryContextAXYSYCVY != null && dnsQueryContextAXYSYCVY.n84TFkA9()) {
                            DnsQueryContext.uYRSwDm.debug("{} Received a DNS response for a query that was timed out or cancelled : TCP [{}: {}]", n1vNRFSdDUI85, Integer.valueOf(iId), DnsQueryContext.this.aXYSYCVY);
                            pGzD6265.release();
                            return;
                        }
                        FsJiNjAN fsJiNjAN2 = fsJiNjAN;
                        if (dnsQueryContextAXYSYCVY == fsJiNjAN2) {
                            fsJiNjAN2.rtsRj(new N1vNRFSd((InetSocketAddress) vVpVRy.dUI84().remoteAddress(), (InetSocketAddress) vVpVRy.dUI84().localAddress(), pGzD6265), false);
                            return;
                        }
                        pGzD6265.release();
                        fsJiNjAN.rJCQt16("Received TCP DNS response with unexpected ID", null, false);
                        if (DnsQueryContext.uYRSwDm.isDebugEnabled()) {
                            DnsQueryContext.uYRSwDm.debug("{} Received a DNS response with an unexpected ID: TCP [{}: {}]", n1vNRFSdDUI85, Integer.valueOf(iId), n1vNRFSdDUI85.remoteAddress());
                        }
                    }

                    @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.Bv3FS, p269io.netty.channel.Lx1jI
                    public void uTIfLNK0(p269io.netty.channel.VVpVRy vVpVRy, Throwable th2) {
                        if (fsJiNjAN.rJCQt16("TCP fallback error", th2, false) && DnsQueryContext.uYRSwDm.isDebugEnabled()) {
                            DnsQueryContext.uYRSwDm.debug("{} Error during processing response: TCP [{}: {}]", vVpVRy.dUI84(), Integer.valueOf(DnsQueryContext.this.uTIfLNK0), vVpVRy.dUI84().remoteAddress(), th2);
                        }
                    }
                });
                pGzD6265NewPromise.eszJ2B0a((JmXmcSi) new MY3jR(n1vNRFSdDUI84));
                fsJiNjAN.jdF33N(true);
            }
        });
        return true;
    }

    public final void gA0EO(Ea.AXWzg4r aXWzg4r, boolean z10, p269io.netty.channel.IMpOqqn iMpOqqn) {
        HicDZW hicDZWWriteAndFlush = z10 ? this.eszJ2B0a.writeAndFlush(aXWzg4r, iMpOqqn) : this.eszJ2B0a.write(aXWzg4r, iMpOqqn);
        if (hicDZWWriteAndFlush.isDone()) {
            sMxPLer(this.qLLw0g, hicDZWWriteAndFlush);
        } else {
            hicDZWWriteAndFlush.eszJ2B0a((JmXmcSi) new RFQ3AA8(hicDZWWriteAndFlush));
        }
    }

    public final void jAM6dcNA(Object obj, AXWzg4r aXWzg4r) {
        if (!(obj instanceof Throwable)) {
            rtsRj((p269io.netty.channel.LNd998w) obj, false);
            return;
        }
        Throwable th2 = (Throwable) obj;
        p269io.netty.util.internal.PGzD6265.eszJ2B0a(th2, aXWzg4r.osx7Pl0E());
        this.zDWsfFRp.oyaOvpOs(th2);
    }

    public final HicDZW jdF33N(boolean z10) {
        int iEszJ2B0a = this.eLbhX59K.eszJ2B0a(this.aXYSYCVY, this);
        this.uTIfLNK0 = iEszJ2B0a;
        if (iEszJ2B0a == -1) {
            IllegalStateException illegalStateException = new IllegalStateException("query ID space exhausted: " + eImdmIyv());
            rJCQt16("failed to send a query via " + c1pvtY(), illegalStateException, false);
            return this.eszJ2B0a.newFailedFuture(illegalStateException);
        }
        this.zDWsfFRp.eszJ2B0a((JmXmcSi) new AAnYcst());
        Jg4Z0Io9 jg4Z0Io9EImdmIyv = eImdmIyv();
        Ea.AXWzg4r aXWzg4rBsO5Vo = bsO5Vo(this.uTIfLNK0, this.aXYSYCVY);
        aXWzg4rBsO5Vo.dUI84(this.oZ7qYn);
        aXWzg4rBsO5Vo.yxejkub(GMtmhHQ.QUESTION, jg4Z0Io9EImdmIyv);
        for (H8UuVVi h8UuVVi : this.osx7Pl0E) {
            aXWzg4rBsO5Vo.yxejkub(GMtmhHQ.ADDITIONAL, h8UuVVi);
        }
        H8UuVVi h8UuVVi2 = this.dUI84;
        if (h8UuVVi2 != null) {
            aXWzg4rBsO5Vo.yxejkub(GMtmhHQ.ADDITIONAL, h8UuVVi2);
        }
        p269io.netty.util.internal.logging.LNd998w lNd998w = uYRSwDm;
        if (lNd998w.isDebugEnabled()) {
            lNd998w.debug("{} WRITE: {}, [{}: {}], {}", this.eszJ2B0a, c1pvtY(), Integer.valueOf(this.uTIfLNK0), this.aXYSYCVY, jg4Z0Io9EImdmIyv);
        }
        return nyeBEo(aXWzg4rBsO5Vo, z10);
    }

    public final void mK94T(InetSocketAddress inetSocketAddress) {
        this.eLbhX59K.ivfTYNl(inetSocketAddress, this.uTIfLNK0);
    }

    public final boolean n84TFkA9() {
        return this.zDWsfFRp.isDone();
    }

    public final HicDZW nyeBEo(Ea.AXWzg4r aXWzg4r, boolean z10) {
        p269io.netty.channel.IMpOqqn iMpOqqnNewPromise = this.eszJ2B0a.newPromise();
        gA0EO(aXWzg4r, z10, iMpOqqnNewPromise);
        return iMpOqqnNewPromise;
    }

    public final boolean rJCQt16(String str, Throwable th2, boolean z10) {
        Throwable jmXmcSi;
        if (this.zDWsfFRp.isDone()) {
            return false;
        }
        Jg4Z0Io9 jg4Z0Io9EImdmIyv = eImdmIyv();
        StringBuilder sb2 = new StringBuilder(str.length() + 128);
        sb2.append('[');
        sb2.append(this.uTIfLNK0);
        sb2.append(": ");
        sb2.append(this.aXYSYCVY);
        sb2.append("] ");
        sb2.append(jg4Z0Io9EImdmIyv);
        sb2.append(' ');
        sb2.append(str);
        sb2.append(" (no stack trace available)");
        if (z10) {
            jmXmcSi = new Jg4Z0Io9(this.aXYSYCVY, jg4Z0Io9EImdmIyv, sb2.toString());
            if (this.zPJpxWz && eTQUrp(jmXmcSi)) {
                return false;
            }
        } else {
            jmXmcSi = new JmXmcSi(this.aXYSYCVY, jg4Z0Io9EImdmIyv, sb2.toString(), th2);
        }
        return this.zDWsfFRp.oyaOvpOs(jmXmcSi);
    }

    public void rtsRj(p269io.netty.channel.LNd998w lNd998w, boolean z10) {
        if (z10 && eTQUrp(lNd998w)) {
            return;
        }
        Ea.PGzD6265 pGzD6265 = (Ea.PGzD6265) lNd998w.q1ORKN();
        GMtmhHQ gMtmhHQ = GMtmhHQ.QUESTION;
        if (pGzD6265.fIz14cTt(gMtmhHQ) != 1) {
            uYRSwDm.warn("{} Received a DNS response with invalid number of questions. Expected: 1, found: {}", this.eszJ2B0a, lNd998w);
        } else if (!eImdmIyv().equals(pGzD6265.aNB31q(gMtmhHQ))) {
            uYRSwDm.warn("{} Received a mismatching DNS response. Expected: [{}], found: {}", this.eszJ2B0a, eImdmIyv(), lNd998w);
        } else if (wtGiK9b(lNd998w)) {
            return;
        }
        lNd998w.release();
    }

    public final void sMxPLer(long j10, HicDZW hicDZW) {
        if (hicDZW.jAM6dcNA()) {
            if (j10 > 0) {
                this.q1ORKN = this.eszJ2B0a.eventLoop().schedule((Runnable) new LNd998w(j10), j10, TimeUnit.MILLISECONDS);
            }
        } else {
            rJCQt16("failed to send a query '" + this.uTIfLNK0 + "' via " + c1pvtY(), hicDZW.osx7Pl0E(), false);
        }
    }

    public final boolean wtGiK9b(p269io.netty.channel.LNd998w lNd998w) {
        return this.zDWsfFRp.q1ORKN(lNd998w);
    }
}
