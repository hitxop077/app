package p269io.netty.util.internal;

import Ja.JmXmcSi;
import Ja.XR9Xco;
import Ka.JQAVH;
import Ka.NUIvmoc;
import Ka.VI3TfJlk;
import com.paytm.network.CellularNetworkHelper;
import com.paytm.network.utils.RedirectTrail;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.UByte;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p269io.netty.util.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class U080F {
    public static Pattern aXYSYCVY;
    public static final AtomicLong bsO5Vo;
    public static final W7Cnq5 c1pvtY;
    public static final boolean dUI84;
    public static final p269io.netty.util.internal.AAnYcst eImdmIyv;
    public static final boolean eLbhX59K;
    public static final String[] eTQUrp;
    public static final p269io.netty.util.internal.logging.LNd998w eszJ2B0a;
    public static final Throwable ivfTYNl;
    public static final boolean jAM6dcNA;
    public static final int mK94T;
    public static final boolean mTWLV;
    public static final boolean n84TFkA9;
    public static final boolean nyeBEo;
    public static final long oZ7qYn;
    public static final boolean osx7Pl0E;
    public static final int oyaOvpOs;
    public static final String q1ORKN;
    public static final int qLLw0g;
    public static final boolean rJCQt16;
    public static final long rjljd6i;
    public static final boolean rtsRj;
    public static final long sMxPLer;
    public static final String uTIfLNK0;
    public static final String[] uYRSwDm;
    public static final p269io.netty.util.internal.AAnYcst wtGiK9b;
    public static final Set yxejkub;
    public static final boolean zDWsfFRp;
    public static final File zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements W7Cnq5 {
        @Override // io.netty.util.internal.U080F.W7Cnq5
        public Random current() {
            return ThreadLocalRandom.current();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w implements PrivilegedAction {
        public final /* synthetic */ Set aXYSYCVY;
        public final /* synthetic */ Set eLbhX59K;
        public final /* synthetic */ File eszJ2B0a;
        public final /* synthetic */ String zDWsfFRp;

        public LNd998w(File file, Set set, Set set2, String str) {
            this.eszJ2B0a = file;
            this.aXYSYCVY = set;
            this.eLbhX59K = set2;
            this.zDWsfFRp = str;
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Boolean run() throws Throwable {
            Throwable th2;
            BufferedReader bufferedReader;
            SecurityException e10;
            IOException e11;
            try {
                if (this.eszJ2B0a.exists()) {
                    BufferedReader bufferedReader2 = null;
                    try {
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(new p269io.netty.util.internal.MY3jR(new FileInputStream(this.eszJ2B0a)), HicDZW.zDWsfFRp));
                            while (true) {
                                try {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    }
                                    if (line.startsWith("ID=")) {
                                        U080F.zDWsfFRp(this.aXYSYCVY, this.eLbhX59K, U080F.pIeOLUO0(line.substring(3)));
                                    } else if (line.startsWith("ID_LIKE=")) {
                                        U080F.zDWsfFRp(this.aXYSYCVY, this.eLbhX59K, U080F.pIeOLUO0(line.substring(8)).split("[ ]+"));
                                    }
                                } catch (IOException e12) {
                                    e11 = e12;
                                    U080F.eszJ2B0a.debug("Error while reading content of {}", this.zDWsfFRp, e11);
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    return Boolean.TRUE;
                                } catch (SecurityException e13) {
                                    e10 = e13;
                                    U080F.eszJ2B0a.debug("Unable to read {}", this.zDWsfFRp, e10);
                                    if (bufferedReader != null) {
                                        bufferedReader.close();
                                    }
                                    return Boolean.TRUE;
                                }
                            }
                        } catch (IOException e14) {
                            bufferedReader = null;
                            e11 = e14;
                        } catch (SecurityException e15) {
                            bufferedReader = null;
                            e10 = e15;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (0 != 0) {
                                try {
                                    bufferedReader2.close();
                                } catch (IOException unused2) {
                                }
                            }
                            throw th2;
                        }
                        bufferedReader.close();
                        return Boolean.TRUE;
                    } catch (Throwable th4) {
                        th2 = th4;
                        if (0 != 0) {
                            bufferedReader2.close();
                        }
                        throw th2;
                    }
                }
            } catch (SecurityException e16) {
                U080F.eszJ2B0a.debug("Unable to check if {} exists", this.zDWsfFRp, e16);
            }
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends AtomicLong implements HicDZW {
        private static final long serialVersionUID = 4074772784610639305L;

        private N1vNRFSd() {
        }

        @Override // p269io.netty.util.internal.HicDZW
        public void add(long j10) {
            addAndGet(j10);
        }

        public void decrement() {
            decrementAndGet();
        }

        @Override // p269io.netty.util.internal.HicDZW
        public void increment() {
            incrementAndGet();
        }

        @Override // p269io.netty.util.internal.HicDZW
        public long value() {
            return get();
        }

        public /* synthetic */ N1vNRFSd(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements W7Cnq5 {
        @Override // io.netty.util.internal.U080F.W7Cnq5
        public Random current() {
            return IMpOqqn.current();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface W7Cnq5 {
        Random current();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b {
        public static final boolean eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR implements PrivilegedAction {
            @Override // java.security.PrivilegedAction
            public Object run() {
                return Na.RFQ3AA8.eLbhX59K;
            }
        }

        static {
            if ((U080F.sVizei() ? AccessController.doPrivileged(new MY3jR()) : null) == null) {
                U080F.eszJ2B0a.debug("org.jctools-core.MpscChunkedArrayQueue: unavailable");
                eszJ2B0a = false;
            } else {
                U080F.eszJ2B0a.debug("org.jctools-core.MpscChunkedArrayQueue: available");
                eszJ2B0a = true;
            }
        }

        public static Queue aXYSYCVY() {
            return eszJ2B0a ? new XR9Xco(RedirectTrail.MAX_SERIALIZED_LEN) : new NUIvmoc(RedirectTrail.MAX_SERIALIZED_LEN);
        }

        public static Queue eLbhX59K(int i10) {
            return eszJ2B0a(RedirectTrail.MAX_SERIALIZED_LEN, Math.max(Math.min(i10, 1073741824), EmiUtil.EMI_PLAN_REQUEST_CODE));
        }

        public static Queue eszJ2B0a(int i10, int i11) {
            return eszJ2B0a ? new JmXmcSi(i10, i11) : new VI3TfJlk(i10, i11);
        }
    }

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(U080F.class);
        eszJ2B0a = lNd998wAXYSYCVY;
        zDWsfFRp = !yiLiUsMh();
        ivfTYNl = rD35B();
        long jSMxPLer = sMxPLer();
        oZ7qYn = jSMxPLer;
        rjljd6i = uTIfLNK0();
        zPJpxWz = bJd1xA();
        qLLw0g = q1ORKN();
        q1ORKN = asrpyB(LksRT6.eLbhX59K("os.arch", ""));
        uTIfLNK0 = k1RnCK1W(LksRT6.eLbhX59K("os.name", ""));
        String[] strArr = {"fedora", "suse", "arch"};
        uYRSwDm = strArr;
        mTWLV = baBvqf();
        rJCQt16 = oqgjooY();
        jAM6dcNA = wZvYQ();
        rtsRj = jNLC3lHE();
        oyaOvpOs = dUI84();
        eTQUrp = new String[]{"/etc/os-release", "/usr/lib/os-release"};
        nyeBEo = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
        MY3jR mY3jR = new MY3jR();
        wtGiK9b = mY3jR;
        if (gbFHS2() >= 7) {
            c1pvtY = new AAnYcst();
        } else {
            c1pvtY = new RFQ3AA8();
        }
        long jOsx7Pl0E = LksRT6.osx7Pl0E("io.netty.maxDirectMemory", -1L);
        if (jOsx7Pl0E != 0 && sVizei() && VI3TfJlk.egsKh()) {
            n84TFkA9 = true;
            if (jOsx7Pl0E < 0) {
                if (jSMxPLer <= 0) {
                    bsO5Vo = null;
                } else {
                    bsO5Vo = new AtomicLong();
                }
                jOsx7Pl0E = jSMxPLer;
            } else {
                bsO5Vo = new AtomicLong();
            }
        } else {
            n84TFkA9 = false;
            bsO5Vo = null;
        }
        lNd998wAXYSYCVY.debug("-Dio.netty.maxDirectMemory: {} bytes", Long.valueOf(jOsx7Pl0E));
        if (jOsx7Pl0E >= 1) {
            jSMxPLer = jOsx7Pl0E;
        }
        sMxPLer = jSMxPLer;
        int iIvfTYNl = LksRT6.ivfTYNl("io.netty.uninitializedArrayAllocationThreshold", RedirectTrail.MAX_SERIALIZED_LEN);
        if (gbFHS2() < 9 || !VI3TfJlk.z3luKc()) {
            iIvfTYNl = -1;
        }
        mK94T = iIvfTYNl;
        lNd998wAXYSYCVY.debug("-Dio.netty.uninitializedArrayAllocationThreshold: {}", Integer.valueOf(iIvfTYNl));
        eLbhX59K = qCP0O();
        if (yiLiUsMh()) {
            eImdmIyv = mY3jR;
        } else if (gbFHS2() >= 9) {
            eImdmIyv = p269io.netty.util.internal.LNd998w.zDWsfFRp() ? new p269io.netty.util.internal.LNd998w() : mY3jR;
        } else {
            eImdmIyv = p269io.netty.util.internal.RFQ3AA8.ivfTYNl() ? new p269io.netty.util.internal.RFQ3AA8() : mY3jR;
        }
        boolean zZDWsfFRp = LksRT6.zDWsfFRp("io.netty.noPreferDirect", false);
        dUI84 = zZDWsfFRp;
        p269io.netty.util.internal.AAnYcst aAnYcst = eImdmIyv;
        osx7Pl0E = (aAnYcst == mY3jR || zZDWsfFRp) ? false : true;
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            lNd998wAXYSYCVY.debug("-Dio.netty.noPreferDirect: {}", Boolean.valueOf(zZDWsfFRp));
        }
        if (aAnYcst == mY3jR && !VI3TfJlk.sVizei()) {
            lNd998wAXYSYCVY.info("Your platform does not provide complete low-level API for accessing direct buffers reliably. Unless explicitly requested, heap buffer will always be preferred to avoid potential system instability.");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(strArr)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (!osx7Pl0E(setUnmodifiableSet, linkedHashSet)) {
            ivfTYNl(setUnmodifiableSet, linkedHashSet);
        }
        yxejkub = Collections.unmodifiableSet(linkedHashSet);
    }

    public static void aB0u11(byte[] bArr, int i10, byte b10) {
        VI3TfJlk.htsFy(bArr, i10, b10);
    }

    public static boolean aNB31q() {
        return sVizei() || VI3TfJlk.fk0tr();
    }

    public static Queue ajI4U(int i10) {
        return sVizei() ? new Ja.U080F(i10) : new JQAVH(i10);
    }

    public static boolean akPTh9t() {
        return rJCQt16;
    }

    public static String asrpyB(String str) {
        String strAx4dV = ax4dV(str);
        if (strAx4dV.matches("^(x8664|amd64|ia32e|em64t|x64)$")) {
            return "x86_64";
        }
        if (strAx4dV.matches("^(x8632|x86|i[3-6]86|ia32|x32)$")) {
            return "x86_32";
        }
        if (strAx4dV.matches("^(ia64|itanium64)$")) {
            return "itanium_64";
        }
        if (strAx4dV.matches("^(sparc|sparc32)$")) {
            return "sparc_32";
        }
        if (strAx4dV.matches("^(sparcv9|sparc64)$")) {
            return "sparc_64";
        }
        if (strAx4dV.matches("^(arm|arm32)$")) {
            return "arm_32";
        }
        if ("aarch64".equals(strAx4dV)) {
            return "aarch_64";
        }
        if ("riscv64".equals(strAx4dV)) {
            return "riscv64";
        }
        if (strAx4dV.matches("^(ppc|ppc32)$")) {
            return "ppc_32";
        }
        if ("ppc64".equals(strAx4dV)) {
            return "ppc_64";
        }
        if ("ppc64le".equals(strAx4dV)) {
            return "ppcle_64";
        }
        if ("s390".equals(strAx4dV)) {
            return "s390_32";
        }
        if ("s390x".equals(strAx4dV)) {
            return "s390_64";
        }
        return "loongarch64".equals(strAx4dV) ? "loongarch_64" : SDKConstants.UNKNOWN;
    }

    public static String ax4dV(String str) {
        return str.toLowerCase(Locale.US).replaceAll("[^a-z0-9]+", "");
    }

    public static File bJd1xA() {
        try {
            File fileOZuW0 = oZuW0(LksRT6.aXYSYCVY("io.netty.tmpdir"));
            if (fileOZuW0 != null) {
                eszJ2B0a.debug("-Dio.netty.tmpdir: {}", fileOZuW0);
                return fileOZuW0;
            }
            File fileOZuW1 = oZuW0(LksRT6.aXYSYCVY("java.io.tmpdir"));
            if (fileOZuW1 != null) {
                eszJ2B0a.debug("-Dio.netty.tmpdir: {} (java.io.tmpdir)", fileOZuW1);
                return fileOZuW1;
            }
            if (pXVfQS()) {
                File fileOZuW2 = oZuW0(System.getenv("TEMP"));
                if (fileOZuW2 != null) {
                    eszJ2B0a.debug("-Dio.netty.tmpdir: {} (%TEMP%)", fileOZuW2);
                    return fileOZuW2;
                }
                String str = System.getenv("USERPROFILE");
                if (str != null) {
                    File fileOZuW3 = oZuW0(str + "\\AppData\\Local\\Temp");
                    if (fileOZuW3 != null) {
                        eszJ2B0a.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\AppData\\Local\\Temp)", fileOZuW3);
                        return fileOZuW3;
                    }
                    File fileOZuW4 = oZuW0(str + "\\Local Settings\\Temp");
                    if (fileOZuW4 != null) {
                        eszJ2B0a.debug("-Dio.netty.tmpdir: {} (%USERPROFILE%\\Local Settings\\Temp)", fileOZuW4);
                        return fileOZuW4;
                    }
                }
            } else {
                File fileOZuW5 = oZuW0(System.getenv("TMPDIR"));
                if (fileOZuW5 != null) {
                    eszJ2B0a.debug("-Dio.netty.tmpdir: {} ($TMPDIR)", fileOZuW5);
                    return fileOZuW5;
                }
            }
            File file = pXVfQS() ? new File("C:\\Windows\\Temp") : new File("/tmp");
            eszJ2B0a.warn("Failed to get the temporary directory; falling back to: {}", file);
            return file;
        } catch (Throwable unused) {
        }
    }

    public static boolean baBvqf() {
        boolean zEquals = "windows".equals(uTIfLNK0);
        if (zEquals) {
            eszJ2B0a.debug("Platform: Windows");
        }
        return zEquals;
    }

    public static boolean bsO5Vo(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        int i13 = i12 + i10;
        while (i10 < i13) {
            if (bArr[i10] != bArr2[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static boolean bzHsCEa() {
        return rtsRj;
    }

    public static void c1pvtY(ByteBuffer byteBuffer) {
        eImdmIyv.eszJ2B0a(byteBuffer);
    }

    public static long cNOKsX(Field field) {
        return VI3TfJlk.akPTh9t(field);
    }

    public static long ceTXybVl(byte[] bArr, int i10) {
        long j10;
        long j11;
        if (nyeBEo) {
            j10 = ((((long) bArr[i10 + 6]) & 255) << 8) | ((((long) bArr[i10 + 1]) & 255) << 48) | (((long) bArr[i10]) << 56) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16);
            j11 = ((long) bArr[i10 + 7]) & 255;
        } else {
            j10 = ((((long) bArr[i10 + 1]) & 255) << 8) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
            j11 = ((long) bArr[i10 + 7]) << 56;
        }
        return j11 | j10;
    }

    public static boolean cn2fu() {
        return eLbhX59K;
    }

    public static Pattern d3penA() {
        Pattern pattern = aXYSYCVY;
        if (pattern != null) {
            return pattern;
        }
        Pattern patternCompile = Pattern.compile("\\s*-XX:MaxDirectMemorySize\\s*=\\s*([0-9]+)\\s*([kKmMgG]?)\\s*$");
        aXYSYCVY = patternCompile;
        return patternCompile;
    }

    public static int dUI84() {
        if (sVizei()) {
            return VI3TfJlk.eszJ2B0a();
        }
        return -1;
    }

    public static boolean dhljW(Thread thread) {
        return VI3TfJlk.hOK23P5(thread);
    }

    public static ConcurrentMap e13FQ6() {
        return new ConcurrentHashMap();
    }

    public static void eImdmIyv(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        VI3TfJlk.yxejkub(VI3TfJlk.qLLw0g(byteBuffer));
        jAM6dcNA(iCapacity);
    }

    public static byte eTQUrp(byte[] bArr, int i10) {
        return sVizei() ? VI3TfJlk.jAM6dcNA(bArr, i10) : bArr[i10];
    }

    public static long egsKh(byte[] bArr, int i10) {
        return sVizei() ? VI3TfJlk.mK94T(bArr, i10) : bArr[i10];
    }

    public static short f4bPf(long j10) {
        return VI3TfJlk.nyeBEo(j10);
    }

    public static boolean fIz14cTt() {
        return VI3TfJlk.egsKh();
    }

    public static int fk0tr(byte[] bArr, int i10) {
        int i11;
        int i12;
        if (nyeBEo) {
            i11 = (bArr[i10] << 24) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
            i12 = bArr[i10 + 3] & UByte.MAX_VALUE;
        } else {
            i11 = (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
            i12 = bArr[i10 + 3] << 24;
        }
        return i12 | i11;
    }

    public static int gA0EO(byte[] bArr, int i10) {
        return sVizei() ? VI3TfJlk.bsO5Vo(bArr, i10) : bArr[i10];
    }

    public static void gGesuy64(byte[] bArr, int i10, short s10) {
        VI3TfJlk.gbFHS2(bArr, i10, s10);
    }

    public static boolean gOqrBax() {
        return dUI84;
    }

    public static int gbFHS2() {
        return VI3TfJlk.gOqrBax();
    }

    public static void hOK23P5(int i10) {
        AtomicLong atomicLong = bsO5Vo;
        if (atomicLong != null) {
            long j10 = i10;
            long jAddAndGet = atomicLong.addAndGet(j10);
            long j11 = sMxPLer;
            if (jAddAndGet <= j11) {
                return;
            }
            atomicLong.addAndGet(-i10);
            throw new SFMiYa("failed to allocate " + i10 + " byte(s) of direct memory (used: " + (jAddAndGet - j10) + ", max: " + j11 + ')');
        }
    }

    public static boolean htsFy() {
        return VI3TfJlk.rrOpSI();
    }

    public static HicDZW iQPti() {
        return gbFHS2() >= 8 ? new GU39Hcg() : new N1vNRFSd(null);
    }

    public static void ivfTYNl(Set set, Set set2) {
        for (String str : eTQUrp) {
            if (((Boolean) AccessController.doPrivileged(new LNd998w(new File(str), set, set2, str))).booleanValue()) {
                return;
            }
        }
    }

    public static void jAM6dcNA(int i10) {
        AtomicLong atomicLong = bsO5Vo;
        if (atomicLong != null) {
            atomicLong.addAndGet(-i10);
        }
    }

    public static boolean jNLC3lHE() {
        return LksRT6.eLbhX59K("java.vm.name", "").toUpperCase(Locale.US).equals("IKVM.NET");
    }

    public static int jdF33N(Object obj, long j10) {
        return VI3TfJlk.n84TFkA9(obj, j10);
    }

    public static ByteBuffer jwHWK(ByteBuffer byteBuffer, int i10) throws Throwable {
        int iCapacity = i10 - byteBuffer.capacity();
        hOK23P5(iCapacity);
        try {
            return VI3TfJlk.supclA(byteBuffer, i10);
        } catch (Throwable th2) {
            jAM6dcNA(iCapacity);
            o2Yc6s8(th2);
            return null;
        }
    }

    public static String k1RnCK1W(String str) {
        String strAx4dV = ax4dV(str);
        if (strAx4dV.startsWith("aix")) {
            return "aix";
        }
        if (strAx4dV.startsWith("hpux")) {
            return "hpux";
        }
        if (strAx4dV.startsWith("os400") && (strAx4dV.length() <= 5 || !Character.isDigit(strAx4dV.charAt(5)))) {
            return "os400";
        }
        if (strAx4dV.startsWith("linux")) {
            return "linux";
        }
        String str2 = "osx";
        if (!strAx4dV.startsWith("macosx") && !strAx4dV.startsWith("osx") && !strAx4dV.startsWith("darwin")) {
            if (strAx4dV.startsWith("freebsd")) {
                return "freebsd";
            }
            if (strAx4dV.startsWith("openbsd")) {
                return "openbsd";
            }
            if (strAx4dV.startsWith("netbsd")) {
                return "netbsd";
            }
            str2 = "sunos";
            if (!strAx4dV.startsWith("solaris") && !strAx4dV.startsWith("sunos")) {
                return strAx4dV.startsWith("windows") ? "windows" : SDKConstants.UNKNOWN;
            }
        }
        return str2;
    }

    public static boolean kOOHmYh() {
        return jAM6dcNA;
    }

    public static int m7KrVcu(byte[] bArr, int i10, int i11) {
        return (sVizei() && VI3TfJlk.e13FQ6() && !nyeBEo) ? VI3TfJlk.d3penA(bArr, i10, i11) : rrOpSI(bArr, i10, i11);
    }

    public static byte mK94T(long j10) {
        return VI3TfJlk.rJCQt16(j10);
    }

    public static void mTWLV(byte[] bArr, int i10, long j10, long j11) {
        VI3TfJlk.oZ7qYn(bArr, rjljd6i + ((long) i10), null, j10, j11);
    }

    public static short myMyVU(byte[] bArr, int i10) {
        return sVizei() ? VI3TfJlk.wtGiK9b(bArr, i10) : bArr[i10];
    }

    public static boolean n84TFkA9(byte[] bArr, int i10, byte[] bArr2, int i11, int i12) {
        if (gbFHS2() <= 8 || (i11 | i10 | (bArr.length - i12) | (bArr2.length - i12)) != 0) {
            return (sVizei() && VI3TfJlk.e13FQ6()) ? VI3TfJlk.q1ORKN(bArr, i10, bArr2, i11, i12) : bsO5Vo(bArr, i10, bArr2, i11, i12);
        }
        return Arrays.equals(bArr, bArr2);
    }

    public static void nZaGFW(byte[] bArr, int i10, long j10) {
        VI3TfJlk.baBvqf(bArr, i10, j10);
    }

    public static ClassLoader nyeBEo(Class cls) {
        return VI3TfJlk.rtsRj(cls);
    }

    public static void o2Yc6s8(Throwable th2) throws Throwable {
        if (sVizei()) {
            VI3TfJlk.qCP0O(th2);
        } else {
            cSo0B(th2);
        }
    }

    public static boolean oFBLnx7(byte[] bArr, int i10, int i11) {
        int i12 = i11 + i10;
        while (i10 < i12) {
            if (bArr[i10] != 0) {
                return false;
            }
            i10++;
        }
        return true;
    }

    public static void oG3PNj(long j10, short s10) {
        VI3TfJlk.oFBLnx7(j10, s10);
    }

    public static long oZ7qYn(long j10, int i10) {
        return Na.MY3jR.eszJ2B0a(j10, i10);
    }

    public static File oZuW0(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        file.mkdirs();
        if (!file.isDirectory()) {
            return null;
        }
        try {
            return file.getAbsoluteFile();
        } catch (Exception unused) {
            return file;
        }
    }

    public static boolean oqgjooY() {
        boolean zEquals = "osx".equals(uTIfLNK0);
        if (zEquals) {
            eszJ2B0a.debug("Platform: MacOS");
        }
        return zEquals;
    }

    public static boolean osx7Pl0E(Set set, Set set2) {
        String strAXYSYCVY = LksRT6.aXYSYCVY("io.netty.osClassifiers");
        if (strAXYSYCVY == null) {
            return false;
        }
        if (strAXYSYCVY.isEmpty()) {
            return true;
        }
        String[] strArrSplit = strAXYSYCVY.split(",");
        if (strArrSplit.length == 0) {
            throw new IllegalArgumentException("io.netty.osClassifiers property is not empty, but contains no classifiers: " + strAXYSYCVY);
        }
        if (strArrSplit.length <= 2) {
            for (String str : strArrSplit) {
                zDWsfFRp(set, set2, str);
            }
            return true;
        }
        throw new IllegalArgumentException("io.netty.osClassifiers property contains more than 2 classifiers: " + strAXYSYCVY);
    }

    public static boolean oyaOvpOs() {
        return osx7Pl0E;
    }

    public static Queue pGHyP(int i10) {
        return XbU7b.eLbhX59K(i10);
    }

    public static String pIeOLUO0(String str) {
        return str.trim().replaceAll("[\"']", "");
    }

    public static boolean pXVfQS() {
        return mTWLV;
    }

    public static Random pfHToxF() {
        return c1pvtY.current();
    }

    public static void pv6OM(byte[] bArr, int i10, int i11) {
        VI3TfJlk.pXVfQS(bArr, i10, i11);
    }

    public static boolean pwNLHN6() {
        return n84TFkA9;
    }

    public static int q1ORKN() {
        int iIvfTYNl = LksRT6.ivfTYNl("io.netty.bitMode", 0);
        if (iIvfTYNl > 0) {
            eszJ2B0a.debug("-Dio.netty.bitMode: {}", Integer.valueOf(iIvfTYNl));
            return iIvfTYNl;
        }
        int iIvfTYNl2 = LksRT6.ivfTYNl("sun.arch.data.model", 0);
        if (iIvfTYNl2 > 0) {
            eszJ2B0a.debug("-Dio.netty.bitMode: {} (sun.arch.data.model)", Integer.valueOf(iIvfTYNl2));
            return iIvfTYNl2;
        }
        int iIvfTYNl3 = LksRT6.ivfTYNl("com.ibm.vm.bitmode", 0);
        if (iIvfTYNl3 > 0) {
            eszJ2B0a.debug("-Dio.netty.bitMode: {} (com.ibm.vm.bitmode)", Integer.valueOf(iIvfTYNl3));
            return iIvfTYNl3;
        }
        String strELbhX59K = LksRT6.eLbhX59K("os.arch", "");
        Locale locale = Locale.US;
        String strTrim = strELbhX59K.toLowerCase(locale).trim();
        if ("amd64".equals(strTrim) || "x86_64".equals(strTrim)) {
            iIvfTYNl3 = 64;
        } else if ("i386".equals(strTrim) || "i486".equals(strTrim) || "i586".equals(strTrim) || "i686".equals(strTrim)) {
            iIvfTYNl3 = 32;
        }
        if (iIvfTYNl3 > 0) {
            eszJ2B0a.debug("-Dio.netty.bitMode: {} (os.arch: {})", Integer.valueOf(iIvfTYNl3), strTrim);
        }
        Matcher matcher = Pattern.compile("([1-9][0-9]+)-?bit").matcher(LksRT6.eLbhX59K("java.vm.name", "").toLowerCase(locale));
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return 64;
    }

    public static boolean qCP0O() {
        String strAXYSYCVY = LksRT6.aXYSYCVY("user.name");
        if (pXVfQS()) {
            return "Administrator".equals(strAXYSYCVY);
        }
        return "root".equals(strAXYSYCVY) || "toor".equals(strAXYSYCVY);
    }

    public static byte[] qLLw0g(int i10) {
        int i11 = mK94T;
        return (i11 < 0 || i11 > i10) ? new byte[i10] : VI3TfJlk.zDWsfFRp(i10);
    }

    public static void r5PETn(Object obj, long j10, int i10) {
        VI3TfJlk.cn2fu(obj, j10, i10);
    }

    public static Queue rCZ0V() {
        return XbU7b.aXYSYCVY();
    }

    public static Throwable rD35B() {
        if (yiLiUsMh()) {
            eszJ2B0a.debug("sun.misc.Unsafe: unavailable (Android)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (Android)");
        }
        if (bzHsCEa()) {
            eszJ2B0a.debug("sun.misc.Unsafe: unavailable (IKVM.NET)");
            return new UnsupportedOperationException("sun.misc.Unsafe: unavailable (IKVM.NET)");
        }
        Throwable thGA0EO = VI3TfJlk.gA0EO();
        if (thGA0EO != null) {
            return thGA0EO;
        }
        try {
            boolean zCeTXybVl = VI3TfJlk.ceTXybVl();
            eszJ2B0a.debug("sun.misc.Unsafe: {}", zCeTXybVl ? CellularNetworkHelper.OUTCOME_AVAILABLE : CellularNetworkHelper.OUTCOME_UNAVAILABLE);
            if (zCeTXybVl) {
                return null;
            }
            return VI3TfJlk.gA0EO();
        } catch (Throwable th2) {
            eszJ2B0a.trace("Could not determine if Unsafe is available", th2);
            return new UnsupportedOperationException("Could not determine if Unsafe is available", th2);
        }
    }

    public static void rE2D9ww(Object obj, long j10, Object obj2) {
        VI3TfJlk.zlPyDfl(obj, j10, obj2);
    }

    public static void rJCQt16(byte[] bArr, int i10, byte[] bArr2, int i11, long j10) {
        long j11 = rjljd6i;
        VI3TfJlk.oZ7qYn(bArr, j11 + ((long) i10), bArr2, j11 + ((long) i11), j10);
    }

    public static ByteBuffer rjljd6i(ByteBuffer byteBuffer, int i10) {
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Cannot get aligned slice of non-direct byte buffer.");
        }
        if (VI3TfJlk.fk0tr()) {
            return VI3TfJlk.aXYSYCVY(byteBuffer, i10);
        }
        if (!sVizei()) {
            throw new UnsupportedOperationException("Cannot align direct buffer. Needs either Unsafe or ByteBuffer.alignSlice method available.");
        }
        long jRtsRj = rtsRj(byteBuffer);
        byteBuffer.position((int) (oZ7qYn(jRtsRj, i10) - jRtsRj));
        return byteBuffer.slice();
    }

    public static int rrOpSI(byte[] bArr, int i10, int i11) {
        int iMyMyVU;
        int iMyMyVU2;
        int i12 = i11 & 7;
        int i13 = i10 + i12;
        int iF4bPf = -1028477387;
        for (int i14 = (i10 - 8) + i11; i14 >= i13; i14 -= 8) {
            iF4bPf = VI3TfJlk.f4bPf(ceTXybVl(bArr, i14), iF4bPf);
        }
        switch (i12) {
            case 1:
                iMyMyVU = iF4bPf * (-862048943);
                iMyMyVU2 = VI3TfJlk.myMyVU(bArr[i10]);
                break;
            case 2:
                iMyMyVU = iF4bPf * (-862048943);
                iMyMyVU2 = VI3TfJlk.ydGaB1bU(sgXstV(bArr, i10));
                break;
            case 3:
                iMyMyVU = ((iF4bPf * (-862048943)) + VI3TfJlk.myMyVU(bArr[i10])) * 461845907;
                iMyMyVU2 = VI3TfJlk.ydGaB1bU(sgXstV(bArr, i10 + 1));
                break;
            case 4:
                iMyMyVU = iF4bPf * (-862048943);
                iMyMyVU2 = VI3TfJlk.sgXstV(fk0tr(bArr, i10));
                break;
            case 5:
                iMyMyVU = ((iF4bPf * (-862048943)) + VI3TfJlk.myMyVU(bArr[i10])) * 461845907;
                iMyMyVU2 = VI3TfJlk.sgXstV(fk0tr(bArr, i10 + 1));
                break;
            case 6:
                iMyMyVU = ((iF4bPf * (-862048943)) + VI3TfJlk.ydGaB1bU(sgXstV(bArr, i10))) * 461845907;
                iMyMyVU2 = VI3TfJlk.sgXstV(fk0tr(bArr, i10 + 2));
                break;
            case 7:
                iMyMyVU = ((((iF4bPf * (-862048943)) + VI3TfJlk.myMyVU(bArr[i10])) * 461845907) + VI3TfJlk.ydGaB1bU(sgXstV(bArr, i10 + 1))) * (-862048943);
                iMyMyVU2 = VI3TfJlk.sgXstV(fk0tr(bArr, i10 + 3));
                break;
            default:
                return iF4bPf;
        }
        return iMyMyVU + iMyMyVU2;
    }

    public static long rtsRj(ByteBuffer byteBuffer) {
        return VI3TfJlk.qLLw0g(byteBuffer);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bd  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b2, code lost:
    
        if (r4 != 'm') goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long sMxPLer() {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p269io.netty.util.internal.U080F.sMxPLer():long");
    }

    public static boolean sVizei() {
        return ivfTYNl == null;
    }

    public static void sgCXktTD(long j10, int i10) {
        VI3TfJlk.dhljW(j10, i10);
    }

    public static short sgXstV(byte[] bArr, int i10) {
        int i11;
        int i12;
        if (nyeBEo) {
            i11 = bArr[i10] << 8;
            i12 = bArr[i10 + 1] & UByte.MAX_VALUE;
        } else {
            i11 = bArr[i10] & UByte.MAX_VALUE;
            i12 = bArr[i10 + 1] << 8;
        }
        return (short) (i12 | i11);
    }

    public static long supclA() {
        return sMxPLer;
    }

    public static void u4hrVG5i(long j10, byte b10) {
        VI3TfJlk.oqgjooY(j10, b10);
    }

    public static long uTIfLNK0() {
        if (sVizei()) {
            return VI3TfJlk.osx7Pl0E();
        }
        return -1L;
    }

    public static void uYRSwDm(long j10, long j11, long j12) {
        VI3TfJlk.dUI84(j10, j11, j12);
    }

    public static boolean wZvYQ() {
        String lowerCase = LksRT6.eLbhX59K("java.vm.name", "").toLowerCase();
        return lowerCase.startsWith("ibm j9") || lowerCase.startsWith("eclipse openj9");
    }

    public static int wtGiK9b(long j10) {
        return VI3TfJlk.oyaOvpOs(j10);
    }

    public static Queue yRhi0ouT(int i10) {
        return sVizei() ? new Ma.RFQ3AA8(i10) : new La.MY3jR(i10);
    }

    public static ClassLoader ydGaB1bU() {
        return VI3TfJlk.jdF33N();
    }

    public static boolean yiLiUsMh() {
        return VI3TfJlk.aNB31q();
    }

    public static void yxejkub(long j10, byte[] bArr, int i10, long j11) {
        VI3TfJlk.oZ7qYn(null, j10, bArr, rjljd6i + ((long) i10), j11);
    }

    public static long z3luKc(long j10) {
        return VI3TfJlk.c1pvtY(j10);
    }

    public static void zDWsfFRp(Set set, Set set2, String... strArr) {
        for (String str : strArr) {
            if (set.contains(str)) {
                set2.add(str);
            }
        }
    }

    public static ByteBuffer zPJpxWz(int i10) throws Throwable {
        hOK23P5(i10);
        try {
            return VI3TfJlk.eLbhX59K(i10);
        } catch (Throwable th2) {
            jAM6dcNA(i10);
            o2Yc6s8(th2);
            return null;
        }
    }

    public static Queue zgyCN88q(int i10, int i11) {
        return XbU7b.eszJ2B0a(i10, i11);
    }

    public static boolean zlPyDfl(byte[] bArr, int i10, int i11) {
        return (sVizei() && VI3TfJlk.e13FQ6()) ? VI3TfJlk.yiLiUsMh(bArr, i10, i11) : oFBLnx7(bArr, i10, i11);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements p269io.netty.util.internal.AAnYcst {
        @Override // p269io.netty.util.internal.AAnYcst
        public void eszJ2B0a(ByteBuffer byteBuffer) {
        }
    }

    public static void cSo0B(Throwable th2) throws Throwable {
        throw th2;
    }
}
