package as0iydu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Lx1jI extends as0iydu.MY3jR {
    public static boolean fdmP9GD;
    public static int vskcqLTQ = com.bumptech.glide.HicDZW.glide_custom_view_target_tag;
    public View.OnAttachStateChangeListener gmzPK;
    public final View njNibPNp;
    public final MY3jR vo5p9AUA;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static Integer ivfTYNl;
        public final List aXYSYCVY = new ArrayList();
        public boolean eLbhX59K;
        public final View eszJ2B0a;
        public ViewTreeObserverOnPreDrawListenerC0749MY3jR zDWsfFRp;

        /* JADX INFO: renamed from: as0iydu.Lx1jI$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class ViewTreeObserverOnPreDrawListenerC0749MY3jR implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference njNibPNp;

            public ViewTreeObserverOnPreDrawListenerC0749MY3jR(MY3jR mY3jR) {
                this.njNibPNp = new WeakReference(mY3jR);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Log.isLoggable("ViewTarget", 2);
                MY3jR mY3jR = (MY3jR) this.njNibPNp.get();
                if (mY3jR == null) {
                    return true;
                }
                mY3jR.eszJ2B0a();
                return true;
            }
        }

        public MY3jR(View view) {
            this.eszJ2B0a = view;
        }

        public static int eLbhX59K(Context context) {
            if (ivfTYNl == null) {
                Display defaultDisplay = ((WindowManager) wjvz9nzo.Lx1jI.zDWsfFRp((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                ivfTYNl = Integer.valueOf(Math.max(point.x, point.y));
            }
            return ivfTYNl.intValue();
        }

        public void aXYSYCVY() {
            ViewTreeObserver viewTreeObserver = this.eszJ2B0a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.zDWsfFRp);
            }
            this.zDWsfFRp = null;
            this.aXYSYCVY.clear();
        }

        public final int dUI84() {
            int paddingLeft = this.eszJ2B0a.getPaddingLeft() + this.eszJ2B0a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.getLayoutParams();
            return ivfTYNl(this.eszJ2B0a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        public void eszJ2B0a() {
            if (this.aXYSYCVY.isEmpty()) {
                return;
            }
            int iDUI84 = dUI84();
            int iOsx7Pl0E = osx7Pl0E();
            if (rjljd6i(iDUI84, iOsx7Pl0E)) {
                zPJpxWz(iDUI84, iOsx7Pl0E);
                aXYSYCVY();
            }
        }

        public final int ivfTYNl(int i10, int i11, int i12) {
            int i13 = i11 - i12;
            if (i13 > 0) {
                return i13;
            }
            if (this.eLbhX59K && this.eszJ2B0a.isLayoutRequested()) {
                return 0;
            }
            int i14 = i10 - i12;
            if (i14 > 0) {
                return i14;
            }
            if (this.eszJ2B0a.isLayoutRequested() || i11 != -2) {
                return 0;
            }
            Log.isLoggable("ViewTarget", 4);
            return eLbhX59K(this.eszJ2B0a.getContext());
        }

        public final boolean oZ7qYn(int i10) {
            return i10 > 0 || i10 == Integer.MIN_VALUE;
        }

        public final int osx7Pl0E() {
            int paddingTop = this.eszJ2B0a.getPaddingTop() + this.eszJ2B0a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.eszJ2B0a.getLayoutParams();
            return ivfTYNl(this.eszJ2B0a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        public void qLLw0g(HicDZW hicDZW) {
            this.aXYSYCVY.remove(hicDZW);
        }

        public final boolean rjljd6i(int i10, int i11) {
            return oZ7qYn(i10) && oZ7qYn(i11);
        }

        public void zDWsfFRp(HicDZW hicDZW) {
            int iDUI84 = dUI84();
            int iOsx7Pl0E = osx7Pl0E();
            if (rjljd6i(iDUI84, iOsx7Pl0E)) {
                hicDZW.osx7Pl0E(iDUI84, iOsx7Pl0E);
                return;
            }
            if (!this.aXYSYCVY.contains(hicDZW)) {
                this.aXYSYCVY.add(hicDZW);
            }
            if (this.zDWsfFRp == null) {
                ViewTreeObserver viewTreeObserver = this.eszJ2B0a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0749MY3jR viewTreeObserverOnPreDrawListenerC0749MY3jR = new ViewTreeObserverOnPreDrawListenerC0749MY3jR(this);
                this.zDWsfFRp = viewTreeObserverOnPreDrawListenerC0749MY3jR;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0749MY3jR);
            }
        }

        public final void zPJpxWz(int i10, int i11) {
            Iterator it2 = new ArrayList(this.aXYSYCVY).iterator();
            while (it2.hasNext()) {
                ((HicDZW) it2.next()).osx7Pl0E(i10, i11);
            }
        }
    }

    public Lx1jI(View view) {
        this.njNibPNp = (View) wjvz9nzo.Lx1jI.zDWsfFRp(view);
        this.vo5p9AUA = new MY3jR(view);
    }

    public final Object eLbhX59K() {
        return this.njNibPNp.getTag(vskcqLTQ);
    }

    @Override // as0iydu.JQAVH
    public m4vzy.LNd998w getRequest() {
        Object objELbhX59K = eLbhX59K();
        if (objELbhX59K == null) {
            return null;
        }
        if (objELbhX59K instanceof m4vzy.LNd998w) {
            return (m4vzy.LNd998w) objELbhX59K;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // as0iydu.JQAVH
    public void getSize(HicDZW hicDZW) {
        this.vo5p9AUA.zDWsfFRp(hicDZW);
    }

    public View getView() {
        return this.njNibPNp;
    }

    public final void ivfTYNl() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.gmzPK;
        if (onAttachStateChangeListener == null || !this.xINpNt2d) {
            return;
        }
        this.njNibPNp.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.xINpNt2d = false;
    }

    @Override // as0iydu.MY3jR, as0iydu.JQAVH
    public void onLoadCleared(Drawable drawable) {
        super.onLoadCleared(drawable);
        this.vo5p9AUA.aXYSYCVY();
        if (this.zYD7SXW6) {
            return;
        }
        ivfTYNl();
    }

    @Override // as0iydu.MY3jR, as0iydu.JQAVH
    public void onLoadStarted(Drawable drawable) {
        super.onLoadStarted(drawable);
        zDWsfFRp();
    }

    public final void osx7Pl0E(Object obj) {
        fdmP9GD = true;
        this.njNibPNp.setTag(vskcqLTQ, obj);
    }

    @Override // as0iydu.JQAVH
    public void removeCallback(HicDZW hicDZW) {
        this.vo5p9AUA.qLLw0g(hicDZW);
    }

    @Override // as0iydu.JQAVH
    public void setRequest(m4vzy.LNd998w lNd998w) {
        osx7Pl0E(lNd998w);
    }

    public String toString() {
        return "Target for: " + this.njNibPNp;
    }

    public final void zDWsfFRp() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.gmzPK;
        if (onAttachStateChangeListener == null || this.xINpNt2d) {
            return;
        }
        this.njNibPNp.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.xINpNt2d = true;
    }
}
