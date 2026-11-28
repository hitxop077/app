package androidx.compose.ui;

import androidx.compose.ui.platform.Ctz0A;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.SFMiYa $this_materializeImpl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(androidx.compose.runtime.SFMiYa sFMiYa) {
            super(2);
            this.$this_materializeImpl = sFMiYa;
        }

        @Override // kotlin.jvm.functions.Function2
        public final JQAVH invoke(JQAVH jqavh, JQAVH.AAnYcst aAnYcst) {
            boolean z10 = aAnYcst instanceof W7Cnq5;
            JQAVH jqavhIvfTYNl = aAnYcst;
            if (z10) {
                Function3 function3ZDWsfFRp = ((W7Cnq5) aAnYcst).zDWsfFRp();
                Intrinsics.checkNotNull(function3ZDWsfFRp, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
                jqavhIvfTYNl = GU39Hcg.ivfTYNl(this.$this_materializeImpl, (JQAVH) ((Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(function3ZDWsfFRp, 3)).invoke(JQAVH.eszJ2B0a, this.$this_materializeImpl, 0));
            }
            return jqavh.ivfTYNl(jqavhIvfTYNl);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(JQAVH.AAnYcst aAnYcst) {
            return Boolean.valueOf(!(aAnYcst instanceof W7Cnq5));
        }
    }

    public static final JQAVH aXYSYCVY(JQAVH jqavh, Function1 function1, Function3 function3) {
        return jqavh.ivfTYNl(new W7Cnq5(function1, function3));
    }

    public static final JQAVH dUI84(androidx.compose.runtime.SFMiYa sFMiYa, JQAVH jqavh) {
        return jqavh == JQAVH.eszJ2B0a ? jqavh : osx7Pl0E(sFMiYa, new CompositionLocalMapInjectionElement(sFMiYa.zDWsfFRp()).ivfTYNl(jqavh));
    }

    public static /* synthetic */ JQAVH eLbhX59K(JQAVH jqavh, Function1 function1, Function3 function3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = Ctz0A.eszJ2B0a();
        }
        return aXYSYCVY(jqavh, function1, function3);
    }

    public static final JQAVH ivfTYNl(androidx.compose.runtime.SFMiYa sFMiYa, JQAVH jqavh) {
        if (jqavh.aXYSYCVY(MY3jR.INSTANCE)) {
            return jqavh;
        }
        sFMiYa.myMyVU(1219399079);
        JQAVH jqavh2 = (JQAVH) jqavh.eszJ2B0a(JQAVH.eszJ2B0a, new AAnYcst(sFMiYa));
        sFMiYa.bzHsCEa();
        return jqavh2;
    }

    public static final JQAVH osx7Pl0E(androidx.compose.runtime.SFMiYa sFMiYa, JQAVH jqavh) {
        sFMiYa.rJCQt16(439770924);
        JQAVH jqavhIvfTYNl = ivfTYNl(sFMiYa, jqavh);
        sFMiYa.uYRSwDm();
        return jqavhIvfTYNl;
    }
}
