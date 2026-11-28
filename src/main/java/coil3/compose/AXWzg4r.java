package coil3.compose;

import android.content.Context;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import coil3.AliKj1I;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {
    public static final void eszJ2B0a(Object obj, String str, androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, androidx.compose.ui.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Lx1jI lx1jI, float f10, CpUzy cpUzy, int i10, boolean z10, Function3 function3, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12, int i13) {
        androidx.compose.ui.JQAVH jqavh2 = (i13 & 4) != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh;
        Function1 function1EszJ2B0a = (i13 & 8) != 0 ? N1vNRFSd.c7YX1WU9.eszJ2B0a() : function1;
        Function1 function4 = (i13 & 16) != 0 ? null : function2;
        androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = (i13 & 32) != 0 ? androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl() : rfq3aa8;
        androidx.compose.ui.layout.Lx1jI lx1jIIvfTYNl = (i13 & 64) != 0 ? androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl() : lx1jI;
        float f11 = (i13 & 128) != 0 ? 1.0f : f10;
        CpUzy cpUzy2 = (i13 & 256) != 0 ? null : cpUzy;
        int iAXYSYCVY = (i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? androidx.compose.ui.graphics.drawscope.XbU7b.osx7Pl0E.aXYSYCVY() : i10;
        boolean z11 = (i13 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? true : z10;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(19935049, i11, i12, "coil3.compose.SubcomposeAsyncImage (SingletonSubcomposeAsyncImage.kt:127)");
        }
        int i14 = i11 << 3;
        int i15 = i12 << 3;
        XR9Xco.eLbhX59K(obj, str, AliKj1I.eszJ2B0a((Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84())), jqavh2, function1EszJ2B0a, function4, rfq3aa8IvfTYNl, lx1jIIvfTYNl, f11, cpUzy2, iAXYSYCVY, z11, function3, sFMiYa, (i11 & 126) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14) | (234881024 & i14) | (i14 & 1879048192), ((i11 >> 27) & 14) | (i15 & 112) | (i15 & 896), 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
