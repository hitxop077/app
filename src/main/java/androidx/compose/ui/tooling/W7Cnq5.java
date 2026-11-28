package androidx.compose.ui.tooling;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.OhhnIqrf;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ N1vNRFSd $compositionDataRecord;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(N1vNRFSd n1vNRFSd, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$compositionDataRecord = n1vNRFSd;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            W7Cnq5.eszJ2B0a(this.$compositionDataRecord, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static final void eszJ2B0a(N1vNRFSd n1vNRFSd, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1669497937);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(n1vNRFSd) : sFMiYaMK94T.aNB31q(n1vNRFSd) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1669497937, i11, -1, "androidx.compose.ui.tooling.Inspectable (Inspectable.android.kt:56)");
            }
            sFMiYaMK94T.ceTXybVl();
            Intrinsics.checkNotNull(n1vNRFSd, "null cannot be cast to non-null type androidx.compose.ui.tooling.CompositionDataRecordImpl");
            Set setEszJ2B0a = ((XbU7b) n1vNRFSd).eszJ2B0a();
            setEszJ2B0a.add(sFMiYaMK94T.ydGaB1bU());
            LksRT6.aXYSYCVY(new HTDmd[]{OhhnIqrf.eszJ2B0a().zDWsfFRp(Boolean.TRUE), ejcerpj.LNd998w.eszJ2B0a().zDWsfFRp(setEszJ2B0a)}, function2, sFMiYaMK94T, (i11 & 112) | HTDmd.rjljd6i);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(n1vNRFSd, function2, i10));
        }
    }
}
