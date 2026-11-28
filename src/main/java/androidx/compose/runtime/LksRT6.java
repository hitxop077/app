package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<SFMiYa, Integer, Unit> $content;
        final /* synthetic */ HTDmd $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(HTDmd hTDmd, Function2<? super SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$value = hTDmd;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            LksRT6.eszJ2B0a(this.$value, this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<SFMiYa, Integer, Unit> $content;
        final /* synthetic */ HTDmd[] $values;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(HTDmd[] hTDmdArr, Function2<? super SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$values = hTDmdArr;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            HTDmd[] hTDmdArr = this.$values;
            LksRT6.aXYSYCVY((HTDmd[]) Arrays.copyOf(hTDmdArr, hTDmdArr.length), this.$content, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    public static final void aXYSYCVY(HTDmd[] hTDmdArr, Function2 function2, SFMiYa sFMiYa, int i10) {
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1390796515);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1390796515, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:377)");
        }
        sFMiYaMK94T.jAM6dcNA(hTDmdArr);
        function2.invoke(sFMiYaMK94T, Integer.valueOf((i10 >> 3) & 14));
        sFMiYaMK94T.hOK23P5();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new MY3jR(hTDmdArr, function2, i10));
        }
    }

    public static final HUx1xD eLbhX59K(KeEzd6Yp keEzd6Yp, Function0 function0) {
        return new QLaNltKD(keEzd6Yp, function0);
    }

    public static final void eszJ2B0a(HTDmd hTDmd, Function2 function2, SFMiYa sFMiYa, int i10) {
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1350970552);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1350970552, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:398)");
        }
        sFMiYaMK94T.m7KrVcu(hTDmd);
        function2.invoke(sFMiYaMK94T, Integer.valueOf((i10 >> 3) & 14));
        sFMiYaMK94T.osx7Pl0E();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new AAnYcst(hTDmd, function2, i10));
        }
    }

    public static final HUx1xD ivfTYNl(Function1 function1) {
        return new GMtmhHQ(function1);
    }

    public static final HUx1xD osx7Pl0E(Function0 function0) {
        return new JyjRhy(function0);
    }

    public static /* synthetic */ HUx1xD zDWsfFRp(KeEzd6Yp keEzd6Yp, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            keEzd6Yp = SvaBAkIt.oyaOvpOs();
        }
        return eLbhX59K(keEzd6Yp, function0);
    }
}
