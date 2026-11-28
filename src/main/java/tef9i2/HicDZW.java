package tef9i2;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW implements XbU7b {
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        Animation eszJ2B0a(Context context);
    }

    public HicDZW(MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    @Override // tef9i2.XbU7b
    public boolean eszJ2B0a(Object obj, XbU7b.MY3jR mY3jR) {
        View view = mY3jR.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.eszJ2B0a.eszJ2B0a(view.getContext()));
        return false;
    }
}
