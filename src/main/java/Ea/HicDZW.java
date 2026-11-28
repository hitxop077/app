package Ea;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class HicDZW extends RFQ3AA8 implements XR9Xco {
    public final Aa.Bv3FS fdmP9GD;

    public HicDZW(String str, IMpOqqn iMpOqqn, long j10, Aa.Bv3FS bv3FS) {
        this(str, iMpOqqn, 1, j10, bv3FS);
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public XR9Xco retain() {
        q1ORKN().retain();
        return this;
    }

    @Override // Aa.SFMiYa
    public Aa.Bv3FS q1ORKN() {
        return this.fdmP9GD;
    }

    @Override // p269io.netty.util.JmXmcSi
    public int refCnt() {
        return q1ORKN().refCnt();
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release() {
        return q1ORKN().release();
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public XR9Xco retain(int i10) {
        q1ORKN().retain(i10);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(p269io.netty.util.internal.H8UuVVi.rjljd6i(this));
        sb2.append('(');
        IMpOqqn iMpOqqnEszJ2B0a = eszJ2B0a();
        if (iMpOqqnEszJ2B0a != IMpOqqn.gzG2nSGx) {
            sb2.append(name().isEmpty() ? "<root>" : name());
            sb2.append(' ');
            sb2.append(aXYSYCVY());
            sb2.append(' ');
            StringBuilder sbIvfTYNl = U080F.ivfTYNl(sb2, zDWsfFRp());
            sbIvfTYNl.append(' ');
            sbIvfTYNl.append(iMpOqqnEszJ2B0a.dUI84());
        } else {
            sb2.append("OPT flags:");
            sb2.append(aXYSYCVY());
            sb2.append(" udp:");
            sb2.append(zDWsfFRp());
        }
        sb2.append(' ');
        sb2.append(q1ORKN().readableBytes());
        sb2.append("B)");
        return sb2.toString();
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public XR9Xco touch(Object obj) {
        q1ORKN().touch(obj);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public XR9Xco touch() {
        q1ORKN().touch();
        return this;
    }

    public HicDZW(String str, IMpOqqn iMpOqqn, int i10, long j10, Aa.Bv3FS bv3FS) {
        super(str, iMpOqqn, i10, j10);
        this.fdmP9GD = (Aa.Bv3FS) p269io.netty.util.internal.VVpVRy.eLbhX59K(bv3FS, "content");
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return q1ORKN().release(i10);
    }
}
