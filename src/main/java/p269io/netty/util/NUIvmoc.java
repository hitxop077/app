package p269io.netty.util;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.jvm.internal.ByteCompanionObject;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.XR9Xco;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc {
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(NUIvmoc.class);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final InetAddress aXYSYCVY;
        public final NetworkInterface eszJ2B0a;

        public MY3jR(NetworkInterface networkInterface, InetAddress inetAddress) {
            this.eszJ2B0a = networkInterface;
            this.aXYSYCVY = inetAddress;
        }

        public NetworkInterface aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public InetAddress eszJ2B0a() {
            return this.aXYSYCVY;
        }
    }

    public static Inet6Address aXYSYCVY() {
        try {
            return (Inet6Address) InetAddress.getByAddress("localhost", new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1});
        } catch (Exception e10) {
            U080F.o2Yc6s8(e10);
            return null;
        }
    }

    public static MY3jR eLbhX59K(Collection collection, Inet4Address inet4Address, Inet6Address inet6Address) {
        NetworkInterface networkInterface;
        InetAddress inetAddress;
        InetAddress inetAddress2;
        InetAddress inetAddress3;
        ArrayList<NetworkInterface> arrayList = new ArrayList();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            NetworkInterface networkInterface2 = (NetworkInterface) it2.next();
            if (XR9Xco.aXYSYCVY(networkInterface2).hasMoreElements()) {
                arrayList.add(networkInterface2);
            }
        }
        Iterator it3 = arrayList.iterator();
        loop1: while (true) {
            if (!it3.hasNext()) {
                networkInterface = null;
                inetAddress = null;
                break;
            }
            networkInterface = (NetworkInterface) it3.next();
            Enumeration enumerationAXYSYCVY = XR9Xco.aXYSYCVY(networkInterface);
            while (enumerationAXYSYCVY.hasMoreElements()) {
                inetAddress = (InetAddress) enumerationAXYSYCVY.nextElement();
                if (inetAddress.isLoopbackAddress()) {
                    break loop1;
                }
            }
        }
        if (networkInterface == null) {
            try {
                for (NetworkInterface networkInterface3 : arrayList) {
                    if (networkInterface3.isLoopback()) {
                        Enumeration enumerationAXYSYCVY2 = XR9Xco.aXYSYCVY(networkInterface3);
                        if (enumerationAXYSYCVY2.hasMoreElements()) {
                            try {
                                inetAddress = (InetAddress) enumerationAXYSYCVY2.nextElement();
                                networkInterface = networkInterface3;
                                break;
                            } catch (SocketException e10) {
                                e = e10;
                                networkInterface = networkInterface3;
                                eszJ2B0a.warn("Failed to find the loopback interface", (Throwable) e);
                            }
                        }
                    }
                }
                if (networkInterface == null) {
                    eszJ2B0a.warn("Failed to find the loopback interface");
                }
            } catch (SocketException e11) {
                e = e11;
            }
        }
        if (networkInterface == null) {
            if (inetAddress == null) {
                try {
                    if (NetworkInterface.getByInetAddress(inet6Address) != null) {
                        eszJ2B0a.debug("Using hard-coded IPv6 localhost address: {}", inet6Address);
                        inetAddress2 = inet6Address;
                    } else {
                        inetAddress2 = inetAddress;
                    }
                    if (inetAddress2 == null) {
                        eszJ2B0a.debug("Using hard-coded IPv4 localhost address: {}", inet4Address);
                        inetAddress3 = inet4Address;
                    } else {
                        inetAddress3 = inetAddress2;
                    }
                } catch (Exception unused) {
                    if (inetAddress != null) {
                        inetAddress3 = inetAddress;
                    }
                    return new MY3jR(networkInterface, inetAddress3);
                } catch (Throwable th2) {
                    if (inetAddress == null) {
                        eszJ2B0a.debug("Using hard-coded IPv4 localhost address: {}", inet4Address);
                    }
                    throw th2;
                }
            }
            return new MY3jR(networkInterface, inetAddress3);
        }
        eszJ2B0a.debug("Loopback interface: {} ({}, {})", networkInterface.getName(), networkInterface.getDisplayName(), inetAddress.getHostAddress());
        inetAddress3 = inetAddress;
        return new MY3jR(networkInterface, inetAddress3);
    }

    public static Inet4Address eszJ2B0a() {
        try {
            return (Inet4Address) InetAddress.getByAddress("localhost", new byte[]{ByteCompanionObject.MAX_VALUE, 0, 0, 1});
        } catch (Exception e10) {
            U080F.o2Yc6s8(e10);
            return null;
        }
    }

    public static Collection zDWsfFRp() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                while (networkInterfaces.hasMoreElements()) {
                    arrayList.add(networkInterfaces.nextElement());
                }
            }
        } catch (NullPointerException e10) {
            if (!U080F.yiLiUsMh()) {
                throw e10;
            }
        } catch (SocketException e11) {
            eszJ2B0a.warn("Failed to retrieve the list of available network interfaces", (Throwable) e11);
        }
        return Collections.unmodifiableList(arrayList);
    }
}
