package p767za;

import java.net.SocketAddress;
import p269io.netty.channel.AXWzg4r;
import p269io.netty.channel.GMtmhHQ;
import p269io.netty.channel.IMpOqqn;
import p269io.netty.channel.NUIvmoc;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.channel.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg extends p269io.netty.channel.MY3jR {
    public static final NUIvmoc vo5p9AUA = new NUIvmoc(false);
    public final XbU7b njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends p269io.netty.channel.MY3jR.AbstractC1436MY3jR {
        public AAnYcst() {
            super();
        }

        @Override // io.netty.channel.N1vNRFSd.MY3jR
        public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
            iMpOqqn.oZ7qYn((Throwable) new UnsupportedOperationException());
        }
    }

    public GU39Hcg() {
        super(null);
        this.njNibPNp = new GMtmhHQ(this);
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public XbU7b config() {
        return this.njNibPNp;
    }

    @Override // p269io.netty.channel.MY3jR
    public void doBeginRead() {
        throw new UnsupportedOperationException();
    }

    @Override // p269io.netty.channel.MY3jR
    public void doBind(SocketAddress socketAddress) {
        throw new UnsupportedOperationException();
    }

    @Override // p269io.netty.channel.MY3jR
    public void doClose() {
        throw new UnsupportedOperationException();
    }

    @Override // p269io.netty.channel.MY3jR
    public void doDisconnect() {
        throw new UnsupportedOperationException();
    }

    @Override // p269io.netty.channel.MY3jR
    public void doWrite(AXWzg4r aXWzg4r) {
        throw new UnsupportedOperationException();
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public boolean isActive() {
        return false;
    }

    @Override // p269io.netty.channel.MY3jR
    public boolean isCompatible(QLaNltKD qLaNltKD) {
        return false;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public boolean isOpen() {
        return false;
    }

    @Override // p269io.netty.channel.MY3jR
    public SocketAddress localAddress0() {
        return null;
    }

    @Override // p269io.netty.channel.N1vNRFSd
    public NUIvmoc metadata() {
        return vo5p9AUA;
    }

    @Override // p269io.netty.channel.MY3jR
    public p269io.netty.channel.MY3jR.AbstractC1436MY3jR newUnsafe() {
        return new AAnYcst();
    }

    @Override // p269io.netty.channel.MY3jR
    public SocketAddress remoteAddress0() {
        return null;
    }
}
