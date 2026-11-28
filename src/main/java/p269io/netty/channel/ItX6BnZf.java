package p269io.netty.channel;

import java.net.SocketAddress;
import p269io.netty.util.JmXmcSi;
import p269io.netty.util.ReferenceCountUtil;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ItX6BnZf implements LNd998w {
    public final SocketAddress gmzPK;
    public final Object njNibPNp;
    public final SocketAddress vo5p9AUA;

    public ItX6BnZf(Object obj, SocketAddress socketAddress, SocketAddress socketAddress2) {
        VVpVRy.eLbhX59K(obj, "message");
        if (socketAddress == null && socketAddress2 == null) {
            throw new NullPointerException("recipient and sender");
        }
        this.njNibPNp = obj;
        this.vo5p9AUA = socketAddress2;
        this.gmzPK = socketAddress;
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LNd998w retain(int i10) {
        ReferenceCountUtil.retain(this.njNibPNp, i10);
        return this;
    }

    @Override // p269io.netty.channel.LNd998w
    public SocketAddress eImdmIyv() {
        return this.vo5p9AUA;
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public LNd998w touch() {
        ReferenceCountUtil.touch(this.njNibPNp);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public LNd998w retain() {
        ReferenceCountUtil.retain(this.njNibPNp);
        return this;
    }

    @Override // p269io.netty.channel.LNd998w, Aa.SFMiYa
    public Object q1ORKN() {
        return this.njNibPNp;
    }

    @Override // p269io.netty.util.JmXmcSi
    public int refCnt() {
        Object obj = this.njNibPNp;
        if (obj instanceof JmXmcSi) {
            return ((JmXmcSi) obj).refCnt();
        }
        return 1;
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release() {
        return ReferenceCountUtil.release(this.njNibPNp);
    }

    public String toString() {
        if (this.vo5p9AUA == null) {
            return H8UuVVi.rjljd6i(this) + "(=> " + this.gmzPK + ", " + this.njNibPNp + ')';
        }
        return H8UuVVi.rjljd6i(this) + '(' + this.vo5p9AUA + " => " + this.gmzPK + ", " + this.njNibPNp + ')';
    }

    @Override // p269io.netty.channel.LNd998w
    public SocketAddress yiLiUsMh() {
        return this.gmzPK;
    }

    @Override // p269io.netty.util.JmXmcSi
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public LNd998w touch(Object obj) {
        ReferenceCountUtil.touch(this.njNibPNp, obj);
        return this;
    }

    @Override // p269io.netty.util.JmXmcSi
    public boolean release(int i10) {
        return ReferenceCountUtil.release(this.njNibPNp, i10);
    }

    public ItX6BnZf(Object obj, SocketAddress socketAddress) {
        this(obj, socketAddress, null);
    }
}
