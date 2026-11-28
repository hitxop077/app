package Ca;

import androidx.navigation.internal.BX.meAnPBps;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.channels.DatagramChannel;
import java.util.Enumeration;
import p269io.netty.channel.O5Z56VT6;
import p269io.netty.channel.socket.nio.NioDatagramChannel;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class XbU7b extends Ba.XbU7b {
    public static final Method bsO5Vo;
    public static final Object n84TFkA9;
    public static final Object oyaOvpOs;
    public static final Object rtsRj;
    public static final Method sMxPLer;
    public final DatagramChannel jAM6dcNA;

    public XbU7b(NioDatagramChannel nioDatagramChannel, DatagramChannel datagramChannel) {
        super(nioDatagramChannel, datagramChannel.socket());
        this.jAM6dcNA = datagramChannel;
    }

    @Override // Ba.XbU7b
    public Ba.LNd998w akPTh9t(NetworkInterface networkInterface) {
        qCP0O(oyaOvpOs, networkInterface);
        return this;
    }

    @Override // Ba.XbU7b
    public Ba.LNd998w bzHsCEa(boolean z10) {
        qCP0O(n84TFkA9, Boolean.valueOf(z10));
        return this;
    }

    public final Object cn2fu(Object obj) {
        Method method = bsO5Vo;
        if (method == null) {
            throw new UnsupportedOperationException();
        }
        try {
            return method.invoke(this.jAM6dcNA, obj);
        } catch (Exception e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    @Override // Ba.XbU7b, p269io.netty.channel.GMtmhHQ, p269io.netty.channel.XbU7b
    public boolean eLbhX59K(O5Z56VT6 o5z56vt6, Object obj) {
        U080F.gbFHS2();
        return super.eLbhX59K(o5z56vt6, obj);
    }

    @Override // Ba.XbU7b
    public InetAddress egsKh() {
        NetworkInterface networkInterfaceQLLw0g = qLLw0g();
        if (networkInterfaceQLLw0g == null) {
            return null;
        }
        Enumeration enumerationAXYSYCVY = XR9Xco.aXYSYCVY(networkInterfaceQLLw0g);
        if (enumerationAXYSYCVY.hasMoreElements()) {
            return (InetAddress) enumerationAXYSYCVY.nextElement();
        }
        return null;
    }

    @Override // Ba.XbU7b
    public int f4bPf() {
        return ((Integer) cn2fu(rtsRj)).intValue();
    }

    @Override // Ba.XbU7b
    public Ba.LNd998w gOqrBax(InetAddress inetAddress) {
        try {
            akPTh9t(NetworkInterface.getByInetAddress(inetAddress));
            return this;
        } catch (SocketException e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    @Override // Ba.XbU7b
    public Ba.LNd998w pXVfQS(int i10) {
        qCP0O(rtsRj, Integer.valueOf(i10));
        return this;
    }

    public final void qCP0O(Object obj, Object obj2) {
        Method method = sMxPLer;
        if (method == null) {
            throw new UnsupportedOperationException();
        }
        try {
            method.invoke(this.jAM6dcNA, obj, obj2);
        } catch (Exception e10) {
            throw new p269io.netty.channel.W7Cnq5(e10);
        }
    }

    @Override // Ba.XbU7b, Ba.LNd998w
    public NetworkInterface qLLw0g() {
        return (NetworkInterface) cn2fu(oyaOvpOs);
    }

    @Override // p269io.netty.channel.GMtmhHQ
    /* JADX INFO: renamed from: rrOpSI, reason: merged with bridge method [inline-methods] */
    public Ba.LNd998w n84TFkA9(boolean z10) {
        super.n84TFkA9(z10);
        return this;
    }

    @Override // p269io.netty.channel.GMtmhHQ
    public void uYRSwDm() {
        ((NioDatagramChannel) this.eszJ2B0a).clearReadPending0();
    }

    @Override // Ba.XbU7b
    public boolean ydGaB1bU() {
        return ((Boolean) cn2fu(n84TFkA9)).booleanValue();
    }

    @Override // Ba.XbU7b, p269io.netty.channel.GMtmhHQ, p269io.netty.channel.XbU7b
    public Object zDWsfFRp(O5Z56VT6 o5z56vt6) {
        U080F.gbFHS2();
        return super.zDWsfFRp(o5z56vt6);
    }

    static {
        Class<?> cls;
        Class<?> cls2;
        Object obj;
        Object obj2;
        Class<?> cls3;
        Method declaredMethod;
        Method method;
        ClassLoader classLoaderNyeBEo = U080F.nyeBEo(DatagramChannel.class);
        Object obj3 = null;
        try {
            cls = Class.forName("java.net.SocketOption", true, classLoaderNyeBEo);
        } catch (Exception unused) {
            cls = null;
        }
        try {
            cls2 = Class.forName("java.net.StandardSocketOptions", true, classLoaderNyeBEo);
        } catch (Exception unused2) {
            cls2 = null;
        }
        if (cls != null) {
            try {
                Object obj4 = cls2.getDeclaredField("IP_MULTICAST_TTL").get(null);
                try {
                    obj = cls2.getDeclaredField("IP_MULTICAST_IF").get(null);
                    try {
                        obj2 = cls2.getDeclaredField("IP_MULTICAST_LOOP").get(null);
                        try {
                            cls3 = Class.forName("java.nio.channels.NetworkChannel", true, classLoaderNyeBEo);
                        } catch (Throwable unused3) {
                            cls3 = null;
                        }
                        if (cls3 == null) {
                            method = null;
                            declaredMethod = null;
                        } else {
                            try {
                                Method declaredMethod2 = cls3.getDeclaredMethod("getOption", cls);
                                try {
                                    declaredMethod = cls3.getDeclaredMethod("setOption", cls, Object.class);
                                    method = declaredMethod2;
                                } catch (Exception e10) {
                                    throw new Error("cannot locate the setOption() method", e10);
                                }
                            } catch (Exception e11) {
                                throw new Error(meAnPBps.szxIBJbNv, e11);
                            }
                        }
                        obj3 = obj4;
                    } catch (Exception e12) {
                        throw new Error("cannot locate the IP_MULTICAST_LOOP field", e12);
                    }
                } catch (Exception e13) {
                    throw new Error("cannot locate the IP_MULTICAST_IF field", e13);
                }
            } catch (Exception e14) {
                throw new Error("cannot locate the IP_MULTICAST_TTL field", e14);
            }
        } else {
            method = null;
            declaredMethod = null;
            obj2 = null;
            obj = null;
        }
        rtsRj = obj3;
        oyaOvpOs = obj;
        n84TFkA9 = obj2;
        bsO5Vo = method;
        sMxPLer = declaredMethod;
    }
}
