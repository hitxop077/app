package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
final class OverlayListView extends ListView {
    public final List njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int dUI84;
        public Rect eLbhX59K;
        public BitmapDrawable eszJ2B0a;
        public long ivfTYNl;
        public Rect osx7Pl0E;
        public boolean q1ORKN;
        public boolean qLLw0g;
        public InterfaceC0620MY3jR uTIfLNK0;
        public Interpolator zDWsfFRp;
        public long zPJpxWz;
        public float aXYSYCVY = 1.0f;
        public float oZ7qYn = 1.0f;
        public float rjljd6i = 1.0f;

        /* JADX INFO: renamed from: androidx.mediarouter.app.OverlayListView$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public interface InterfaceC0620MY3jR {
            void eszJ2B0a();
        }

        public MY3jR(BitmapDrawable bitmapDrawable, Rect rect) {
            this.eszJ2B0a = bitmapDrawable;
            this.osx7Pl0E = rect;
            this.eLbhX59K = new Rect(rect);
            BitmapDrawable bitmapDrawable2 = this.eszJ2B0a;
            if (bitmapDrawable2 != null) {
                bitmapDrawable2.setAlpha((int) (this.aXYSYCVY * 255.0f));
                this.eszJ2B0a.setBounds(this.eLbhX59K);
            }
        }

        public boolean aXYSYCVY() {
            return this.qLLw0g;
        }

        public MY3jR dUI84(int i10) {
            this.dUI84 = i10;
            return this;
        }

        public MY3jR eLbhX59K(float f10, float f11) {
            this.oZ7qYn = f10;
            this.rjljd6i = f11;
            return this;
        }

        public BitmapDrawable eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public MY3jR ivfTYNl(long j10) {
            this.ivfTYNl = j10;
            return this;
        }

        public void oZ7qYn(long j10) {
            this.zPJpxWz = j10;
            this.qLLw0g = true;
        }

        public MY3jR osx7Pl0E(Interpolator interpolator) {
            this.zDWsfFRp = interpolator;
            return this;
        }

        public void rjljd6i() {
            this.qLLw0g = true;
            this.q1ORKN = true;
            InterfaceC0620MY3jR interfaceC0620MY3jR = this.uTIfLNK0;
            if (interfaceC0620MY3jR != null) {
                interfaceC0620MY3jR.eszJ2B0a();
            }
        }

        public MY3jR zDWsfFRp(InterfaceC0620MY3jR interfaceC0620MY3jR) {
            this.uTIfLNK0 = interfaceC0620MY3jR;
            return this;
        }

        public boolean zPJpxWz(long j10) {
            if (this.q1ORKN) {
                return false;
            }
            float fMax = this.qLLw0g ? Math.max(0.0f, Math.min(1.0f, (j10 - this.zPJpxWz) / this.ivfTYNl)) : 0.0f;
            Interpolator interpolator = this.zDWsfFRp;
            float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
            int i10 = (int) (this.dUI84 * interpolation);
            Rect rect = this.eLbhX59K;
            Rect rect2 = this.osx7Pl0E;
            rect.top = rect2.top + i10;
            rect.bottom = rect2.bottom + i10;
            float f10 = this.oZ7qYn;
            float f11 = f10 + ((this.rjljd6i - f10) * interpolation);
            this.aXYSYCVY = f11;
            BitmapDrawable bitmapDrawable = this.eszJ2B0a;
            if (bitmapDrawable != null && rect != null) {
                bitmapDrawable.setAlpha((int) (f11 * 255.0f));
                this.eszJ2B0a.setBounds(this.eLbhX59K);
            }
            if (this.qLLw0g && fMax >= 1.0f) {
                this.q1ORKN = true;
                InterfaceC0620MY3jR interfaceC0620MY3jR = this.uTIfLNK0;
                if (interfaceC0620MY3jR != null) {
                    interfaceC0620MY3jR.eszJ2B0a();
                }
            }
            return !this.q1ORKN;
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new ArrayList();
    }

    public void aXYSYCVY() {
        for (MY3jR mY3jR : this.njNibPNp) {
            if (!mY3jR.aXYSYCVY()) {
                mY3jR.oZ7qYn(getDrawingTime());
            }
        }
    }

    public void eLbhX59K() {
        Iterator it2 = this.njNibPNp.iterator();
        while (it2.hasNext()) {
            ((MY3jR) it2.next()).rjljd6i();
        }
    }

    public void eszJ2B0a(MY3jR mY3jR) {
        this.njNibPNp.add(mY3jR);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.njNibPNp.size() > 0) {
            Iterator it2 = this.njNibPNp.iterator();
            while (it2.hasNext()) {
                MY3jR mY3jR = (MY3jR) it2.next();
                BitmapDrawable bitmapDrawableEszJ2B0a = mY3jR.eszJ2B0a();
                if (bitmapDrawableEszJ2B0a != null) {
                    bitmapDrawableEszJ2B0a.draw(canvas);
                }
                if (!mY3jR.zPJpxWz(getDrawingTime())) {
                    it2.remove();
                }
            }
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new ArrayList();
    }
}
