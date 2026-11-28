package androidx.activity.compose;

import androidx.activity.EY5bX;
import androidx.activity.RNKsLmd;
import androidx.activity.ZKBAd;
import androidx.compose.runtime.CWlPQz9u;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.O0DWnU;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.RkdvoZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ LNd998w $backCallback;
        final /* synthetic */ EY5bX $backDispatcher;
        final /* synthetic */ RkdvoZ $lifecycleOwner;

        /* JADX INFO: renamed from: androidx.activity.compose.MY3jR$AAnYcst$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0284MY3jR implements UvR31Td {
            public final /* synthetic */ LNd998w eszJ2B0a;

            public C0284MY3jR(LNd998w lNd998w) {
                this.eszJ2B0a = lNd998w;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.remove();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(EY5bX eY5bX, RkdvoZ rkdvoZ, LNd998w lNd998w) {
            super(1);
            this.$backDispatcher = eY5bX;
            this.$lifecycleOwner = rkdvoZ;
            this.$backCallback = lNd998w;
        }

        @Override // kotlin.jvm.functions.Function1
        public final UvR31Td invoke(O0DWnU o0DWnU) {
            this.$backDispatcher.rjljd6i(this.$lifecycleOwner, this.$backCallback);
            return new C0284MY3jR(this.$backCallback);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ZKBAd {
        public final /* synthetic */ QwG7ExJ eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(boolean z10, QwG7ExJ qwG7ExJ) {
            super(z10);
            this.eszJ2B0a = qwG7ExJ;
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            MY3jR.aXYSYCVY(this.eszJ2B0a).invoke();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.compose.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0285MY3jR extends Lambda implements Function0 {
        final /* synthetic */ LNd998w $backCallback;
        final /* synthetic */ boolean $enabled;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0285MY3jR(LNd998w lNd998w, boolean z10) {
            super(0);
            this.$backCallback = lNd998w;
            this.$enabled = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m8invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8invoke() {
            this.$backCallback.setEnabled(this.$enabled);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function0<Unit> $onBack;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(boolean z10, Function0<Unit> function0, int i10, int i11) {
            super(2);
            this.$enabled = z10;
            this.$onBack = function0;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(SFMiYa sFMiYa, int i10) {
            MY3jR.eszJ2B0a(this.$enabled, this.$onBack, sFMiYa, FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    public static final Function0 aXYSYCVY(QwG7ExJ qwG7ExJ) {
        return (Function0) qwG7ExJ.getValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void eszJ2B0a(boolean z10, Function0 function0, SFMiYa sFMiYa, int i10, int i11) {
        int i12;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-361453782);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.rtsRj(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                z10 = true;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-361453782, i12, -1, "androidx.activity.compose.BackHandler (BackHandler.kt:81)");
            }
            QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function0, sFMiYaMK94T, (i12 >> 3) & 14);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new LNd998w(z10, qwG7ExJJAM6dcNA);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            LNd998w lNd998w = (LNd998w) objSgXstV;
            boolean z11 = (i12 & 14) == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new C0285MY3jR(lNd998w, z10);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            CWlPQz9u.rjljd6i((Function0) objSgXstV2, sFMiYaMK94T, 0);
            RNKsLmd rNKsLmdEszJ2B0a = N1vNRFSd.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
            if (rNKsLmdEszJ2B0a == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            EY5bX onBackPressedDispatcher = rNKsLmdEszJ2B0a.getOnBackPressedDispatcher();
            RkdvoZ rkdvoZ = (RkdvoZ) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            boolean zANB31q = sFMiYaMK94T.aNB31q(onBackPressedDispatcher) | sFMiYaMK94T.aNB31q(rkdvoZ);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new AAnYcst(onBackPressedDispatcher, rkdvoZ, lNd998w);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            CWlPQz9u.aXYSYCVY(rkdvoZ, onBackPressedDispatcher, (Function1) objSgXstV3, sFMiYaMK94T, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(z10, function0, i10, i11));
        }
    }
}
