package djth7;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements View.OnTouchListener {
        public final WeakReference gmzPK;
        public final yowbxd6.MY3jR njNibPNp;
        public final WeakReference vo5p9AUA;
        public boolean xINpNt2d;
        public final View.OnTouchListener zYD7SXW6;

        public MY3jR(yowbxd6.MY3jR mapping, View rootView, View hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.njNibPNp = mapping;
            this.vo5p9AUA = new WeakReference(hostView);
            this.gmzPK = new WeakReference(rootView);
            this.zYD7SXW6 = yowbxd6.XbU7b.oZ7qYn(hostView);
            this.xINpNt2d = true;
        }

        public final boolean eszJ2B0a() {
            return this.xINpNt2d;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
            View view2 = (View) this.gmzPK.get();
            View view3 = (View) this.vo5p9AUA.get();
            if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
                AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                AAnYcst.zDWsfFRp(this.njNibPNp, view2, view3);
            }
            View.OnTouchListener onTouchListener = this.zYD7SXW6;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
    }

    public static final MY3jR eszJ2B0a(yowbxd6.MY3jR mapping, View rootView, View hostView) {
        if (btgy23u.MY3jR.zDWsfFRp(GU39Hcg.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new MY3jR(mapping, rootView, hostView);
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, GU39Hcg.class);
            return null;
        }
    }
}
