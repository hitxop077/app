package androidx.compose.material3;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class BgOcqi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function0 {
        final /* synthetic */ QLaNltKD $dialog;
        final /* synthetic */ fxz8mb.AXWzg4r $layoutDirection;
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ CWlPQz9u $properties;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(QLaNltKD qLaNltKD, Function0<Unit> function0, CWlPQz9u cWlPQz9u, fxz8mb.AXWzg4r aXWzg4r) {
            super(0);
            this.$dialog = qLaNltKD;
            this.$onDismissRequest = function0;
            this.$properties = cWlPQz9u;
            this.$layoutDirection = aXWzg4r;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m157invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m157invoke() {
            this.$dialog.zPJpxWz(this.$onDismissRequest, this.$properties, this.$layoutDirection);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ QwG7ExJ $currentContent$delegate;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            public static final MY3jR INSTANCE = new MY3jR();

            public MY3jR() {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.semantics.XR9Xco) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
                androidx.compose.ui.semantics.AXWzg4r.zPJpxWz(xR9Xco);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(QwG7ExJ qwG7ExJ) {
            super(2);
            this.$currentContent$delegate = qwG7ExJ;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1560960657, i10, -1, "androidx.compose.material3.ModalBottomSheetDialog.<anonymous>.<anonymous>.<anonymous> (ModalBottomSheet.android.kt:296)");
            }
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(androidx.compose.ui.JQAVH.eszJ2B0a, false, MY3jR.INSTANCE, 1, null);
            QwG7ExJ qwG7ExJ = this.$currentContent$delegate;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            BgOcqi.aXYSYCVY(qwG7ExJ).invoke(sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ QLaNltKD $dialog;

        /* JADX INFO: renamed from: androidx.compose.material3.BgOcqi$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0465MY3jR implements androidx.compose.runtime.UvR31Td {
            public final /* synthetic */ QLaNltKD eszJ2B0a;

            public C0465MY3jR(QLaNltKD qLaNltKD) {
                this.eszJ2B0a = qLaNltKD;
            }

            @Override // androidx.compose.runtime.UvR31Td
            public void dispose() {
                this.eszJ2B0a.dismiss();
                this.eszJ2B0a.osx7Pl0E();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(QLaNltKD qLaNltKD) {
            super(1);
            this.$dialog = qLaNltKD;
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.runtime.UvR31Td invoke(androidx.compose.runtime.O0DWnU o0DWnU) {
            this.$dialog.show();
            return new C0465MY3jR(this.$dialog);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        public static final N1vNRFSd INSTANCE = new N1vNRFSd();

        public N1vNRFSd() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final UUID invoke() {
            return UUID.randomUUID();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ Function0<Unit> $onDismissRequest;
        final /* synthetic */ androidx.compose.animation.core.MY3jR $predictiveBackProgress;
        final /* synthetic */ CWlPQz9u $properties;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function0<Unit> function0, CWlPQz9u cWlPQz9u, androidx.compose.animation.core.MY3jR mY3jR, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, int i10) {
            super(2);
            this.$onDismissRequest = function0;
            this.$properties = cWlPQz9u;
            this.$predictiveBackProgress = mY3jR;
            this.$content = function2;
            this.$$changed = i10;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            BgOcqi.eszJ2B0a(this.$onDismissRequest, this.$properties, this.$predictiveBackProgress, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class XbU7b {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[androidx.compose.ui.window.O5Z56VT6.values().length];
            try {
                iArr[androidx.compose.ui.window.O5Z56VT6.SecureOff.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[androidx.compose.ui.window.O5Z56VT6.SecureOn.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[androidx.compose.ui.window.O5Z56VT6.Inherit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final Function2 aXYSYCVY(QwG7ExJ qwG7ExJ) {
        return (Function2) qwG7ExJ.getValue();
    }

    public static final void eszJ2B0a(Function0 function0, CWlPQz9u cWlPQz9u, androidx.compose.animation.core.MY3jR mY3jR, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        fxz8mb.AXWzg4r aXWzg4r;
        char c10;
        int i12;
        Object obj;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1254951810);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(cWlPQz9u) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(mY3jR) : sFMiYaMK94T.aNB31q(mY3jR) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1254951810, i11, -1, "androidx.compose.material3.ModalBottomSheetDialog (ModalBottomSheet.android.kt:272)");
            }
            View view = (View) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g());
            fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            fxz8mb.AXWzg4r aXWzg4r2 = (fxz8mb.AXWzg4r) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.q1ORKN());
            androidx.compose.runtime.O5Z56VT6 o5z56vt6ZDWsfFRp = androidx.compose.runtime.Lx1jI.zDWsfFRp(sFMiYaMK94T, 0);
            QwG7ExJ qwG7ExJJAM6dcNA = SvaBAkIt.jAM6dcNA(function2, sFMiYaMK94T, (i11 >> 9) & 14);
            androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
            UUID uuid = (UUID) androidx.compose.runtime.saveable.AAnYcst.eLbhX59K(new Object[0], null, null, N1vNRFSd.INSTANCE, sFMiYaMK94T, 3072, 6);
            Object objSgXstV = sFMiYa3.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = new androidx.compose.runtime.AliKj1I(androidx.compose.runtime.CWlPQz9u.qLLw0g(EmptyCoroutineContext.INSTANCE, sFMiYa3));
                sFMiYa3.z3luKc(objSgXstV);
            }
            kotlinx.coroutines.QLaNltKD qLaNltKDEszJ2B0a = ((androidx.compose.runtime.AliKj1I) objSgXstV).eszJ2B0a();
            boolean zEszJ2B0a = androidx.compose.foundation.O5Z56VT6.eszJ2B0a(sFMiYa3, 0);
            boolean zMTWLV = sFMiYa3.mTWLV(view) | sFMiYa3.mTWLV(lNd998w);
            Object objSgXstV2 = sFMiYa3.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                aXWzg4r = aXWzg4r2;
                c10 = 4;
                i12 = 0;
                QLaNltKD qLaNltKD = new QLaNltKD(function0, cWlPQz9u, view, aXWzg4r, lNd998w, uuid, mY3jR, qLaNltKDEszJ2B0a, zEszJ2B0a);
                qLaNltKD.dUI84(o5z56vt6ZDWsfFRp, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1560960657, true, new LNd998w(qwG7ExJJAM6dcNA)));
                sFMiYa3.z3luKc(qLaNltKD);
                obj = qLaNltKD;
            } else {
                obj = objSgXstV2;
                aXWzg4r = aXWzg4r2;
                c10 = 4;
                i12 = 0;
            }
            QLaNltKD qLaNltKD2 = (QLaNltKD) obj;
            boolean zANB31q = sFMiYa3.aNB31q(qLaNltKD2);
            Object objSgXstV3 = sFMiYa3.sgXstV();
            if (zANB31q || objSgXstV3 == mY3jR2.eszJ2B0a()) {
                objSgXstV3 = new MY3jR(qLaNltKD2);
                sFMiYa3.z3luKc(objSgXstV3);
            }
            androidx.compose.runtime.CWlPQz9u.eLbhX59K(qLaNltKD2, (Function1) objSgXstV3, sFMiYa3, i12);
            int i13 = (sFMiYa3.aNB31q(qLaNltKD2) ? 1 : 0) | ((i11 & 14) == c10 ? 1 : i12) | ((i11 & 112) == 32 ? 1 : i12) | (sFMiYa3.mTWLV(aXWzg4r) ? 1 : 0);
            Object objSgXstV4 = sFMiYa3.sgXstV();
            if (i13 != 0 || objSgXstV4 == mY3jR2.eszJ2B0a()) {
                objSgXstV4 = new AAnYcst(qLaNltKD2, function0, cWlPQz9u, aXWzg4r);
                sFMiYa3.z3luKc(objSgXstV4);
            }
            androidx.compose.runtime.CWlPQz9u.rjljd6i((Function0) objSgXstV4, sFMiYa3, i12);
            sFMiYa2 = sFMiYa3;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
                sFMiYa2 = sFMiYa3;
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new RFQ3AA8(function0, cWlPQz9u, mY3jR, function2, i10));
        }
    }

    public static final boolean ivfTYNl(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }

    public static final boolean osx7Pl0E(androidx.compose.ui.window.O5Z56VT6 o5z56vt6, boolean z10) {
        int i10 = XbU7b.eszJ2B0a[o5z56vt6.ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 == 3) {
            return z10;
        }
        throw new NoWhenBranchMatchedException();
    }
}
