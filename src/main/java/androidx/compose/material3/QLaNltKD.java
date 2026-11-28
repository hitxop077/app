package androidx.compose.material3;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.compose.ui.platform.CkUmZ9;
import androidx.core.view.PxxW8Q1;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD extends androidx.activity.Gyx10a implements CkUmZ9 {
    public final View gmzPK;
    public Function0 njNibPNp;
    public CWlPQz9u vo5p9AUA;
    public final float xINpNt2d;
    public final O0DWnU zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.activity.ZKBAd) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.activity.ZKBAd zKBAd) {
            if (QLaNltKD.this.vo5p9AUA.aXYSYCVY()) {
                QLaNltKD.this.njNibPNp.invoke();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[fxz8mb.AXWzg4r.values().length];
            try {
                iArr[fxz8mb.AXWzg4r.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[fxz8mb.AXWzg4r.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public QLaNltKD(Function0 function0, CWlPQz9u cWlPQz9u, View view, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w, UUID uuid, androidx.compose.animation.core.MY3jR mY3jR, kotlinx.coroutines.QLaNltKD qLaNltKD, boolean z10) {
        super(new ContextThemeWrapper(view.getContext(), VX4rr.EdgeToEdgeFloatingDialogWindowTheme), 0, 2, null);
        this.njNibPNp = function0;
        this.vo5p9AUA = cWlPQz9u;
        this.gmzPK = view;
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(8);
        this.xINpNt2d = fQLLw0g;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        androidx.core.view.ZIAa4n.eLbhX59K(window, false);
        O0DWnU o0DWnU = new O0DWnU(getContext(), window, this.vo5p9AUA.aXYSYCVY(), this.njNibPNp, mY3jR, qLaNltKD);
        o0DWnU.setTag(androidx.compose.ui.SFMiYa.compose_view_saveable_id_tag, "Dialog:" + uuid);
        o0DWnU.setClipChildren(false);
        o0DWnU.setElevation(lNd998w.wsnPLH(fQLLw0g));
        o0DWnU.setOutlineProvider(new MY3jR());
        this.zYD7SXW6 = o0DWnU;
        setContentView(o0DWnU);
        androidx.lifecycle.ROakya.aXYSYCVY(o0DWnU, androidx.lifecycle.ROakya.eszJ2B0a(view));
        androidx.lifecycle.CPitRVD.aXYSYCVY(o0DWnU, androidx.lifecycle.CPitRVD.eszJ2B0a(view));
        sw8h7mi.SFMiYa.aXYSYCVY(o0DWnU, sw8h7mi.SFMiYa.eszJ2B0a(view));
        zPJpxWz(this.njNibPNp, this.vo5p9AUA, aXWzg4r);
        PxxW8Q1 pxxW8Q1AXYSYCVY = androidx.core.view.ZIAa4n.aXYSYCVY(window, window.getDecorView());
        pxxW8Q1AXYSYCVY.ivfTYNl(!z10);
        pxxW8Q1AXYSYCVY.zDWsfFRp(!z10);
        androidx.activity.AfGFIA.aXYSYCVY(getOnBackPressedDispatcher(), this, false, new AAnYcst(), 2, null);
    }

    private final void oZ7qYn(fxz8mb.AXWzg4r aXWzg4r) {
        O0DWnU o0DWnU = this.zYD7SXW6;
        int i10 = RFQ3AA8.eszJ2B0a[aXWzg4r.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        o0DWnU.setLayoutDirection(i11);
    }

    public final void dUI84(androidx.compose.runtime.O5Z56VT6 o5z56vt6, Function2 function2) {
        this.zYD7SXW6.setContent(o5z56vt6, function2);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.njNibPNp.invoke();
        }
        return zOnTouchEvent;
    }

    public final void osx7Pl0E() {
        this.zYD7SXW6.disposeComposition();
    }

    public final void rjljd6i(androidx.compose.ui.window.O5Z56VT6 o5z56vt6) {
        boolean zOsx7Pl0E = BgOcqi.osx7Pl0E(o5z56vt6, BgOcqi.ivfTYNl(this.gmzPK));
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setFlags(zOsx7Pl0E ? 8192 : -8193, 8192);
    }

    public final void zPJpxWz(Function0 function0, CWlPQz9u cWlPQz9u, fxz8mb.AXWzg4r aXWzg4r) {
        this.njNibPNp = function0;
        this.vo5p9AUA = cWlPQz9u;
        rjljd6i(cWlPQz9u.eszJ2B0a());
        oZ7qYn(aXWzg4r);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }
}
