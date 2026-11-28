package p669w;

import E.JQAVH;
import F.LNd998w;
import F.N1vNRFSd;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p756z.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class PGzD6265 {
    public static final Map dUI84;
    public static final String oZ7qYn;
    public final I1KGSb0S aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public final JQAVH ivfTYNl;
    public final p579t.JQAVH osx7Pl0E = p579t.JQAVH.eszJ2B0a;
    public final LNd998w zDWsfFRp;

    static {
        HashMap map = new HashMap();
        dUI84 = map;
        map.put("armeabi", 5);
        map.put("armeabi-v7a", 6);
        map.put("arm64-v8a", 9);
        map.put("x86", 0);
        map.put("x86_64", 1);
        oZ7qYn = String.format(Locale.US, "Crashlytics Android SDK/%s", "19.2.0");
    }

    public PGzD6265(Context context, I1KGSb0S i1KGSb0S, MY3jR mY3jR, LNd998w lNd998w, JQAVH jqavh) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = i1KGSb0S;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = lNd998w;
        this.ivfTYNl = jqavh;
    }

    public static int dUI84() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = (Integer) dUI84.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    public static long osx7Pl0E(long j10) {
        if (j10 > 0) {
            return j10;
        }
        return 0L;
    }

    public final ZKBAd.AAnYcst aXYSYCVY() {
        return ZKBAd.aXYSYCVY().q1ORKN("19.2.0").oZ7qYn(this.eLbhX59K.eszJ2B0a).rjljd6i(this.aXYSYCVY.eszJ2B0a().eLbhX59K()).dUI84(this.aXYSYCVY.eszJ2B0a().ivfTYNl()).osx7Pl0E(this.aXYSYCVY.eszJ2B0a().zDWsfFRp()).zDWsfFRp(this.eLbhX59K.osx7Pl0E).ivfTYNl(this.eLbhX59K.dUI84).qLLw0g(4);
    }

    public final ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd bsO5Vo() {
        return ZKBAd.N1vNRFSd.AbstractC2389N1vNRFSd.eszJ2B0a().zDWsfFRp(3).ivfTYNl(Build.VERSION.RELEASE).aXYSYCVY(Build.VERSION.CODENAME).eLbhX59K(HicDZW.c1pvtY()).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd c1pvtY(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return eImdmIyv(thread, stackTraceElementArr, 0);
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd eImdmIyv(Thread thread, StackTraceElement[] stackTraceElementArr, int i10) {
        return ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.eszJ2B0a().zDWsfFRp(thread.getName()).eLbhX59K(i10).aXYSYCVY(jAM6dcNA(stackTraceElementArr, i10)).eszJ2B0a();
    }

    public ZKBAd.N1vNRFSd.LNd998w eLbhX59K(ZKBAd.MY3jR mY3jR) {
        int i10 = this.eszJ2B0a.getResources().getConfiguration().orientation;
        return ZKBAd.N1vNRFSd.LNd998w.eszJ2B0a().dUI84("anr").osx7Pl0E(mY3jR.rjljd6i()).aXYSYCVY(qLLw0g(i10, eszJ2B0a(mY3jR))).eLbhX59K(q1ORKN(i10)).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 eTQUrp(ZKBAd.MY3jR mY3jR) {
        return this.osx7Pl0E.eszJ2B0a(mY3jR.ivfTYNl(), mY3jR.zDWsfFRp(), mY3jR.eLbhX59K());
    }

    public final ZKBAd.MY3jR eszJ2B0a(ZKBAd.MY3jR mY3jR) {
        List listUnmodifiableList;
        if (!this.ivfTYNl.eszJ2B0a().aXYSYCVY.eLbhX59K || this.eLbhX59K.eLbhX59K.size() <= 0) {
            listUnmodifiableList = null;
        } else {
            ArrayList arrayList = new ArrayList();
            for (XbU7b xbU7b : this.eLbhX59K.eLbhX59K) {
                arrayList.add(ZKBAd.MY3jR.AbstractC2372MY3jR.eszJ2B0a().zDWsfFRp(xbU7b.eLbhX59K()).aXYSYCVY(xbU7b.eszJ2B0a()).eLbhX59K(xbU7b.aXYSYCVY()).eszJ2B0a());
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return ZKBAd.MY3jR.eszJ2B0a().eLbhX59K(mY3jR.eLbhX59K()).ivfTYNl(mY3jR.ivfTYNl()).dUI84(mY3jR.dUI84()).rjljd6i(mY3jR.rjljd6i()).zDWsfFRp(mY3jR.zDWsfFRp()).osx7Pl0E(mY3jR.osx7Pl0E()).oZ7qYn(mY3jR.oZ7qYn()).zPJpxWz(mY3jR.zPJpxWz()).aXYSYCVY(listUnmodifiableList).eszJ2B0a();
    }

    public ZKBAd ivfTYNl(String str, long j10) {
        return aXYSYCVY().uTIfLNK0(oyaOvpOs(str, j10)).eszJ2B0a();
    }

    public final List jAM6dcNA(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            arrayList.add(rJCQt16(stackTraceElement, ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.eszJ2B0a().eLbhX59K(i10)));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final List mK94T(N1vNRFSd n1vNRFSd, Thread thread, int i10, boolean z10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(eImdmIyv(thread, n1vNRFSd.eLbhX59K, i10));
        if (z10) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(c1pvtY(key, this.zDWsfFRp.eszJ2B0a(entry.getValue())));
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst mTWLV(ZKBAd.MY3jR mY3jR) {
        return ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.eszJ2B0a().aXYSYCVY(mY3jR).ivfTYNl(sMxPLer()).eLbhX59K(rjljd6i()).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.RFQ3AA8 n84TFkA9() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iDUI84 = dUI84();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jAXYSYCVY = HicDZW.aXYSYCVY(this.eszJ2B0a);
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zSMxPLer = HicDZW.sMxPLer();
        int iQ1ORKN = HicDZW.q1ORKN();
        String str = Build.MANUFACTURER;
        return ZKBAd.N1vNRFSd.RFQ3AA8.eszJ2B0a().aXYSYCVY(iDUI84).osx7Pl0E(Build.MODEL).eLbhX59K(iAvailableProcessors).oZ7qYn(jAXYSYCVY).zDWsfFRp(blockCount).rjljd6i(zSMxPLer).zPJpxWz(iQ1ORKN).ivfTYNl(str).dUI84(Build.PRODUCT).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR oZ7qYn() {
        return ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2378MY3jR.eszJ2B0a().aXYSYCVY(0L).zDWsfFRp(0L).eLbhX59K(this.eLbhX59K.ivfTYNl).ivfTYNl(this.eLbhX59K.aXYSYCVY).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd oyaOvpOs(String str, long j10) {
        return ZKBAd.N1vNRFSd.eszJ2B0a().uTIfLNK0(j10).zPJpxWz(str).oZ7qYn(oZ7qYn).aXYSYCVY(rtsRj()).q1ORKN(bsO5Vo()).ivfTYNl(n84TFkA9()).rjljd6i(3).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8 q1ORKN(int i10) {
        N1vNRFSd n1vNRFSdEszJ2B0a = N1vNRFSd.eszJ2B0a(this.eszJ2B0a);
        Float fAXYSYCVY = n1vNRFSdEszJ2B0a.aXYSYCVY();
        Double dValueOf = fAXYSYCVY != null ? Double.valueOf(fAXYSYCVY.doubleValue()) : null;
        int iELbhX59K = n1vNRFSdEszJ2B0a.eLbhX59K();
        boolean zUYRSwDm = HicDZW.uYRSwDm(this.eszJ2B0a);
        return ZKBAd.N1vNRFSd.LNd998w.RFQ3AA8.eszJ2B0a().aXYSYCVY(dValueOf).eLbhX59K(iELbhX59K).osx7Pl0E(zUYRSwDm).ivfTYNl(i10).dUI84(osx7Pl0E(HicDZW.aXYSYCVY(this.eszJ2B0a) - HicDZW.eszJ2B0a(this.eszJ2B0a))).zDWsfFRp(HicDZW.eLbhX59K(Environment.getDataDirectory().getPath())).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR qLLw0g(int i10, ZKBAd.MY3jR mY3jR) {
        return ZKBAd.N1vNRFSd.LNd998w.MY3jR.eszJ2B0a().eLbhX59K(Boolean.valueOf(mY3jR.eLbhX59K() != 100)).zDWsfFRp(eTQUrp(mY3jR)).oZ7qYn(i10).osx7Pl0E(mTWLV(mY3jR)).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst rJCQt16(StackTraceElement stackTraceElement, ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2380N1vNRFSd.AbstractC2381AAnYcst.AbstractC2382MY3jR abstractC2382MY3jR) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        return abstractC2382MY3jR.ivfTYNl(jMax).osx7Pl0E(str).aXYSYCVY(fileName).zDWsfFRp(lineNumber).eszJ2B0a();
    }

    public final List rjljd6i() {
        return Collections.singletonList(oZ7qYn());
    }

    public final ZKBAd.N1vNRFSd.MY3jR rtsRj() {
        return ZKBAd.N1vNRFSd.MY3jR.eszJ2B0a().ivfTYNl(this.aXYSYCVY.osx7Pl0E()).dUI84(this.eLbhX59K.osx7Pl0E).zDWsfFRp(this.eLbhX59K.dUI84).osx7Pl0E(this.aXYSYCVY.eszJ2B0a().eLbhX59K()).aXYSYCVY(this.eLbhX59K.oZ7qYn.zDWsfFRp()).eLbhX59K(this.eLbhX59K.oZ7qYn.ivfTYNl()).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w sMxPLer() {
        return ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.AbstractC2376LNd998w.eszJ2B0a().zDWsfFRp("0").eLbhX59K("0").aXYSYCVY(0L).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 uTIfLNK0(N1vNRFSd n1vNRFSd, int i10, int i11) {
        return uYRSwDm(n1vNRFSd, i10, i11, 0);
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8 uYRSwDm(N1vNRFSd n1vNRFSd, int i10, int i11, int i12) {
        String str = n1vNRFSd.aXYSYCVY;
        String str2 = n1vNRFSd.eszJ2B0a;
        StackTraceElement[] stackTraceElementArr = n1vNRFSd.eLbhX59K;
        int i13 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        N1vNRFSd n1vNRFSd2 = n1vNRFSd.zDWsfFRp;
        if (i12 >= i11) {
            N1vNRFSd n1vNRFSd3 = n1vNRFSd2;
            while (n1vNRFSd3 != null) {
                n1vNRFSd3 = n1vNRFSd3.zDWsfFRp;
                i13++;
            }
        }
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.AbstractC2384MY3jR abstractC2384MY3jRZDWsfFRp = ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.RFQ3AA8.eszJ2B0a().osx7Pl0E(str).ivfTYNl(str2).eLbhX59K(jAM6dcNA(stackTraceElementArr, i10)).zDWsfFRp(i13);
        if (n1vNRFSd2 != null && i13 == 0) {
            abstractC2384MY3jRZDWsfFRp.aXYSYCVY(uYRSwDm(n1vNRFSd2, i10, i11, i12 + 1));
        }
        return abstractC2384MY3jRZDWsfFRp.eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst yxejkub(N1vNRFSd n1vNRFSd, Thread thread, int i10, int i11, boolean z10) {
        return ZKBAd.N1vNRFSd.LNd998w.MY3jR.AAnYcst.eszJ2B0a().osx7Pl0E(mK94T(n1vNRFSd, thread, i10, z10)).zDWsfFRp(uTIfLNK0(n1vNRFSd, i10, i11)).ivfTYNl(sMxPLer()).eLbhX59K(rjljd6i()).eszJ2B0a();
    }

    public ZKBAd.N1vNRFSd.LNd998w zDWsfFRp(Throwable th2, Thread thread, String str, long j10, int i10, int i11, boolean z10) {
        int i12 = this.eszJ2B0a.getResources().getConfiguration().orientation;
        return ZKBAd.N1vNRFSd.LNd998w.eszJ2B0a().dUI84(str).osx7Pl0E(j10).aXYSYCVY(zPJpxWz(i12, N1vNRFSd.eszJ2B0a(th2, this.zDWsfFRp), thread, i10, i11, z10)).eLbhX59K(q1ORKN(i12)).eszJ2B0a();
    }

    public final ZKBAd.N1vNRFSd.LNd998w.MY3jR zPJpxWz(int i10, N1vNRFSd n1vNRFSd, Thread thread, int i11, int i12, boolean z10) {
        Boolean boolValueOf;
        ZKBAd.N1vNRFSd.LNd998w.MY3jR.RFQ3AA8 rfq3aa8IvfTYNl = this.osx7Pl0E.ivfTYNl(this.eszJ2B0a);
        if (rfq3aa8IvfTYNl.aXYSYCVY() > 0) {
            boolValueOf = Boolean.valueOf(rfq3aa8IvfTYNl.aXYSYCVY() != 100);
        } else {
            boolValueOf = null;
        }
        return ZKBAd.N1vNRFSd.LNd998w.MY3jR.eszJ2B0a().eLbhX59K(boolValueOf).zDWsfFRp(rfq3aa8IvfTYNl).aXYSYCVY(this.osx7Pl0E.zDWsfFRp(this.eszJ2B0a)).oZ7qYn(i10).osx7Pl0E(yxejkub(n1vNRFSd, thread, i11, i12, z10)).eszJ2B0a();
    }
}
