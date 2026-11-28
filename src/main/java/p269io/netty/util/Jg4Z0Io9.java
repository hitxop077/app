package p269io.netty.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.LongCompanionObject;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.U080F;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.XbU7b;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Jg4Z0Io9 {
    public static final int dUI84;
    public static final int oZ7qYn;
    public static final RFQ3AA8 osx7Pl0E;
    public static final AtomicReference qLLw0g;
    public static RFQ3AA8 rjljd6i;
    public static final p269io.netty.util.internal.logging.LNd998w zPJpxWz;
    public final ReferenceQueue aXYSYCVY;
    public final Set eLbhX59K;
    public final Set eszJ2B0a;
    public final int ivfTYNl;
    public final String zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends WeakReference implements LksRT6 {
        public static final AtomicReferenceFieldUpdater ivfTYNl = AtomicReferenceFieldUpdater.newUpdater(AAnYcst.class, LNd998w.class, "eszJ2B0a");
        public static final AtomicIntegerFieldUpdater osx7Pl0E = AtomicIntegerFieldUpdater.newUpdater(AAnYcst.class, "aXYSYCVY");
        public volatile int aXYSYCVY;
        public final Set eLbhX59K;
        public volatile LNd998w eszJ2B0a;
        public final int zDWsfFRp;

        public AAnYcst(Object obj, ReferenceQueue referenceQueue, Set set, Object obj2) {
            super(obj, referenceQueue);
            this.eLbhX59K = set;
            this.zDWsfFRp = System.identityHashCode(obj);
            set.add(this);
            ivfTYNl.set(this, obj2 == null ? new LNd998w(LNd998w.BOTTOM) : new LNd998w(LNd998w.BOTTOM, obj2));
        }

        public static void oZ7qYn(Object obj) {
            if (obj != null) {
                synchronized (obj) {
                }
            }
        }

        @Override // p269io.netty.util.LksRT6
        public boolean aXYSYCVY(Object obj) {
            try {
                return zDWsfFRp();
            } finally {
                oZ7qYn(obj);
            }
        }

        public String dUI84() {
            return osx7Pl0E((LNd998w) ivfTYNl.getAndSet(this, null));
        }

        @Override // p269io.netty.util.LksRT6
        public void eLbhX59K() {
            rjljd6i(null);
        }

        @Override // p269io.netty.util.LksRT6
        public void eszJ2B0a(Object obj) {
            rjljd6i(obj);
        }

        public boolean ivfTYNl() {
            clear();
            return this.eLbhX59K.remove(this);
        }

        public final String osx7Pl0E(LNd998w lNd998w) {
            if (lNd998w == null) {
                return "";
            }
            int i10 = osx7Pl0E.get(this);
            int i11 = 1;
            int i12 = lNd998w.pos + 1;
            StringBuilder sb2 = new StringBuilder(i12 * EmiUtil.EMI_PLAN_REQUEST_CODE);
            String str = H8UuVVi.eszJ2B0a;
            sb2.append(str);
            sb2.append("Recent access records: ");
            sb2.append(str);
            HashSet hashSet = new HashSet(i12);
            int i13 = 0;
            while (lNd998w != LNd998w.BOTTOM) {
                String string = lNd998w.toString();
                if (!hashSet.add(string)) {
                    i13++;
                } else if (lNd998w.next == LNd998w.BOTTOM) {
                    sb2.append("Created at:");
                    sb2.append(H8UuVVi.eszJ2B0a);
                    sb2.append(string);
                } else {
                    sb2.append('#');
                    sb2.append(i11);
                    sb2.append(':');
                    sb2.append(H8UuVVi.eszJ2B0a);
                    sb2.append(string);
                    i11++;
                }
                lNd998w = lNd998w.next;
            }
            if (i13 > 0) {
                sb2.append(": ");
                sb2.append(i13);
                sb2.append(" leak records were discarded because they were duplicates");
                sb2.append(H8UuVVi.eszJ2B0a);
            }
            if (i10 > 0) {
                sb2.append(": ");
                sb2.append(i10);
                sb2.append(" leak records were discarded because the leak record count is targeted to ");
                sb2.append(Jg4Z0Io9.dUI84);
                sb2.append(". Use system property ");
                sb2.append("io.netty.leakDetection.targetRecords");
                sb2.append(" to increase the limit.");
                sb2.append(H8UuVVi.eszJ2B0a);
            }
            sb2.setLength(sb2.length() - H8UuVVi.eszJ2B0a.length());
            return sb2.toString();
        }

        public final void rjljd6i(Object obj) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
            LNd998w lNd998w;
            boolean z10;
            LNd998w lNd998w2;
            if (Jg4Z0Io9.dUI84 > 0) {
                do {
                    atomicReferenceFieldUpdater = ivfTYNl;
                    lNd998w = (LNd998w) atomicReferenceFieldUpdater.get(this);
                    if (lNd998w == null) {
                        return;
                    }
                    int i10 = lNd998w.pos + 1;
                    z10 = false;
                    if (i10 >= Jg4Z0Io9.dUI84) {
                        boolean z11 = U080F.pfHToxF().nextInt(1 << Math.min(i10 - Jg4Z0Io9.dUI84, 30)) != 0;
                        lNd998w2 = z11 ? lNd998w.next : lNd998w;
                        z10 = z11;
                    } else {
                        lNd998w2 = lNd998w;
                    }
                } while (!androidx.concurrent.futures.AAnYcst.eszJ2B0a(atomicReferenceFieldUpdater, this, lNd998w, obj != null ? new LNd998w(lNd998w2, obj) : new LNd998w(lNd998w2)));
                if (z10) {
                    osx7Pl0E.incrementAndGet(this);
                }
            }
        }

        public String toString() {
            return osx7Pl0E((LNd998w) ivfTYNl.get(this));
        }

        public boolean zDWsfFRp() {
            if (!this.eLbhX59K.remove(this)) {
                return false;
            }
            clear();
            ivfTYNl.set(this, null);
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends Throwable {
        private static final LNd998w BOTTOM = new MY3jR();
        private static final long serialVersionUID = 6065153674892850720L;
        private final String hintString;
        private final LNd998w next;
        private final int pos;

        @Override // java.lang.Throwable
        public String toString() {
            StringBuilder sb2 = new StringBuilder(EmiUtil.EMI_PLAN_REQUEST_CODE);
            if (this.hintString != null) {
                sb2.append("\tHint: ");
                sb2.append(this.hintString);
                sb2.append(H8UuVVi.eszJ2B0a);
            }
            StackTraceElement[] stackTrace = getStackTrace();
            for (int i10 = 3; i10 < stackTrace.length; i10++) {
                StackTraceElement stackTraceElement = stackTrace[i10];
                String[] strArr = (String[]) Jg4Z0Io9.qLLw0g.get();
                int i11 = 0;
                while (true) {
                    if (i11 >= strArr.length) {
                        sb2.append('\t');
                        sb2.append(stackTraceElement.toString());
                        sb2.append(H8UuVVi.eszJ2B0a);
                        break;
                    }
                    if (strArr[i11].equals(stackTraceElement.getClassName()) && strArr[i11 + 1].equals(stackTraceElement.getMethodName())) {
                        break;
                    }
                    i11 += 2;
                }
            }
            return sb2.toString();
        }

        public LNd998w(LNd998w lNd998w, Object obj) {
            this.hintString = obj instanceof H8UuVVi ? ((H8UuVVi) obj).eLbhX59K() : obj.toString();
            this.next = lNd998w;
            this.pos = lNd998w.pos + 1;
        }

        public LNd998w(LNd998w lNd998w) {
            this.hintString = null;
            this.next = lNd998w;
            this.pos = lNd998w.pos + 1;
        }

        private LNd998w() {
            this.hintString = null;
            this.next = null;
            this.pos = -1;
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR extends LNd998w {
            private static final long serialVersionUID = 7396077602074694571L;

            public MY3jR() {
                super();
            }

            @Override // java.lang.Throwable
            public Throwable fillInStackTrace() {
                return this;
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        DISABLED,
        SIMPLE,
        ADVANCED,
        PARANOID;

        public static RFQ3AA8 parseLevel(String str) {
            String strTrim = str.trim();
            for (RFQ3AA8 rfq3aa8 : values()) {
                if (strTrim.equalsIgnoreCase(rfq3aa8.name()) || strTrim.equals(String.valueOf(rfq3aa8.ordinal()))) {
                    return rfq3aa8;
                }
            }
            return Jg4Z0Io9.osx7Pl0E;
        }
    }

    static {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.SIMPLE;
        osx7Pl0E = rfq3aa8;
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = N1vNRFSd.aXYSYCVY(Jg4Z0Io9.class);
        zPJpxWz = lNd998wAXYSYCVY;
        boolean zZDWsfFRp = false;
        if (LksRT6.aXYSYCVY("io.netty.noResourceLeakDetection") != null) {
            zZDWsfFRp = LksRT6.zDWsfFRp("io.netty.noResourceLeakDetection", false);
            lNd998wAXYSYCVY.debug("-Dio.netty.noResourceLeakDetection: {}", Boolean.valueOf(zZDWsfFRp));
            lNd998wAXYSYCVY.warn("-Dio.netty.noResourceLeakDetection is deprecated. Use '-D{}={}' instead.", "io.netty.leakDetection.level", RFQ3AA8.DISABLED.name().toLowerCase());
        }
        if (zZDWsfFRp) {
            rfq3aa8 = RFQ3AA8.DISABLED;
        }
        RFQ3AA8 level = RFQ3AA8.parseLevel(LksRT6.eLbhX59K("io.netty.leakDetection.level", LksRT6.eLbhX59K("io.netty.leakDetectionLevel", rfq3aa8.name())));
        int iIvfTYNl = LksRT6.ivfTYNl("io.netty.leakDetection.targetRecords", 4);
        dUI84 = iIvfTYNl;
        oZ7qYn = LksRT6.ivfTYNl("io.netty.leakDetection.samplingInterval", 128);
        rjljd6i = level;
        if (lNd998wAXYSYCVY.isDebugEnabled()) {
            lNd998wAXYSYCVY.debug("-D{}: {}", "io.netty.leakDetection.level", level.name().toLowerCase());
            lNd998wAXYSYCVY.debug("-D{}: {}", "io.netty.leakDetection.targetRecords", Integer.valueOf(iIvfTYNl));
        }
        qLLw0g = new AtomicReference(XbU7b.osx7Pl0E);
    }

    public Jg4Z0Io9(Class cls, int i10) {
        this(H8UuVVi.oZ7qYn(cls), i10, LongCompanionObject.MAX_VALUE);
    }

    public static RFQ3AA8 dUI84() {
        return rjljd6i;
    }

    public static boolean oZ7qYn() {
        return dUI84().ordinal() > RFQ3AA8.DISABLED.ordinal();
    }

    public static void zDWsfFRp(Class cls, String... strArr) {
        String[] strArr2;
        String[] strArr3;
        HashSet hashSet = new HashSet(Arrays.asList(strArr));
        Method[] declaredMethods = cls.getDeclaredMethods();
        int length = declaredMethods.length;
        for (int i10 = 0; i10 < length && (!hashSet.remove(declaredMethods[i10].getName()) || !hashSet.isEmpty()); i10++) {
        }
        if (!hashSet.isEmpty()) {
            throw new IllegalArgumentException("Can't find '" + hashSet + "' in " + cls.getName());
        }
        do {
            strArr2 = (String[]) qLLw0g.get();
            strArr3 = (String[]) Arrays.copyOf(strArr2, strArr2.length + (strArr.length * 2));
            for (int i11 = 0; i11 < strArr.length; i11++) {
                int i12 = i11 * 2;
                strArr3[strArr2.length + i12] = cls.getName();
                strArr3[strArr2.length + i12 + 1] = strArr[i11];
            }
        } while (!androidx.camera.view.H8UuVVi.eszJ2B0a(qLLw0g, strArr2, strArr3));
    }

    public final void ivfTYNl() {
        while (true) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.poll();
            if (aAnYcst == null) {
                return;
            } else {
                aAnYcst.ivfTYNl();
            }
        }
    }

    public Object osx7Pl0E(String str) {
        return null;
    }

    public void q1ORKN(String str) {
        zPJpxWz.error("LEAK: {}.release() was not called before it's garbage-collected. Enable advanced leak reporting to find out where the leak occurred. To enable advanced leak reporting, specify the JVM option '-D{}={}' or call {}.setLevel() See https://netty.io/wiki/reference-counted-objects.html for more information.", str, "io.netty.leakDetection.level", RFQ3AA8.ADVANCED.name().toLowerCase(), H8UuVVi.rjljd6i(this));
    }

    public void qLLw0g(String str, String str2) {
        zPJpxWz.error("LEAK: {}.release() was not called before it's garbage-collected. See https://netty.io/wiki/reference-counted-objects.html for more information.{}", str, str2);
    }

    public boolean rjljd6i() {
        return zPJpxWz.isErrorEnabled();
    }

    public final LksRT6 uTIfLNK0(Object obj) {
        return uYRSwDm(obj, false);
    }

    public final AAnYcst uYRSwDm(Object obj, boolean z10) {
        RFQ3AA8 rfq3aa8 = rjljd6i;
        if (!z10 && rfq3aa8 != RFQ3AA8.PARANOID && (rfq3aa8 == RFQ3AA8.DISABLED || U080F.pfHToxF().nextInt(this.ivfTYNl) != 0)) {
            return null;
        }
        zPJpxWz();
        return new AAnYcst(obj, this.aXYSYCVY, this.eszJ2B0a, osx7Pl0E(this.zDWsfFRp));
    }

    public LksRT6 yxejkub(Object obj) {
        return uYRSwDm(obj, true);
    }

    public final void zPJpxWz() {
        if (!rjljd6i()) {
            ivfTYNl();
            return;
        }
        while (true) {
            AAnYcst aAnYcst = (AAnYcst) this.aXYSYCVY.poll();
            if (aAnYcst == null) {
                return;
            }
            if (aAnYcst.ivfTYNl()) {
                String strDUI84 = aAnYcst.dUI84();
                if (this.eLbhX59K.add(strDUI84)) {
                    if (strDUI84.isEmpty()) {
                        q1ORKN(this.zDWsfFRp);
                    } else {
                        qLLw0g(this.zDWsfFRp, strDUI84);
                    }
                }
            }
        }
    }

    public Jg4Z0Io9(String str, int i10, long j10) {
        this.eszJ2B0a = Collections.newSetFromMap(new ConcurrentHashMap());
        this.aXYSYCVY = new ReferenceQueue();
        this.eLbhX59K = Collections.newSetFromMap(new ConcurrentHashMap());
        this.zDWsfFRp = (String) VVpVRy.eLbhX59K(str, "resourceType");
        this.ivfTYNl = i10;
    }
}
