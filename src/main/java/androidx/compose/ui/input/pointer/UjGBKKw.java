package androidx.compose.ui.input.pointer;

import android.view.MotionEvent;
import androidx.compose.ui.platform.Ctz0A;
import androidx.compose.ui.platform.MCUSO;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class UjGBKKw {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function3 {
        final /* synthetic */ Function1<MotionEvent, Boolean> $onTouchEvent;
        final /* synthetic */ CWlPQz9u $requestDisallowInterceptTouchEvent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(Function1<? super MotionEvent, Boolean> function1, CWlPQz9u cWlPQz9u) {
            super(3);
            this.$onTouchEvent = function1;
            this.$requestDisallowInterceptTouchEvent = cWlPQz9u;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((androidx.compose.ui.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
        }

        public final androidx.compose.ui.JQAVH invoke(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            sFMiYa.rJCQt16(374375707);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(374375707, i10, -1, "androidx.compose.ui.input.pointer.pointerInteropFilter.<anonymous> (PointerInteropFilter.android.kt:78)");
            }
            Object objSgXstV = sFMiYa.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new I1KGSb0S();
                sFMiYa.z3luKc(objSgXstV);
            }
            I1KGSb0S i1KGSb0S = (I1KGSb0S) objSgXstV;
            i1KGSb0S.uTIfLNK0(this.$onTouchEvent);
            i1KGSb0S.uYRSwDm(this.$requestDisallowInterceptTouchEvent);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            sFMiYa.uYRSwDm();
            return i1KGSb0S;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function1 $onTouchEvent$inlined;
        final /* synthetic */ CWlPQz9u $requestDisallowInterceptTouchEvent$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(CWlPQz9u cWlPQz9u, Function1 function1) {
            super(1);
            this.$requestDisallowInterceptTouchEvent$inlined = cWlPQz9u;
            this.$onTouchEvent$inlined = function1;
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
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ AndroidViewHolder $view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(AndroidViewHolder androidViewHolder) {
            super(1);
            this.$view = androidViewHolder;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(MotionEvent motionEvent) {
            boolean zDispatchTouchEvent;
            switch (motionEvent.getActionMasked()) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    zDispatchTouchEvent = this.$view.dispatchTouchEvent(motionEvent);
                    break;
                default:
                    zDispatchTouchEvent = this.$view.dispatchGenericMotionEvent(motionEvent);
                    break;
            }
            return Boolean.valueOf(zDispatchTouchEvent);
        }
    }

    public static final androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, AndroidViewHolder androidViewHolder) {
        I1KGSb0S i1KGSb0S = new I1KGSb0S();
        i1KGSb0S.uTIfLNK0(new RFQ3AA8(androidViewHolder));
        CWlPQz9u cWlPQz9u = new CWlPQz9u();
        i1KGSb0S.uYRSwDm(cWlPQz9u);
        androidViewHolder.setOnRequestDisallowInterceptTouchEvent$ui_release(cWlPQz9u);
        return jqavh.ivfTYNl(i1KGSb0S);
    }

    public static /* synthetic */ androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, CWlPQz9u cWlPQz9u, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cWlPQz9u = null;
        }
        return eszJ2B0a(jqavh, cWlPQz9u, function1);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, CWlPQz9u cWlPQz9u, Function1 function1) {
        return androidx.compose.ui.GU39Hcg.aXYSYCVY(jqavh, Ctz0A.aXYSYCVY() ? new MY3jR(cWlPQz9u, function1) : Ctz0A.eszJ2B0a(), new AAnYcst(function1, cWlPQz9u));
    }
}
