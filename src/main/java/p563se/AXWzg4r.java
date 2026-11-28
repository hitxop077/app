package p563se;

import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class AXWzg4r {
    public List eszJ2B0a = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        View eszJ2B0a(View view, AttributeSet attributeSet);

        Class getViewType();
    }

    public View aXYSYCVY(View view, AttributeSet attributeSet) {
        if (view == null) {
            return null;
        }
        View viewEszJ2B0a = view;
        for (Pair pair : this.eszJ2B0a) {
            if (((Class) pair.first).isInstance(view)) {
                viewEszJ2B0a = ((MY3jR) pair.second).eszJ2B0a(viewEszJ2B0a, attributeSet);
            }
        }
        return viewEszJ2B0a;
    }

    public void eszJ2B0a(MY3jR mY3jR) {
        this.eszJ2B0a.add(new Pair(mY3jR.getViewType(), mY3jR));
    }
}
