package p269io.netty.channel;

import java.net.SocketAddress;
import p269io.netty.util.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface N1vNRFSd extends W7Cnq5, XR9Xco, Comparable {

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        AXWzg4r aXYSYCVY();

        void bind(SocketAddress socketAddress, IMpOqqn iMpOqqn);

        void close(IMpOqqn iMpOqqn);

        void connect(SocketAddress socketAddress, SocketAddress socketAddress2, IMpOqqn iMpOqqn);

        void dUI84();

        void deregister(IMpOqqn iMpOqqn);

        void disconnect(IMpOqqn iMpOqqn);

        void eLbhX59K();

        ZQB7k.AAnYcst eszJ2B0a();

        void flush();

        SocketAddress localAddress();

        void osx7Pl0E(QLaNltKD qLaNltKD, IMpOqqn iMpOqqn);

        SocketAddress remoteAddress();

        IMpOqqn voidPromise();

        void write(Object obj, IMpOqqn iMpOqqn);
    }

    XbU7b config();

    QLaNltKD eventLoop();

    N1vNRFSd flush();

    U080F id();

    boolean isActive();

    boolean isOpen();

    boolean isRegistered();

    SocketAddress localAddress();

    NUIvmoc metadata();

    H8UuVVi pipeline();

    N1vNRFSd read();

    SocketAddress remoteAddress();

    MY3jR unsafe();
}
