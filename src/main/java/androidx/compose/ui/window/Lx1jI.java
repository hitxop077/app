package androidx.compose.ui.window;

import android.R;
import android.graphics.Outline;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.Window;
import androidx.activity.AfGFIA;
import androidx.activity.ZKBAd;
import androidx.compose.ui.platform.CkUmZ9;
import androidx.core.view.ZIAa4n;
import androidx.lifecycle.CPitRVD;
import androidx.lifecycle.ROakya;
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
public final class Lx1jI extends androidx.activity.Gyx10a implements CkUmZ9 {
    public final int fdmP9GD;
    public final View gmzPK;
    public Function0 njNibPNp;
    public JQAVH vo5p9AUA;
    public final float xINpNt2d;
    public final HicDZW zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ZKBAd) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(ZKBAd zKBAd) {
            if (Lx1jI.this.vo5p9AUA.aXYSYCVY()) {
                Lx1jI.this.njNibPNp.invoke();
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

    public Lx1jI(Function0 function0, JQAVH jqavh, View view, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), (Build.VERSION.SDK_INT >= 31 || jqavh.eszJ2B0a()) ? androidx.compose.ui.VI3TfJlk.DialogWindowTheme : androidx.compose.ui.VI3TfJlk.FloatingDialogWindowTheme), 0, 2, null);
        this.njNibPNp = function0;
        this.vo5p9AUA = jqavh;
        this.gmzPK = view;
        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(8);
        this.xINpNt2d = fQLLw0g;
        Window window = getWindow();
        if (window == null) {
            throw new IllegalStateException("Dialog has no window");
        }
        this.fdmP9GD = window.getAttributes().softInputMode & 240;
        window.requestFeature(1);
        window.setBackgroundDrawableResource(R.color.transparent);
        ZIAa4n.eLbhX59K(window, this.vo5p9AUA.eszJ2B0a());
        HicDZW hicDZW = new HicDZW(getContext(), window);
        hicDZW.setTag(androidx.compose.ui.SFMiYa.compose_view_saveable_id_tag, "Dialog:" + uuid);
        hicDZW.setClipChildren(false);
        hicDZW.setElevation(lNd998w.wsnPLH(fQLLw0g));
        hicDZW.setOutlineProvider(new MY3jR());
        this.zYD7SXW6 = hicDZW;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            zDWsfFRp(viewGroup);
        }
        setContentView(hicDZW);
        ROakya.aXYSYCVY(hicDZW, ROakya.eszJ2B0a(view));
        CPitRVD.aXYSYCVY(hicDZW, CPitRVD.eszJ2B0a(view));
        sw8h7mi.SFMiYa.aXYSYCVY(hicDZW, sw8h7mi.SFMiYa.eszJ2B0a(view));
        qLLw0g(this.njNibPNp, this.vo5p9AUA, aXWzg4r);
        AfGFIA.aXYSYCVY(getOnBackPressedDispatcher(), this, false, new AAnYcst(), 2, null);
    }

    private final void rjljd6i(fxz8mb.AXWzg4r aXWzg4r) {
        HicDZW hicDZW = this.zYD7SXW6;
        int i10 = RFQ3AA8.eszJ2B0a[aXWzg4r.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        hicDZW.setLayoutDirection(i11);
    }

    public static final void zDWsfFRp(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof HicDZW) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                zDWsfFRp(viewGroup2);
            }
        }
    }

    private final void zPJpxWz(O5Z56VT6 o5z56vt6) {
        boolean zEszJ2B0a = AXWzg4r.eszJ2B0a(o5z56vt6, androidx.compose.ui.window.RFQ3AA8.zPJpxWz(this.gmzPK));
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setFlags(zEszJ2B0a ? 8192 : -8193, 8192);
    }

    public final void dUI84() {
        this.zYD7SXW6.disposeComposition();
    }

    public final void oZ7qYn(androidx.compose.runtime.O5Z56VT6 o5z56vt6, Function2 function2) {
        this.zYD7SXW6.setContent(o5z56vt6, function2);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent && this.vo5p9AUA.eLbhX59K()) {
            this.njNibPNp.invoke();
        }
        return zOnTouchEvent;
    }

    public final void qLLw0g(Function0 function0, JQAVH jqavh, fxz8mb.AXWzg4r aXWzg4r) {
        Window window;
        this.njNibPNp = function0;
        this.vo5p9AUA = jqavh;
        zPJpxWz(jqavh.zDWsfFRp());
        rjljd6i(aXWzg4r);
        if (jqavh.ivfTYNl() && !this.zYD7SXW6.osx7Pl0E() && (window = getWindow()) != null) {
            window.setLayout(-2, -2);
        }
        this.zYD7SXW6.oZ7qYn(jqavh.ivfTYNl());
        if (Build.VERSION.SDK_INT < 31) {
            if (jqavh.eszJ2B0a()) {
                Window window2 = getWindow();
                if (window2 != null) {
                    window2.setSoftInputMode(this.fdmP9GD);
                    return;
                }
                return;
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setSoftInputMode(16);
            }
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }
}
