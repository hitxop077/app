package p269io.netty.channel;

import java.net.SocketAddress;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface XR9Xco {
    HicDZW bind(SocketAddress socketAddress, IMpOqqn iMpOqqn);

    HicDZW close();

    HicDZW close(IMpOqqn iMpOqqn);

    HicDZW connect(SocketAddress socketAddress, IMpOqqn iMpOqqn);

    HicDZW connect(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn);

    HicDZW deregister(IMpOqqn iMpOqqn);

    HicDZW disconnect(IMpOqqn iMpOqqn);

    HicDZW newFailedFuture(Throwable th2);

    IMpOqqn newPromise();

    IMpOqqn voidPromise();

    HicDZW write(Object obj);

    HicDZW write(Object obj, IMpOqqn iMpOqqn);

    HicDZW writeAndFlush(Object obj, IMpOqqn iMpOqqn);
}
