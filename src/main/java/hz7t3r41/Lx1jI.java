package hz7t3r41;

import android.content.Context;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.ZwLPSrZ;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.OhhnIqrf;
import fxz8mb.NUIvmoc;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static final UvR31Td eszJ2B0a = MY3jR.eszJ2B0a;
    public static final long aXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 5, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements UvR31Td {
        public static final MY3jR eszJ2B0a = new MY3jR();

        public static final Unit aXYSYCVY(CuakH3s9.MY3jR mY3jR) {
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10) {
            return QLaNltKD.fJF5ikJ(qLaNltKD, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.uTIfLNK0(j10), null, new Function1() { // from class: hz7t3r41.JQAVH
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Lx1jI.MY3jR.aXYSYCVY((CuakH3s9.MY3jR) obj);
                }
            }, 4, null);
        }
    }

    public static final float aXYSYCVY(long j10, float f10) {
        return RangesKt.coerceIn(f10, fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10));
    }

    public static final bk1xwvoq.GU39Hcg dUI84(androidx.compose.ui.layout.Lx1jI lx1jI, SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-894086142, i10, -1, "coil3.compose.internal.rememberSizeResolver (utils.kt:86)");
        }
        boolean zAreEqual = Intrinsics.areEqual(lx1jI, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.dUI84());
        boolean zRtsRj = sFMiYa.rtsRj(zAreEqual);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zRtsRj || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = zAreEqual ? bk1xwvoq.GU39Hcg.eLbhX59K : new coil3.compose.JQAVH();
            sFMiYa.z3luKc(objSgXstV);
        }
        bk1xwvoq.GU39Hcg gU39Hcg = (bk1xwvoq.GU39Hcg) objSgXstV;
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return gU39Hcg;
    }

    public static final UjGBKKw eLbhX59K(CoroutineContext coroutineContext) {
        return (UjGBKKw) coroutineContext.get(UjGBKKw.njNibPNp);
    }

    public static final float eszJ2B0a(long j10, float f10) {
        return RangesKt.coerceIn(f10, fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10));
    }

    public static final long ivfTYNl() {
        return aXYSYCVY;
    }

    public static final void mTWLV(aa9a0.XbU7b xbU7b) {
        Object objZDWsfFRp = xbU7b.zDWsfFRp();
        if (objZDWsfFRp instanceof aa9a0.XbU7b.MY3jR) {
            uYRSwDm("ImageRequest.Builder", "Did you forget to call ImageRequest.Builder.build()?");
            throw new KotlinNothingValueException();
        }
        if (objZDWsfFRp instanceof ZwLPSrZ) {
            yxejkub("ImageBitmap", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (objZDWsfFRp instanceof androidx.compose.ui.graphics.vector.LNd998w) {
            yxejkub("ImageVector", null, 2, null);
            throw new KotlinNothingValueException();
        }
        if (objZDWsfFRp instanceof androidx.compose.ui.graphics.painter.LNd998w) {
            yxejkub("Painter", null, 2, null);
            throw new KotlinNothingValueException();
        }
        Bv3FS.eszJ2B0a(xbU7b);
    }

    public static final aa9a0.XbU7b oZ7qYn(Object obj, SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(1319639034);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1319639034, i10, -1, "coil3.compose.internal.requestOf (utils.kt:42)");
        }
        if (obj instanceof aa9a0.XbU7b) {
            sFMiYa.rJCQt16(1530922508);
            aa9a0.XbU7b xbU7b = (aa9a0.XbU7b) obj;
            sFMiYa.uYRSwDm();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return xbU7b;
        }
        sFMiYa.rJCQt16(1530961754);
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        boolean zMTWLV = sFMiYa.mTWLV(context) | sFMiYa.mTWLV(obj);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new aa9a0.XbU7b.MY3jR(context).eLbhX59K(obj).eszJ2B0a();
            sFMiYa.z3luKc(objSgXstV);
        }
        aa9a0.XbU7b xbU7b2 = (aa9a0.XbU7b) objSgXstV;
        sFMiYa.uYRSwDm();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return xbU7b2;
    }

    public static final coil3.compose.GU39Hcg osx7Pl0E(SFMiYa sFMiYa, int i10) {
        coil3.compose.GU39Hcg gU39Hcg;
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-2074249623, i10, -1, "coil3.compose.internal.previewHandler (utils.kt:218)");
        }
        if (((Boolean) sFMiYa.gA0EO(OhhnIqrf.eszJ2B0a())).booleanValue()) {
            sFMiYa.rJCQt16(2019071620);
            gU39Hcg = (coil3.compose.GU39Hcg) sFMiYa.gA0EO(coil3.compose.Gyx10a.eLbhX59K());
            sFMiYa.uYRSwDm();
        } else {
            sFMiYa.rJCQt16(2019129125);
            sFMiYa.uYRSwDm();
            gU39Hcg = null;
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return gU39Hcg;
    }

    public static final bk1xwvoq.N1vNRFSd q1ORKN(androidx.compose.ui.layout.Lx1jI lx1jI) {
        androidx.compose.ui.layout.Lx1jI.MY3jR mY3jR = androidx.compose.ui.layout.Lx1jI.eszJ2B0a;
        return (Intrinsics.areEqual(lx1jI, mY3jR.ivfTYNl()) || Intrinsics.areEqual(lx1jI, mY3jR.osx7Pl0E())) ? bk1xwvoq.N1vNRFSd.FIT : bk1xwvoq.N1vNRFSd.FILL;
    }

    public static final long qLLw0g(long j10) {
        int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat((int) (j10 >> 32)));
        return NUIvmoc.eLbhX59K((((long) MathKt.roundToInt(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iRoundToInt) << 32));
    }

    public static final aa9a0.XbU7b rjljd6i(Object obj, androidx.compose.ui.layout.Lx1jI lx1jI, SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-329318062);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-329318062, i10, -1, "coil3.compose.internal.requestOfWithSizeResolver (utils.kt:61)");
        }
        if (!(obj instanceof aa9a0.XbU7b)) {
            sFMiYa.rJCQt16(-1008549326);
            Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            bk1xwvoq.GU39Hcg gU39HcgDUI84 = dUI84(lx1jI, sFMiYa, (i10 >> 3) & 14);
            boolean zMTWLV = sFMiYa.mTWLV(context) | sFMiYa.mTWLV(obj) | sFMiYa.mTWLV(gU39HcgDUI84);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new aa9a0.XbU7b.MY3jR(context).eLbhX59K(obj).oZ7qYn(gU39HcgDUI84).eszJ2B0a();
                sFMiYa.z3luKc(objSgXstV);
            }
            aa9a0.XbU7b xbU7b = (aa9a0.XbU7b) objSgXstV;
            sFMiYa.uYRSwDm();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return xbU7b;
        }
        sFMiYa.rJCQt16(-1008895720);
        aa9a0.XbU7b xbU7b2 = (aa9a0.XbU7b) obj;
        if (xbU7b2.oZ7qYn().uTIfLNK0() != null) {
            sFMiYa.rJCQt16(-1008855668);
            sFMiYa.uYRSwDm();
            sFMiYa.uYRSwDm();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return xbU7b2;
        }
        sFMiYa.rJCQt16(-1008807494);
        bk1xwvoq.GU39Hcg gU39HcgDUI85 = dUI84(lx1jI, sFMiYa, (i10 >> 3) & 14);
        boolean zMTWLV2 = sFMiYa.mTWLV(xbU7b2) | sFMiYa.mTWLV(gU39HcgDUI85);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV2 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV2 = aa9a0.XbU7b.eTQUrp(xbU7b2, null, 1, null).oZ7qYn(gU39HcgDUI85).eszJ2B0a();
            sFMiYa.z3luKc(objSgXstV2);
        }
        aa9a0.XbU7b xbU7b3 = (aa9a0.XbU7b) objSgXstV2;
        sFMiYa.uYRSwDm();
        sFMiYa.uYRSwDm();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return xbU7b3;
    }

    public static final bk1xwvoq.XbU7b uTIfLNK0(long j10) {
        return new bk1xwvoq.XbU7b(zPJpxWz(fxz8mb.AAnYcst.q1ORKN(j10)), zPJpxWz(fxz8mb.AAnYcst.qLLw0g(j10)));
    }

    public static final Void uYRSwDm(String str, String str2) {
        throw new IllegalArgumentException("Unsupported type: " + str + ". " + str2);
    }

    public static /* synthetic */ Void yxejkub(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "If you wish to display this " + str + ", use androidx.compose.foundation.Image.";
        }
        return uYRSwDm(str, str2);
    }

    public static final UvR31Td zDWsfFRp() {
        return eszJ2B0a;
    }

    public static final bk1xwvoq.MY3jR zPJpxWz(int i10) {
        return i10 != Integer.MAX_VALUE ? bk1xwvoq.MY3jR.C0767MY3jR.eszJ2B0a(bk1xwvoq.AAnYcst.eszJ2B0a(i10)) : bk1xwvoq.MY3jR.AAnYcst.eszJ2B0a;
    }
}
