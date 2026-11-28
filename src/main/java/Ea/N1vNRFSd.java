package Ea;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class N1vNRFSd extends Bv3FS implements p269io.netty.channel.LNd998w {
    public final InetSocketAddress kEFka3;
    public final InetSocketAddress nhkrxQ;

    public N1vNRFSd(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i10, VI3TfJlk vI3TfJlk, AliKj1I aliKj1I) {
        super(i10, vI3TfJlk, aliKj1I);
        if (inetSocketAddress2 == null && inetSocketAddress == null) {
            throw new NullPointerException("recipient and sender");
        }
        this.kEFka3 = inetSocketAddress;
        this.nhkrxQ = inetSocketAddress2;
    }

    @Override // Ea.Bv3FS, p269io.netty.util.AAnYcst, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: akPTh9t, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd retain() {
        return (N1vNRFSd) super.retain();
    }

    @Override // Ea.Bv3FS, Ea.MY3jR
    /* JADX INFO: renamed from: baBvqf, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd sMxPLer(int i10) {
        return (N1vNRFSd) super.sMxPLer(i10);
    }

    @Override // Ea.Bv3FS, Ea.PGzD6265
    /* JADX INFO: renamed from: bzHsCEa, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd yxejkub(GMtmhHQ gMtmhHQ, H8UuVVi h8UuVVi) {
        return (N1vNRFSd) super.yxejkub(gMtmhHQ, h8UuVVi);
    }

    @Override // Ea.Bv3FS, Ea.PGzD6265
    /* JADX INFO: renamed from: cn2fu, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd nyeBEo(int i10) {
        return (N1vNRFSd) super.nyeBEo(i10);
    }

    @Override // Ea.Bv3FS, Ea.PGzD6265
    /* JADX INFO: renamed from: dhljW, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd hOK23P5(boolean z10) {
        return (N1vNRFSd) super.hOK23P5(z10);
    }

    @Override // Ea.Bv3FS, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: e13FQ6, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd touch(Object obj) {
        return (N1vNRFSd) super.touch(obj);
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
            return lNd998w.yiLiUsMh() == null;
        }
        return yiLiUsMh().equals(lNd998w.yiLiUsMh());
    }

    @Override // Ea.Bv3FS, Ea.PGzD6265
    /* JADX INFO: renamed from: gbFHS2, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd dUI84(boolean z10) {
        return (N1vNRFSd) super.dUI84(z10);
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
    public InetSocketAddress eImdmIyv() {
        return this.kEFka3;
    }

    @Override // Ea.Bv3FS, Ea.MY3jR
    /* JADX INFO: renamed from: jNLC3lHE, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd zPJpxWz() {
        return (N1vNRFSd) super.zPJpxWz();
    }

    @Override // Ea.Bv3FS, Ea.PGzD6265
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd ydGaB1bU(boolean z10) {
        return (N1vNRFSd) super.ydGaB1bU(z10);
    }

    @Override // Ea.Bv3FS, p269io.netty.util.AAnYcst, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: oqgjooY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd retain(int i10) {
        return (N1vNRFSd) super.retain(i10);
    }

    @Override // Ea.Bv3FS
    /* JADX INFO: renamed from: pXVfQS, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd m7KrVcu(AliKj1I aliKj1I) {
        return (N1vNRFSd) super.m7KrVcu(aliKj1I);
    }

    @Override // Ea.Bv3FS, p269io.netty.util.AAnYcst, p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: qCP0O, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd touch() {
        return (N1vNRFSd) super.touch();
    }

    @Override // Ea.Bv3FS, Ea.PGzD6265
    /* JADX INFO: renamed from: supclA, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd d3penA(boolean z10) {
        return (N1vNRFSd) super.d3penA(z10);
    }

    @Override // p269io.netty.channel.LNd998w
    /* JADX INFO: renamed from: wZvYQ, reason: merged with bridge method [inline-methods] */
    public InetSocketAddress yiLiUsMh() {
        return this.nhkrxQ;
    }

    @Override // Ea.Bv3FS, Ea.MY3jR
    /* JADX INFO: renamed from: zlPyDfl, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd mK94T(VI3TfJlk vI3TfJlk) {
        return (N1vNRFSd) super.mK94T(vI3TfJlk);
    }

    @Override // p269io.netty.channel.LNd998w, Aa.SFMiYa
    /* JADX INFO: renamed from: kOOHmYh, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd q1ORKN() {
        return this;
    }
}
