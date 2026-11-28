package p269io.netty.resolver.dns;

import Aa.Bv3FS;
import Aa.SFMiYa;
import Ea.AliKj1I;
import Ea.GMtmhHQ;
import Ea.H8UuVVi;
import Ea.IMpOqqn;
import Ea.Jg4Z0Io9;
import Ea.XR9Xco;
import Ia.AXWzg4r;
import Ia.JmXmcSi;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.jvm.internal.LongCompanionObject;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class PGzD6265 {
    public static final RuntimeException bsO5Vo;
    public static final RuntimeException jAM6dcNA;
    public static final RuntimeException mTWLV;
    public static final RuntimeException n84TFkA9;
    public static final RuntimeException oyaOvpOs;
    public static final RuntimeException rJCQt16;
    public static final RuntimeException rtsRj;
    public static final p269io.netty.util.internal.logging.LNd998w uYRSwDm;
    public static boolean yxejkub;
    public final p269io.netty.channel.N1vNRFSd aXYSYCVY;
    public final IMpOqqn[] dUI84;
    public final Ia.PGzD6265 eLbhX59K;
    public final DnsNameResolver eszJ2B0a;
    public final String ivfTYNl;
    public final H8UuVVi[] oZ7qYn;
    public final int osx7Pl0E;
    public boolean q1ORKN;
    public int qLLw0g;
    public final Set rjljd6i = Collections.newSetFromMap(new IdentityHashMap());
    public boolean uTIfLNK0;
    public final AliKj1I zDWsfFRp;
    public List zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements JmXmcSi {
        public final /* synthetic */ AliKj1I dUI84;
        public final /* synthetic */ LksRT6 ivfTYNl;
        public final /* synthetic */ InetSocketAddress oZ7qYn;
        public final /* synthetic */ boolean osx7Pl0E;
        public final /* synthetic */ Jg4Z0Io9 qLLw0g;
        public final /* synthetic */ long rjljd6i;
        public final /* synthetic */ Ia.PGzD6265 zDWsfFRp;
        public final /* synthetic */ int zPJpxWz;

        public AAnYcst(Ia.PGzD6265 pGzD6265, LksRT6 lksRT6, boolean z10, AliKj1I aliKj1I, InetSocketAddress inetSocketAddress, long j10, int i10, Jg4Z0Io9 jg4Z0Io9) {
            this.zDWsfFRp = pGzD6265;
            this.ivfTYNl = lksRT6;
            this.osx7Pl0E = z10;
            this.dUI84 = aliKj1I;
            this.oZ7qYn = inetSocketAddress;
            this.rjljd6i = j10;
            this.zPJpxWz = i10;
            this.qLLw0g = jg4Z0Io9;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) throws Throwable {
            PGzD6265.this.rjljd6i.remove(aXWzg4r);
            if (this.zDWsfFRp.isDone() || aXWzg4r.isCancelled()) {
                this.ivfTYNl.zDWsfFRp(PGzD6265.this.qLLw0g);
                p269io.netty.channel.LNd998w lNd998w = (p269io.netty.channel.LNd998w) aXWzg4r.bsO5Vo();
                if (lNd998w != null) {
                    lNd998w.release();
                    return;
                }
                return;
            }
            Throwable thOsx7Pl0E = aXWzg4r.osx7Pl0E();
            try {
                if (thOsx7Pl0E == null) {
                    if (this.osx7Pl0E) {
                        android.support.v4.media.MY3jR.eszJ2B0a(this.dUI84);
                        System.nanoTime();
                        throw null;
                    }
                    PGzD6265.this.myMyVU(this.dUI84, this.zPJpxWz, this.qLLw0g, (p269io.netty.channel.LNd998w) aXWzg4r.bsO5Vo(), this.ivfTYNl, this.zDWsfFRp);
                } else {
                    if (this.osx7Pl0E) {
                        android.support.v4.media.MY3jR.eszJ2B0a(this.dUI84);
                        System.nanoTime();
                        throw null;
                    }
                    this.ivfTYNl.ivfTYNl(thOsx7Pl0E);
                    PGzD6265 pGzD6265 = PGzD6265.this;
                    AliKj1I aliKj1I = this.dUI84;
                    int i10 = this.zPJpxWz + 1;
                    Jg4Z0Io9 jg4Z0Io9 = this.qLLw0g;
                    try {
                        pGzD6265.ydGaB1bU(aliKj1I, i10, jg4Z0Io9, pGzD6265.ceTXybVl(jg4Z0Io9), true, this.zDWsfFRp, thOsx7Pl0E);
                        thOsx7Pl0E = thOsx7Pl0E;
                    } catch (Throwable th2) {
                        th = th2;
                        thOsx7Pl0E = thOsx7Pl0E;
                        PGzD6265.this.hOK23P5(this.dUI84, this.zPJpxWz, this.qLLw0g, UjGBKKw.eszJ2B0a, this.zDWsfFRp, thOsx7Pl0E);
                        throw th;
                    }
                }
                PGzD6265.this.hOK23P5(this.dUI84, this.zPJpxWz, this.qLLw0g, UjGBKKw.eszJ2B0a, this.zDWsfFRp, thOsx7Pl0E);
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends RuntimeException {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private static final long serialVersionUID = 1209303419266433003L;

        private GU39Hcg(String str) {
            super(str);
        }

        public static GU39Hcg newStatic(String str, Class<?> cls, String str2) {
            return (GU39Hcg) p269io.netty.util.internal.PGzD6265.zDWsfFRp(U080F.gbFHS2() >= 7 ? new GU39Hcg(str, true) : new GU39Hcg(str), cls, str2);
        }

        private GU39Hcg(String str, boolean z10) {
            super(str, null, false, true);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements p269io.netty.resolver.dns.MY3jR {
        public final p269io.netty.resolver.dns.MY3jR eszJ2B0a;

        public HicDZW(p269io.netty.resolver.dns.MY3jR mY3jR) {
            this.eszJ2B0a = mY3jR;
        }

        @Override // p269io.netty.resolver.dns.MY3jR
        public void clear() {
            this.eszJ2B0a.clear();
        }

        @Override // p269io.netty.resolver.dns.MY3jR
        public void eszJ2B0a(String str, InetSocketAddress inetSocketAddress, long j10, QLaNltKD qLaNltKD) {
            this.eszJ2B0a.eszJ2B0a(str, inetSocketAddress, j10, qLaNltKD);
        }

        @Override // p269io.netty.resolver.dns.MY3jR
        public AliKj1I get(String str) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JmXmcSi {
        public final /* synthetic */ String[] dUI84;
        public final /* synthetic */ int ivfTYNl;
        public final /* synthetic */ boolean oZ7qYn;
        public final /* synthetic */ Ia.PGzD6265 osx7Pl0E;
        public int zDWsfFRp;

        public MY3jR(int i10, Ia.PGzD6265 pGzD6265, String[] strArr, boolean z10) {
            this.ivfTYNl = i10;
            this.osx7Pl0E = pGzD6265;
            this.dUI84 = strArr;
            this.oZ7qYn = z10;
            this.zDWsfFRp = i10;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) throws Throwable {
            Throwable thOsx7Pl0E = aXWzg4r.osx7Pl0E();
            if (thOsx7Pl0E == null) {
                List list = (List) aXWzg4r.bsO5Vo();
                if (this.osx7Pl0E.q1ORKN(list)) {
                    return;
                }
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ReferenceCountUtil.safeRelease(it2.next());
                }
                return;
            }
            if (DnsNameResolver.isTransportOrTimeoutError(thOsx7Pl0E)) {
                this.osx7Pl0E.oyaOvpOs(new JQAVH(thOsx7Pl0E, PGzD6265.this.ivfTYNl, PGzD6265.this.dUI84, this.dUI84));
                return;
            }
            if (this.zDWsfFRp >= this.dUI84.length) {
                if (this.oZ7qYn) {
                    this.osx7Pl0E.oyaOvpOs(new JQAVH(thOsx7Pl0E, PGzD6265.this.ivfTYNl, PGzD6265.this.dUI84, this.dUI84));
                    return;
                } else {
                    PGzD6265 pGzD6265 = PGzD6265.this;
                    pGzD6265.fk0tr(pGzD6265.ivfTYNl, this.osx7Pl0E);
                    return;
                }
            }
            Ia.PGzD6265 pGzD6265NewPromise = PGzD6265.this.eszJ2B0a.executor().newPromise();
            pGzD6265NewPromise.eszJ2B0a((JmXmcSi) this);
            PGzD6265 pGzD6266 = PGzD6265.this;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(PGzD6265.this.ivfTYNl);
            sb2.append('.');
            String[] strArr = this.dUI84;
            int i10 = this.zDWsfFRp;
            this.zDWsfFRp = i10 + 1;
            sb2.append(strArr[i10]);
            pGzD6266.bsO5Vo(sb2.toString(), pGzD6265NewPromise);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd {
        public LNd998w aXYSYCVY;
        public int eLbhX59K;
        public final String eszJ2B0a;

        public N1vNRFSd(String str) {
            this.eszJ2B0a = str.toLowerCase(Locale.US);
        }

        public List aXYSYCVY() {
            ArrayList arrayList = new ArrayList(this.eLbhX59K);
            for (LNd998w lNd998w = this.aXYSYCVY; lNd998w != null; lNd998w = lNd998w.dUI84) {
                if (lNd998w.osx7Pl0E != null) {
                    arrayList.add(lNd998w.osx7Pl0E);
                }
            }
            return arrayList;
        }

        public boolean dUI84() {
            return this.eLbhX59K == 0;
        }

        public final void eLbhX59K(LNd998w lNd998w, p269io.netty.resolver.dns.MY3jR mY3jR, QLaNltKD qLaNltKD) {
            if (lNd998w.osx7Pl0E()) {
                return;
            }
            if (!lNd998w.aXYSYCVY.equals(this.eszJ2B0a)) {
                if (!lNd998w.aXYSYCVY.endsWith("." + this.eszJ2B0a)) {
                    return;
                }
            }
            mY3jR.eszJ2B0a(lNd998w.aXYSYCVY, lNd998w.osx7Pl0E, lNd998w.ivfTYNl, qLaNltKD);
        }

        public void eszJ2B0a(H8UuVVi h8UuVVi) {
            String strN84TFkA9;
            if (h8UuVVi.eszJ2B0a() != IMpOqqn.xINpNt2d || !(h8UuVVi instanceof XR9Xco) || this.eszJ2B0a.length() < h8UuVVi.name().length()) {
                return;
            }
            String lowerCase = h8UuVVi.name().toLowerCase(Locale.US);
            int length = lowerCase.length() - 1;
            int length2 = this.eszJ2B0a.length() - 1;
            int i10 = 0;
            while (length >= 0) {
                char cCharAt = lowerCase.charAt(length);
                if (this.eszJ2B0a.charAt(length2) != cCharAt) {
                    return;
                }
                if (cCharAt == '.') {
                    i10++;
                }
                length--;
                length2--;
            }
            LNd998w lNd998w = this.aXYSYCVY;
            if ((lNd998w != null && lNd998w.eszJ2B0a > i10) || (strN84TFkA9 = PGzD6265.n84TFkA9(((SFMiYa) h8UuVVi).q1ORKN())) == null) {
                return;
            }
            LNd998w lNd998w2 = this.aXYSYCVY;
            if (lNd998w2 == null || lNd998w2.eszJ2B0a < i10) {
                this.eLbhX59K = 1;
                this.aXYSYCVY = new LNd998w(i10, h8UuVVi.aXYSYCVY(), lowerCase, strN84TFkA9);
            } else {
                if (this.aXYSYCVY.eszJ2B0a != i10) {
                    return;
                }
                LNd998w lNd998w3 = this.aXYSYCVY;
                while (true) {
                    LNd998w lNd998w4 = lNd998w3.dUI84;
                    if (lNd998w4 == null) {
                        lNd998w3.dUI84 = new LNd998w(i10, h8UuVVi.aXYSYCVY(), lowerCase, strN84TFkA9);
                        this.eLbhX59K++;
                        return;
                    }
                    lNd998w3 = lNd998w4;
                }
            }
        }

        public void ivfTYNl(DnsNameResolver dnsNameResolver, H8UuVVi h8UuVVi, p269io.netty.resolver.dns.MY3jR mY3jR) {
            LNd998w lNd998w = this.aXYSYCVY;
            String strName = h8UuVVi.name();
            InetAddress inetAddressEszJ2B0a = VVpVRy.eszJ2B0a(h8UuVVi, strName, dnsNameResolver.isDecodeIdn());
            if (inetAddressEszJ2B0a == null) {
                return;
            }
            while (lNd998w != null) {
                if (lNd998w.zDWsfFRp.equalsIgnoreCase(strName)) {
                    if (lNd998w.osx7Pl0E != null) {
                        while (true) {
                            LNd998w lNd998w2 = lNd998w.dUI84;
                            if (lNd998w2 == null || !lNd998w2.eLbhX59K) {
                                break;
                            } else {
                                lNd998w = lNd998w2;
                            }
                        }
                        LNd998w lNd998w3 = new LNd998w(lNd998w);
                        lNd998w3.dUI84 = lNd998w.dUI84;
                        lNd998w.dUI84 = lNd998w3;
                        this.eLbhX59K++;
                        lNd998w = lNd998w3;
                    }
                    lNd998w.oZ7qYn(dnsNameResolver.newRedirectServerAddress(inetAddressEszJ2B0a), h8UuVVi.aXYSYCVY());
                    eLbhX59K(lNd998w, mY3jR, dnsNameResolver.executor());
                    return;
                }
                lNd998w = lNd998w.dUI84;
            }
        }

        public void osx7Pl0E(DnsNameResolver dnsNameResolver, U080F u080f, p269io.netty.resolver.dns.MY3jR mY3jR) {
            InetAddress inetAddressEszJ2B0a;
            LNd998w lNd998w = this.aXYSYCVY;
            while (lNd998w != null) {
                if (lNd998w.osx7Pl0E == null) {
                    zDWsfFRp(lNd998w, mY3jR, dnsNameResolver.executor());
                    List listELbhX59K = u080f.eLbhX59K(lNd998w.zDWsfFRp, null);
                    if (listELbhX59K != null && !listELbhX59K.isEmpty() && (inetAddressEszJ2B0a = ((VI3TfJlk) listELbhX59K.get(0)).eszJ2B0a()) != null) {
                        lNd998w.dUI84(dnsNameResolver.newRedirectServerAddress(inetAddressEszJ2B0a));
                        int i10 = 1;
                        while (i10 < listELbhX59K.size()) {
                            InetAddress inetAddressEszJ2B0a2 = ((VI3TfJlk) listELbhX59K.get(i10)).eszJ2B0a();
                            LNd998w lNd998w2 = new LNd998w(lNd998w);
                            lNd998w2.dUI84 = lNd998w.dUI84;
                            lNd998w.dUI84 = lNd998w2;
                            lNd998w2.dUI84(dnsNameResolver.newRedirectServerAddress(inetAddressEszJ2B0a2));
                            this.eLbhX59K++;
                            i10++;
                            lNd998w = lNd998w2;
                        }
                    }
                }
                lNd998w = lNd998w.dUI84;
            }
        }

        public final void zDWsfFRp(LNd998w lNd998w, p269io.netty.resolver.dns.MY3jR mY3jR, QLaNltKD qLaNltKD) {
            lNd998w.osx7Pl0E = InetSocketAddress.createUnresolved(lNd998w.zDWsfFRp, 53);
            eLbhX59K(lNd998w, mY3jR, qLaNltKD);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements JmXmcSi {
        public final /* synthetic */ int dUI84;
        public final /* synthetic */ InetSocketAddress ivfTYNl;
        public final /* synthetic */ Jg4Z0Io9 oZ7qYn;
        public final /* synthetic */ AliKj1I osx7Pl0E;
        public final /* synthetic */ Throwable qLLw0g;
        public final /* synthetic */ LksRT6 rjljd6i;
        public final /* synthetic */ AXWzg4r zDWsfFRp;
        public final /* synthetic */ Ia.PGzD6265 zPJpxWz;

        public RFQ3AA8(AXWzg4r aXWzg4r, InetSocketAddress inetSocketAddress, AliKj1I aliKj1I, int i10, Jg4Z0Io9 jg4Z0Io9, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265, Throwable th2) {
            this.zDWsfFRp = aXWzg4r;
            this.ivfTYNl = inetSocketAddress;
            this.osx7Pl0E = aliKj1I;
            this.dUI84 = i10;
            this.oZ7qYn = jg4Z0Io9;
            this.rjljd6i = lksRT6;
            this.zPJpxWz = pGzD6265;
            this.qLLw0g = th2;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            PGzD6265.this.rjljd6i.remove(this.zDWsfFRp);
            if (!aXWzg4r.jAM6dcNA()) {
                PGzD6265.this.ydGaB1bU(this.osx7Pl0E, this.dUI84 + 1, this.oZ7qYn, this.rjljd6i, true, this.zPJpxWz, this.qLLw0g);
                return;
            }
            PGzD6265.this.ydGaB1bU(PGzD6265.this.new XbU7b(this.ivfTYNl, (List) aXWzg4r.bsO5Vo(), this.osx7Pl0E), this.dUI84, this.oZ7qYn, this.rjljd6i, true, this.zPJpxWz, this.qLLw0g);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends AbstractList {
        public final AliKj1I njNibPNp;
        public List vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Iterator {
            public final AliKj1I njNibPNp;
            public int vo5p9AUA;

            public MY3jR() {
                this.njNibPNp = W7Cnq5.this.njNibPNp.eszJ2B0a();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public InetSocketAddress next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.vo5p9AUA++;
                return this.njNibPNp.next();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.vo5p9AUA < this.njNibPNp.size();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public W7Cnq5(AliKj1I aliKj1I) {
            this.njNibPNp = aliKj1I.eszJ2B0a();
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
        public InetSocketAddress get(int i10) {
            if (this.vo5p9AUA == null) {
                AliKj1I aliKj1IEszJ2B0a = this.njNibPNp.eszJ2B0a();
                this.vo5p9AUA = new ArrayList(size());
                for (int i11 = 0; i11 < aliKj1IEszJ2B0a.size(); i11++) {
                    this.vo5p9AUA.add(aliKj1IEszJ2B0a.next());
                }
            }
            return (InetSocketAddress) this.vo5p9AUA.get(i10);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return new MY3jR();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.njNibPNp.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b implements AliKj1I {
        public final AliKj1I aXYSYCVY;
        public final List eLbhX59K;
        public final InetSocketAddress eszJ2B0a;
        public Iterator zDWsfFRp;

        public XbU7b(InetSocketAddress inetSocketAddress, List list, AliKj1I aliKj1I) {
            this.eszJ2B0a = inetSocketAddress;
            this.eLbhX59K = list;
            this.aXYSYCVY = aliKj1I;
            this.zDWsfFRp = list.iterator();
        }

        public final InetSocketAddress aXYSYCVY() {
            return PGzD6265.this.eszJ2B0a.newRedirectServerAddress((InetAddress) this.zDWsfFRp.next());
        }

        @Override // p269io.netty.resolver.dns.AliKj1I
        public AliKj1I eszJ2B0a() {
            return PGzD6265.this.new XbU7b(this.eszJ2B0a, this.eLbhX59K, this.aXYSYCVY.eszJ2B0a());
        }

        @Override // p269io.netty.resolver.dns.AliKj1I
        public InetSocketAddress next() {
            if (this.zDWsfFRp.hasNext()) {
                return aXYSYCVY();
            }
            InetSocketAddress next = this.aXYSYCVY.next();
            if (!next.equals(this.eszJ2B0a)) {
                return next;
            }
            this.zDWsfFRp = this.eLbhX59K.iterator();
            return aXYSYCVY();
        }

        @Override // p269io.netty.resolver.dns.AliKj1I
        public int size() {
            return (this.aXYSYCVY.size() + this.eLbhX59K.size()) - 1;
        }
    }

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(PGzD6265.class);
        uYRSwDm = lNd998wAXYSYCVY;
        yxejkub = LksRT6.zDWsfFRp("io.netty.resolver.dns.tryCnameOnAddressLookups", false);
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            lNd998wAXYSYCVY.debug("-D{}: {}", "io.netty.resolver.dns.tryCnameOnAddressLookups", Boolean.valueOf(yxejkub));
        }
        mTWLV = GU39Hcg.newStatic("No answer found and NXDOMAIN response code returned", PGzD6265.class, "onResponse(..)");
        rJCQt16 = GU39Hcg.newStatic("No matching CNAME record found", PGzD6265.class, "onResponseCNAME(..)");
        jAM6dcNA = GU39Hcg.newStatic("No matching record type found", PGzD6265.class, "onResponseAorAAAA(..)");
        rtsRj = GU39Hcg.newStatic("Response type was unrecognized", PGzD6265.class, "onResponse(..)");
        oyaOvpOs = GU39Hcg.newStatic("No name servers returned an answer", PGzD6265.class, "tryToFinishResolve(..)");
        n84TFkA9 = NUIvmoc.newStatic("Query failed with SERVFAIL", AliKj1I.fdmP9GD, PGzD6265.class, "onResponse(..)");
        bsO5Vo = NUIvmoc.newStatic("Query failed with NXDOMAIN", AliKj1I.vskcqLTQ, PGzD6265.class, "onResponse(..)");
    }

    public PGzD6265(DnsNameResolver dnsNameResolver, p269io.netty.channel.N1vNRFSd n1vNRFSd, Ia.PGzD6265 pGzD6265, String str, int i10, IMpOqqn[] iMpOqqnArr, H8UuVVi[] h8UuVViArr, AliKj1I aliKj1I, int i11) {
        this.eszJ2B0a = dnsNameResolver;
        this.aXYSYCVY = n1vNRFSd;
        this.eLbhX59K = pGzD6265;
        this.ivfTYNl = str;
        this.osx7Pl0E = i10;
        this.dUI84 = iMpOqqnArr;
        this.oZ7qYn = h8UuVViArr;
        this.zDWsfFRp = (AliKj1I) VVpVRy.eLbhX59K(aliKj1I, "nameServerAddrs");
        this.qLLw0g = i11;
    }

    public static String gA0EO(String str) {
        if (p269io.netty.util.internal.H8UuVVi.zDWsfFRp(str, '.')) {
            return str;
        }
        return str + '.';
    }

    public static String jAM6dcNA(Gyx10a gyx10a, String str) throws UnknownHostException {
        String str2 = gyx10a.get(gA0EO(str));
        if (str2 == null) {
            return str;
        }
        String str3 = gyx10a.get(gA0EO(str2));
        if (str3 == null) {
            return str2;
        }
        mTWLV(str, str2, str3);
        return rtsRj(gyx10a, str, str2, str3);
    }

    public static void mTWLV(String str, String str2, String str3) throws UnknownHostException {
        if (str2.equals(str3)) {
            throw new UnknownHostException("CNAME loop detected for '" + str + '\'');
        }
    }

    public static String n84TFkA9(Bv3FS bv3FS) {
        bv3FS.markReaderIndex();
        try {
            return Ea.JQAVH.eLbhX59K(bv3FS);
        } catch (Da.RFQ3AA8 unused) {
            return null;
        } finally {
            bv3FS.resetReaderIndex();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    public static Map qLLw0g(String str, Ea.PGzD6265 pGzD6265, Gyx10a gyx10a, QLaNltKD qLaNltKD) {
        String strN84TFkA9;
        int iFIz14cTt = pGzD6265.fIz14cTt(GMtmhHQ.ANSWER);
        HashMap map = null;
        for (int i10 = 0; i10 < iFIz14cTt; i10++) {
            H8UuVVi h8UuVViEgsKh = pGzD6265.egsKh(GMtmhHQ.ANSWER, i10);
            if (h8UuVViEgsKh.eszJ2B0a() == IMpOqqn.fdmP9GD && (h8UuVViEgsKh instanceof XR9Xco) && (strN84TFkA9 = n84TFkA9(((SFMiYa) h8UuVViEgsKh).q1ORKN())) != null) {
                if (map == null) {
                    map = new HashMap(Math.min(8, iFIz14cTt));
                }
                String strName = h8UuVViEgsKh.name();
                Locale locale = Locale.US;
                String lowerCase = strName.toLowerCase(locale);
                String lowerCase2 = strN84TFkA9.toLowerCase(locale);
                String strGA0EO = gA0EO(lowerCase);
                String strGA0EO2 = gA0EO(lowerCase2);
                if (!strGA0EO.equalsIgnoreCase(strGA0EO2)) {
                    String strGA0EO3 = gA0EO(str.toLowerCase(locale));
                    if (strGA0EO.equals(strGA0EO3)) {
                        gyx10a.eszJ2B0a(strGA0EO, strGA0EO2, h8UuVViEgsKh.aXYSYCVY(), qLaNltKD);
                    } else {
                        if (strGA0EO.endsWith("." + strGA0EO3)) {
                            gyx10a.eszJ2B0a(strGA0EO, strGA0EO2, h8UuVViEgsKh.aXYSYCVY(), qLaNltKD);
                        }
                    }
                    map.put(lowerCase, lowerCase2);
                }
            }
        }
        return map != null ? map : Collections.EMPTY_MAP;
    }

    public static String rtsRj(Gyx10a gyx10a, String str, String str2, String str3) throws UnknownHostException {
        boolean z10 = false;
        while (true) {
            String str4 = gyx10a.get(gA0EO(str3));
            if (str4 == null) {
                return str3;
            }
            mTWLV(str, str2, str4);
            if (z10) {
                str2 = gyx10a.get(str2);
            }
            z10 = !z10;
            str3 = str4;
        }
    }

    public static N1vNRFSd sMxPLer(String str, Ea.PGzD6265 pGzD6265) {
        int iFIz14cTt = pGzD6265.fIz14cTt(GMtmhHQ.AUTHORITY);
        if (iFIz14cTt == 0) {
            return null;
        }
        N1vNRFSd n1vNRFSd = new N1vNRFSd(str);
        for (int i10 = 0; i10 < iFIz14cTt; i10++) {
            n1vNRFSd.eszJ2B0a(pGzD6265.egsKh(GMtmhHQ.AUTHORITY, i10));
        }
        if (n1vNRFSd.dUI84()) {
            return null;
        }
        return n1vNRFSd;
    }

    public static p269io.netty.resolver.dns.MY3jR sVizei(p269io.netty.resolver.dns.MY3jR mY3jR) {
        return mY3jR instanceof HicDZW ? mY3jR : new HicDZW(mY3jR);
    }

    public static Throwable uYRSwDm(AliKj1I aliKj1I) {
        if (AliKj1I.fdmP9GD.osx7Pl0E() == aliKj1I.osx7Pl0E()) {
            return n84TFkA9;
        }
        if (AliKj1I.vskcqLTQ.osx7Pl0E() == aliKj1I.osx7Pl0E()) {
            return bsO5Vo;
        }
        return null;
    }

    public final boolean aNB31q(String str, IMpOqqn iMpOqqn, AliKj1I aliKj1I, boolean z10, Ia.PGzD6265 pGzD6265) {
        try {
            Ea.GU39Hcg gU39Hcg = new Ea.GU39Hcg(str, iMpOqqn, this.osx7Pl0E);
            ydGaB1bU(aliKj1I, 0, gU39Hcg, ceTXybVl(gU39Hcg), z10, pGzD6265, null);
            return true;
        } catch (Throwable th2) {
            pGzD6265.oyaOvpOs(new IllegalArgumentException("Unable to create DNS Question for: [" + str + ", " + iMpOqqn + ']', th2));
            return false;
        }
    }

    public void bsO5Vo(String str, Ia.PGzD6265 pGzD6265) {
        DnsNameResolver dnsNameResolver = this.eszJ2B0a;
        d3penA(dnsNameResolver, this.aXYSYCVY, this.eLbhX59K, str, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.zDWsfFRp, dnsNameResolver.maxQueriesPerResolve()).fk0tr(str, pGzD6265);
    }

    public abstract List c1pvtY(List list);

    public final LksRT6 ceTXybVl(Jg4Z0Io9 jg4Z0Io9) {
        return this.eszJ2B0a.dnsQueryLifecycleObserverFactory().eszJ2B0a(jg4Z0Io9);
    }

    public abstract PGzD6265 d3penA(DnsNameResolver dnsNameResolver, p269io.netty.channel.N1vNRFSd n1vNRFSd, Ia.PGzD6265 pGzD6265, String str, int i10, IMpOqqn[] iMpOqqnArr, H8UuVVi[] h8UuVViArr, AliKj1I aliKj1I, int i11);

    public final void eImdmIyv(Ia.PGzD6265 pGzD6265, Throwable th2) {
        if (!this.uTIfLNK0 && !this.rjljd6i.isEmpty()) {
            Iterator it2 = this.rjljd6i.iterator();
            while (it2.hasNext()) {
                AXWzg4r aXWzg4r = (AXWzg4r) it2.next();
                it2.remove();
                aXWzg4r.cancel(false);
            }
        }
        if (this.zPJpxWz != null) {
            if (pGzD6265.isDone()) {
                return;
            }
            List listC1pvtY = c1pvtY(this.zPJpxWz);
            this.zPJpxWz = Collections.EMPTY_LIST;
            if (DnsNameResolver.trySuccess(pGzD6265, listC1pvtY)) {
                return;
            }
            Iterator it3 = listC1pvtY.iterator();
            while (it3.hasNext()) {
                ReferenceCountUtil.safeRelease(it3.next());
            }
            return;
        }
        int iMaxQueriesPerResolve = this.eszJ2B0a.maxQueriesPerResolve();
        int i10 = iMaxQueriesPerResolve - this.qLLw0g;
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("Failed to resolve '");
        sb2.append(this.ivfTYNl);
        sb2.append("' ");
        sb2.append(Arrays.toString(this.dUI84));
        if (i10 > 1) {
            if (i10 < iMaxQueriesPerResolve) {
                sb2.append(" after ");
                sb2.append(i10);
                sb2.append(" queries ");
            } else {
                sb2.append(". Exceeded max queries per resolve ");
                sb2.append(iMaxQueriesPerResolve);
                sb2.append(' ');
            }
        }
        UnknownHostException unknownHostException = new UnknownHostException(sb2.toString());
        if (th2 == null) {
            uTIfLNK0(this.ivfTYNl, this.oZ7qYn, unknownHostException);
        } else {
            unknownHostException.initCause(th2);
        }
        pGzD6265.oyaOvpOs(unknownHostException);
    }

    public final AliKj1I eTQUrp(String str) {
        AliKj1I aliKj1INyeBEo = nyeBEo(str);
        if (aliKj1INyeBEo == null) {
            return str.equals(this.ivfTYNl) ? this.zDWsfFRp.eszJ2B0a() : this.eszJ2B0a.newNameServerAddressStream(str);
        }
        return aliKj1INyeBEo;
    }

    public abstract boolean egsKh();

    /* JADX WARN: Code duplicated, block: B:54:0x017e  */
    public final void f4bPf(Jg4Z0Io9 jg4Z0Io9, p269io.netty.channel.LNd998w lNd998w, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265) throws Throwable {
        Ea.PGzD6265 pGzD6266;
        int i10;
        boolean z10;
        boolean z11;
        String str;
        Ea.PGzD6265 pGzD6267 = (Ea.PGzD6265) lNd998w.q1ORKN();
        Map mapQLLw0g = qLLw0g(jg4Z0Io9.name(), pGzD6267, rJCQt16(), this.eszJ2B0a.executor());
        int iFIz14cTt = pGzD6267.fIz14cTt(GMtmhHQ.ANSWER);
        boolean zZ3luKc = this.uTIfLNK0;
        boolean z12 = true;
        boolean z13 = !mapQLLw0g.isEmpty();
        int i11 = 0;
        boolean z14 = false;
        while (i11 < iFIz14cTt) {
            H8UuVVi h8UuVViEgsKh = pGzD6267.egsKh(GMtmhHQ.ANSWER, i11);
            IMpOqqn iMpOqqnEszJ2B0a = h8UuVViEgsKh.eszJ2B0a();
            IMpOqqn[] iMpOqqnArr = this.dUI84;
            int length = iMpOqqnArr.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    pGzD6266 = pGzD6267;
                    i10 = iFIz14cTt;
                    z10 = z12;
                    break;
                }
                if (iMpOqqnEszJ2B0a == iMpOqqnArr[i12]) {
                    String strName = jg4Z0Io9.name();
                    Locale locale = Locale.US;
                    String lowerCase = strName.toLowerCase(locale);
                    String lowerCase2 = h8UuVViEgsKh.name().toLowerCase(locale);
                    if (lowerCase2.equals(lowerCase)) {
                        pGzD6266 = pGzD6267;
                        i10 = iFIz14cTt;
                        z10 = z12;
                    } else {
                        HashMap map = new HashMap(mapQLLw0g);
                        String str2 = lowerCase;
                        do {
                            str2 = (String) map.remove(str2);
                            if (lowerCase2.equals(str2)) {
                                z13 = false;
                                break;
                            }
                        } while (str2 != null);
                        if (str2 == null) {
                            String[] strArrSearchDomains = this.eszJ2B0a.searchDomains();
                            int length2 = strArrSearchDomains.length;
                            int i13 = 0;
                            while (true) {
                                if (i13 >= length2) {
                                    pGzD6266 = pGzD6267;
                                    i10 = iFIz14cTt;
                                    z10 = z12;
                                    lowerCase2 = str2;
                                    break;
                                }
                                z10 = z12;
                                String str3 = strArrSearchDomains[i13];
                                if (str3.isEmpty()) {
                                    pGzD6266 = pGzD6267;
                                    i10 = iFIz14cTt;
                                } else {
                                    pGzD6266 = pGzD6267;
                                    i10 = iFIz14cTt;
                                    if (str3.charAt(str3.length() - 1) == '.') {
                                        str = lowerCase + str3;
                                    } else {
                                        str = lowerCase + str3 + '.';
                                    }
                                    if (lowerCase2.equals(str)) {
                                        break;
                                    }
                                }
                                i13++;
                                z12 = z10;
                                iFIz14cTt = i10;
                                pGzD6267 = pGzD6266;
                            }
                            if (lowerCase2 == null) {
                                p269io.netty.util.internal.logging.LNd998w lNd998w2 = uYRSwDm;
                                if (!lNd998w2.isDebugEnabled()) {
                                    break;
                                }
                                lNd998w2.debug("{} Ignoring record {} for [{}: {}] as it contains a different name than the question name [{}]. Cnames: {}, Search domains: {}", this.aXYSYCVY, h8UuVViEgsKh.toString(), Integer.valueOf(pGzD6266.id()), lNd998w.eImdmIyv(), lowerCase, mapQLLw0g, this.eszJ2B0a.searchDomains());
                                break;
                            }
                        } else {
                            pGzD6266 = pGzD6267;
                            i10 = iFIz14cTt;
                            z10 = z12;
                        }
                    }
                    Object objOyaOvpOs = oyaOvpOs(h8UuVViEgsKh, this.ivfTYNl, this.oZ7qYn, this.eszJ2B0a.executor());
                    if (objOyaOvpOs != null) {
                        if (!zZ3luKc) {
                            zZ3luKc = z3luKc(objOyaOvpOs);
                        }
                        if (pGzD6265.isDone()) {
                            z11 = z10;
                        } else {
                            if (this.zPJpxWz == null) {
                                ArrayList arrayList = new ArrayList(8);
                                this.zPJpxWz = arrayList;
                                arrayList.add(objOyaOvpOs);
                            } else if (egsKh() || !this.zPJpxWz.contains(objOyaOvpOs)) {
                                this.zPJpxWz.add(objOyaOvpOs);
                            } else {
                                z11 = z10;
                            }
                            z11 = false;
                        }
                        q1ORKN(this.ivfTYNl, this.oZ7qYn, h8UuVViEgsKh, objOyaOvpOs);
                        if (z11) {
                            ReferenceCountUtil.release(objOyaOvpOs);
                        }
                        z14 = z10;
                        break;
                    }
                    p269io.netty.util.internal.logging.LNd998w lNd998w3 = uYRSwDm;
                    if (!lNd998w3.isDebugEnabled()) {
                        break;
                    }
                    lNd998w3.debug("{} Ignoring record {} for [{}: {}] as the converted record is null. Hostname [{}], Additionals: {}", this.aXYSYCVY, h8UuVViEgsKh.toString(), Integer.valueOf(pGzD6266.id()), lNd998w.eImdmIyv(), this.ivfTYNl, this.oZ7qYn);
                    break;
                }
                i12++;
                iFIz14cTt = iFIz14cTt;
            }
            i11++;
            z12 = z10;
            iFIz14cTt = i10;
            pGzD6267 = pGzD6266;
        }
        boolean z15 = z12;
        if (z14 && !z13) {
            if (zZ3luKc) {
                this.uTIfLNK0 = z15;
            }
            lksRT6.eszJ2B0a();
        } else if (mapQLLw0g.isEmpty()) {
            lksRT6.ivfTYNl(jAM6dcNA);
        } else {
            lksRT6.eszJ2B0a();
            sgXstV(jg4Z0Io9, mapQLLw0g, ceTXybVl(jg4Z0Io9), pGzD6265);
        }
    }

    public final void fIz14cTt(InetSocketAddress inetSocketAddress, AliKj1I aliKj1I, int i10, Jg4Z0Io9 jg4Z0Io9, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265, Throwable th2) {
        String hostString = U080F.gbFHS2() >= 7 ? inetSocketAddress.getHostString() : inetSocketAddress.getHostName();
        AXWzg4r aXWzg4rHtsFy = this.eszJ2B0a.executor().htsFy(null);
        this.rjljd6i.add(aXWzg4rHtsFy);
        Ia.PGzD6265 pGzD6265NewPromise = this.eszJ2B0a.executor().newPromise();
        pGzD6265NewPromise.eszJ2B0a((JmXmcSi) new RFQ3AA8(aXWzg4rHtsFy, inetSocketAddress, aliKj1I, i10, jg4Z0Io9, lksRT6, pGzD6265, th2));
        U080F u080fRrOpSI = rrOpSI();
        if (DnsNameResolver.doResolveAllCached(hostString, this.oZ7qYn, pGzD6265NewPromise, u080fRrOpSI, this.eszJ2B0a.searchDomains(), this.eszJ2B0a.ndots(), this.eszJ2B0a.resolvedInternetProtocolFamiliesUnsafe())) {
            return;
        }
        DnsNameResolver dnsNameResolver = this.eszJ2B0a;
        new SFMiYa(dnsNameResolver, this.aXYSYCVY, this.eLbhX59K, hostString, this.oZ7qYn, dnsNameResolver.newNameServerAddressStream(hostString), this.qLLw0g, u080fRrOpSI, sVizei(zPJpxWz()), false).m7KrVcu(pGzD6265NewPromise);
    }

    public final void fk0tr(String str, Ia.PGzD6265 pGzD6265) throws Throwable {
        PGzD6265 pGzD6266;
        try {
            String strJAM6dcNA = jAM6dcNA(rJCQt16(), str);
            try {
                AliKj1I aliKj1IETQUrp = eTQUrp(strJAM6dcNA);
                int length = this.dUI84.length - 1;
                int i10 = 0;
                while (i10 < length) {
                    pGzD6266 = this;
                    Ia.PGzD6265 pGzD6267 = pGzD6265;
                    try {
                        if (!pGzD6266.aNB31q(strJAM6dcNA, this.dUI84[i10], aliKj1IETQUrp.eszJ2B0a(), false, pGzD6267)) {
                            pGzD6266.aXYSYCVY.m423flush();
                        } else {
                            i10++;
                            pGzD6265 = pGzD6267;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        Throwable th3 = th;
                        pGzD6266.aXYSYCVY.m423flush();
                        throw th3;
                    }
                }
                pGzD6266 = this;
                pGzD6266.aNB31q(strJAM6dcNA, pGzD6266.dUI84[length], aliKj1IETQUrp, false, pGzD6265);
                pGzD6266.aXYSYCVY.m423flush();
            } catch (Throwable th4) {
                th = th4;
                pGzD6266 = this;
            }
        } catch (Throwable th5) {
            pGzD6265.oyaOvpOs(th5);
        }
    }

    public final void hOK23P5(AliKj1I aliKj1I, int i10, Jg4Z0Io9 jg4Z0Io9, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265, Throwable th2) {
        if (!this.uTIfLNK0 && !this.rjljd6i.isEmpty()) {
            lksRT6.zDWsfFRp(this.qLLw0g);
            return;
        }
        if (this.zPJpxWz != null) {
            lksRT6.zDWsfFRp(this.qLLw0g);
        } else {
            if (i10 < aliKj1I.size()) {
                if (lksRT6 == UjGBKKw.eszJ2B0a) {
                    ydGaB1bU(aliKj1I, i10 + 1, jg4Z0Io9, ceTXybVl(jg4Z0Io9), true, pGzD6265, th2);
                    return;
                } else {
                    ydGaB1bU(aliKj1I, i10 + 1, jg4Z0Io9, lksRT6, true, pGzD6265, th2);
                    return;
                }
            }
            lksRT6.ivfTYNl(oyaOvpOs);
            if (yxejkub) {
                boolean z10 = th2 == bsO5Vo || th2 == n84TFkA9;
                if ((th2 == null || z10) && !this.q1ORKN && (jg4Z0Io9.eszJ2B0a() == IMpOqqn.zYD7SXW6 || jg4Z0Io9.eszJ2B0a() == IMpOqqn.cOkM2)) {
                    this.q1ORKN = true;
                    String str = this.ivfTYNl;
                    aNB31q(str, IMpOqqn.fdmP9GD, eTQUrp(str), true, pGzD6265);
                    return;
                }
            }
        }
        eImdmIyv(pGzD6265, th2);
    }

    public final boolean jdF33N() {
        int i10 = 0;
        for (int length = this.ivfTYNl.length() - 1; length >= 0; length--) {
            if (this.ivfTYNl.charAt(length) == '.' && (i10 = i10 + 1) >= this.eszJ2B0a.ndots()) {
                return true;
            }
        }
        return false;
    }

    public void m7KrVcu(Ia.PGzD6265 pGzD6265) {
        String str;
        String[] strArrSearchDomains = this.eszJ2B0a.searchDomains();
        if (strArrSearchDomains.length == 0 || this.eszJ2B0a.ndots() == 0 || p269io.netty.util.internal.H8UuVVi.zDWsfFRp(this.ivfTYNl, '.')) {
            fk0tr(this.ivfTYNl, pGzD6265);
            return;
        }
        boolean zJdF33N = jdF33N();
        if (zJdF33N) {
            str = this.ivfTYNl;
        } else {
            str = this.ivfTYNl + '.' + strArrSearchDomains[0];
        }
        int i10 = !zJdF33N ? 1 : 0;
        Ia.PGzD6265 pGzD6265NewPromise = this.eszJ2B0a.executor().newPromise();
        pGzD6265NewPromise.eszJ2B0a((JmXmcSi) new MY3jR(i10, pGzD6265, strArrSearchDomains, zJdF33N));
        bsO5Vo(str, pGzD6265NewPromise);
    }

    public final void mK94T(Jg4Z0Io9 jg4Z0Io9, String str, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265) throws Throwable {
        try {
            String strJAM6dcNA = jAM6dcNA(rJCQt16(), str);
            AliKj1I aliKj1IETQUrp = eTQUrp(strJAM6dcNA);
            Ea.GU39Hcg gU39Hcg = new Ea.GU39Hcg(strJAM6dcNA, jg4Z0Io9.eszJ2B0a(), this.osx7Pl0E);
            ydGaB1bU(aliKj1IETQUrp, 0, gU39Hcg, lksRT6.eLbhX59K(gU39Hcg), true, pGzD6265, null);
        } catch (Throwable th2) {
            lksRT6.ivfTYNl(th2);
            U080F.o2Yc6s8(th2);
        }
    }

    public final void myMyVU(AliKj1I aliKj1I, int i10, Jg4Z0Io9 jg4Z0Io9, p269io.netty.channel.LNd998w lNd998w, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265) {
        try {
            Ea.PGzD6265 pGzD6266 = (Ea.PGzD6265) lNd998w.q1ORKN();
            AliKj1I aliKj1IMyMyVU = pGzD6266.myMyVU();
            if (aliKj1IMyMyVU != AliKj1I.zYD7SXW6) {
                if (aliKj1IMyMyVU != AliKj1I.vskcqLTQ) {
                    ydGaB1bU(aliKj1I, i10 + 1, jg4Z0Io9, lksRT6.dUI84(aliKj1IMyMyVU), true, pGzD6265, uYRSwDm(aliKj1IMyMyVU));
                } else {
                    lksRT6.ivfTYNl(mTWLV);
                    if (pGzD6266.fk0tr()) {
                        hOK23P5(aliKj1I, i10, jg4Z0Io9, lksRT6, pGzD6265, bsO5Vo);
                    } else {
                        ydGaB1bU(aliKj1I, i10 + 1, jg4Z0Io9, ceTXybVl(jg4Z0Io9), true, pGzD6265, uYRSwDm(aliKj1IMyMyVU));
                    }
                }
                ReferenceCountUtil.safeRelease(lNd998w);
                return;
            }
            if (wtGiK9b(jg4Z0Io9, lNd998w, lksRT6, pGzD6265)) {
                ReferenceCountUtil.safeRelease(lNd998w);
                return;
            }
            IMpOqqn iMpOqqnEszJ2B0a = jg4Z0Io9.eszJ2B0a();
            if (iMpOqqnEszJ2B0a == IMpOqqn.fdmP9GD) {
                sgXstV(jg4Z0Io9, qLLw0g(jg4Z0Io9.name(), (Ea.PGzD6265) lNd998w.q1ORKN(), rJCQt16(), this.eszJ2B0a.executor()), lksRT6, pGzD6265);
                ReferenceCountUtil.safeRelease(lNd998w);
                return;
            }
            for (IMpOqqn iMpOqqn : this.dUI84) {
                if (iMpOqqnEszJ2B0a == iMpOqqn) {
                    f4bPf(jg4Z0Io9, lNd998w, lksRT6, pGzD6265);
                    ReferenceCountUtil.safeRelease(lNd998w);
                    return;
                }
            }
            lksRT6.ivfTYNl(rtsRj);
            ReferenceCountUtil.safeRelease(lNd998w);
        } catch (Throwable th2) {
            ReferenceCountUtil.safeRelease(lNd998w);
            throw th2;
        }
    }

    public final AliKj1I nyeBEo(String str) {
        AliKj1I aliKj1I;
        int length = str.length();
        if (length == 0) {
            return null;
        }
        if (str.charAt(length - 1) != '.') {
            str = str + ".";
        }
        int iIndexOf = str.indexOf(46);
        if (iIndexOf == str.length() - 1) {
            return null;
        }
        do {
            str = str.substring(iIndexOf + 1);
            iIndexOf = str.indexOf(46);
            if (iIndexOf <= 0 || iIndexOf == str.length() - 1) {
                return null;
            }
            aliKj1I = zPJpxWz().get(str);
        } while (aliKj1I == null);
        return aliKj1I;
    }

    public abstract Object oyaOvpOs(H8UuVVi h8UuVVi, String str, H8UuVVi[] h8UuVViArr, QLaNltKD qLaNltKD);

    public abstract void q1ORKN(String str, H8UuVVi[] h8UuVViArr, H8UuVVi h8UuVVi, Object obj);

    public Gyx10a rJCQt16() {
        return this.eszJ2B0a.cnameCache();
    }

    public U080F rrOpSI() {
        return this.eszJ2B0a.resolveCache();
    }

    public final void sgXstV(Jg4Z0Io9 jg4Z0Io9, Map map, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265) throws Throwable {
        String str;
        String lowerCase = jg4Z0Io9.name().toLowerCase(Locale.US);
        boolean z10 = false;
        while (!map.isEmpty() && (str = (String) map.remove(lowerCase)) != null) {
            z10 = true;
            lowerCase = str;
        }
        if (z10) {
            mK94T(jg4Z0Io9, lowerCase, lksRT6, pGzD6265);
        } else {
            lksRT6.ivfTYNl(rJCQt16);
        }
    }

    public abstract void uTIfLNK0(String str, H8UuVVi[] h8UuVViArr, UnknownHostException unknownHostException);

    public final boolean wtGiK9b(Jg4Z0Io9 jg4Z0Io9, p269io.netty.channel.LNd998w lNd998w, LksRT6 lksRT6, Ia.PGzD6265 pGzD6265) {
        N1vNRFSd n1vNRFSdSMxPLer;
        Ea.PGzD6265 pGzD6266 = (Ea.PGzD6265) lNd998w.q1ORKN();
        if (pGzD6266.fIz14cTt(GMtmhHQ.ANSWER) == 0 && (n1vNRFSdSMxPLer = sMxPLer(jg4Z0Io9.name(), pGzD6266)) != null) {
            int iFIz14cTt = pGzD6266.fIz14cTt(GMtmhHQ.ADDITIONAL);
            p269io.netty.resolver.dns.MY3jR mY3jRZPJpxWz = zPJpxWz();
            for (int i10 = 0; i10 < iFIz14cTt; i10++) {
                H8UuVVi h8UuVViEgsKh = pGzD6266.egsKh(GMtmhHQ.ADDITIONAL, i10);
                if ((h8UuVViEgsKh.eszJ2B0a() != IMpOqqn.zYD7SXW6 || this.eszJ2B0a.supportsARecords()) && (h8UuVViEgsKh.eszJ2B0a() != IMpOqqn.cOkM2 || this.eszJ2B0a.supportsAAAARecords())) {
                    n1vNRFSdSMxPLer.ivfTYNl(this.eszJ2B0a, h8UuVViEgsKh, mY3jRZPJpxWz);
                }
            }
            n1vNRFSdSMxPLer.osx7Pl0E(this.eszJ2B0a, rrOpSI(), mY3jRZPJpxWz);
            AliKj1I aliKj1INewRedirectDnsServerStream = this.eszJ2B0a.newRedirectDnsServerStream(jg4Z0Io9.name(), n1vNRFSdSMxPLer.aXYSYCVY());
            if (aliKj1INewRedirectDnsServerStream != null) {
                ydGaB1bU(aliKj1INewRedirectDnsServerStream, 0, jg4Z0Io9, lksRT6.osx7Pl0E(new W7Cnq5(aliKj1INewRedirectDnsServerStream)), true, pGzD6265, null);
                return true;
            }
        }
        return false;
    }

    public final void ydGaB1bU(AliKj1I aliKj1I, int i10, Jg4Z0Io9 jg4Z0Io9, LksRT6 lksRT6, boolean z10, Ia.PGzD6265 pGzD6265, Throwable th2) {
        if (this.uTIfLNK0 || i10 >= aliKj1I.size() || this.qLLw0g == 0 || this.eLbhX59K.isCancelled() || pGzD6265.isCancelled()) {
            hOK23P5(aliKj1I, i10, jg4Z0Io9, lksRT6, pGzD6265, th2);
            return;
        }
        this.qLLw0g--;
        InetSocketAddress next = aliKj1I.next();
        if (next.isUnresolved()) {
            fIz14cTt(next, aliKj1I, i10, jg4Z0Io9, lksRT6, pGzD6265, th2);
            return;
        }
        AXWzg4r aXWzg4rDoQuery = this.eszJ2B0a.doQuery(this.aXYSYCVY, next, jg4Z0Io9, lksRT6, this.oZ7qYn, z10, this.aXYSYCVY.eventLoop().newPromise());
        this.rjljd6i.add(aXWzg4rDoQuery);
        aXWzg4rDoQuery.eszJ2B0a(new AAnYcst(pGzD6265, lksRT6, false, aliKj1I, next, -1L, i10, jg4Z0Io9));
    }

    public p269io.netty.channel.N1vNRFSd yxejkub() {
        return this.aXYSYCVY;
    }

    public abstract boolean z3luKc(Object obj);

    public p269io.netty.resolver.dns.MY3jR zPJpxWz() {
        return this.eszJ2B0a.authoritativeDnsServerCache();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final String aXYSYCVY;
        public LNd998w dUI84;
        public final boolean eLbhX59K = false;
        public final int eszJ2B0a;
        public long ivfTYNl;
        public InetSocketAddress osx7Pl0E;
        public final String zDWsfFRp;

        public LNd998w(int i10, long j10, String str, String str2) {
            this.eszJ2B0a = i10;
            this.ivfTYNl = j10;
            this.zDWsfFRp = str2;
            this.aXYSYCVY = str;
        }

        public void dUI84(InetSocketAddress inetSocketAddress) {
            oZ7qYn(inetSocketAddress, LongCompanionObject.MAX_VALUE);
        }

        public void oZ7qYn(InetSocketAddress inetSocketAddress, long j10) {
            this.osx7Pl0E = inetSocketAddress;
            this.ivfTYNl = Math.min(this.ivfTYNl, j10);
        }

        public boolean osx7Pl0E() {
            return this.eszJ2B0a == 1;
        }

        public LNd998w(LNd998w lNd998w) {
            this.eszJ2B0a = lNd998w.eszJ2B0a;
            this.ivfTYNl = lNd998w.ivfTYNl;
            this.zDWsfFRp = lNd998w.zDWsfFRp;
            this.aXYSYCVY = lNd998w.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends UnknownHostException {
        private static final long serialVersionUID = -8573510133644997085L;

        public JQAVH(Throwable th2, String str, IMpOqqn[] iMpOqqnArr, String[] strArr) {
            super("Failed to resolve '" + str + "' " + Arrays.toString(iMpOqqnArr) + " and search domain query for configured domains failed as well: " + Arrays.toString(strArr));
            setStackTrace(th2.getStackTrace());
            initCause(th2.getCause());
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
