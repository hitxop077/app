package p403n3;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class AAnYcst {
    public int aXYSYCVY;
    public InterfaceC1572AAnYcst eLbhX59K;
    public final View eszJ2B0a;

    /* JADX INFO: renamed from: n3.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC1572AAnYcst {
        void ewis9();

        void znIff();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public MY3jR() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect rect = new Rect();
            AAnYcst.this.eszJ2B0a.getWindowVisibleDisplayFrame(rect);
            int iHeight = rect.height();
            AAnYcst aAnYcst = AAnYcst.this;
            int i10 = aAnYcst.aXYSYCVY;
            if (i10 == 0) {
                aAnYcst.aXYSYCVY = iHeight;
                return;
            }
            if (i10 == iHeight) {
                return;
            }
            if (i10 - iHeight > 400) {
                if (aAnYcst.eLbhX59K != null) {
                    AAnYcst.this.eLbhX59K.ewis9();
                }
                AAnYcst.this.aXYSYCVY = iHeight;
            } else if (iHeight - i10 > 400) {
                if (aAnYcst.eLbhX59K != null) {
                    AAnYcst.this.eLbhX59K.znIff();
                }
                AAnYcst.this.aXYSYCVY = iHeight;
            }
        }
    }

    public AAnYcst(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        this.eszJ2B0a = decorView;
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(new MY3jR());
    }

    public static void eLbhX59K(Activity activity, InterfaceC1572AAnYcst interfaceC1572AAnYcst) {
        new AAnYcst(activity).zDWsfFRp(interfaceC1572AAnYcst);
    }

    public final void zDWsfFRp(InterfaceC1572AAnYcst interfaceC1572AAnYcst) {
        this.eLbhX59K = interfaceC1572AAnYcst;
    }
}
