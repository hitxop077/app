package p269io.netty.channel;

import java.net.SocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Jg4Z0Io9 extends Bv3FS implements JmXmcSi {
    @Override // p269io.netty.channel.JmXmcSi
    public void eszJ2B0a(VVpVRy vVpVRy, IMpOqqn iMpOqqn) {
        vVpVRy.deregister(iMpOqqn);
    }

    @Override // p269io.netty.channel.JmXmcSi
    public void ivfTYNl(VVpVRy vVpVRy, IMpOqqn iMpOqqn) {
        vVpVRy.disconnect(iMpOqqn);
    }

    @Override // p269io.netty.channel.JmXmcSi
    public void jAM6dcNA(VVpVRy vVpVRy) {
        vVpVRy.read();
    }

    @Override // p269io.netty.channel.JmXmcSi
    public void oZ7qYn(VVpVRy vVpVRy, SocketAddress socketAddress, IMpOqqn iMpOqqn) {
        vVpVRy.bind(socketAddress, iMpOqqn);
    }

    @Override // p269io.netty.channel.JmXmcSi
    public void rJCQt16(VVpVRy vVpVRy, SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn) {
        vVpVRy.connect(socketAddress, socketAddress2, iMpOqqn);
    }

    @Override // p269io.netty.channel.JmXmcSi
    public abstract void rjljd6i(VVpVRy vVpVRy, Object obj, IMpOqqn iMpOqqn);

    @Override // p269io.netty.channel.JmXmcSi
    public void rtsRj(VVpVRy vVpVRy, IMpOqqn iMpOqqn) {
        vVpVRy.close(iMpOqqn);
    }

    @Override // p269io.netty.channel.JmXmcSi
    public void zPJpxWz(VVpVRy vVpVRy) {
        vVpVRy.flush();
    }
}
