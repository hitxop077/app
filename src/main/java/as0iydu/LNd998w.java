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
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w implements JQAVH {
    public static final int fdmP9GD = com.bumptech.glide.HicDZW.glide_custom_view_target_tag;
    public View.OnAttachStateChangeListener gmzPK;
    public final MY3jR njNibPNp;
    public final View vo5p9AUA;
    public boolean xINpNt2d;
    public boolean zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static Integer ivfTYNl;
        public final List aXYSYCVY = new ArrayList();
        public boolean eLbhX59K;
        public final View eszJ2B0a;
        public ViewTreeObserverOnPreDrawListenerC0748MY3jR zDWsfFRp;

        /* JADX INFO: renamed from: as0iydu.LNd998w$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class ViewTreeObserverOnPreDrawListenerC0748MY3jR implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference njNibPNp;

            public ViewTreeObserverOnPreDrawListenerC0748MY3jR(MY3jR mY3jR) {
                this.njNibPNp = new WeakReference(mY3jR);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                Log.isLoggable("CustomViewTarget", 2);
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
            Log.isLoggable("CustomViewTarget", 4);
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
                ViewTreeObserverOnPreDrawListenerC0748MY3jR viewTreeObserverOnPreDrawListenerC0748MY3jR = new ViewTreeObserverOnPreDrawListenerC0748MY3jR(this);
                this.zDWsfFRp = viewTreeObserverOnPreDrawListenerC0748MY3jR;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0748MY3jR);
            }
        }

        public final void zPJpxWz(int i10, int i11) {
            Iterator it2 = new ArrayList(this.aXYSYCVY).iterator();
            while (it2.hasNext()) {
                ((HicDZW) it2.next()).osx7Pl0E(i10, i11);
            }
        }
    }

    public LNd998w(View view) {
        this.vo5p9AUA = (View) wjvz9nzo.Lx1jI.zDWsfFRp(view);
        this.njNibPNp = new MY3jR(view);
    }

    private void aXYSYCVY() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.gmzPK;
        if (onAttachStateChangeListener == null || this.xINpNt2d) {
            return;
        }
        this.vo5p9AUA.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.xINpNt2d = true;
    }

    private void eLbhX59K() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.gmzPK;
        if (onAttachStateChangeListener == null || !this.xINpNt2d) {
            return;
        }
        this.vo5p9AUA.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.xINpNt2d = false;
    }

    private Object eszJ2B0a() {
        return this.vo5p9AUA.getTag(fdmP9GD);
    }

    private void osx7Pl0E(Object obj) {
        this.vo5p9AUA.setTag(fdmP9GD, obj);
    }

    @Override // as0iydu.JQAVH
    public final m4vzy.LNd998w getRequest() {
        Object objEszJ2B0a = eszJ2B0a();
        if (objEszJ2B0a == null) {
            return null;
        }
        if (objEszJ2B0a instanceof m4vzy.LNd998w) {
            return (m4vzy.LNd998w) objEszJ2B0a;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // as0iydu.JQAVH
    public final void getSize(HicDZW hicDZW) {
        this.njNibPNp.zDWsfFRp(hicDZW);
    }

    @Override // as0iydu.JQAVH
    public final void onLoadCleared(Drawable drawable) {
        this.njNibPNp.aXYSYCVY();
        zDWsfFRp(drawable);
        if (this.zYD7SXW6) {
            return;
        }
        eLbhX59K();
    }

    @Override // as0iydu.JQAVH
    public final void onLoadStarted(Drawable drawable) {
        aXYSYCVY();
        ivfTYNl(drawable);
    }

    @Override // as0iydu.JQAVH
    public final void removeCallback(HicDZW hicDZW) {
        this.njNibPNp.qLLw0g(hicDZW);
    }

    @Override // as0iydu.JQAVH
    public final void setRequest(m4vzy.LNd998w lNd998w) {
        osx7Pl0E(lNd998w);
    }

    public String toString() {
        return "Target for: " + this.vo5p9AUA;
    }

    public abstract void zDWsfFRp(Drawable drawable);

    @Override // plbwg9.Bv3FS
    public void onDestroy() {
    }

    @Override // plbwg9.Bv3FS
    public void onStart() {
    }

    @Override // plbwg9.Bv3FS
    public void onStop() {
    }

    public void ivfTYNl(Drawable drawable) {
    }
}
