package p763z6;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p497q7.Lx1jI;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public enum MY3jR {
    UNKNOWN(0),
    LOW(1),
    AVERAGE(2),
    HIGH(3);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    public static final C2392MY3jR Companion = new C2392MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public static volatile MY3jR aXYSYCVY;
        public static volatile p763z6.RFQ3AA8 eLbhX59K;
        public static final AAnYcst eszJ2B0a = new AAnYcst();
        public static final int zDWsfFRp = 8;

        public final MY3jR aXYSYCVY(Context context) {
            boolean zMatches;
            boolean z10;
            boolean zMatches2;
            boolean z11;
            boolean zMatches3;
            String strHtsFy = Lx1jI.htsFy();
            if (strHtsFy == null) {
                return MY3jR.UNKNOWN;
            }
            p763z6.RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K(context);
            List listAXYSYCVY = rfq3aa8ELbhX59K.aXYSYCVY();
            boolean z12 = true;
            if (!(listAXYSYCVY instanceof Collection) || !listAXYSYCVY.isEmpty()) {
                Iterator it2 = listAXYSYCVY.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    try {
                        zMatches = new Regex((String) it2.next()).matches(strHtsFy);
                    } catch (Exception unused) {
                        zMatches = false;
                    }
                    if (zMatches) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
            if (z10) {
                return MY3jR.HIGH;
            }
            List listEszJ2B0a = rfq3aa8ELbhX59K.eszJ2B0a();
            if (!(listEszJ2B0a instanceof Collection) || !listEszJ2B0a.isEmpty()) {
                Iterator it3 = listEszJ2B0a.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z11 = false;
                        break;
                    }
                    try {
                        zMatches2 = new Regex((String) it3.next()).matches(strHtsFy);
                    } catch (Exception unused2) {
                        zMatches2 = false;
                    }
                    if (zMatches2) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
            if (z11) {
                return MY3jR.AVERAGE;
            }
            List listELbhX59K = rfq3aa8ELbhX59K.eLbhX59K();
            if ((listELbhX59K instanceof Collection) && listELbhX59K.isEmpty()) {
                z12 = false;
            } else {
                Iterator it4 = listELbhX59K.iterator();
                while (it4.hasNext()) {
                    try {
                        zMatches3 = new Regex((String) it4.next()).matches(strHtsFy);
                    } catch (Exception unused3) {
                        zMatches3 = false;
                    }
                    if (zMatches3) {
                    }
                }
                z12 = false;
            }
            return z12 ? MY3jR.LOW : MY3jR.UNKNOWN;
        }

        public final p763z6.RFQ3AA8 eLbhX59K(Context context) {
            p763z6.RFQ3AA8 rfq3aa8EszJ2B0a;
            p763z6.RFQ3AA8 rfq3aa8 = eLbhX59K;
            if (rfq3aa8 != null) {
                return rfq3aa8;
            }
            try {
                String strBsO5Vo = C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo("gpu_config_json", null, false);
                if (strBsO5Vo != null && (rfq3aa8EszJ2B0a = p763z6.RFQ3AA8.zDWsfFRp.eszJ2B0a(strBsO5Vo)) != null) {
                    eLbhX59K = rfq3aa8EszJ2B0a;
                    return rfq3aa8EszJ2B0a;
                }
            } catch (Exception unused) {
            }
            p763z6.RFQ3AA8 rfq3aa8AXYSYCVY = p763z6.RFQ3AA8.zDWsfFRp.aXYSYCVY();
            eLbhX59K = rfq3aa8AXYSYCVY;
            return rfq3aa8AXYSYCVY;
        }

        public final void eszJ2B0a(Context context) {
            try {
                C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).oZ7qYn("gpu_performance_class", false);
                aXYSYCVY = null;
            } catch (Exception unused) {
                aXYSYCVY = null;
            }
        }

        public final MY3jR ivfTYNl(Context context) {
            MY3jR next;
            try {
                C6.AAnYcst aAnYcstDUI84 = C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
                int iRJCQt16 = aAnYcstDUI84.rJCQt16("gpu_performance_class", -1, false);
                if (iRJCQt16 == -1) {
                    MY3jR mY3jRAXYSYCVY = aXYSYCVY(context);
                    aAnYcstDUI84.eTQUrp("gpu_performance_class", mY3jRAXYSYCVY.getCode(), false);
                    return mY3jRAXYSYCVY;
                }
                Iterator<MY3jR> it2 = MY3jR.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (next.getCode() != iRJCQt16);
                MY3jR mY3jR = next;
                return mY3jR == null ? MY3jR.UNKNOWN : mY3jR;
            } catch (Exception unused) {
                return aXYSYCVY(context);
            }
        }

        public final void osx7Pl0E(Context context, String configJson) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configJson, "configJson");
            synchronized (this) {
                try {
                    p763z6.RFQ3AA8 rfq3aa8EszJ2B0a = p763z6.RFQ3AA8.zDWsfFRp.eszJ2B0a(configJson);
                    if (rfq3aa8EszJ2B0a != null) {
                        C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).wtGiK9b("gpu_config_json", configJson, false);
                        eLbhX59K = rfq3aa8EszJ2B0a;
                        eszJ2B0a.eszJ2B0a(context);
                    }
                } catch (Exception unused) {
                }
                Unit unit = Unit.INSTANCE;
            }
        }

        public final MY3jR zDWsfFRp(Context context, boolean z10) {
            MY3jR mY3jRIvfTYNl;
            MY3jR mY3jRIvfTYNl2;
            Intrinsics.checkNotNullParameter(context, "context");
            if (z10) {
                synchronized (this) {
                    AAnYcst aAnYcst = eszJ2B0a;
                    aAnYcst.eszJ2B0a(context);
                    mY3jRIvfTYNl2 = aAnYcst.ivfTYNl(context);
                    aXYSYCVY = mY3jRIvfTYNl2;
                }
                return mY3jRIvfTYNl2;
            }
            MY3jR mY3jR = aXYSYCVY;
            if (mY3jR != null) {
                return mY3jR;
            }
            synchronized (this) {
                mY3jRIvfTYNl = aXYSYCVY;
                if (mY3jRIvfTYNl == null) {
                    mY3jRIvfTYNl = eszJ2B0a.ivfTYNl(context);
                    aXYSYCVY = mY3jRIvfTYNl;
                }
            }
            return mY3jRIvfTYNl;
        }
    }

    /* JADX INFO: renamed from: z6.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C2392MY3jR {
        public /* synthetic */ C2392MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ MY3jR eLbhX59K(C2392MY3jR c2392MY3jR, Context context, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return c2392MY3jR.aXYSYCVY(context, z10);
        }

        public final MY3jR aXYSYCVY(Context context, boolean z10) {
            Intrinsics.checkNotNullParameter(context, "context");
            return AAnYcst.eszJ2B0a.zDWsfFRp(context, z10);
        }

        public final MY3jR eszJ2B0a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return eLbhX59K(this, context, false, 2, null);
        }

        public final void zDWsfFRp(Context context, String configJson) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(configJson, "configJson");
            AAnYcst.eszJ2B0a.osx7Pl0E(context, configJson);
        }

        public C2392MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[MY3jR.values().length];
            try {
                iArr[MY3jR.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MY3jR.LOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MY3jR.AVERAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MY3jR.HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    MY3jR(int i10) {
        this.code = i10;
    }

    @JvmStatic
    public static final MY3jR get(Context context) {
        return Companion.eszJ2B0a(context);
    }

    public static EnumEntries<MY3jR> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final void setConfig(Context context, String str) {
        Companion.zDWsfFRp(context, str);
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i10 = RFQ3AA8.eszJ2B0a[ordinal()];
        if (i10 == 1) {
            return "UNKNOWN";
        }
        if (i10 == 2) {
            return "LOW";
        }
        if (i10 == 3) {
            return "AVERAGE";
        }
        if (i10 == 4) {
            return "HIGH";
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final MY3jR get(Context context, boolean z10) {
        return Companion.aXYSYCVY(context, z10);
    }
}
