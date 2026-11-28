package androidx.compose.foundation.text;

import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZQB7k {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource$inlined;
        final /* synthetic */ AL02fFI $scrollerPosition$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(AL02fFI aL02fFI, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10) {
            super(1);
            this.$scrollerPosition$inlined = aL02fFI;
            this.$interactionSource$inlined = vVpVRy;
            this.$enabled$inlined = z10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.MY3jR.eszJ2B0a(obj);
            invoke((MCUSO) null);
            return Unit.INSTANCE;
        }

        public final void invoke(MCUSO mcuso) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.compose.foundation.gestures.AliKj1I.values().length];
            try {
                iArr[androidx.compose.foundation.gestures.AliKj1I.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.foundation.gestures.AliKj1I.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ androidx.compose.foundation.interaction.VVpVRy $interactionSource;
        final /* synthetic */ AL02fFI $scrollerPosition;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements androidx.compose.foundation.gestures.UvR31Td {
            public final QwG7ExJ aXYSYCVY;
            public final QwG7ExJ eLbhX59K;
            public final /* synthetic */ androidx.compose.foundation.gestures.UvR31Td eszJ2B0a;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.ZQB7k$RFQ3AA8$AAnYcst$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C0401AAnYcst extends Lambda implements Function0 {
                final /* synthetic */ AL02fFI $scrollerPosition;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0401AAnYcst(AL02fFI aL02fFI) {
                    super(0);
                    this.$scrollerPosition = aL02fFI;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(this.$scrollerPosition.zDWsfFRp() < this.$scrollerPosition.eLbhX59K());
                }
            }

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR extends Lambda implements Function0 {
                final /* synthetic */ AL02fFI $scrollerPosition;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MY3jR(AL02fFI aL02fFI) {
                    super(0);
                    this.$scrollerPosition = aL02fFI;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return Boolean.valueOf(this.$scrollerPosition.zDWsfFRp() > 0.0f);
                }
            }

            public AAnYcst(androidx.compose.foundation.gestures.UvR31Td uvR31Td, AL02fFI aL02fFI) {
                this.eszJ2B0a = uvR31Td;
                this.aXYSYCVY = SvaBAkIt.ivfTYNl(new C0401AAnYcst(aL02fFI));
                this.eLbhX59K = SvaBAkIt.ivfTYNl(new MY3jR(aL02fFI));
            }

            @Override // androidx.compose.foundation.gestures.UvR31Td
            public boolean aXYSYCVY() {
                return ((Boolean) this.aXYSYCVY.getValue()).booleanValue();
            }

            @Override // androidx.compose.foundation.gestures.UvR31Td
            public float eLbhX59K(float f10) {
                return this.eszJ2B0a.eLbhX59K(f10);
            }

            @Override // androidx.compose.foundation.gestures.UvR31Td
            public boolean eszJ2B0a() {
                return this.eszJ2B0a.eszJ2B0a();
            }

            @Override // androidx.compose.foundation.gestures.UvR31Td
            public boolean ivfTYNl() {
                return ((Boolean) this.eLbhX59K.getValue()).booleanValue();
            }

            @Override // androidx.compose.foundation.gestures.UvR31Td
            public Object osx7Pl0E(androidx.compose.foundation.ZQB7k zQB7k, Function2 function2, Continuation continuation) {
                return this.eszJ2B0a.osx7Pl0E(zQB7k, function2, continuation);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ AL02fFI $scrollerPosition;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(AL02fFI aL02fFI) {
                super(1);
                this.$scrollerPosition = aL02fFI;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).floatValue());
            }

            public final Float invoke(float f10) {
                float fZDWsfFRp = this.$scrollerPosition.zDWsfFRp() + f10;
                if (fZDWsfFRp > this.$scrollerPosition.eLbhX59K()) {
                    f10 = this.$scrollerPosition.eLbhX59K() - this.$scrollerPosition.zDWsfFRp();
                } else if (fZDWsfFRp < 0.0f) {
                    f10 = -this.$scrollerPosition.zDWsfFRp();
                }
                AL02fFI aL02fFI = this.$scrollerPosition;
                aL02fFI.oZ7qYn(aL02fFI.zDWsfFRp() + f10);
                return Float.valueOf(f10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AL02fFI aL02fFI, boolean z10, androidx.compose.foundation.interaction.VVpVRy vVpVRy) {
            super(3);
            this.$scrollerPosition = aL02fFI;
            this.$enabled = z10;
            this.$interactionSource = vVpVRy;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(805428266);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(805428266, i10, -1, "androidx.compose.foundation.text.textFieldScrollable.<anonymous> (TextFieldScroll.kt:68)");
            }
            boolean z10 = this.$scrollerPosition.osx7Pl0E() == androidx.compose.foundation.gestures.AliKj1I.Vertical || !(sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN()) == fxz8mb.AXWzg4r.Rtl);
            boolean zMTWLV = sFMiYa.mTWLV(this.$scrollerPosition);
            AL02fFI aL02fFI = this.$scrollerPosition;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(aL02fFI);
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.gestures.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.gestures.O0DWnU.aXYSYCVY((Function1) objSgXstV, sFMiYa, 0);
            boolean zMTWLV2 = sFMiYa.mTWLV(uvR31TdAXYSYCVY) | sFMiYa.mTWLV(this.$scrollerPosition);
            AL02fFI aL02fFI2 = this.$scrollerPosition;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new AAnYcst(uvR31TdAXYSYCVY, aL02fFI2);
                sFMiYa.z3luKc(objSgXstV2);
            }
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.gestures.I1KGSb0S.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, (AAnYcst) objSgXstV2, this.$scrollerPosition.osx7Pl0E(), this.$enabled && this.$scrollerPosition.eLbhX59K() != 0.0f, z10, null, this.$interactionSource, 16, null);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhRjljd6i;
        }
    }

    public static final fu36n3.HicDZW aXYSYCVY(fxz8mb.LNd998w lNd998w, int i10, androidx.compose.ui.text.input.ZnYtB8l znYtB8l, androidx.compose.ui.text.QLaNltKD qLaNltKD, boolean z10, int i11) {
        fu36n3.HicDZW hicDZWEszJ2B0a;
        if (qLaNltKD == null || (hicDZWEszJ2B0a = qLaNltKD.ivfTYNl(znYtB8l.eszJ2B0a().aXYSYCVY(i10))) == null) {
            hicDZWEszJ2B0a = fu36n3.HicDZW.ivfTYNl.eszJ2B0a();
        }
        fu36n3.HicDZW hicDZW = hicDZWEszJ2B0a;
        int iE0iijGfH = lNd998w.e0iijGfH(O0DWnU.aXYSYCVY());
        return fu36n3.HicDZW.zDWsfFRp(hicDZW, z10 ? (i11 - hicDZW.rjljd6i()) - iE0iijGfH : hicDZW.rjljd6i(), 0.0f, z10 ? i11 - hicDZW.rjljd6i() : iE0iijGfH + hicDZW.rjljd6i(), 0.0f, 10, null);
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, AL02fFI aL02fFI, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, androidx.compose.ui.text.input.B7egvu b7egvu, Function0 function0) {
        androidx.compose.ui.JQAVH zIAa4n;
        androidx.compose.foundation.gestures.AliKj1I aliKj1IOsx7Pl0E = aL02fFI.osx7Pl0E();
        int iIvfTYNl = aL02fFI.ivfTYNl(cWlPQz9u.dUI84());
        aL02fFI.rjljd6i(cWlPQz9u.dUI84());
        androidx.compose.ui.text.input.ZnYtB8l znYtB8lELbhX59K = Wg91SLQ.eLbhX59K(b7egvu, cWlPQz9u.ivfTYNl());
        int i10 = MY3jR.eszJ2B0a[aliKj1IOsx7Pl0E.ordinal()];
        if (i10 == 1) {
            zIAa4n = new ZIAa4n(aL02fFI, iIvfTYNl, znYtB8lELbhX59K, function0);
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zIAa4n = new VI3TfJlk(aL02fFI, iIvfTYNl, znYtB8lELbhX59K, function0);
        }
        return androidx.compose.ui.draw.GU39Hcg.aXYSYCVY(jqavh).ivfTYNl(zIAa4n);
    }

    public static final androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, AL02fFI aL02fFI, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, Ctz0A.aXYSYCVY() ? new AAnYcst(aL02fFI, vVpVRy, z10) : Ctz0A.eszJ2B0a(), new RFQ3AA8(aL02fFI, z10, vVpVRy));
    }
}
