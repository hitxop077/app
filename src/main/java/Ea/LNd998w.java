package Ea;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LNd998w extends W7Cnq5 implements p269io.netty.channel.LNd998w {
    public final InetSocketAddress sRtu3PUY;
    public final InetSocketAddress ytgMq;

    public LNd998w(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i10) {
        this(inetSocketAddress, inetSocketAddress2, i10, VI3TfJlk.zYD7SXW6);
    }

    @Override // Ea.W7Cnq5, Ea.MY3jR
    /* JADX INFO: renamed from: akPTh9t, reason: merged with bridge method [inline-methods] */
    public LNd998w zPJpxWz() {
        return (LNd998w) super.zPJpxWz();
    }

    @Override // p269io.netty.channel.LNd998w
    /* JADX INFO: renamed from: baBvqf, reason: merged with bridge method [inline-methods] */
    public InetSocketAddress eImdmIyv() {
        return this.sRtu3PUY;
    }

    @Override // Ea.W7Cnq5, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: cn2fu, reason: merged with bridge method [inline-methods] */
    public LNd998w touch(Object obj) {
        return (LNd998w) super.touch(obj);
    }

    @Override // Ea.W7Cnq5, p269io.netty.util.AAnYcst, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: dhljW, reason: merged with bridge method [inline-methods] */
    public LNd998w retain() {
        return (LNd998w) super.retain();
    }

    @Override // Ea.MY3jR
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj) || !(obj instanceof p269io.netty.channel.LNd998w)) {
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
        return true;
    }

    @Override // Ea.W7Cnq5, Ea.AXWzg4r
    /* JADX INFO: renamed from: gbFHS2, reason: merged with bridge method [inline-methods] */
    public LNd998w dUI84(boolean z10) {
        return (LNd998w) super.dUI84(z10);
    }

    @Override // Ea.MY3jR
    public int hashCode() {
        int iHashCode = super.hashCode();
        if (eImdmIyv() != null) {
            iHashCode = (iHashCode * 31) + eImdmIyv().hashCode();
        }
        return yiLiUsMh() != null ? (iHashCode * 31) + yiLiUsMh().hashCode() : iHashCode;
    }

    @Override // p269io.netty.channel.LNd998w
    /* JADX INFO: renamed from: htsFy, reason: merged with bridge method [inline-methods] */
    public InetSocketAddress yiLiUsMh() {
        return this.ytgMq;
    }

    @Override // Ea.W7Cnq5, Ea.MY3jR
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public LNd998w mK94T(VI3TfJlk vI3TfJlk) {
        return (LNd998w) super.mK94T(vI3TfJlk);
    }

    @Override // Ea.W7Cnq5
    /* JADX INFO: renamed from: pXVfQS, reason: merged with bridge method [inline-methods] */
    public LNd998w retain(int i10) {
        return (LNd998w) super.retain(i10);
    }

    @Override // Ea.W7Cnq5, p269io.netty.util.AAnYcst, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: supclA, reason: merged with bridge method [inline-methods] */
    public LNd998w touch() {
        return (LNd998w) super.touch();
    }

    @Override // Ea.W7Cnq5, Ea.AXWzg4r
    /* JADX INFO: renamed from: wZvYQ, reason: merged with bridge method [inline-methods] */
    public LNd998w yxejkub(GMtmhHQ gMtmhHQ, H8UuVVi h8UuVVi) {
        return (LNd998w) super.yxejkub(gMtmhHQ, h8UuVVi);
    }

    @Override // Ea.W7Cnq5, Ea.MY3jR
    /* JADX INFO: renamed from: zlPyDfl, reason: merged with bridge method [inline-methods] */
    public LNd998w sMxPLer(int i10) {
        return (LNd998w) super.sMxPLer(i10);
    }

    public LNd998w(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i10, VI3TfJlk vI3TfJlk) {
        super(i10, vI3TfJlk);
        if (inetSocketAddress2 == null && inetSocketAddress == null) {
            throw new NullPointerException("recipient and sender");
        }
        this.sRtu3PUY = inetSocketAddress;
        this.ytgMq = inetSocketAddress2;
    }

    @Override // p269io.netty.channel.LNd998w, Aa.SFMiYa
    /* JADX INFO: renamed from: oqgjooY, reason: merged with bridge method [inline-methods] */
    public LNd998w q1ORKN() {
        return this;
    }
}
