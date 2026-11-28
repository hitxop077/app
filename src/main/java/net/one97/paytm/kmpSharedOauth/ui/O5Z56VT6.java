package net.one97.paytm.kmpSharedOauth.ui;

import androidx.compose.material3.I1KGSb0S;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.graphics.IvVqPzQ;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class O5Z56VT6 {
    public static final androidx.compose.material3.NUIvmoc eszJ2B0a = androidx.compose.material3.O5Z56VT6.zPJpxWz(IvVqPzQ.zDWsfFRp(4282549748L), IvVqPzQ.zDWsfFRp(4294967295L), 0, 0, 0, IvVqPzQ.zDWsfFRp(4282466884L), IvVqPzQ.zDWsfFRp(4294967295L), 0, 0, 0, 0, 0, 0, IvVqPzQ.zDWsfFRp(4294967295L), IvVqPzQ.zDWsfFRp(4293718776L), IvVqPzQ.zDWsfFRp(4294967295L), IvVqPzQ.zDWsfFRp(4278190080L), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -122980, 15, null);

    public static final void aXYSYCVY(Function2 content, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final Function2 function2;
        Intrinsics.checkNotNullParameter(content, "content");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1493050949);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function2 = content;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1493050949, i11, -1, "net.one97.paytm.kmpSharedOauth.ui.GoogleSignInTheme (GoogleSignInTheme.kt:20)");
            }
            function2 = content;
            I1KGSb0S.eszJ2B0a(eszJ2B0a, null, null, function2, sFMiYaMK94T, ((i11 << 9) & 7168) | 6, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.kmpSharedOauth.ui.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return O5Z56VT6.eLbhX59K(function2, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(Function2 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aXYSYCVY(function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
