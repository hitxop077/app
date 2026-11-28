package p269io.netty.resolver.dns;

import Ga.Bv3FS;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import kotlin.jvm.internal.IntCompanionObject;
import p269io.netty.channel.AL02fFI;
import p269io.netty.channel.GU39Hcg;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class O5Z56VT6 {
    public GU39Hcg aXYSYCVY;
    public AliKj1I bsO5Vo;
    public String[] c1pvtY;
    public MY3jR dUI84;
    public GU39Hcg eLbhX59K;
    public int eTQUrp;
    public volatile QLaNltKD eszJ2B0a;
    public U080F ivfTYNl;
    public Gyx10a osx7Pl0E;
    public Integer qLLw0g;
    public boolean rJCQt16;
    public Integer rjljd6i;
    public boolean uYRSwDm;
    public boolean zDWsfFRp;
    public Integer zPJpxWz;
    public static final LNd998w wtGiK9b = N1vNRFSd.aXYSYCVY(O5Z56VT6.class);
    public static final SocketAddress jdF33N = new InetSocketAddress(0);
    public SocketAddress oZ7qYn = jdF33N;
    public long q1ORKN = -1;
    public Bv3FS uTIfLNK0 = DnsNameResolver.DEFAULT_RESOLVE_ADDRESS_TYPES;
    public boolean yxejkub = true;
    public int mTWLV = -1;
    public int jAM6dcNA = 4096;
    public boolean rtsRj = true;
    public Ga.GU39Hcg oyaOvpOs = Ga.GU39Hcg.eszJ2B0a;
    public ItX6BnZf n84TFkA9 = GMtmhHQ.eszJ2B0a();
    public RkdvoZ sMxPLer = QChIE25g.eszJ2B0a;
    public int eImdmIyv = -1;
    public boolean mK94T = true;
    public AXWzg4r nyeBEo = AXWzg4r.ChannelPerResolver;

    public O5Z56VT6(QLaNltKD qLaNltKD) {
        zDWsfFRp(qLaNltKD);
    }

    public O5Z56VT6 aXYSYCVY(Class cls) {
        return eLbhX59K(new AL02fFI(cls));
    }

    public Gyx10a dUI84() {
        Gyx10a gyx10a = this.osx7Pl0E;
        return gyx10a != null ? gyx10a : new HicDZW(VVpVRy.zPJpxWz(this.rjljd6i, 0), VVpVRy.zPJpxWz(this.zPJpxWz, IntCompanionObject.MAX_VALUE));
    }

    public O5Z56VT6 eLbhX59K(GU39Hcg gU39Hcg) {
        this.aXYSYCVY = gU39Hcg;
        return this;
    }

    public DnsNameResolver eszJ2B0a() {
        if (this.eszJ2B0a == null) {
            throw new IllegalStateException("eventLoop should be specified to build a DnsNameResolver.");
        }
        if (this.ivfTYNl != null && (this.rjljd6i != null || this.zPJpxWz != null || this.qLLw0g != null)) {
            wtGiK9b.debug("resolveCache and TTLs are mutually exclusive. TTLs are ignored.");
        }
        if (this.osx7Pl0E != null && (this.rjljd6i != null || this.zPJpxWz != null || this.qLLw0g != null)) {
            wtGiK9b.debug("cnameCache and TTLs are mutually exclusive. TTLs are ignored.");
        }
        if (this.dUI84 != null && (this.rjljd6i != null || this.zPJpxWz != null || this.qLLw0g != null)) {
            wtGiK9b.debug("authoritativeDnsServerCache and TTLs are mutually exclusive. TTLs are ignored.");
        }
        U080F u080fOsx7Pl0E = osx7Pl0E();
        Gyx10a gyx10aDUI84 = dUI84();
        MY3jR mY3jRIvfTYNl = ivfTYNl();
        AliKj1I aliKj1IZPJpxWz = this.bsO5Vo;
        if (aliKj1IZPJpxWz == null) {
            aliKj1IZPJpxWz = zPJpxWz(this.n84TFkA9);
        }
        return new DnsNameResolver(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp, u080fOsx7Pl0E, gyx10aDUI84, mY3jRIvfTYNl, this.oZ7qYn, this.sMxPLer, this.q1ORKN, this.uTIfLNK0, this.yxejkub, this.mTWLV, this.rJCQt16, this.jAM6dcNA, this.rtsRj, this.oyaOvpOs, this.n84TFkA9, aliKj1IZPJpxWz, this.c1pvtY, this.eImdmIyv, this.mK94T, this.uYRSwDm, this.eTQUrp, this.nyeBEo);
    }

    public MY3jR ivfTYNl() {
        MY3jR mY3jR = this.dUI84;
        return mY3jR != null ? mY3jR : new W7Cnq5(VVpVRy.zPJpxWz(this.rjljd6i, 0), VVpVRy.zPJpxWz(this.zPJpxWz, IntCompanionObject.MAX_VALUE), new RNKsLmd(DnsNameResolver.preferredAddressType(this.uTIfLNK0).addressType()));
    }

    public O5Z56VT6 oZ7qYn(int i10) {
        this.mTWLV = i10;
        return this;
    }

    public U080F osx7Pl0E() {
        U080F u080f = this.ivfTYNl;
        return u080f != null ? u080f : new GU39Hcg(VVpVRy.zPJpxWz(this.rjljd6i, 0), VVpVRy.zPJpxWz(this.zPJpxWz, IntCompanionObject.MAX_VALUE), VVpVRy.zPJpxWz(this.qLLw0g, 0));
    }

    public O5Z56VT6 q1ORKN(long j10) {
        this.q1ORKN = j10;
        return this;
    }

    public O5Z56VT6 qLLw0g(boolean z10) {
        this.rtsRj = z10;
        return this;
    }

    public O5Z56VT6 rjljd6i(ItX6BnZf itX6BnZf) {
        this.n84TFkA9 = (ItX6BnZf) VVpVRy.eLbhX59K(itX6BnZf, "dnsServerAddressStreamProvider");
        return this;
    }

    public O5Z56VT6 uTIfLNK0(boolean z10) {
        this.yxejkub = z10;
        return this;
    }

    public O5Z56VT6 uYRSwDm(Bv3FS bv3FS) {
        this.uTIfLNK0 = bv3FS;
        return this;
    }

    public O5Z56VT6 yxejkub(boolean z10) {
        this.rJCQt16 = z10;
        return this;
    }

    public O5Z56VT6 zDWsfFRp(QLaNltKD qLaNltKD) {
        this.eszJ2B0a = qLaNltKD;
        return this;
    }

    public final AliKj1I zPJpxWz(ItX6BnZf itX6BnZf) {
        return new Kuh1mAB7(itX6BnZf);
    }
}
