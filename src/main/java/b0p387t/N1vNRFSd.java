package b0p387t;

import aa9a0.SFMiYa;
import aa9a0.VI3TfJlk;
import coil3.NUIvmoc;
import coil3.util.GMtmhHQ;
import coil3.util.O5Z56VT6;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd {
    public static final MY3jR eLbhX59K = new MY3jR(null);
    public final VI3TfJlk aXYSYCVY;
    public final NUIvmoc eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class AAnYcst {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[bk1xwvoq.N1vNRFSd.values().length];
            try {
                iArr[bk1xwvoq.N1vNRFSd.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bk1xwvoq.N1vNRFSd.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[bk1xwvoq.RFQ3AA8.values().length];
            try {
                iArr2[bk1xwvoq.RFQ3AA8.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[bk1xwvoq.RFQ3AA8.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            aXYSYCVY = iArr2;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public N1vNRFSd(NUIvmoc nUIvmoc, VI3TfJlk vI3TfJlk, O5Z56VT6 o5z56vt6) {
        this.eszJ2B0a = nUIvmoc;
        this.aXYSYCVY = vI3TfJlk;
    }

    public final String aXYSYCVY(LNd998w.RFQ3AA8 rfq3aa8) {
        Object obj = rfq3aa8.eszJ2B0a().get("coil#disk_cache_key");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final aa9a0.NUIvmoc dUI84(coil3.intercept.LNd998w.MY3jR mY3jR, aa9a0.XbU7b xbU7b, LNd998w.AAnYcst aAnYcst, LNd998w.RFQ3AA8 rfq3aa8) {
        return new aa9a0.NUIvmoc(rfq3aa8.aXYSYCVY(), xbU7b, coil3.decode.XbU7b.MEMORY_CACHE, aAnYcst, aXYSYCVY(rfq3aa8), ivfTYNl(rfq3aa8), GMtmhHQ.yxejkub(mY3jR));
    }

    public final boolean eLbhX59K(aa9a0.XbU7b xbU7b, LNd998w.AAnYcst aAnYcst, LNd998w.RFQ3AA8 rfq3aa8, bk1xwvoq.XbU7b xbU7b2, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        if (this.aXYSYCVY.eszJ2B0a(xbU7b, rfq3aa8)) {
            return zDWsfFRp(xbU7b, aAnYcst, rfq3aa8, xbU7b2, n1vNRFSd);
        }
        return false;
    }

    public final LNd998w.RFQ3AA8 eszJ2B0a(aa9a0.XbU7b xbU7b, LNd998w.AAnYcst aAnYcst, bk1xwvoq.XbU7b xbU7b2, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        if (!xbU7b.rtsRj().getReadEnabled()) {
            return null;
        }
        LNd998w lNd998wELbhX59K = this.eszJ2B0a.eLbhX59K();
        LNd998w.RFQ3AA8 rfq3aa8EszJ2B0a = lNd998wELbhX59K != null ? lNd998wELbhX59K.eszJ2B0a(aAnYcst) : null;
        if (rfq3aa8EszJ2B0a == null || !eLbhX59K(xbU7b, aAnYcst, rfq3aa8EszJ2B0a, xbU7b2, n1vNRFSd)) {
            return null;
        }
        return rfq3aa8EszJ2B0a;
    }

    public final boolean ivfTYNl(LNd998w.RFQ3AA8 rfq3aa8) {
        Object obj = rfq3aa8.eszJ2B0a().get("coil#is_sampled");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean oZ7qYn(LNd998w.AAnYcst aAnYcst, aa9a0.XbU7b xbU7b, coil3.intercept.MY3jR.AAnYcst aAnYcst2) {
        LNd998w lNd998wELbhX59K;
        if (aAnYcst == null || !xbU7b.rtsRj().getWriteEnabled() || !aAnYcst2.ivfTYNl().eszJ2B0a() || (lNd998wELbhX59K = this.eszJ2B0a.eLbhX59K()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aAnYcst2.osx7Pl0E()));
        String strZDWsfFRp = aAnYcst2.zDWsfFRp();
        if (strZDWsfFRp != null) {
            linkedHashMap.put("coil#disk_cache_key", strZDWsfFRp);
        }
        lNd998wELbhX59K.ivfTYNl(aAnYcst, new LNd998w.RFQ3AA8(aAnYcst2.ivfTYNl(), linkedHashMap));
        return true;
    }

    public final LNd998w.AAnYcst osx7Pl0E(aa9a0.XbU7b xbU7b, Object obj, SFMiYa sFMiYa, coil3.JQAVH jqavh) {
        if (xbU7b.rJCQt16() != null) {
            return new LNd998w.AAnYcst(xbU7b.rJCQt16(), xbU7b.jAM6dcNA());
        }
        jqavh.zPJpxWz(xbU7b, obj);
        String strMTWLV = GMtmhHQ.mTWLV(this.eszJ2B0a.getComponents(), obj, sFMiYa, null, "MemoryCacheService");
        jqavh.rjljd6i(xbU7b, strMTWLV);
        if (strMTWLV == null) {
            return null;
        }
        if (aa9a0.W7Cnq5.osx7Pl0E(xbU7b).isEmpty()) {
            return new LNd998w.AAnYcst(strMTWLV, xbU7b.jAM6dcNA());
        }
        Map mutableMap = MapsKt.toMutableMap(xbU7b.jAM6dcNA());
        mutableMap.put("coil#size", sFMiYa.qLLw0g().toString());
        return new LNd998w.AAnYcst(strMTWLV, mutableMap);
    }

    public final boolean zDWsfFRp(aa9a0.XbU7b xbU7b, LNd998w.AAnYcst aAnYcst, LNd998w.RFQ3AA8 rfq3aa8, bk1xwvoq.XbU7b xbU7b2, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        int iAbs;
        String str = (String) aAnYcst.eszJ2B0a().get("coil#size");
        if (str != null) {
            return Intrinsics.areEqual(str, xbU7b2.toString());
        }
        if (!ivfTYNl(rfq3aa8) && (bk1xwvoq.W7Cnq5.aXYSYCVY(xbU7b2) || xbU7b.bsO5Vo() == bk1xwvoq.RFQ3AA8.INEXACT)) {
            return true;
        }
        int width = rfq3aa8.aXYSYCVY().getWidth();
        int height = rfq3aa8.aXYSYCVY().getHeight();
        bk1xwvoq.XbU7b xbU7bZDWsfFRp = rfq3aa8.aXYSYCVY() instanceof coil3.MY3jR ? aa9a0.W7Cnq5.zDWsfFRp(xbU7b) : bk1xwvoq.XbU7b.zDWsfFRp;
        bk1xwvoq.MY3jR mY3jRAXYSYCVY = xbU7b2.aXYSYCVY();
        int iOsx7Pl0E = mY3jRAXYSYCVY instanceof bk1xwvoq.MY3jR.C0767MY3jR ? ((bk1xwvoq.MY3jR.C0767MY3jR) mY3jRAXYSYCVY).osx7Pl0E() : Integer.MAX_VALUE;
        bk1xwvoq.MY3jR mY3jRAXYSYCVY2 = xbU7bZDWsfFRp.aXYSYCVY();
        int iMin = Math.min(iOsx7Pl0E, mY3jRAXYSYCVY2 instanceof bk1xwvoq.MY3jR.C0767MY3jR ? ((bk1xwvoq.MY3jR.C0767MY3jR) mY3jRAXYSYCVY2).osx7Pl0E() : Integer.MAX_VALUE);
        bk1xwvoq.MY3jR mY3jREszJ2B0a = xbU7b2.eszJ2B0a();
        int iOsx7Pl0E2 = mY3jREszJ2B0a instanceof bk1xwvoq.MY3jR.C0767MY3jR ? ((bk1xwvoq.MY3jR.C0767MY3jR) mY3jREszJ2B0a).osx7Pl0E() : Integer.MAX_VALUE;
        bk1xwvoq.MY3jR mY3jREszJ2B0a2 = xbU7bZDWsfFRp.eszJ2B0a();
        int iMin2 = Math.min(iOsx7Pl0E2, mY3jREszJ2B0a2 instanceof bk1xwvoq.MY3jR.C0767MY3jR ? ((bk1xwvoq.MY3jR.C0767MY3jR) mY3jREszJ2B0a2).osx7Pl0E() : Integer.MAX_VALUE);
        double d10 = ((double) iMin) / ((double) width);
        double d11 = ((double) iMin2) / ((double) height);
        int i10 = AAnYcst.eszJ2B0a[((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? bk1xwvoq.N1vNRFSd.FIT : n1vNRFSd).ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (d10 < d11) {
                iAbs = Math.abs(iMin - width);
            } else {
                iAbs = Math.abs(iMin2 - height);
                d10 = d11;
            }
        } else if (d10 > d11) {
            iAbs = Math.abs(iMin - width);
        } else {
            iAbs = Math.abs(iMin2 - height);
            d10 = d11;
        }
        if (iAbs <= 1) {
            return true;
        }
        int i11 = AAnYcst.aXYSYCVY[xbU7b.bsO5Vo().ordinal()];
        if (i11 == 1) {
            return d10 == 1.0d;
        }
        if (i11 == 2) {
            return d10 <= 1.0d;
        }
        throw new NoWhenBranchMatchedException();
    }
}
