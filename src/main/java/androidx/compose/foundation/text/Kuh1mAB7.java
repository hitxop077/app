package androidx.compose.foundation.text;

import android.view.KeyEvent;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Kuh1mAB7 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ boolean $editable;
        final /* synthetic */ int $imeAction;
        final /* synthetic */ androidx.compose.foundation.text.selection.ZKBAd $manager;
        final /* synthetic */ androidx.compose.ui.text.input.AfGFIA $offsetMapping;
        final /* synthetic */ Function1<androidx.compose.ui.text.input.CWlPQz9u, Unit> $onValueChange;
        final /* synthetic */ boolean $singleLine;
        final /* synthetic */ PGzD6265 $state;
        final /* synthetic */ ROakya $undoManager;
        final /* synthetic */ androidx.compose.ui.text.input.CWlPQz9u $value;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.Kuh1mAB7$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C0393MY3jR extends FunctionReferenceImpl implements Function1 {
            public C0393MY3jR(Object obj) {
                super(1, obj, FsJiNjAN.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m108invokeZmokQxo(((ye1h9u.AAnYcst) obj).osx7Pl0E());
            }

            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m108invokeZmokQxo(KeyEvent keyEvent) {
                return Boolean.valueOf(((FsJiNjAN) this.receiver).q1ORKN(keyEvent));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public MY3jR(PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, boolean z10, boolean z11, androidx.compose.ui.text.input.AfGFIA afGFIA, ROakya rOakya, Function1<? super androidx.compose.ui.text.input.CWlPQz9u, Unit> function1, int i10) {
            super(3);
            this.$state = pGzD6265;
            this.$manager = zKBAd;
            this.$value = cWlPQz9u;
            this.$editable = z10;
            this.$singleLine = z11;
            this.$offsetMapping = afGFIA;
            this.$undoManager = rOakya;
            this.$onValueChange = function1;
            this.$imeAction = i10;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(851809892);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(851809892, i10, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:245)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new androidx.compose.foundation.text.selection.AfGFIA();
                sFMiYa.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.text.selection.AfGFIA afGFIA = (androidx.compose.foundation.text.selection.AfGFIA) objSgXstV;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Lx1jI();
                sFMiYa.z3luKc(objSgXstV2);
            }
            FsJiNjAN fsJiNjAN = new FsJiNjAN(this.$state, this.$manager, this.$value, this.$editable, this.$singleLine, afGFIA, this.$offsetMapping, this.$undoManager, (Lx1jI) objSgXstV2, null, this.$onValueChange, this.$imeAction, ConstantsKt.MINIMUM_BLOCK_SIZE, null);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zANB31q = sFMiYa.aNB31q(fsJiNjAN);
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new C0393MY3jR(fsJiNjAN);
                sFMiYa.z3luKc(objSgXstV3);
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.input.key.MY3jR.eszJ2B0a(mY3jR2, (Function1) ((KFunction) objSgXstV3));
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return jqavhEszJ2B0a;
        }
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, PGzD6265 pGzD6265, androidx.compose.foundation.text.selection.ZKBAd zKBAd, androidx.compose.ui.text.input.CWlPQz9u cWlPQz9u, Function1 function1, boolean z10, boolean z11, androidx.compose.ui.text.input.AfGFIA afGFIA, ROakya rOakya, int i10) {
        return androidx.compose.ui.GU39Hcg.eLbhX59K(jqavh, null, new MY3jR(pGzD6265, zKBAd, cWlPQz9u, z10, z11, afGFIA, rOakya, function1, i10), 1, null);
    }
}
