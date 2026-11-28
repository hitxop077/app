package p269io.netty.util.internal;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.channels.DatagramChannel;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Collections;
import java.util.Enumeration;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XR9Xco {
    public static final Enumeration eszJ2B0a = Collections.enumeration(Collections.EMPTY_LIST);

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements PrivilegedAction {
        public final /* synthetic */ NetworkInterface eszJ2B0a;

        public AAnYcst(NetworkInterface networkInterface) {
            this.eszJ2B0a = networkInterface;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Enumeration run() {
            return this.eszJ2B0a.getInetAddresses();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements PrivilegedExceptionAction {
        public final /* synthetic */ SocketAddress aXYSYCVY;
        public final /* synthetic */ DatagramChannel eszJ2B0a;

        public LNd998w(DatagramChannel datagramChannel, SocketAddress socketAddress) {
            this.eszJ2B0a = datagramChannel;
            this.aXYSYCVY = socketAddress;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void run() throws IOException {
            this.eszJ2B0a.bind(this.aXYSYCVY);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements PrivilegedAction {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ String eszJ2B0a;

        public MY3jR(String str, int i10) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public InetSocketAddress run() {
            return new InetSocketAddress(this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd implements PrivilegedExceptionAction {
        public final /* synthetic */ String eszJ2B0a;

        public N1vNRFSd(String str) {
            this.eszJ2B0a = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public InetAddress run() {
            return InetAddress.getByName(this.eszJ2B0a);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements PrivilegedExceptionAction {
        public final /* synthetic */ NetworkInterface eszJ2B0a;

        public RFQ3AA8(NetworkInterface networkInterface) {
            this.eszJ2B0a = networkInterface;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public byte[] run() {
            return this.eszJ2B0a.getHardwareAddress();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class XbU7b implements PrivilegedExceptionAction {
        public final /* synthetic */ String eszJ2B0a;

        public XbU7b(String str) {
            this.eszJ2B0a = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public InetAddress[] run() {
            return InetAddress.getAllByName(this.eszJ2B0a);
        }
    }

    public static Enumeration aXYSYCVY(NetworkInterface networkInterface) {
        Enumeration enumeration = (Enumeration) AccessController.doPrivileged(new AAnYcst(networkInterface));
        return enumeration == null ? ivfTYNl() : enumeration;
    }

    public static InetSocketAddress dUI84(String str, int i10) {
        return (InetSocketAddress) AccessController.doPrivileged(new MY3jR(str, i10));
    }

    public static InetAddress[] eLbhX59K(String str) throws UnknownHostException {
        try {
            return (InetAddress[]) AccessController.doPrivileged(new XbU7b(str));
        } catch (PrivilegedActionException e10) {
            throw ((UnknownHostException) e10.getCause());
        }
    }

    public static InetAddress eszJ2B0a(String str) throws UnknownHostException {
        try {
            return (InetAddress) AccessController.doPrivileged(new N1vNRFSd(str));
        } catch (PrivilegedActionException e10) {
            throw ((UnknownHostException) e10.getCause());
        }
    }

    public static Enumeration ivfTYNl() {
        return eszJ2B0a;
    }

    public static byte[] osx7Pl0E(NetworkInterface networkInterface) throws SocketException {
        try {
            return (byte[]) AccessController.doPrivileged(new RFQ3AA8(networkInterface));
        } catch (PrivilegedActionException e10) {
            throw ((SocketException) e10.getCause());
        }
    }

    public static void zDWsfFRp(DatagramChannel datagramChannel, SocketAddress socketAddress) throws IOException {
        try {
            AccessController.doPrivileged(new LNd998w(datagramChannel, socketAddress));
        } catch (PrivilegedActionException e10) {
            throw ((IOException) e10.getCause());
        }
    }
}
