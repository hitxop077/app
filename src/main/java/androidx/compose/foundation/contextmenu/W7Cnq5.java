package androidx.compose.foundation.contextmenu;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.snapshots.Jg4Z0Io9;
import androidx.compose.ui.graphics.ANa7XE;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final Jg4Z0Io9 eszJ2B0a = SvaBAkIt.osx7Pl0E();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function2<SFMiYa, Integer, String> $label;
        final /* synthetic */ Function3<ANa7XE, SFMiYa, Integer, Unit> $leadingIcon;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function0<Unit> $onClick;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function2<? super SFMiYa, ? super Integer, String> function2, boolean z10, androidx.compose.ui.JQAVH jqavh, Function3<? super ANa7XE, ? super SFMiYa, ? super Integer, Unit> function3, Function0<Unit> function0) {
            super(3);
            this.$label = function2;
            this.$enabled = z10;
            this.$modifier = jqavh;
            this.$leadingIcon = function3;
            this.$onClick = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            invoke((androidx.compose.foundation.contextmenu.AAnYcst) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, SFMiYa sFMiYa, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= sFMiYa.mTWLV(aAnYcst) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(262103052, i10, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.item.<anonymous> (ContextMenuUi.android.kt:275)");
            }
            String strInvoke = this.$label.invoke(sFMiYa, 0);
            if (StringsKt.isBlank(strInvoke)) {
                throw new IllegalStateException("Label must not be blank");
            }
            Lx1jI.aXYSYCVY(strInvoke, this.$enabled, aAnYcst, this.$modifier, this.$leadingIcon, this.$onClick, sFMiYa, (i10 << 6) & 896, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ androidx.compose.foundation.contextmenu.AAnYcst $colors;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, int i10) {
            super(2);
            this.$colors = aAnYcst;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            W7Cnq5.this.eszJ2B0a(this.$colors, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static /* synthetic */ void zDWsfFRp(W7Cnq5 w7Cnq5, Function2 function2, androidx.compose.ui.JQAVH jqavh, boolean z10, Function3 function3, Function0 function0, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
        }
        androidx.compose.ui.JQAVH jqavh2 = jqavh;
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            function3 = null;
        }
        w7Cnq5.eLbhX59K(function2, jqavh2, z11, function3, function0);
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a.clear();
    }

    public final void eLbhX59K(Function2 function2, androidx.compose.ui.JQAVH jqavh, boolean z10, Function3 function3, Function0 function0) {
        this.eszJ2B0a.add(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(262103052, true, new AAnYcst(function2, z10, jqavh, function3, function0)));
    }

    public final void eszJ2B0a(androidx.compose.foundation.contextmenu.AAnYcst aAnYcst, SFMiYa sFMiYa, int i10) {
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1320309496);
        int i11 = (i10 & 6) == 0 ? (sFMiYaMK94T.mTWLV(aAnYcst) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1320309496, i11, -1, "androidx.compose.foundation.contextmenu.ContextMenuScope.Content (ContextMenuUi.android.kt:233)");
            }
            Jg4Z0Io9 jg4Z0Io9 = this.eszJ2B0a;
            int size = jg4Z0Io9.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((Function3) jg4Z0Io9.get(i12)).invoke(aAnYcst, sFMiYaMK94T, Integer.valueOf(i11 & 14));
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(aAnYcst, i10));
        }
    }
}
