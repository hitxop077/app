package p381mc;

import android.R;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.internal.RFQ3AA8;
import androidx.compose.ui.platform.A1EmNsWL;
import androidx.compose.ui.platform.ComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd {
    public final AjKBk aXYSYCVY;
    public ComposeView eLbhX59K;
    public final Activity eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {

        /* JADX INFO: renamed from: mc.N1vNRFSd$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class C1563MY3jR extends FunctionReferenceImpl implements Function0 {
            public C1563MY3jR(Object obj) {
                super(0, obj, N1vNRFSd.class, "onCancelClicked", "onCancelClicked()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m1951invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m1951invoke() {
                ((N1vNRFSd) this.receiver).dUI84();
            }
        }

        public MY3jR() {
        }

        public final void eszJ2B0a(SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(619109165, i10, -1, "net.one97.paytm.calling.CallingDownloadProgressDialogHost.attach.<anonymous>.<anonymous> (CallingDownloadProgressDialogHost.kt:48)");
            }
            int iIvfTYNl = N1vNRFSd.this.ivfTYNl();
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            sFMiYa.rJCQt16(-454536693);
            boolean zANB31q = sFMiYa.aNB31q(n1vNRFSd);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new C1563MY3jR(n1vNRFSd);
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            Bv3FS.qLLw0g(iIvfTYNl, (Function0) ((KFunction) objSgXstV), sFMiYa, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public N1vNRFSd(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.eszJ2B0a = activity;
        this.aXYSYCVY = ANdw3bYe.eszJ2B0a(0);
    }

    public final void dUI84() {
        if (NUIvmoc.eszJ2B0a.osx7Pl0E()) {
            return;
        }
        osx7Pl0E();
    }

    public final void eLbhX59K() {
        ViewGroup viewGroupZDWsfFRp;
        if (this.eLbhX59K == null && (viewGroupZDWsfFRp = zDWsfFRp()) != null) {
            ComposeView composeView = new ComposeView(this.eszJ2B0a, null, 0, 6, null);
            composeView.setViewCompositionStrategy(A1EmNsWL.AAnYcst.aXYSYCVY);
            composeView.setContent(RFQ3AA8.eLbhX59K(619109165, true, new MY3jR()));
            this.eLbhX59K = composeView;
            viewGroupZDWsfFRp.addView(composeView, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public final int ivfTYNl() {
        return this.aXYSYCVY.zDWsfFRp();
    }

    public final void oZ7qYn(int i10) {
        this.aXYSYCVY.dUI84(i10);
    }

    public final void osx7Pl0E() {
        ComposeView composeView = this.eLbhX59K;
        if (composeView != null) {
            ViewParent parent = composeView.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(composeView);
            }
        }
        this.eLbhX59K = null;
    }

    public final void rjljd6i(int i10) {
        oZ7qYn(i10);
        eLbhX59K();
    }

    public final ViewGroup zDWsfFRp() {
        View decorView;
        Window window = this.eszJ2B0a.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return (ViewGroup) decorView.findViewById(R.id.content);
    }

    public final void zPJpxWz() {
        eLbhX59K();
    }
}
