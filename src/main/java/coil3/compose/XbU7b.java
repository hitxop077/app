package coil3.compose;

import android.os.Trace;
import androidx.compose.runtime.CWlPQz9u;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final N1vNRFSd aXYSYCVY(hz7t3r41.RFQ3AA8 rfq3aa8, Function1 function1, Function1 function2, androidx.compose.ui.layout.Lx1jI lx1jI, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1242991349);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1242991349, i11, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:128)");
        }
        Trace.beginSection("rememberAsyncImagePainter");
        try {
            aa9a0.XbU7b xbU7bOZ7qYn = hz7t3r41.Lx1jI.oZ7qYn(rfq3aa8.aXYSYCVY(), sFMiYa, 0);
            hz7t3r41.Lx1jI.mTWLV(xbU7bOZ7qYn);
            N1vNRFSd.AAnYcst aAnYcst = new N1vNRFSd.AAnYcst(rfq3aa8.eszJ2B0a(), xbU7bOZ7qYn, rfq3aa8.eLbhX59K());
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new N1vNRFSd(aAnYcst);
                sFMiYa.z3luKc(objSgXstV);
            }
            N1vNRFSd n1vNRFSd = (N1vNRFSd) objSgXstV;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa);
                sFMiYa.z3luKc(objSgXstV2);
            }
            n1vNRFSd.gA0EO((QLaNltKD) objSgXstV2);
            n1vNRFSd.fk0tr(function1);
            n1vNRFSd.eTQUrp(function2);
            n1vNRFSd.c1pvtY(lx1jI);
            n1vNRFSd.mK94T(i10);
            n1vNRFSd.wtGiK9b(hz7t3r41.Lx1jI.osx7Pl0E(sFMiYa, 0));
            n1vNRFSd.z3luKc(aAnYcst);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return n1vNRFSd;
        } finally {
            Trace.endSection();
        }
    }

    public static final N1vNRFSd eszJ2B0a(Object obj, coil3.NUIvmoc nUIvmoc, Function1 function1, Function1 function2, androidx.compose.ui.layout.Lx1jI lx1jI, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        if ((i12 & 4) != 0) {
            function1 = N1vNRFSd.c7YX1WU9.eszJ2B0a();
        }
        Function1 function3 = function1;
        if ((i12 & 8) != 0) {
            function2 = null;
        }
        Function1 function4 = function2;
        if ((i12 & 16) != 0) {
            lx1jI = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl();
        }
        androidx.compose.ui.layout.Lx1jI lx1jI2 = lx1jI;
        if ((i12 & 32) != 0) {
            i10 = androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY();
        }
        int i13 = i10;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1066092719, i11, -1, "coil3.compose.rememberAsyncImagePainter (AsyncImagePainter.kt:113)");
        }
        N1vNRFSd n1vNRFSdAXYSYCVY = aXYSYCVY(new hz7t3r41.RFQ3AA8(obj, (RFQ3AA8) sFMiYa.gA0EO(U080F.eLbhX59K()), nUIvmoc), function3, function4, lx1jI2, i13, sFMiYa, (i11 >> 3) & 65520);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return n1vNRFSdAXYSYCVY;
    }
}
