package androidx.compose.foundation;

import androidx.compose.ui.node.CpUzy;
import androidx.compose.ui.node.IvVqPzQ;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class SFMiYa {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ QLaNltKD $indication;
        final /* synthetic */ Function0 $onClick$inlined;
        final /* synthetic */ String $onClickLabel$inlined;
        final /* synthetic */ androidx.compose.ui.semantics.W7Cnq5 $role$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(QLaNltKD qLaNltKD, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
            super(3);
            this.$indication = qLaNltKD;
            this.$enabled$inlined = z10;
            this.$onClickLabel$inlined = str;
            this.$role$inlined = w7Cnq5;
            this.$onClick$inlined = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-1525724089);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CWlPQz9u.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, vVpVRy, this.$indication).ivfTYNl(new ClickableElement(vVpVRy, null, this.$enabled$inlined, this.$onClickLabel$inlined, this.$role$inlined, this.$onClick$inlined, null));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ QLaNltKD $indication;
        final /* synthetic */ Function0 $onClick$inlined;
        final /* synthetic */ String $onClickLabel$inlined;
        final /* synthetic */ Function0 $onDoubleClick$inlined;
        final /* synthetic */ Function0 $onLongClick$inlined;
        final /* synthetic */ String $onLongClickLabel$inlined;
        final /* synthetic */ androidx.compose.ui.semantics.W7Cnq5 $role$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(QLaNltKD qLaNltKD, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0, String str2, Function0 function1, Function0 function2) {
            super(3);
            this.$indication = qLaNltKD;
            this.$enabled$inlined = z10;
            this.$onClickLabel$inlined = str;
            this.$role$inlined = w7Cnq5;
            this.$onClick$inlined = function0;
            this.$onLongClickLabel$inlined = str2;
            this.$onLongClick$inlined = function1;
            this.$onDoubleClick$inlined = function2;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(-1525724089);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1525724089, i10, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CWlPQz9u.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, vVpVRy, this.$indication).ivfTYNl(new CombinedClickableElement(vVpVRy, null, this.$enabled$inlined, this.$onClickLabel$inlined, this.$role$inlined, this.$onClick$inlined, this.$onLongClickLabel$inlined, this.$onLongClick$inlined, this.$onDoubleClick$inlined, null));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhIvfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ Function0<Unit> $onClick;
        final /* synthetic */ String $onClickLabel;
        final /* synthetic */ androidx.compose.ui.semantics.W7Cnq5 $role;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0<Unit> function0) {
            super(3);
            this.$enabled = z10;
            this.$onClickLabel = str;
            this.$role = w7Cnq5;
            this.$onClick = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.foundation.interaction.VVpVRy vVpVRy;
            sFMiYa.rJCQt16(-756081143);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-756081143, i10, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:112)");
            }
            QLaNltKD qLaNltKD = (QLaNltKD) sFMiYa.gA0EO(CWlPQz9u.eszJ2B0a());
            if (qLaNltKD instanceof Kuh1mAB7) {
                sFMiYa.rJCQt16(617140216);
                sFMiYa.uYRSwDm();
                vVpVRy = null;
            } else {
                sFMiYa.rJCQt16(617248189);
                Object objSgXstV = sFMiYa.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYa.z3luKc(objSgXstV);
                }
                vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYa.uYRSwDm();
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = SFMiYa.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, vVpVRy, qLaNltKD, this.$enabled, this.$onClickLabel, this.$role, this.$onClick);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {
        final /* synthetic */ Ref.BooleanRef $hasScrollable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Ref.BooleanRef booleanRef) {
            super(1);
            this.$hasScrollable = booleanRef;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0017  */
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(CpUzy cpUzy) {
            boolean z10;
            Ref.BooleanRef booleanRef = this.$hasScrollable;
            if (booleanRef.element) {
                z10 = true;
            } else {
                Intrinsics.checkNotNull(cpUzy, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
                if (((androidx.compose.foundation.gestures.AfGFIA) cpUzy).mbqfW()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            booleanRef.element = z10;
            return Boolean.valueOf(!this.$hasScrollable.element);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ boolean $enabled$inlined;
        final /* synthetic */ Function0 $onClick$inlined;
        final /* synthetic */ String $onClickLabel$inlined;
        final /* synthetic */ androidx.compose.ui.semantics.W7Cnq5 $role$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
            super(1);
            this.$enabled$inlined = z10;
            this.$onClickLabel$inlined = str;
            this.$role$inlined = w7Cnq5;
            this.$onClick$inlined = function0;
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

    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.VVpVRy vVpVRy, QLaNltKD qLaNltKD, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return eszJ2B0a(jqavh, vVpVRy, qLaNltKD, z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : w7Cnq5, function0);
    }

    public static final boolean dUI84(CpUzy cpUzy) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        IvVqPzQ.eLbhX59K(cpUzy, androidx.compose.foundation.gestures.AfGFIA.sRtu3PUY, new N1vNRFSd(booleanRef));
        return booleanRef.element;
    }

    public static final androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, Ctz0A.aXYSYCVY() ? new RFQ3AA8(z10, str, w7Cnq5, function0) : Ctz0A.eszJ2B0a(), new MY3jR(z10, str, w7Cnq5, function0));
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.VVpVRy vVpVRy, QLaNltKD qLaNltKD, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0) {
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        if (qLaNltKD instanceof Kuh1mAB7) {
            jqavhELbhX59K = new ClickableElement(vVpVRy, (Kuh1mAB7) qLaNltKD, z10, str, w7Cnq5, function0, null);
        } else if (qLaNltKD == null) {
            jqavhELbhX59K = new ClickableElement(vVpVRy, null, z10, str, w7Cnq5, function0, null);
        } else if (vVpVRy != null) {
            jqavhELbhX59K = CWlPQz9u.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, vVpVRy, qLaNltKD).ivfTYNl(new ClickableElement(vVpVRy, null, z10, str, w7Cnq5, function0, null));
        } else {
            jqavhELbhX59K = androidx.compose.ui.GU39Hcg.eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, null, new AAnYcst(qLaNltKD, z10, str, w7Cnq5, function0), 1, null);
        }
        return jqavh.ivfTYNl(jqavhELbhX59K);
    }

    public static final androidx.compose.ui.JQAVH ivfTYNl(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.VVpVRy vVpVRy, QLaNltKD qLaNltKD, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, String str2, Function0 function0, Function0 function1, Function0 function2) {
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        if (qLaNltKD instanceof Kuh1mAB7) {
            jqavhELbhX59K = new CombinedClickableElement(vVpVRy, (Kuh1mAB7) qLaNltKD, z10, str, w7Cnq5, function2, str2, function0, function1, null);
        } else if (qLaNltKD == null) {
            jqavhELbhX59K = new CombinedClickableElement(vVpVRy, null, z10, str, w7Cnq5, function2, str2, function0, function1, null);
        } else if (vVpVRy != null) {
            jqavhELbhX59K = CWlPQz9u.aXYSYCVY(androidx.compose.ui.JQAVH.eszJ2B0a, vVpVRy, qLaNltKD).ivfTYNl(new CombinedClickableElement(vVpVRy, null, z10, str, w7Cnq5, function2, str2, function0, function1, null));
        } else {
            jqavhELbhX59K = androidx.compose.ui.GU39Hcg.eLbhX59K(androidx.compose.ui.JQAVH.eszJ2B0a, null, new LNd998w(qLaNltKD, z10, str, w7Cnq5, function2, str2, function0, function1), 1, null);
        }
        return jqavh.ivfTYNl(jqavhELbhX59K);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.VVpVRy vVpVRy, QLaNltKD qLaNltKD, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, String str2, Function0 function0, Function0 function1, Function0 function2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return ivfTYNl(jqavh, vVpVRy, qLaNltKD, z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : w7Cnq5, (i10 & 32) != 0 ? null : str2, (i10 & 64) != 0 ? null : function0, (i10 & 128) != 0 ? null : function1, function2);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh, boolean z10, String str, androidx.compose.ui.semantics.W7Cnq5 w7Cnq5, Function0 function0, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            w7Cnq5 = null;
        }
        return eLbhX59K(jqavh, z10, str, w7Cnq5, function0);
    }
}
