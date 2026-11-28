package p269io.netty.resolver.dns;

import Ea.H8UuVVi;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import net.one97.storefront.utils.SFConstants;
import p269io.netty.channel.QLaNltKD;
import p269io.netty.util.internal.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GU39Hcg implements U080F {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final N1vNRFSd eszJ2B0a = new MY3jR();
    public final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends AbstractList {
        public final List njNibPNp;

        public LNd998w(List list) {
            this.njNibPNp = list;
        }

        @Override // java.util.AbstractList, java.util.List
        /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
        public VI3TfJlk get(int i10) {
            return ((RFQ3AA8) this.njNibPNp.get(i10)).aXYSYCVY();
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            return obj instanceof LNd998w ? this.njNibPNp.equals(((LNd998w) obj).njNibPNp) : super.equals(obj);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return super.hashCode();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.njNibPNp.size();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends N1vNRFSd {
        public MY3jR() {
        }

        @Override // p269io.netty.resolver.dns.N1vNRFSd
        /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
        public boolean oZ7qYn(RFQ3AA8 rfq3aa8) {
            return rfq3aa8.osx7Pl0E() != null;
        }

        @Override // p269io.netty.resolver.dns.N1vNRFSd
        /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
        public boolean osx7Pl0E(RFQ3AA8 rfq3aa8, RFQ3AA8 rfq3aa9) {
            if (rfq3aa8.eszJ2B0a() != null) {
                return rfq3aa8.eszJ2B0a().equals(rfq3aa9.eszJ2B0a());
            }
            if (rfq3aa9.eszJ2B0a() != null) {
                return false;
            }
            return rfq3aa8.osx7Pl0E().equals(rfq3aa9.osx7Pl0E());
        }
    }

    public GU39Hcg(int i10, int i11, int i12) {
        int i13 = N1vNRFSd.zDWsfFRp;
        this.aXYSYCVY = Math.min(i13, VVpVRy.oZ7qYn(i10, "minTtl"));
        this.eLbhX59K = Math.min(i13, VVpVRy.oZ7qYn(i11, "maxTtl"));
        if (i10 <= i11) {
            this.zDWsfFRp = Math.min(i13, VVpVRy.oZ7qYn(i12, "negativeTtl"));
            return;
        }
        throw new IllegalArgumentException("minTtl: " + i10 + ", maxTtl: " + i11 + " (expected: 0 <= minTtl <= maxTtl)");
    }

    public static boolean dUI84(H8UuVVi[] h8UuVViArr) {
        return h8UuVViArr == null || h8UuVViArr.length == 0;
    }

    public static String ivfTYNl(String str) {
        if (p269io.netty.util.internal.H8UuVVi.zDWsfFRp(str, '.')) {
            return str;
        }
        return str + '.';
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.ObjectInputStream] */
    public static Throwable osx7Pl0E(Throwable th2) throws Throwable {
        ?? r10;
        ObjectInputStream objectInputStream;
        Class<UnknownHostException> cls = UnknownHostException.class;
        if (th2.getClass() == cls) {
            AAnYcst aAnYcst = new AAnYcst(th2.getMessage());
            aAnYcst.initCause(th2.getCause());
            aAnYcst.setStackTrace(th2.getStackTrace());
            return aAnYcst;
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream2.writeObject(th2);
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                    try {
                        Throwable th3 = (Throwable) objectInputStream.readObject();
                        try {
                            objectOutputStream2.close();
                        } catch (IOException unused) {
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException unused2) {
                        }
                        return th3;
                    } catch (IOException e10) {
                        e = e10;
                        throw new IllegalStateException(e);
                    } catch (ClassNotFoundException e11) {
                        e = e11;
                        throw new IllegalStateException(e);
                    } catch (Throwable th4) {
                        th = th4;
                        objectOutputStream = objectOutputStream2;
                        r10 = objectInputStream;
                        if (objectOutputStream != null) {
                            try {
                                objectOutputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (r10 == 0) {
                            throw th;
                        }
                        try {
                            r10.close();
                            throw th;
                        } catch (IOException unused4) {
                            throw th;
                        }
                    }
                } catch (IOException e12) {
                    e = e12;
                } catch (ClassNotFoundException e13) {
                    e = e13;
                } catch (Throwable th5) {
                    th = th5;
                    objectInputStream = null;
                }
            } catch (IOException e14) {
                e = e14;
            } catch (ClassNotFoundException e15) {
                e = e15;
            } catch (Throwable th6) {
                th = th6;
                r10 = 0;
            }
        } catch (Throwable th7) {
            th = th7;
            r10 = cls;
        }
    }

    @Override // p269io.netty.resolver.dns.U080F
    public VI3TfJlk aXYSYCVY(String str, H8UuVVi[] h8UuVViArr, InetAddress inetAddress, long j10, QLaNltKD qLaNltKD) {
        VVpVRy.eLbhX59K(str, "hostname");
        VVpVRy.eLbhX59K(inetAddress, "address");
        VVpVRy.eLbhX59K(qLaNltKD, SFConstants.LOOP);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(str, inetAddress);
        if (this.eLbhX59K != 0 && dUI84(h8UuVViArr)) {
            this.eszJ2B0a.zDWsfFRp(ivfTYNl(str), rfq3aa8, Math.max(this.aXYSYCVY, (int) Math.min(this.eLbhX59K, j10)), qLaNltKD);
        }
        return rfq3aa8;
    }

    @Override // p269io.netty.resolver.dns.U080F
    public void clear() {
        this.eszJ2B0a.ivfTYNl();
    }

    @Override // p269io.netty.resolver.dns.U080F
    public List eLbhX59K(String str, H8UuVVi[] h8UuVViArr) {
        VVpVRy.eLbhX59K(str, "hostname");
        if (!dUI84(h8UuVViArr)) {
            return Collections.EMPTY_LIST;
        }
        List listDUI84 = this.eszJ2B0a.dUI84(ivfTYNl(str));
        return (listDUI84 == null || listDUI84.isEmpty()) ? listDUI84 : new LNd998w(listDUI84);
    }

    @Override // p269io.netty.resolver.dns.U080F
    public VI3TfJlk eszJ2B0a(String str, H8UuVVi[] h8UuVViArr, Throwable th2, QLaNltKD qLaNltKD) {
        VVpVRy.eLbhX59K(str, "hostname");
        VVpVRy.eLbhX59K(th2, "cause");
        VVpVRy.eLbhX59K(qLaNltKD, SFConstants.LOOP);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(str, th2);
        if (this.zDWsfFRp != 0 && dUI84(h8UuVViArr)) {
            this.eszJ2B0a.zDWsfFRp(ivfTYNl(str), rfq3aa8, this.zDWsfFRp, qLaNltKD);
        }
        return rfq3aa8;
    }

    public String toString() {
        return "DefaultDnsCache(minTtl=" + this.aXYSYCVY + ", maxTtl=" + this.eLbhX59K + ", negativeTtl=" + this.zDWsfFRp + ", cached resolved hostname=" + this.eszJ2B0a.rjljd6i() + ')';
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements VI3TfJlk {
        public final InetAddress aXYSYCVY;
        public final Throwable eLbhX59K;
        public final String eszJ2B0a;
        public final int zDWsfFRp;

        public RFQ3AA8(String str, InetAddress inetAddress) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = inetAddress;
            this.eLbhX59K = null;
            this.zDWsfFRp = System.identityHashCode(this);
        }

        public VI3TfJlk aXYSYCVY() {
            return this.eLbhX59K == null ? this : new RFQ3AA8(this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof RFQ3AA8) && ((RFQ3AA8) obj).zDWsfFRp == this.zDWsfFRp;
        }

        @Override // p269io.netty.resolver.dns.VI3TfJlk
        public InetAddress eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return this.zDWsfFRp;
        }

        @Override // p269io.netty.resolver.dns.VI3TfJlk
        public Throwable osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String toString() {
            if (this.eLbhX59K == null) {
                return this.aXYSYCVY.toString();
            }
            return this.eszJ2B0a + '/' + this.eLbhX59K;
        }

        public RFQ3AA8(String str, Throwable th2) {
            this.eszJ2B0a = str;
            this.eLbhX59K = th2;
            this.aXYSYCVY = null;
            this.zDWsfFRp = System.identityHashCode(this);
        }

        public RFQ3AA8(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8.eszJ2B0a;
            Throwable th2 = rfq3aa8.eLbhX59K;
            if (th2 == null) {
                this.aXYSYCVY = rfq3aa8.aXYSYCVY;
                this.eLbhX59K = null;
            } else {
                this.aXYSYCVY = null;
                this.eLbhX59K = GU39Hcg.osx7Pl0E(th2);
            }
            this.zDWsfFRp = rfq3aa8.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends UnknownHostException {
        public AAnYcst(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            return this;
        }
    }
}
