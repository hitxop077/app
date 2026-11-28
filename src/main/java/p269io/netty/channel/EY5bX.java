package p269io.netty.channel;

import Aa.U080F;
import Ac.RFQ3AA8;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.UByte;
import p269io.netty.util.internal.JQAVH;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.XbU7b;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class EY5bX implements U080F {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final byte[] MACHINE_ID;
    private static final int PROCESS_ID;
    private static final int PROCESS_ID_LEN = 4;
    private static final int RANDOM_LEN = 4;
    private static final int SEQUENCE_LEN = 4;
    private static final int TIMESTAMP_LEN = 8;
    private static final LNd998w logger = N1vNRFSd.aXYSYCVY(EY5bX.class);
    private static final AtomicInteger nextSequence = new AtomicInteger();
    private static final long serialVersionUID = 3884076183504074063L;
    private final byte[] data;
    private final int hashCode;
    private transient String longValue;
    private transient String shortValue;

    static {
        int i10;
        String strAXYSYCVY = LksRT6.aXYSYCVY("io.netty.processId");
        int iDefaultProcessId = -1;
        if (strAXYSYCVY != null) {
            try {
                i10 = Integer.parseInt(strAXYSYCVY);
            } catch (NumberFormatException unused) {
                i10 = -1;
            }
            if (i10 < 0) {
                logger.warn("-Dio.netty.processId: {} (malformed)", strAXYSYCVY);
            } else {
                LNd998w lNd998w = logger;
                if (lNd998w.isDebugEnabled()) {
                    lNd998w.debug("-Dio.netty.processId: {} (user-set)", Integer.valueOf(i10));
                }
                iDefaultProcessId = i10;
            }
        }
        if (iDefaultProcessId < 0) {
            iDefaultProcessId = defaultProcessId();
            LNd998w lNd998w2 = logger;
            if (lNd998w2.isDebugEnabled()) {
                lNd998w2.debug("-Dio.netty.processId: {} (auto-detected)", Integer.valueOf(iDefaultProcessId));
            }
        }
        PROCESS_ID = iDefaultProcessId;
        String strAXYSYCVY2 = LksRT6.aXYSYCVY("io.netty.machineId");
        byte[] bArrOsx7Pl0E = null;
        if (strAXYSYCVY2 != null) {
            try {
                bArrOsx7Pl0E = JQAVH.osx7Pl0E(strAXYSYCVY2);
            } catch (Exception e10) {
                logger.warn("-Dio.netty.machineId: {} (malformed)", strAXYSYCVY2, e10);
            }
            if (bArrOsx7Pl0E != null) {
                logger.debug("-Dio.netty.machineId: {} (user-set)", strAXYSYCVY2);
            }
        }
        if (bArrOsx7Pl0E == null) {
            bArrOsx7Pl0E = JQAVH.zDWsfFRp();
            LNd998w lNd998w3 = logger;
            if (lNd998w3.isDebugEnabled()) {
                lNd998w3.debug("-Dio.netty.machineId: {} (auto-detected)", JQAVH.ivfTYNl(bArrOsx7Pl0E));
            }
        }
        MACHINE_ID = bArrOsx7Pl0E;
    }

    public EY5bX(byte[] bArr, int i10, int i11, long j10, int i12) {
        byte[] bArr2 = new byte[bArr.length + 20];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        int length = bArr.length;
        writeInt(bArr2, length, i10);
        writeInt(bArr2, length + 4, i11);
        writeLong(bArr2, length + 8, j10);
        writeInt(bArr2, length + 16, i12);
        this.data = bArr2;
        this.hashCode = Arrays.hashCode(bArr2);
    }

    private int appendHexDumpField(StringBuilder sb2, int i10, int i11) {
        sb2.append(U080F.qLLw0g(this.data, i10, i11));
        sb2.append('-');
        return i10 + i11;
    }

    public static int defaultProcessId() {
        ClassLoader classLoaderNyeBEo = p269io.netty.util.internal.U080F.nyeBEo(EY5bX.class);
        int iProcessHandlePid = processHandlePid(classLoaderNyeBEo);
        return iProcessHandlePid != -1 ? iProcessHandlePid : jmxPid(classLoaderNyeBEo);
    }

    public static int jmxPid(ClassLoader classLoader) {
        String string;
        int i10;
        try {
            Class<?> cls = Class.forName("java.lang.management.ManagementFactory", true, classLoader);
            Class<?> cls2 = Class.forName("java.lang.management.RuntimeMXBean", true, classLoader);
            Class<?>[] clsArr = XbU7b.ivfTYNl;
            Method method = cls.getMethod("getRuntimeMXBean", clsArr);
            Object[] objArr = XbU7b.zDWsfFRp;
            string = (String) cls2.getMethod("getName", clsArr).invoke(method.invoke(null, objArr), objArr);
        } catch (Throwable th2) {
            logger.debug("Could not invoke ManagementFactory.getRuntimeMXBean().getName(); Android?", th2);
            try {
                string = Class.forName("android.os.Process", true, classLoader).getMethod("myPid", XbU7b.ivfTYNl).invoke(null, XbU7b.zDWsfFRp).toString();
            } catch (Throwable th3) {
                logger.debug("Could not invoke Process.myPid(); not Android?", th3);
                string = "";
            }
        }
        int iIndexOf = string.indexOf(64);
        if (iIndexOf >= 0) {
            string = string.substring(0, iIndexOf);
        }
        try {
            i10 = Integer.parseInt(string);
        } catch (NumberFormatException unused) {
            i10 = -1;
        }
        if (i10 >= 0) {
            return i10;
        }
        int iNextInt = p269io.netty.util.internal.U080F.pfHToxF().nextInt();
        logger.warn("Failed to find the current process ID from '{}'; using a random value: {}", string, Integer.valueOf(iNextInt));
        return iNextInt;
    }

    public static EY5bX newInstance() {
        return new EY5bX(MACHINE_ID, PROCESS_ID, nextSequence.getAndIncrement(), Long.reverse(System.nanoTime()) ^ System.currentTimeMillis(), p269io.netty.util.internal.U080F.pfHToxF().nextInt());
    }

    private String newLongValue() {
        StringBuilder sb2 = new StringBuilder((this.data.length * 2) + 5);
        appendHexDumpField(sb2, appendHexDumpField(sb2, appendHexDumpField(sb2, appendHexDumpField(sb2, appendHexDumpField(sb2, 0, this.data.length - 20), 4), 4), 8), 4);
        return sb2.substring(0, sb2.length() - 1);
    }

    public static int processHandlePid(ClassLoader classLoader) {
        if (p269io.netty.util.internal.U080F.gbFHS2() >= 9) {
            try {
                Class<?> cls = Class.forName("java.lang.ProcessHandle", true, classLoader);
                Long l10 = (Long) cls.getMethod(RFQ3AA8.GTM_KEY_PDP_PID_TXT, null).invoke(cls.getMethod("current", null).invoke(null, null), null);
                if (l10.longValue() <= 2147483647L && l10.longValue() >= -2147483648L) {
                    return l10.intValue();
                }
                throw new IllegalStateException("Current process ID exceeds int range: " + l10);
            } catch (Exception e10) {
                logger.debug("Could not invoke ProcessHandle.current().pid();", (Throwable) e10);
            }
        }
        return -1;
    }

    private static void writeInt(byte[] bArr, int i10, int i11) {
        if (p269io.netty.util.internal.U080F.htsFy()) {
            if (!p269io.netty.util.internal.U080F.nyeBEo) {
                i11 = Integer.reverseBytes(i11);
            }
            p269io.netty.util.internal.U080F.pv6OM(bArr, i10, i11);
        } else {
            bArr[i10] = (byte) (i11 >>> 24);
            bArr[i10 + 1] = (byte) (i11 >>> 16);
            bArr[i10 + 2] = (byte) (i11 >>> 8);
            bArr[i10 + 3] = (byte) i11;
        }
    }

    private static void writeLong(byte[] bArr, int i10, long j10) {
        if (p269io.netty.util.internal.U080F.htsFy()) {
            if (!p269io.netty.util.internal.U080F.nyeBEo) {
                j10 = Long.reverseBytes(j10);
            }
            p269io.netty.util.internal.U080F.nZaGFW(bArr, i10, j10);
            return;
        }
        bArr[i10] = (byte) (j10 >>> 56);
        bArr[i10 + 1] = (byte) (j10 >>> 48);
        bArr[i10 + 2] = (byte) (j10 >>> 40);
        bArr[i10 + 3] = (byte) (j10 >>> 32);
        bArr[i10 + 4] = (byte) (j10 >>> 24);
        bArr[i10 + 5] = (byte) (j10 >>> 16);
        bArr[i10 + 6] = (byte) (j10 >>> 8);
        bArr[i10 + 7] = (byte) j10;
    }

    @Override // p269io.netty.channel.U080F
    public String asLongText() {
        String str = this.longValue;
        if (str != null) {
            return str;
        }
        String strNewLongValue = newLongValue();
        this.longValue = strNewLongValue;
        return strNewLongValue;
    }

    @Override // p269io.netty.channel.U080F
    public String asShortText() {
        String str = this.shortValue;
        if (str != null) {
            return str;
        }
        byte[] bArr = this.data;
        String strQLLw0g = U080F.qLLw0g(bArr, bArr.length - 4, 4);
        this.shortValue = strQLLw0g;
        return strQLLw0g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EY5bX)) {
            return false;
        }
        EY5bX eY5bX = (EY5bX) obj;
        return this.hashCode == eY5bX.hashCode && Arrays.equals(this.data, eY5bX.data);
    }

    public int hashCode() {
        return this.hashCode;
    }

    public String toString() {
        return asShortText();
    }

    @Override // java.lang.Comparable
    public int compareTo(U080F u080f) {
        if (this == u080f) {
            return 0;
        }
        if (!(u080f instanceof EY5bX)) {
            return asLongText().compareTo(u080f.asLongText());
        }
        byte[] bArr = ((EY5bX) u080f).data;
        int length = this.data.length;
        int length2 = bArr.length;
        int iMin = Math.min(length, length2);
        for (int i10 = 0; i10 < iMin; i10++) {
            byte b10 = this.data[i10];
            byte b11 = bArr[i10];
            if (b10 != b11) {
                return (b10 & UByte.MAX_VALUE) - (b11 & UByte.MAX_VALUE);
            }
        }
        return length - length2;
    }
}
