package gr61j;

import android.os.Build;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public final U080F.AAnYcst aXYSYCVY;
    public final VVpVRy eLbhX59K;
    public final AAnYcst eszJ2B0a;
    public float ivfTYNl;
    public boolean zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void onFrame(RFQ3AA8 rfq3aa8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final XbU7b eszJ2B0a(Window window, AAnYcst frameListener) {
            Intrinsics.checkNotNullParameter(window, "window");
            Intrinsics.checkNotNullParameter(frameListener, "frameListener");
            return new XbU7b(window, frameListener, null);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ XbU7b(Window window, AAnYcst aAnYcst, DefaultConstructorMarker defaultConstructorMarker) {
        this(window, aAnYcst);
    }

    public final void aXYSYCVY(RFQ3AA8 volatileFrameData) {
        Intrinsics.checkNotNullParameter(volatileFrameData, "volatileFrameData");
        this.eszJ2B0a.onFrame(volatileFrameData);
    }

    public final void eLbhX59K(float f10) {
        VVpVRy.aXYSYCVY.aXYSYCVY(-1L);
        this.ivfTYNl = f10;
    }

    public final float eszJ2B0a() {
        return this.ivfTYNl;
    }

    public final void zDWsfFRp(boolean z10) {
        this.eLbhX59K.eLbhX59K(z10);
        this.zDWsfFRp = z10;
    }

    public XbU7b(Window window, AAnYcst aAnYcst) {
        this.eszJ2B0a = aAnYcst;
        View viewPeekDecorView = window.peekDecorView();
        if (viewPeekDecorView == null) {
            throw new IllegalStateException("window.peekDecorView() is null: JankStats can only be created with a Window that has a non-null DecorView");
        }
        this.aXYSYCVY = U080F.osx7Pl0E.eszJ2B0a(viewPeekDecorView);
        int i10 = Build.VERSION.SDK_INT;
        VVpVRy bv3FS = i10 >= 31 ? new Bv3FS(this, viewPeekDecorView, window) : i10 >= 26 ? new Lx1jI(this, viewPeekDecorView, window) : new JQAVH(this, viewPeekDecorView, window);
        this.eLbhX59K = bv3FS;
        bv3FS.eLbhX59K(true);
        this.zDWsfFRp = true;
        this.ivfTYNl = 2.0f;
    }
}
