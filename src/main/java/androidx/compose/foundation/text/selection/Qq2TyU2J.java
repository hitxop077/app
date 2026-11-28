package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.IJQvNt;
import androidx.compose.foundation.ZTkvew3;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.platform.CuakH3s9;
import androidx.compose.ui.platform.TPlO3;
import androidx.compose.ui.text.Kuh1mAB7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Qq2TyU2J {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function3 {
        final /* synthetic */ ZKBAd $manager;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.Qq2TyU2J$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0427AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ fxz8mb.LNd998w $density;
            final /* synthetic */ FjjWA4N $magnifierSize$delegate;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.Qq2TyU2J$AAnYcst$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0428AAnYcst extends Lambda implements Function1 {
                final /* synthetic */ fxz8mb.LNd998w $density;
                final /* synthetic */ FjjWA4N $magnifierSize$delegate;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0428AAnYcst(fxz8mb.LNd998w lNd998w, FjjWA4N fjjWA4N) {
                    super(1);
                    this.$density = lNd998w;
                    this.$magnifierSize$delegate = fjjWA4N;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m125invokeEaSLcWc(((fxz8mb.Lx1jI) obj).qLLw0g());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-EaSLcWc, reason: not valid java name */
                public final void m125invokeEaSLcWc(long j10) {
                    FjjWA4N fjjWA4N = this.$magnifierSize$delegate;
                    fxz8mb.LNd998w lNd998w = this.$density;
                    AAnYcst.invoke$lambda$2(fjjWA4N, fxz8mb.O5Z56VT6.eszJ2B0a(lNd998w.e0iijGfH(fxz8mb.Lx1jI.oZ7qYn(j10)), lNd998w.e0iijGfH(fxz8mb.Lx1jI.dUI84(j10))));
                }
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.Qq2TyU2J$AAnYcst$AAnYcst$MY3jR */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends Lambda implements Function1 {
                final /* synthetic */ Function0<fu36n3.W7Cnq5> $center;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(Function0<fu36n3.W7Cnq5> function0) {
                    super(1);
                    this.$center = function0;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return fu36n3.W7Cnq5.zDWsfFRp(m126invoketuRUvjQ((fxz8mb.LNd998w) obj));
                }

                /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
                public final long m126invoketuRUvjQ(fxz8mb.LNd998w lNd998w) {
                    return this.$center.invoke().bsO5Vo();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0427AAnYcst(fxz8mb.LNd998w lNd998w, FjjWA4N fjjWA4N) {
                super(1);
                this.$density = lNd998w;
                this.$magnifierSize$delegate = fjjWA4N;
            }

            @Override // kotlin.jvm.functions.Function1
            public final androidx.compose.ui.JQAVH invoke(Function0<fu36n3.W7Cnq5> function0) {
                return ZTkvew3.osx7Pl0E(androidx.compose.ui.JQAVH.eszJ2B0a, new MY3jR(function0), null, new C0428AAnYcst(this.$density, this.$magnifierSize$delegate), 0.0f, true, 0L, 0.0f, 0.0f, false, IJQvNt.eszJ2B0a.eszJ2B0a(), 490, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ FjjWA4N $magnifierSize$delegate;
            final /* synthetic */ ZKBAd $manager;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(ZKBAd zKBAd, FjjWA4N fjjWA4N) {
                super(0);
                this.$manager = zKBAd;
                this.$magnifierSize$delegate = fjjWA4N;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return fu36n3.W7Cnq5.zDWsfFRp(m127invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m127invokeF1C5BW0() {
                return EY5bX.aXYSYCVY(this.$manager, AAnYcst.invoke$lambda$1(this.$magnifierSize$delegate));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(ZKBAd zKBAd) {
            super(3);
            this.$manager = zKBAd;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final long invoke$lambda$1(FjjWA4N fjjWA4N) {
            return ((fxz8mb.NUIvmoc) fjjWA4N.getValue()).zPJpxWz();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$2(FjjWA4N fjjWA4N, long j10) {
            fjjWA4N.setValue(fxz8mb.NUIvmoc.aXYSYCVY(j10));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(1980580247);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1980580247, i10, -1, "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:48)");
            }
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(fxz8mb.NUIvmoc.aXYSYCVY(fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a()), null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            boolean zANB31q = sFMiYa.aNB31q(this.$manager);
            ZKBAd zKBAd = this.$manager;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(zKBAd, fjjWA4N);
                sFMiYa.z3luKc(objSgXstV2);
            }
            Function0 function0 = (Function0) objSgXstV2;
            boolean zMTWLV = sFMiYa.mTWLV(lNd998w);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new C0427AAnYcst(lNd998w, fjjWA4N);
                sFMiYa.z3luKc(objSgXstV3);
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = LksRT6.zDWsfFRp(jqavh, function0, (Function1) objSgXstV3);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhZDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.contextmenu.HicDZW $contextMenuState;
        final /* synthetic */ ZKBAd $this_contextMenuBuilder;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.contextmenu.HicDZW $state;
            final /* synthetic */ ZKBAd $this_contextMenuBuilder$inlined;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AAnYcst(androidx.compose.foundation.contextmenu.HicDZW hicDZW, ZKBAd zKBAd) {
                super(0);
                this.$state = hicDZW;
                this.$this_contextMenuBuilder$inlined = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m128invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m128invoke() {
                this.$this_contextMenuBuilder$inlined.yxejkub(false);
                androidx.compose.foundation.contextmenu.JQAVH.eszJ2B0a(this.$state);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.contextmenu.HicDZW $state;
            final /* synthetic */ ZKBAd $this_contextMenuBuilder$inlined;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(androidx.compose.foundation.contextmenu.HicDZW hicDZW, ZKBAd zKBAd) {
                super(0);
                this.$state = hicDZW;
                this.$this_contextMenuBuilder$inlined = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m129invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m129invoke() {
                this.$this_contextMenuBuilder$inlined.yiLiUsMh();
                androidx.compose.foundation.contextmenu.JQAVH.eszJ2B0a(this.$state);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.Qq2TyU2J$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0429MY3jR extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.contextmenu.HicDZW $state;
            final /* synthetic */ ZKBAd $this_contextMenuBuilder$inlined;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0429MY3jR(androidx.compose.foundation.contextmenu.HicDZW hicDZW, ZKBAd zKBAd) {
                super(0);
                this.$state = hicDZW;
                this.$this_contextMenuBuilder$inlined = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m130invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m130invoke() {
                this.$this_contextMenuBuilder$inlined.rtsRj();
                androidx.compose.foundation.contextmenu.JQAVH.eszJ2B0a(this.$state);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function0 {
            final /* synthetic */ androidx.compose.foundation.contextmenu.HicDZW $state;
            final /* synthetic */ ZKBAd $this_contextMenuBuilder$inlined;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RFQ3AA8(androidx.compose.foundation.contextmenu.HicDZW hicDZW, ZKBAd zKBAd) {
                super(0);
                this.$state = hicDZW;
                this.$this_contextMenuBuilder$inlined = zKBAd;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m131invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m131invoke() {
                this.$this_contextMenuBuilder$inlined.hOK23P5();
                androidx.compose.foundation.contextmenu.JQAVH.eszJ2B0a(this.$state);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(ZKBAd zKBAd, androidx.compose.foundation.contextmenu.HicDZW hicDZW) {
            super(1);
            this.$this_contextMenuBuilder = zKBAd;
            this.$contextMenuState = hicDZW;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.foundation.contextmenu.W7Cnq5) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.contextmenu.W7Cnq5 w7Cnq5) {
            TPlO3 tPlO3EImdmIyv;
            boolean z10 = this.$this_contextMenuBuilder.fIz14cTt() instanceof androidx.compose.ui.text.input.I1KGSb0S;
            boolean zOZ7qYn = Kuh1mAB7.oZ7qYn(this.$this_contextMenuBuilder.aNB31q().dUI84());
            androidx.compose.foundation.contextmenu.HicDZW hicDZW = this.$contextMenuState;
            androidx.compose.foundation.contextmenu.W7Cnq5.zDWsfFRp(w7Cnq5, new androidx.compose.foundation.text.HicDZW(androidx.compose.foundation.text.I1KGSb0S.Cut), null, (zOZ7qYn || !this.$this_contextMenuBuilder.jdF33N() || z10) ? false : true, null, new C0429MY3jR(hicDZW, this.$this_contextMenuBuilder), 10, null);
            androidx.compose.foundation.contextmenu.HicDZW hicDZW2 = this.$contextMenuState;
            androidx.compose.foundation.contextmenu.W7Cnq5.zDWsfFRp(w7Cnq5, new androidx.compose.foundation.text.HicDZW(androidx.compose.foundation.text.I1KGSb0S.Copy), null, (zOZ7qYn || z10) ? false : true, null, new AAnYcst(hicDZW2, this.$this_contextMenuBuilder), 10, null);
            androidx.compose.foundation.contextmenu.HicDZW hicDZW3 = this.$contextMenuState;
            androidx.compose.foundation.contextmenu.W7Cnq5.zDWsfFRp(w7Cnq5, new androidx.compose.foundation.text.HicDZW(androidx.compose.foundation.text.I1KGSb0S.Paste), null, this.$this_contextMenuBuilder.jdF33N() && (tPlO3EImdmIyv = this.$this_contextMenuBuilder.eImdmIyv()) != null && tPlO3EImdmIyv.eszJ2B0a(), null, new RFQ3AA8(hicDZW3, this.$this_contextMenuBuilder), 10, null);
            androidx.compose.foundation.contextmenu.HicDZW hicDZW4 = this.$contextMenuState;
            androidx.compose.foundation.contextmenu.W7Cnq5.zDWsfFRp(w7Cnq5, new androidx.compose.foundation.text.HicDZW(androidx.compose.foundation.text.I1KGSb0S.SelectAll), null, Kuh1mAB7.zPJpxWz(this.$this_contextMenuBuilder.aNB31q().dUI84()) != this.$this_contextMenuBuilder.aNB31q().oZ7qYn().length(), null, new LNd998w(hicDZW4, this.$this_contextMenuBuilder), 10, null);
        }
    }

    public static final boolean aXYSYCVY(androidx.compose.ui.input.pointer.U080F u080f) {
        return false;
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, ZKBAd zKBAd) {
        return !ZTkvew3.zDWsfFRp(0, 1, null) ? jqavh : androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new AAnYcst(zKBAd), 1, null);
    }

    public static final Function1 eszJ2B0a(ZKBAd zKBAd, androidx.compose.foundation.contextmenu.HicDZW hicDZW) {
        return new MY3jR(zKBAd, hicDZW);
    }
}
