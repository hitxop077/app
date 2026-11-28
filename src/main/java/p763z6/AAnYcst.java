package p763z6;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import java.io.RandomAccessFile;
import java.util.Locale;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum AAnYcst {
    LOW(1),
    AVERAGE(2),
    HIGH(3);

    private static AAnYcst performanceClass;
    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final MY3jR Provider = new MY3jR(null);
    private static final int[] LOW_SOC = {-1775228513, 802464304, 802464333, 802464302, 2067362118, 2067362060, 2067362084, 2067362241, 2067362117, 2067361998, -1853602818};

    /* JADX INFO: renamed from: z6.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C2391AAnYcst {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[AAnYcst.values().length];
            try {
                iArr[AAnYcst.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AAnYcst.AVERAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AAnYcst.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int aXYSYCVY(int i10) {
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < i10; i13++) {
                try {
                    RandomAccessFile randomAccessFile = new RandomAccessFile("/sys/devices/system/cpu/cpu" + i13 + "/cpufreq/cpuinfo_max_freq", "r");
                    String line = randomAccessFile.readLine();
                    if (line != null) {
                        i12 += Integer.parseInt(line) / 1000;
                        i11++;
                    }
                    randomAccessFile.close();
                } catch (Throwable unused) {
                }
            }
            if (i11 == 0) {
                return -1;
            }
            return (int) Math.ceil(i12 / i11);
        }

        public final long eLbhX59K(ActivityManager activityManager) {
            Object objM429constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                objM429constructorimpl = Result.m429constructorimpl(Long.valueOf(memoryInfo.totalMem));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m435isFailureimpl(objM429constructorimpl)) {
                objM429constructorimpl = -1L;
            }
            return ((Number) objM429constructorimpl).longValue();
        }

        public final AAnYcst eszJ2B0a() {
            AAnYcst aAnYcstIvfTYNl;
            AAnYcst aAnYcst = AAnYcst.performanceClass;
            if (aAnYcst != null) {
                return aAnYcst;
            }
            synchronized (this) {
                aAnYcstIvfTYNl = AAnYcst.performanceClass;
                if (aAnYcstIvfTYNl == null) {
                    aAnYcstIvfTYNl = AAnYcst.Provider.ivfTYNl(T4.MY3jR.eszJ2B0a.get());
                    AAnYcst.performanceClass = aAnYcstIvfTYNl;
                }
            }
            return aAnYcstIvfTYNl;
        }

        public final AAnYcst ivfTYNl(Context context) {
            AAnYcst aAnYcst;
            int i10 = Build.VERSION.SDK_INT;
            int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
            Object systemService = context.getApplicationContext().getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager activityManager = (ActivityManager) systemService;
            int memoryClass = activityManager.getMemoryClass();
            if (zDWsfFRp()) {
                return AAnYcst.LOW;
            }
            int iAXYSYCVY = aXYSYCVY(iAvailableProcessors);
            long jELbhX59K = eLbhX59K(activityManager);
            if (iAvailableProcessors <= 2 || memoryClass <= 100 || ((iAvailableProcessors <= 4 && iAXYSYCVY != -1 && iAXYSYCVY <= 1250) || ((iAvailableProcessors <= 4 && iAXYSYCVY <= 1300 && memoryClass <= 128 && i10 <= 24) || (jELbhX59K != -1 && jELbhX59K < 2147483648L)))) {
                aAnYcst = AAnYcst.LOW;
            } else {
                aAnYcst = (iAvailableProcessors < 8 || memoryClass <= 160 || (iAXYSYCVY != -1 && iAXYSYCVY <= 2055)) ? AAnYcst.AVERAGE : AAnYcst.HIGH;
            }
            String str = Build.MANUFACTURER;
            Objects.toString(aAnYcst);
            return aAnYcst;
        }

        public final boolean zDWsfFRp() {
            if (Build.VERSION.SDK_INT >= 31 && Build.SOC_MODEL != null) {
                String SOC_MODEL = Build.SOC_MODEL;
                Intrinsics.checkNotNullExpressionValue(SOC_MODEL, "SOC_MODEL");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String upperCase = SOC_MODEL.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                int iHashCode = upperCase.hashCode();
                for (int i10 : AAnYcst.LOW_SOC) {
                    if (i10 == iHashCode) {
                        return true;
                    }
                }
            }
            return false;
        }

        public MY3jR() {
        }
    }

    AAnYcst(int i10) {
        this.code = i10;
    }

    @JvmStatic
    public static final AAnYcst get() {
        return Provider.eszJ2B0a();
    }

    public static EnumEntries<AAnYcst> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = C2391AAnYcst.eszJ2B0a[ordinal()];
        if (i10 == 1) {
            return "LOW";
        }
        if (i10 == 2) {
            return "AVERAGE";
        }
        if (i10 == 3) {
            return "HIGH";
        }
        throw new NoWhenBranchMatchedException();
    }
}
