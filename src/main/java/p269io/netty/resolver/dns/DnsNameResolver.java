package p269io.netty.resolver.dns;

import Ea.H8UuVVi;
import Ea.IMpOqqn;
import Ea.Jg4Z0Io9;
import Ea.XR9Xco;
import Ia.AXWzg4r;
import Ia.ItX6BnZf;
import Ia.JmXmcSi;
import Ia.PGzD6265;
import java.net.IDN;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p269io.netty.channel.ChannelInitializer;
import p269io.netty.channel.FsJiNjAN;
import p269io.netty.channel.Gyx10a;
import p269io.netty.channel.O5Z56VT6;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.handler.codec.dns.DatagramDnsQueryEncoder;
import p269io.netty.handler.codec.dns.DatagramDnsResponseDecoder;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.U080F;
import p524r4.SuggestionCacheConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class DnsNameResolver extends Ga.HicDZW {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final DatagramDnsResponseDecoder DATAGRAM_DECODER;
    private static final DatagramDnsQueryEncoder DATAGRAM_ENCODER;
    private static final ZQB7k DEFAULT_OPTIONS;
    static final Ga.Bv3FS DEFAULT_RESOLVE_ADDRESS_TYPES;
    static final String[] DEFAULT_SEARCH_DOMAINS;
    public static final p269io.netty.util.XbU7b DNS_PIPELINE_ATTRIBUTE = p269io.netty.util.XbU7b.oZ7qYn("io.netty.resolver.dns.pipeline");
    private static final String DOT_LOCALHOST = ".localhost";
    private static final H8UuVVi[] EMPTY_ADDITIONALS;
    private static final Ba.W7Cnq5[] IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final IMpOqqn[] IPV4_ONLY_RESOLVED_RECORD_TYPES;
    private static final Ba.W7Cnq5[] IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    private static final IMpOqqn[] IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final Ba.W7Cnq5[] IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
    private static final IMpOqqn[] IPV6_ONLY_RESOLVED_RECORD_TYPES;
    private static final Ba.W7Cnq5[] IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
    private static final IMpOqqn[] IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
    private static final String LOCALHOST = "localhost";
    private static final p269io.netty.channel.Lx1jI NOOP_HANDLER;
    private static final String WINDOWS_HOST_NAME;
    private static final p269io.netty.util.internal.logging.LNd998w logger;
    private final p269io.netty.resolver.dns.MY3jR authoritativeDnsServerCache;
    private final Gyx10a cnameCache;
    private final boolean completeOncePreferredResolved;
    private final boolean decodeIdn;
    private final RkdvoZ dnsQueryLifecycleObserverFactory;
    private final ItX6BnZf dnsServerAddressStreamProvider;
    private final Ga.GU39Hcg hostsFileEntriesResolver;
    private final Map<String, AXWzg4r> inflightLookups;
    private final int maxNumConsolidation;
    private final int maxPayloadSize;
    private final int maxQueriesPerResolve;
    private final Comparator<InetSocketAddress> nameServerComparator;
    private final int ndots;
    private final boolean optResourceEnabled;
    private final Ba.W7Cnq5 preferredAddressType;
    private final XR9Xco queryContextManager;
    private final AliKj1I queryDnsServerAddressStream;
    private final long queryTimeoutMillis;
    private final boolean recursionDesired;
    private final U080F resolveCache;
    private final VVpVRy resolveChannelProvider;
    private final IMpOqqn[] resolveRecordTypes;
    private final Ga.Bv3FS resolvedAddressTypes;
    private final Ba.W7Cnq5[] resolvedInternetProtocolFamilies;
    private final boolean retryWithTcpOnTimeout;
    private final String[] searchDomains;
    private final p767za.RFQ3AA8 socketBootstrap;
    private final boolean supportsAAAARecords;
    private final boolean supportsARecords;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements p269io.netty.channel.JQAVH {
        public final /* synthetic */ PGzD6265 dUI84;
        public final /* synthetic */ Jg4Z0Io9 ivfTYNl;
        public final /* synthetic */ PGzD6265 oZ7qYn;
        public final /* synthetic */ H8UuVVi[] osx7Pl0E;
        public final /* synthetic */ InetSocketAddress zDWsfFRp;

        public AAnYcst(InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, PGzD6265 pGzD6266) {
            this.zDWsfFRp = inetSocketAddress;
            this.ivfTYNl = jg4Z0Io9;
            this.osx7Pl0E = h8UuVViArr;
            this.dUI84 = pGzD6265;
            this.oZ7qYn = pGzD6266;
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(p269io.netty.channel.HicDZW hicDZW) {
            if (hicDZW.jAM6dcNA()) {
                ItX6BnZf.aXYSYCVY(DnsNameResolver.this.doQuery(hicDZW.dUI84(), this.zDWsfFRp, this.ivfTYNl, UjGBKKw.eszJ2B0a, this.osx7Pl0E, true, this.dUI84), this.oZ7qYn);
                return;
            }
            UnknownHostException exception = DnsNameResolver.toException(hicDZW, this.ivfTYNl.name(), this.ivfTYNl, this.osx7Pl0E);
            this.dUI84.oZ7qYn(exception);
            this.oZ7qYn.oZ7qYn(exception);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Bv3FS implements VVpVRy {
        public final p269io.netty.channel.HicDZW eszJ2B0a;

        public Bv3FS(p767za.RFQ3AA8 rfq3aa8, SocketAddress socketAddress) {
            this.eszJ2B0a = DnsNameResolver.registerOrBind(rfq3aa8, socketAddress);
        }

        @Override // io.netty.resolver.dns.DnsNameResolver.VVpVRy
        public void close() {
            this.eszJ2B0a.dUI84().close();
        }

        @Override // io.netty.resolver.dns.DnsNameResolver.VVpVRy
        public p269io.netty.channel.HicDZW eszJ2B0a(AXWzg4r aXWzg4r) {
            return this.eszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class DnsResponseHandler extends Gyx10a {
        public final XR9Xco vo5p9AUA;

        public DnsResponseHandler(XR9Xco xR9Xco) {
            this.vo5p9AUA = xR9Xco;
        }

        @Override // p269io.netty.channel.Bv3FS
        public boolean dUI84() {
            return true;
        }

        @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.VI3TfJlk
        public void osx7Pl0E(p269io.netty.channel.VVpVRy vVpVRy, Object obj) {
            p269io.netty.channel.N1vNRFSd n1vNRFSdDUI84 = vVpVRy.dUI84();
            Ea.N1vNRFSd n1vNRFSd = (Ea.N1vNRFSd) obj;
            int iId = n1vNRFSd.id();
            DnsNameResolver.logger.debug("{} RECEIVED: UDP [{}: {}], {}", n1vNRFSdDUI84, Integer.valueOf(iId), n1vNRFSd.eImdmIyv(), n1vNRFSd);
            DnsQueryContext dnsQueryContextAXYSYCVY = this.vo5p9AUA.aXYSYCVY(n1vNRFSd.eImdmIyv(), iId);
            if (dnsQueryContextAXYSYCVY == null) {
                DnsNameResolver.logger.debug("{} Received a DNS response with an unknown ID: UDP [{}: {}]", n1vNRFSdDUI84, Integer.valueOf(iId), n1vNRFSd.eImdmIyv());
                n1vNRFSd.release();
            } else if (!dnsQueryContextAXYSYCVY.n84TFkA9()) {
                dnsQueryContextAXYSYCVY.rtsRj(n1vNRFSd, n1vNRFSd.c1pvtY());
            } else {
                DnsNameResolver.logger.debug("{} Received a DNS response for a query that was timed out or cancelled: UDP [{}: {}]", n1vNRFSdDUI84, Integer.valueOf(iId), n1vNRFSd.eImdmIyv());
                n1vNRFSd.release();
            }
        }

        @Override // p269io.netty.channel.Gyx10a, p269io.netty.channel.Bv3FS, p269io.netty.channel.Lx1jI
        public void uTIfLNK0(p269io.netty.channel.VVpVRy vVpVRy, Throwable th2) {
            if (th2 instanceof Da.RFQ3AA8) {
                DnsNameResolver.logger.debug("{} Unable to decode DNS response: UDP", vVpVRy.dUI84(), th2);
            } else {
                DnsNameResolver.logger.warn("{} Unexpected exception: UDP", vVpVRy.dUI84(), th2);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class GU39Hcg implements p269io.netty.channel.JQAVH {
        public final /* synthetic */ U080F dUI84;
        public final /* synthetic */ H8UuVVi[] ivfTYNl;
        public final /* synthetic */ PGzD6265 osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public GU39Hcg(String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f) {
            this.zDWsfFRp = str;
            this.ivfTYNl = h8UuVViArr;
            this.osx7Pl0E = pGzD6265;
            this.dUI84 = u080f;
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(p269io.netty.channel.HicDZW hicDZW) {
            DnsNameResolver.this.doResolveAllNow(hicDZW, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class HicDZW implements Runnable {
        public final /* synthetic */ U080F fdmP9GD;
        public final /* synthetic */ H8UuVVi[] gmzPK;
        public final /* synthetic */ p269io.netty.channel.N1vNRFSd njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ boolean vskcqLTQ;
        public final /* synthetic */ PGzD6265 xINpNt2d;
        public final /* synthetic */ PGzD6265 zYD7SXW6;

        public HicDZW(p269io.netty.channel.N1vNRFSd n1vNRFSd, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, PGzD6265 pGzD6266, U080F u080f, boolean z10) {
            this.njNibPNp = n1vNRFSd;
            this.vo5p9AUA = str;
            this.gmzPK = h8UuVViArr;
            this.zYD7SXW6 = pGzD6265;
            this.xINpNt2d = pGzD6266;
            this.fdmP9GD = u080f;
            this.vskcqLTQ = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            DnsNameResolver.this.doResolveAllUncached0(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.vskcqLTQ);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class JQAVH implements JmXmcSi {
        public final /* synthetic */ H8UuVVi[] dUI84;
        public final /* synthetic */ p269io.netty.channel.N1vNRFSd ivfTYNl;
        public final /* synthetic */ PGzD6265 oZ7qYn;
        public final /* synthetic */ String osx7Pl0E;
        public final /* synthetic */ U080F rjljd6i;
        public final /* synthetic */ PGzD6265 zDWsfFRp;
        public final /* synthetic */ boolean zPJpxWz;

        public JQAVH(PGzD6265 pGzD6265, p269io.netty.channel.N1vNRFSd n1vNRFSd, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6266, U080F u080f, boolean z10) {
            this.zDWsfFRp = pGzD6265;
            this.ivfTYNl = n1vNRFSd;
            this.osx7Pl0E = str;
            this.dUI84 = h8UuVViArr;
            this.oZ7qYn = pGzD6266;
            this.rjljd6i = u080f;
            this.zPJpxWz = z10;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (aXWzg4r.jAM6dcNA()) {
                this.zDWsfFRp.eImdmIyv((List) aXWzg4r.bsO5Vo());
                return;
            }
            Throwable thOsx7Pl0E = aXWzg4r.osx7Pl0E();
            if (DnsNameResolver.isTimeoutError(thOsx7Pl0E)) {
                DnsNameResolver.this.resolveNow(this.ivfTYNl, this.osx7Pl0E, this.dUI84, this.oZ7qYn, this.zDWsfFRp, this.rjljd6i, this.zPJpxWz);
            } else {
                this.zDWsfFRp.oZ7qYn(thOsx7Pl0E);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends p269io.netty.channel.Bv3FS {
        @Override // p269io.netty.channel.Bv3FS
        public boolean dUI84() {
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JmXmcSi {
        public final /* synthetic */ String zDWsfFRp;

        public MY3jR(String str) {
            this.zDWsfFRp = str;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            DnsNameResolver.this.inflightLookups.remove(this.zDWsfFRp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements p269io.netty.channel.JQAVH {
        public final /* synthetic */ PGzD6265 dUI84;
        public final /* synthetic */ Jg4Z0Io9 ivfTYNl;
        public final /* synthetic */ H8UuVVi[] osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public N1vNRFSd(String str, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265) {
            this.zDWsfFRp = str;
            this.ivfTYNl = jg4Z0Io9;
            this.osx7Pl0E = h8UuVViArr;
            this.dUI84 = pGzD6265;
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(p269io.netty.channel.HicDZW hicDZW) {
            DnsNameResolver.this.resolveAllNow(hicDZW, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AXWzg4r.values().length];
            aXYSYCVY = iArr;
            try {
                iArr[AXWzg4r.ChannelPerResolver.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aXYSYCVY[AXWzg4r.ChannelPerResolution.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Ga.Bv3FS.values().length];
            eszJ2B0a = iArr2;
            try {
                iArr2[Ga.Bv3FS.IPV4_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[Ga.Bv3FS.IPV4_PREFERRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                eszJ2B0a[Ga.Bv3FS.IPV6_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                eszJ2B0a[Ga.Bv3FS.IPV6_PREFERRED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface VVpVRy {
        void close();

        p269io.netty.channel.HicDZW eszJ2B0a(AXWzg4r aXWzg4r);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements JmXmcSi {
        public final /* synthetic */ PGzD6265 zDWsfFRp;

        public W7Cnq5(PGzD6265 pGzD6265) {
            this.zDWsfFRp = pGzD6265;
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (aXWzg4r.jAM6dcNA()) {
                DnsNameResolver.trySuccess(this.zDWsfFRp, ((List) aXWzg4r.bsO5Vo()).get(0));
            } else {
                DnsNameResolver.tryFailure(this.zDWsfFRp, aXWzg4r.osx7Pl0E());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements p269io.netty.channel.JQAVH {
        public final /* synthetic */ U080F dUI84;
        public final /* synthetic */ H8UuVVi[] ivfTYNl;
        public final /* synthetic */ PGzD6265 osx7Pl0E;
        public final /* synthetic */ String zDWsfFRp;

        public XbU7b(String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f) {
            this.zDWsfFRp = str;
            this.ivfTYNl = h8UuVViArr;
            this.osx7Pl0E = pGzD6265;
            this.dUI84 = u080f;
        }

        @Override // Ia.JmXmcSi
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public void eszJ2B0a(p269io.netty.channel.HicDZW hicDZW) {
            DnsNameResolver.this.doResolveNow(hicDZW, this.zDWsfFRp, this.ivfTYNl, this.osx7Pl0E, this.dUI84);
        }
    }

    static {
        String[] strArr;
        ZQB7k zQB7kEszJ2B0a;
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(DnsNameResolver.class);
        logger = lNd998wAXYSYCVY;
        EMPTY_ADDITIONALS = new H8UuVVi[0];
        IMpOqqn iMpOqqn = IMpOqqn.zYD7SXW6;
        IPV4_ONLY_RESOLVED_RECORD_TYPES = new IMpOqqn[]{iMpOqqn};
        Ba.W7Cnq5 w7Cnq5 = Ba.W7Cnq5.IPv4;
        IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES = new Ba.W7Cnq5[]{w7Cnq5};
        IMpOqqn iMpOqqn2 = IMpOqqn.cOkM2;
        IPV4_PREFERRED_RESOLVED_RECORD_TYPES = new IMpOqqn[]{iMpOqqn, iMpOqqn2};
        Ba.W7Cnq5 w7Cnq6 = Ba.W7Cnq5.IPv6;
        IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = new Ba.W7Cnq5[]{w7Cnq5, w7Cnq6};
        IPV6_ONLY_RESOLVED_RECORD_TYPES = new IMpOqqn[]{iMpOqqn2};
        IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES = new Ba.W7Cnq5[]{w7Cnq6};
        IPV6_PREFERRED_RESOLVED_RECORD_TYPES = new IMpOqqn[]{iMpOqqn2, iMpOqqn};
        IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES = new Ba.W7Cnq5[]{w7Cnq6, w7Cnq5};
        NOOP_HANDLER = new LNd998w();
        if (p269io.netty.util.Gyx10a.oZ7qYn() || !anyInterfaceSupportsIpV6()) {
            DEFAULT_RESOLVE_ADDRESS_TYPES = Ga.Bv3FS.IPV4_ONLY;
        } else if (p269io.netty.util.Gyx10a.rjljd6i()) {
            DEFAULT_RESOLVE_ADDRESS_TYPES = Ga.Bv3FS.IPV6_PREFERRED;
        } else {
            DEFAULT_RESOLVE_ADDRESS_TYPES = Ga.Bv3FS.IPV4_PREFERRED;
        }
        lNd998wAXYSYCVY.debug("Default ResolvedAddressTypes: {}", DEFAULT_RESOLVE_ADDRESS_TYPES);
        String hostName = null;
        try {
            if (U080F.pXVfQS()) {
                hostName = InetAddress.getLocalHost().getHostName();
            }
        } catch (Exception unused) {
        }
        WINDOWS_HOST_NAME = hostName;
        logger.debug("Windows hostname: {}", hostName);
        try {
            strArr = (String[]) (U080F.pXVfQS() ? getSearchDomainsHack() : ZTkvew3.osx7Pl0E()).toArray(p269io.netty.util.internal.XbU7b.osx7Pl0E);
        } catch (Exception unused2) {
            strArr = p269io.netty.util.internal.XbU7b.osx7Pl0E;
        }
        DEFAULT_SEARCH_DOMAINS = strArr;
        logger.debug("Default search domains: {}", Arrays.toString(strArr));
        try {
            zQB7kEszJ2B0a = ZTkvew3.zDWsfFRp();
        } catch (Exception unused3) {
            zQB7kEszJ2B0a = ZQB7k.eLbhX59K().eszJ2B0a();
        }
        DEFAULT_OPTIONS = zQB7kEszJ2B0a;
        logger.debug("Default {}", zQB7kEszJ2B0a);
        DATAGRAM_DECODER = new DatagramDnsResponseDecoder() { // from class: io.netty.resolver.dns.DnsNameResolver.2
            @Override // p269io.netty.handler.codec.dns.DatagramDnsResponseDecoder
            public Ea.PGzD6265 eImdmIyv(p269io.netty.channel.VVpVRy vVpVRy, Ba.N1vNRFSd n1vNRFSd) {
                Ea.PGzD6265 pGzD6265EImdmIyv = super.eImdmIyv(vVpVRy, n1vNRFSd);
                if (((Aa.Bv3FS) n1vNRFSd.q1ORKN()).isReadable()) {
                    pGzD6265EImdmIyv.d3penA(true);
                    if (DnsNameResolver.logger.isDebugEnabled()) {
                        DnsNameResolver.logger.debug("{} RECEIVED: UDP [{}: {}] truncated packet received, consider adjusting maxPayloadSize for the {}.", vVpVRy.dUI84(), Integer.valueOf(pGzD6265EImdmIyv.id()), n1vNRFSd.eImdmIyv(), p269io.netty.util.internal.H8UuVVi.oZ7qYn(DnsNameResolver.class));
                    }
                }
                return pGzD6265EImdmIyv;
            }
        };
        DATAGRAM_ENCODER = new DatagramDnsQueryEncoder();
    }

    @Deprecated
    public DnsNameResolver(QLaNltKD qLaNltKD, p269io.netty.channel.GU39Hcg gU39Hcg, U080F u080f, U080F u080f2, RkdvoZ rkdvoZ, long j10, Ga.Bv3FS bv3FS, boolean z10, int i10, boolean z11, int i11, boolean z12, Ga.GU39Hcg gU39Hcg2, ItX6BnZf itX6BnZf, String[] strArr, int i12, boolean z13) {
        this(qLaNltKD, gU39Hcg, u080f, new p269io.netty.resolver.dns.AAnYcst(u080f2), rkdvoZ, j10, bv3FS, z10, i10, z11, i11, z12, gU39Hcg2, itX6BnZf, strArr, i12, z13);
    }

    private static boolean anyInterfaceSupportsIpV6() {
        Iterator it2 = p269io.netty.util.Gyx10a.ivfTYNl.iterator();
        while (it2.hasNext()) {
            Enumeration<InetAddress> inetAddresses = ((NetworkInterface) it2.next()).getInetAddresses();
            while (inetAddresses.hasMoreElements()) {
                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                if ((inetAddressNextElement instanceof Inet6Address) && !inetAddressNextElement.isAnyLocalAddress() && !inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean doResolveAllCached(String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f, String[] strArr, int i10, Ba.W7Cnq5[] w7Cnq5Arr) {
        List listELbhX59K = u080f.eLbhX59K(str, h8UuVViArr);
        if (!hasEntries(listELbhX59K) && strArr != null && i10 != 0 && !p269io.netty.util.internal.H8UuVVi.zDWsfFRp(str, '.')) {
            for (String str2 : strArr) {
                listELbhX59K = u080f.eLbhX59K(str + '.' + str2, h8UuVViArr);
                if (hasEntries(listELbhX59K)) {
                    break;
                }
            }
        }
        if (!hasEntries(listELbhX59K)) {
            return false;
        }
        Throwable thOsx7Pl0E = ((VI3TfJlk) listELbhX59K.get(0)).osx7Pl0E();
        if (thOsx7Pl0E != null) {
            tryFailure(pGzD6265, thOsx7Pl0E);
            return true;
        }
        int size = listELbhX59K.size();
        ArrayList arrayList = null;
        for (Ba.W7Cnq5 w7Cnq5 : w7Cnq5Arr) {
            for (int i11 = 0; i11 < size; i11++) {
                VI3TfJlk vI3TfJlk = (VI3TfJlk) listELbhX59K.get(i11);
                if (w7Cnq5.addressType().isInstance(vI3TfJlk.eszJ2B0a())) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(size);
                    }
                    arrayList.add(vI3TfJlk.eszJ2B0a());
                }
            }
        }
        if (arrayList == null) {
            return false;
        }
        trySuccess(pGzD6265, arrayList);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doResolveAllNow(p269io.netty.channel.HicDZW hicDZW, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f) {
        if (hicDZW.jAM6dcNA()) {
            doResolveAllUncached(hicDZW.dUI84(), str, h8UuVViArr, pGzD6265, pGzD6265, u080f, this.completeOncePreferredResolved);
        } else {
            pGzD6265.oZ7qYn(toException(hicDZW, str, null, h8UuVViArr));
        }
    }

    private void doResolveAllUncached(p269io.netty.channel.N1vNRFSd n1vNRFSd, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, PGzD6265 pGzD6266, U080F u080f, boolean z10) {
        QLaNltKD qLaNltKDExecutor = executor();
        if (qLaNltKDExecutor.jNLC3lHE()) {
            doResolveAllUncached0(n1vNRFSd, str, h8UuVViArr, pGzD6265, pGzD6266, u080f, z10);
        } else {
            qLaNltKDExecutor.execute(new HicDZW(n1vNRFSd, str, h8UuVViArr, pGzD6265, pGzD6266, u080f, z10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doResolveAllUncached0(p269io.netty.channel.N1vNRFSd n1vNRFSd, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, PGzD6265 pGzD6266, U080F u080f, boolean z10) {
        Map<String, AXWzg4r> map = this.inflightLookups;
        if (map != null && (h8UuVViArr == null || h8UuVViArr.length == 0)) {
            AXWzg4r aXWzg4r = map.get(str);
            if (aXWzg4r != null) {
                aXWzg4r.eszJ2B0a(new JQAVH(pGzD6266, n1vNRFSd, str, h8UuVViArr, pGzD6265, u080f, z10));
                return;
            } else if (this.inflightLookups.size() < this.maxNumConsolidation) {
                this.inflightLookups.put(str, pGzD6266);
                pGzD6266.eszJ2B0a((JmXmcSi) new MY3jR(str));
            }
        }
        resolveNow(n1vNRFSd, str, h8UuVViArr, pGzD6265, pGzD6266, u080f, z10);
    }

    private boolean doResolveCached(String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f) {
        List listELbhX59K = u080f.eLbhX59K(str, h8UuVViArr);
        if (listELbhX59K == null || listELbhX59K.isEmpty()) {
            return false;
        }
        Throwable thOsx7Pl0E = ((VI3TfJlk) listELbhX59K.get(0)).osx7Pl0E();
        if (thOsx7Pl0E != null) {
            tryFailure(pGzD6265, thOsx7Pl0E);
            return true;
        }
        int size = listELbhX59K.size();
        for (Ba.W7Cnq5 w7Cnq5 : this.resolvedInternetProtocolFamilies) {
            for (int i10 = 0; i10 < size; i10++) {
                VI3TfJlk vI3TfJlk = (VI3TfJlk) listELbhX59K.get(i10);
                if (w7Cnq5.addressType().isInstance(vI3TfJlk.eszJ2B0a())) {
                    trySuccess(pGzD6265, vI3TfJlk.eszJ2B0a());
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doResolveNow(p269io.netty.channel.HicDZW hicDZW, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f) {
        if (hicDZW.jAM6dcNA()) {
            doResolveUncached(hicDZW.dUI84(), str, h8UuVViArr, pGzD6265, u080f, this.completeOncePreferredResolved);
        } else {
            pGzD6265.oZ7qYn(toException(hicDZW, str, null, h8UuVViArr));
        }
    }

    private void doResolveUncached(p269io.netty.channel.N1vNRFSd n1vNRFSd, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f, boolean z10) {
        PGzD6265 pGzD6265NewPromise = executor().newPromise();
        doResolveAllUncached(n1vNRFSd, str, h8UuVViArr, pGzD6265, pGzD6265NewPromise, u080f, z10);
        pGzD6265NewPromise.eszJ2B0a((JmXmcSi) new W7Cnq5(pGzD6265));
    }

    private InetAddress getLocalHostAddress() {
        int i10 = RFQ3AA8.eszJ2B0a[this.resolvedAddressTypes.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return p269io.netty.util.Gyx10a.eszJ2B0a;
        }
        if (i10 == 3 || i10 == 4) {
            return p269io.netty.util.Gyx10a.aXYSYCVY;
        }
        throw new IllegalStateException("Unknown ResolvedAddressTypes " + this.resolvedAddressTypes);
    }

    private static List<String> getSearchDomainsHack() throws Exception {
        if (U080F.gbFHS2() >= 9) {
            return Collections.EMPTY_LIST;
        }
        Class<?> cls = Class.forName("sun.net.dns.ResolverConfiguration");
        return (List) cls.getMethod("searchlist", null).invoke(cls.getMethod("open", null).invoke(null, null), null);
    }

    private static boolean hasEntries(List<? extends VI3TfJlk> list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    private static String hostname(String str) {
        String ascii = IDN.toASCII(str);
        if (!p269io.netty.util.internal.H8UuVVi.zDWsfFRp(str, '.') || p269io.netty.util.internal.H8UuVVi.zDWsfFRp(ascii, '.')) {
            return ascii;
        }
        return ascii + ".";
    }

    private static boolean isLocalHostAddress(String str) {
        String str2;
        if (U080F.pXVfQS() && (str2 = WINDOWS_HOST_NAME) != null && str2.equalsIgnoreCase(str)) {
            return true;
        }
        if (str.endsWith(".")) {
            str = str.substring(0, str.length() - 1);
        }
        return str.equalsIgnoreCase(LOCALHOST) || str.toLowerCase(Locale.US).endsWith(DOT_LOCALHOST);
    }

    public static boolean isTimeoutError(Throwable th2) {
        return th2 != null && (th2.getCause() instanceof Jg4Z0Io9);
    }

    public static boolean isTransportOrTimeoutError(Throwable th2) {
        return th2 != null && (th2.getCause() instanceof JmXmcSi);
    }

    private InetAddress loopbackAddress() {
        return preferredAddressType().localhost();
    }

    private static VVpVRy newProvider(AXWzg4r aXWzg4r, p767za.RFQ3AA8 rfq3aa8, SocketAddress socketAddress) {
        int i10 = RFQ3AA8.aXYSYCVY[aXWzg4r.ordinal()];
        if (i10 == 1) {
            return new Bv3FS(rfq3aa8, socketAddress);
        }
        if (i10 == 2) {
            return new Lx1jI(rfq3aa8, socketAddress);
        }
        throw new IllegalArgumentException("Unknown DnsNameResolverChannelStrategy: " + aXWzg4r);
    }

    private InetSocketAddress nextNameServerAddress() {
        return this.queryDnsServerAddressStream.next();
    }

    public static Ba.W7Cnq5 preferredAddressType(Ga.Bv3FS bv3FS) {
        int i10 = RFQ3AA8.eszJ2B0a[bv3FS.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return Ba.W7Cnq5.IPv4;
        }
        if (i10 == 3 || i10 == 4) {
            return Ba.W7Cnq5.IPv6;
        }
        throw new IllegalArgumentException("Unknown ResolvedAddressTypes " + bv3FS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static p269io.netty.channel.HicDZW registerOrBind(p767za.RFQ3AA8 rfq3aa8, SocketAddress socketAddress) {
        return socketAddress == null ? rfq3aa8.gA0EO() : rfq3aa8.ivfTYNl(socketAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveAllNow(p269io.netty.channel.HicDZW hicDZW, String str, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265) {
        if (!hicDZW.jAM6dcNA()) {
            pGzD6265.oZ7qYn(toException(hicDZW, str, jg4Z0Io9, h8UuVViArr));
        } else {
            new IMpOqqn(this, hicDZW.dUI84(), pGzD6265, jg4Z0Io9, h8UuVViArr, this.dnsServerAddressStreamProvider.eszJ2B0a(str), this.maxQueriesPerResolve).m7KrVcu(pGzD6265);
        }
    }

    private List<InetAddress> resolveHostsFileEntries(String str) {
        List listSingletonList;
        Ga.GU39Hcg gU39Hcg = this.hostsFileEntriesResolver;
        if (gU39Hcg == null) {
            return null;
        }
        if (gU39Hcg instanceof Ga.N1vNRFSd) {
            listSingletonList = ((Ga.N1vNRFSd) gU39Hcg).aXYSYCVY(str, this.resolvedAddressTypes);
        } else {
            InetAddress inetAddressEszJ2B0a = gU39Hcg.eszJ2B0a(str, this.resolvedAddressTypes);
            listSingletonList = inetAddressEszJ2B0a != null ? Collections.singletonList(inetAddressEszJ2B0a) : null;
        }
        return (listSingletonList == null && isLocalHostAddress(str)) ? Collections.singletonList(getLocalHostAddress()) : listSingletonList;
    }

    private InetAddress resolveHostsFileEntry(String str) {
        Ga.GU39Hcg gU39Hcg = this.hostsFileEntriesResolver;
        if (gU39Hcg == null) {
            return null;
        }
        InetAddress inetAddressEszJ2B0a = gU39Hcg.eszJ2B0a(str, this.resolvedAddressTypes);
        return (inetAddressEszJ2B0a == null && isLocalHostAddress(str)) ? getLocalHostAddress() : inetAddressEszJ2B0a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resolveNow(p269io.netty.channel.N1vNRFSd n1vNRFSd, String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, PGzD6265 pGzD6266, U080F u080f, boolean z10) {
        new SFMiYa(this, n1vNRFSd, pGzD6265, str, h8UuVViArr, this.dnsServerAddressStreamProvider.eszJ2B0a(str), this.maxQueriesPerResolve, u080f, this.authoritativeDnsServerCache, z10).m7KrVcu(pGzD6266);
    }

    private static H8UuVVi[] toArray(Iterable<H8UuVVi> iterable, boolean z10) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(iterable, "additionals");
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            Iterator<H8UuVVi> it2 = iterable.iterator();
            while (it2.hasNext()) {
                validateAdditional(it2.next(), z10);
            }
            return (H8UuVVi[]) collection.toArray(new H8UuVVi[collection.size()]);
        }
        Iterator<H8UuVVi> it3 = iterable.iterator();
        if (!it3.hasNext()) {
            return EMPTY_ADDITIONALS;
        }
        ArrayList arrayList = new ArrayList();
        do {
            H8UuVVi next = it3.next();
            validateAdditional(next, z10);
            arrayList.add(next);
        } while (it3.hasNext());
        return (H8UuVVi[]) arrayList.toArray(new H8UuVVi[arrayList.size()]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static UnknownHostException toException(p269io.netty.channel.HicDZW hicDZW, String str, Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr) {
        UnknownHostException unknownHostException = new UnknownHostException("Failed to resolve '" + str + "', couldn't setup transport: " + hicDZW.dUI84());
        unknownHostException.initCause(hicDZW.osx7Pl0E());
        if (jg4Z0Io9 != null) {
            ReferenceCountUtil.release(jg4Z0Io9);
        }
        for (H8UuVVi h8UuVVi : h8UuVViArr) {
            ReferenceCountUtil.release(h8UuVVi);
        }
        return unknownHostException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void tryFailure(PGzD6265 pGzD6265, Throwable th2) {
        if (pGzD6265.oyaOvpOs(th2)) {
            return;
        }
        logger.trace("Failed to notify failure to a promise: {}", pGzD6265, th2);
    }

    public static <T> boolean trySuccess(PGzD6265 pGzD6265, T t10) {
        boolean zQ1ORKN = pGzD6265.q1ORKN(t10);
        if (!zQ1ORKN) {
            logger.trace("Failed to notify success ({}) to a promise: {}", t10, pGzD6265);
        }
        return zQ1ORKN;
    }

    private static void validateAdditional(H8UuVVi h8UuVVi, boolean z10) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(h8UuVVi, "record");
        if (z10 && (h8UuVVi instanceof XR9Xco)) {
            throw new IllegalArgumentException("DnsRawRecord implementations not allowed: " + h8UuVVi);
        }
    }

    public p269io.netty.resolver.dns.MY3jR authoritativeDnsServerCache() {
        return this.authoritativeDnsServerCache;
    }

    @Override // Ga.VVpVRy, Ga.Lx1jI, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.resolveChannelProvider.close();
        this.resolveCache.clear();
        this.cnameCache.clear();
        this.authoritativeDnsServerCache.clear();
    }

    public Gyx10a cnameCache() {
        return this.cnameCache;
    }

    public final RkdvoZ dnsQueryLifecycleObserverFactory() {
        return this.dnsQueryLifecycleObserverFactory;
    }

    public final AXWzg4r doQuery(p269io.netty.channel.N1vNRFSd n1vNRFSd, InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9, LksRT6 lksRT6, H8UuVVi[] h8UuVViArr, boolean z10, PGzD6265 pGzD6265) {
        PGzD6265 pGzD6265Cast = cast((PGzD6265) p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265, "promise"));
        try {
            lksRT6.aXYSYCVY(inetSocketAddress, new p269io.netty.resolver.dns.XbU7b(n1vNRFSd, inetSocketAddress, this.queryContextManager, isOptResourceEnabled() ? maxPayloadSize() : 0, isRecursionDesired(), queryTimeoutMillis(), jg4Z0Io9, h8UuVViArr, pGzD6265Cast, this.socketBootstrap, this.retryWithTcpOnTimeout).jdF33N(z10));
            return pGzD6265Cast;
        } catch (Exception e10) {
            return pGzD6265Cast.oZ7qYn(e10);
        }
    }

    @Override // Ga.VVpVRy
    public void doResolve(String str, PGzD6265 pGzD6265) throws Exception {
        doResolve(str, EMPTY_ADDITIONALS, pGzD6265, this.resolveCache);
    }

    @Override // Ga.VVpVRy
    public void doResolveAll(String str, PGzD6265 pGzD6265) throws Exception {
        doResolveAll(str, EMPTY_ADDITIONALS, pGzD6265, this.resolveCache);
    }

    public Ga.GU39Hcg hostsFileEntriesResolver() {
        return this.hostsFileEntriesResolver;
    }

    public final boolean isDecodeIdn() {
        return this.decodeIdn;
    }

    public boolean isOptResourceEnabled() {
        return this.optResourceEnabled;
    }

    public boolean isRecursionDesired() {
        return this.recursionDesired;
    }

    public int maxPayloadSize() {
        return this.maxPayloadSize;
    }

    public int maxQueriesPerResolve() {
        return this.maxQueriesPerResolve;
    }

    public final int ndots() {
        return this.ndots;
    }

    public final AliKj1I newNameServerAddressStream(String str) {
        return this.dnsServerAddressStreamProvider.eszJ2B0a(str);
    }

    public AliKj1I newRedirectDnsServerStream(String str, List<InetSocketAddress> list) {
        AliKj1I aliKj1I = authoritativeDnsServerCache().get(str);
        if (aliKj1I != null && aliKj1I.size() != 0) {
            return aliKj1I;
        }
        Collections.sort(list, this.nameServerComparator);
        return new YcaGN(list, 0);
    }

    public InetSocketAddress newRedirectServerAddress(InetAddress inetAddress) {
        return new InetSocketAddress(inetAddress, 53);
    }

    public AXWzg4r query(Jg4Z0Io9 jg4Z0Io9) {
        return query(nextNameServerAddress(), jg4Z0Io9);
    }

    public AliKj1I queryDnsServerAddressStream() {
        return this.queryDnsServerAddressStream;
    }

    public long queryTimeoutMillis() {
        return this.queryTimeoutMillis;
    }

    public final AXWzg4r resolve(String str, Iterable<H8UuVVi> iterable) {
        return resolve(str, iterable, executor().newPromise());
    }

    public final AXWzg4r resolveAll(String str, Iterable<H8UuVVi> iterable) {
        return resolveAll(str, iterable, executor().newPromise());
    }

    public U080F resolveCache() {
        return this.resolveCache;
    }

    public final IMpOqqn[] resolveRecordTypes() {
        return this.resolveRecordTypes;
    }

    public Ga.Bv3FS resolvedAddressTypes() {
        return this.resolvedAddressTypes;
    }

    public Ba.W7Cnq5[] resolvedInternetProtocolFamiliesUnsafe() {
        return this.resolvedInternetProtocolFamilies;
    }

    public final String[] searchDomains() {
        return this.searchDomains;
    }

    public final boolean supportsAAAARecords() {
        return this.supportsAAAARecords;
    }

    public final boolean supportsARecords() {
        return this.supportsARecords;
    }

    @Deprecated
    public DnsNameResolver(QLaNltKD qLaNltKD, p269io.netty.channel.GU39Hcg gU39Hcg, U080F u080f, p269io.netty.resolver.dns.MY3jR mY3jR, RkdvoZ rkdvoZ, long j10, Ga.Bv3FS bv3FS, boolean z10, int i10, boolean z11, int i11, boolean z12, Ga.GU39Hcg gU39Hcg2, ItX6BnZf itX6BnZf, String[] strArr, int i12, boolean z13) {
        this(qLaNltKD, gU39Hcg, null, false, u080f, I1KGSb0S.eszJ2B0a, mY3jR, null, rkdvoZ, j10, bv3FS, z10, i10, z11, i11, z12, gU39Hcg2, itX6BnZf, new Kuh1mAB7(itX6BnZf), strArr, i12, z13, false, 0, AXWzg4r.ChannelPerResolver);
    }

    public void doResolve(String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f) throws Exception {
        if (str == null || str.isEmpty()) {
            pGzD6265.eImdmIyv(loopbackAddress());
            return;
        }
        InetAddress inetAddressZDWsfFRp = p269io.netty.util.Gyx10a.zDWsfFRp(str);
        if (inetAddressZDWsfFRp != null) {
            pGzD6265.eImdmIyv(inetAddressZDWsfFRp);
            return;
        }
        String strHostname = hostname(str);
        InetAddress inetAddressResolveHostsFileEntry = resolveHostsFileEntry(strHostname);
        if (inetAddressResolveHostsFileEntry != null) {
            pGzD6265.eImdmIyv(inetAddressResolveHostsFileEntry);
            return;
        }
        if (doResolveCached(strHostname, h8UuVViArr, pGzD6265, u080f)) {
            return;
        }
        p269io.netty.channel.HicDZW hicDZWEszJ2B0a = this.resolveChannelProvider.eszJ2B0a(pGzD6265);
        if (hicDZWEszJ2B0a.isDone()) {
            doResolveNow(hicDZWEszJ2B0a, strHostname, h8UuVViArr, pGzD6265, u080f);
        } else {
            hicDZWEszJ2B0a.eszJ2B0a((JmXmcSi) new XbU7b(strHostname, h8UuVViArr, pGzD6265, u080f));
        }
    }

    public void doResolveAll(String str, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265, U080F u080f) throws Exception {
        if (str == null || str.isEmpty()) {
            pGzD6265.eImdmIyv(Collections.singletonList(loopbackAddress()));
            return;
        }
        InetAddress inetAddressZDWsfFRp = p269io.netty.util.Gyx10a.zDWsfFRp(str);
        if (inetAddressZDWsfFRp != null) {
            pGzD6265.eImdmIyv(Collections.singletonList(inetAddressZDWsfFRp));
            return;
        }
        String strHostname = hostname(str);
        List<InetAddress> listResolveHostsFileEntries = resolveHostsFileEntries(strHostname);
        if (listResolveHostsFileEntries != null) {
            pGzD6265.eImdmIyv(listResolveHostsFileEntries);
            return;
        }
        if (doResolveAllCached(strHostname, h8UuVViArr, pGzD6265, u080f, searchDomains(), ndots(), this.resolvedInternetProtocolFamilies)) {
            return;
        }
        p269io.netty.channel.HicDZW hicDZWEszJ2B0a = this.resolveChannelProvider.eszJ2B0a(pGzD6265);
        if (hicDZWEszJ2B0a.isDone()) {
            doResolveAllNow(hicDZWEszJ2B0a, strHostname, h8UuVViArr, pGzD6265, u080f);
        } else {
            hicDZWEszJ2B0a.eszJ2B0a((JmXmcSi) new GU39Hcg(strHostname, h8UuVViArr, pGzD6265, u080f));
        }
    }

    @Override // Ga.VVpVRy
    public QLaNltKD executor() {
        return (QLaNltKD) super.executor();
    }

    public AXWzg4r query(Jg4Z0Io9 jg4Z0Io9, Iterable<H8UuVVi> iterable) {
        return query(nextNameServerAddress(), jg4Z0Io9, iterable);
    }

    public final AXWzg4r resolve(String str, Iterable<H8UuVVi> iterable, PGzD6265 pGzD6265) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265, "promise");
        try {
            doResolve(str, toArray(iterable, true), pGzD6265, this.resolveCache);
            return pGzD6265;
        } catch (Exception e10) {
            return pGzD6265.oZ7qYn(e10);
        }
    }

    public final AXWzg4r resolveAll(String str, Iterable<H8UuVVi> iterable, PGzD6265 pGzD6265) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265, "promise");
        try {
            doResolveAll(str, toArray(iterable, true), pGzD6265, this.resolveCache);
            return pGzD6265;
        } catch (Exception e10) {
            return pGzD6265.oZ7qYn(e10);
        }
    }

    public DnsNameResolver(QLaNltKD qLaNltKD, p269io.netty.channel.GU39Hcg gU39Hcg, p269io.netty.channel.GU39Hcg gU39Hcg2, boolean z10, U080F u080f, Gyx10a gyx10a, p269io.netty.resolver.dns.MY3jR mY3jR, SocketAddress socketAddress, RkdvoZ rkdvoZ, long j10, Ga.Bv3FS bv3FS, boolean z11, int i10, boolean z12, final int i11, boolean z13, Ga.GU39Hcg gU39Hcg3, ItX6BnZf itX6BnZf, AliKj1I aliKj1I, String[] strArr, int i12, boolean z14, boolean z15, int i13, AXWzg4r aXWzg4r) {
        RkdvoZ eY5bX;
        super(qLaNltKD);
        XR9Xco xR9Xco = new XR9Xco();
        this.queryContextManager = xR9Xco;
        this.queryTimeoutMillis = j10 >= 0 ? j10 : TimeUnit.SECONDS.toMillis(DEFAULT_OPTIONS.zDWsfFRp());
        Ga.Bv3FS bv3FS2 = bv3FS != null ? bv3FS : DEFAULT_RESOLVE_ADDRESS_TYPES;
        this.resolvedAddressTypes = bv3FS2;
        this.recursionDesired = z11;
        this.maxQueriesPerResolve = i10 > 0 ? i10 : DEFAULT_OPTIONS.eszJ2B0a();
        this.maxPayloadSize = p269io.netty.util.internal.VVpVRy.osx7Pl0E(i11, "maxPayloadSize");
        this.optResourceEnabled = z13;
        this.hostsFileEntriesResolver = (Ga.GU39Hcg) p269io.netty.util.internal.VVpVRy.eLbhX59K(gU39Hcg3, "hostsFileEntriesResolver");
        this.dnsServerAddressStreamProvider = (ItX6BnZf) p269io.netty.util.internal.VVpVRy.eLbhX59K(itX6BnZf, "dnsServerAddressStreamProvider");
        this.queryDnsServerAddressStream = (AliKj1I) p269io.netty.util.internal.VVpVRy.eLbhX59K(aliKj1I, "queryDnsServerAddressStream");
        this.resolveCache = (U080F) p269io.netty.util.internal.VVpVRy.eLbhX59K(u080f, "resolveCache");
        this.cnameCache = (Gyx10a) p269io.netty.util.internal.VVpVRy.eLbhX59K(gyx10a, "cnameCache");
        if (z12) {
            eY5bX = rkdvoZ instanceof QChIE25g ? new EY5bX() : new p269io.netty.resolver.dns.LNd998w(new EY5bX(), rkdvoZ);
        } else {
            eY5bX = (RkdvoZ) p269io.netty.util.internal.VVpVRy.eLbhX59K(rkdvoZ, "dnsQueryLifecycleObserverFactory");
        }
        this.dnsQueryLifecycleObserverFactory = eY5bX;
        this.searchDomains = strArr != null ? (String[]) strArr.clone() : DEFAULT_SEARCH_DOMAINS;
        this.ndots = i12 >= 0 ? i12 : DEFAULT_OPTIONS.aXYSYCVY();
        this.decodeIdn = z14;
        this.completeOncePreferredResolved = z15;
        this.retryWithTcpOnTimeout = z10;
        if (gU39Hcg2 == null) {
            this.socketBootstrap = null;
        } else {
            p767za.RFQ3AA8 rfq3aa8 = new p767za.RFQ3AA8();
            this.socketBootstrap = rfq3aa8;
            O5Z56VT6 o5z56vt6 = O5Z56VT6.aunfN;
            Boolean bool = Boolean.TRUE;
            ((p767za.RFQ3AA8) ((p767za.RFQ3AA8) ((p767za.RFQ3AA8) ((p767za.RFQ3AA8) rfq3aa8.wtGiK9b(o5z56vt6, bool)).rtsRj(executor())).osx7Pl0E(gU39Hcg2)).aXYSYCVY(DNS_PIPELINE_ATTRIBUTE, bool)).n84TFkA9(NOOP_HANDLER);
            if (j10 > 0 && j10 <= 2147483647L) {
                rfq3aa8.wtGiK9b(O5Z56VT6.dNE3s, Integer.valueOf((int) j10));
            }
        }
        int i14 = RFQ3AA8.eszJ2B0a[bv3FS2.ordinal()];
        if (i14 == 1) {
            this.supportsAAAARecords = false;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV4_ONLY_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV4_ONLY_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i14 == 2) {
            this.supportsAAAARecords = true;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV4_PREFERRED_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV4_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i14 == 3) {
            this.supportsAAAARecords = true;
            this.supportsARecords = false;
            this.resolveRecordTypes = IPV6_ONLY_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV6_ONLY_RESOLVED_PROTOCOL_FAMILIES;
        } else if (i14 == 4) {
            this.supportsAAAARecords = true;
            this.supportsARecords = true;
            this.resolveRecordTypes = IPV6_PREFERRED_RESOLVED_RECORD_TYPES;
            this.resolvedInternetProtocolFamilies = IPV6_PREFERRED_RESOLVED_PROTOCOL_FAMILIES;
        } else {
            throw new IllegalArgumentException("Unknown ResolvedAddressTypes " + bv3FS);
        }
        Ba.W7Cnq5 w7Cnq5PreferredAddressType = preferredAddressType(bv3FS2);
        this.preferredAddressType = w7Cnq5PreferredAddressType;
        this.authoritativeDnsServerCache = (p269io.netty.resolver.dns.MY3jR) p269io.netty.util.internal.VVpVRy.eLbhX59K(mY3jR, "authoritativeDnsServerCache");
        this.nameServerComparator = new RNKsLmd(w7Cnq5PreferredAddressType.addressType());
        this.maxNumConsolidation = i13;
        if (i13 > 0) {
            this.inflightLookups = new HashMap();
        } else {
            this.inflightLookups = null;
        }
        final DnsResponseHandler dnsResponseHandler = new DnsResponseHandler(xR9Xco);
        p767za.RFQ3AA8 rfq3aa9 = (p767za.RFQ3AA8) ((p767za.RFQ3AA8) new p767za.RFQ3AA8().osx7Pl0E(gU39Hcg)).rtsRj(qLaNltKD);
        p269io.netty.util.XbU7b xbU7b = DNS_PIPELINE_ATTRIBUTE;
        Boolean bool2 = Boolean.TRUE;
        p767za.RFQ3AA8 rfq3aa10 = (p767za.RFQ3AA8) ((p767za.RFQ3AA8) rfq3aa9.aXYSYCVY(xbU7b, bool2)).n84TFkA9(new ChannelInitializer<Ba.RFQ3AA8>() { // from class: io.netty.resolver.dns.DnsNameResolver.3
            @Override // p269io.netty.channel.ChannelInitializer
            /* JADX INFO: renamed from: mK94T, reason: merged with bridge method [inline-methods] */
            public void bsO5Vo(Ba.RFQ3AA8 rfq3aa11) {
                rfq3aa11.config().eTQUrp(new FsJiNjAN(i11));
                rfq3aa11.pipeline().iQPti(DnsNameResolver.DATAGRAM_ENCODER, DnsNameResolver.DATAGRAM_DECODER, dnsResponseHandler);
            }
        });
        if (socketAddress == null) {
            rfq3aa10.wtGiK9b(O5Z56VT6.mmRtg, bool2);
        }
        this.resolveChannelProvider = newProvider(aXWzg4r, rfq3aa10, socketAddress);
    }

    public AXWzg4r query(Jg4Z0Io9 jg4Z0Io9, PGzD6265 pGzD6265) {
        return query(nextNameServerAddress(), jg4Z0Io9, Collections.EMPTY_LIST, pGzD6265);
    }

    public AXWzg4r query(InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9) {
        return query(inetSocketAddress, jg4Z0Io9, Collections.EMPTY_LIST);
    }

    public final Ba.W7Cnq5 preferredAddressType() {
        return this.preferredAddressType;
    }

    public AXWzg4r query(InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9, Iterable<H8UuVVi> iterable) {
        return query(inetSocketAddress, jg4Z0Io9, iterable, executor().newPromise());
    }

    public final AXWzg4r resolveAll(Jg4Z0Io9 jg4Z0Io9) {
        return resolveAll(jg4Z0Io9, EMPTY_ADDITIONALS, executor().newPromise());
    }

    public AXWzg4r query(InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9, PGzD6265 pGzD6265) {
        return query(inetSocketAddress, jg4Z0Io9, Collections.EMPTY_LIST, pGzD6265);
    }

    public final AXWzg4r resolveAll(Jg4Z0Io9 jg4Z0Io9, Iterable<H8UuVVi> iterable) {
        return resolveAll(jg4Z0Io9, iterable, executor().newPromise());
    }

    public AXWzg4r query(InetSocketAddress inetSocketAddress, Jg4Z0Io9 jg4Z0Io9, Iterable<H8UuVVi> iterable, PGzD6265 pGzD6265) {
        p269io.netty.channel.HicDZW hicDZWEszJ2B0a = this.resolveChannelProvider.eszJ2B0a(pGzD6265);
        H8UuVVi[] array = toArray(iterable, false);
        if (hicDZWEszJ2B0a.isDone()) {
            if (hicDZWEszJ2B0a.jAM6dcNA()) {
                return doQuery(hicDZWEszJ2B0a.dUI84(), inetSocketAddress, jg4Z0Io9, UjGBKKw.eszJ2B0a, array, true, pGzD6265);
            }
            UnknownHostException exception = toException(hicDZWEszJ2B0a, jg4Z0Io9.name(), jg4Z0Io9, array);
            pGzD6265.oZ7qYn(exception);
            return executor().newFailedFuture(exception);
        }
        PGzD6265 pGzD6265NewPromise = executor().newPromise();
        hicDZWEszJ2B0a.eszJ2B0a((JmXmcSi) new AAnYcst(inetSocketAddress, jg4Z0Io9, array, pGzD6265, pGzD6265NewPromise));
        return pGzD6265NewPromise;
    }

    public final AXWzg4r resolveAll(Jg4Z0Io9 jg4Z0Io9, Iterable<H8UuVVi> iterable, PGzD6265 pGzD6265) {
        return resolveAll(jg4Z0Io9, toArray(iterable, true), pGzD6265);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    private AXWzg4r resolveAll(Jg4Z0Io9 jg4Z0Io9, H8UuVVi[] h8UuVViArr, PGzD6265 pGzD6265) {
        List<InetAddress> listResolveHostsFileEntries;
        String str;
        Aa.Bv3FS bv3FSEszJ2B0a;
        p269io.netty.util.internal.VVpVRy.eLbhX59K(jg4Z0Io9, "question");
        p269io.netty.util.internal.VVpVRy.eLbhX59K(pGzD6265, "promise");
        IMpOqqn iMpOqqnEszJ2B0a = jg4Z0Io9.eszJ2B0a();
        String strName = jg4Z0Io9.name();
        if ((iMpOqqnEszJ2B0a == IMpOqqn.zYD7SXW6 || iMpOqqnEszJ2B0a == IMpOqqn.cOkM2) && (listResolveHostsFileEntries = resolveHostsFileEntries(strName)) != null) {
            ArrayList arrayList = new ArrayList();
            for (InetAddress inetAddress : listResolveHostsFileEntries) {
                if (inetAddress instanceof Inet4Address) {
                    if (iMpOqqnEszJ2B0a == IMpOqqn.zYD7SXW6) {
                        bv3FSEszJ2B0a = Aa.QLaNltKD.eszJ2B0a(inetAddress.getAddress());
                    } else {
                        bv3FSEszJ2B0a = null;
                    }
                } else if ((inetAddress instanceof Inet6Address) && iMpOqqnEszJ2B0a == IMpOqqn.cOkM2) {
                    bv3FSEszJ2B0a = Aa.QLaNltKD.eszJ2B0a(inetAddress.getAddress());
                } else {
                    bv3FSEszJ2B0a = null;
                }
                String str2 = strName;
                if (bv3FSEszJ2B0a != null) {
                    arrayList.add(new Ea.HicDZW(str2, iMpOqqnEszJ2B0a, SuggestionCacheConfig.DEFAULT_TTL_SECONDS, bv3FSEszJ2B0a));
                }
                strName = str2;
            }
            str = strName;
            if (!arrayList.isEmpty()) {
                if (!trySuccess(pGzD6265, arrayList)) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ReferenceCountUtil.safeRelease((H8UuVVi) it2.next());
                    }
                }
                return pGzD6265;
            }
        } else {
            str = strName;
        }
        p269io.netty.channel.HicDZW hicDZWEszJ2B0a = this.resolveChannelProvider.eszJ2B0a(pGzD6265);
        if (hicDZWEszJ2B0a.isDone()) {
            resolveAllNow(hicDZWEszJ2B0a, str, jg4Z0Io9, h8UuVViArr, pGzD6265);
            return pGzD6265;
        }
        hicDZWEszJ2B0a.eszJ2B0a((JmXmcSi) new N1vNRFSd(str, jg4Z0Io9, h8UuVViArr, pGzD6265));
        return pGzD6265;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements VVpVRy {
        public final SocketAddress aXYSYCVY;
        public final p767za.RFQ3AA8 eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements JmXmcSi {
            public final /* synthetic */ p269io.netty.channel.HicDZW zDWsfFRp;

            public MY3jR(p269io.netty.channel.HicDZW hicDZW) {
                this.zDWsfFRp = hicDZW;
            }

            @Override // Ia.JmXmcSi
            public void eszJ2B0a(AXWzg4r aXWzg4r) {
                this.zDWsfFRp.dUI84().close();
            }
        }

        public Lx1jI(p767za.RFQ3AA8 rfq3aa8, SocketAddress socketAddress) {
            this.eszJ2B0a = rfq3aa8;
            this.aXYSYCVY = socketAddress;
        }

        @Override // io.netty.resolver.dns.DnsNameResolver.VVpVRy
        public p269io.netty.channel.HicDZW eszJ2B0a(AXWzg4r aXWzg4r) {
            p269io.netty.channel.HicDZW hicDZWRegisterOrBind = DnsNameResolver.registerOrBind(this.eszJ2B0a, this.aXYSYCVY);
            aXWzg4r.eszJ2B0a(new MY3jR(hicDZWRegisterOrBind));
            return hicDZWRegisterOrBind;
        }

        @Override // io.netty.resolver.dns.DnsNameResolver.VVpVRy
        public void close() {
        }
    }

    private static PGzD6265 cast(PGzD6265 pGzD6265) {
        return pGzD6265;
    }
}
