package androidx.databinding;

import android.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static N1vNRFSd eszJ2B0a = new DataBinderMapperImpl();

    public static VI3TfJlk aXYSYCVY(View view, XbU7b xbU7b) {
        VI3TfJlk vI3TfJlkOsx7Pl0E = osx7Pl0E(view);
        if (vI3TfJlkOsx7Pl0E != null) {
            return vI3TfJlkOsx7Pl0E;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            throw new IllegalArgumentException("View is not a binding layout");
        }
        int layoutId = eszJ2B0a.getLayoutId((String) tag);
        if (layoutId != 0) {
            return eszJ2B0a.getDataBinder(xbU7b, view, layoutId);
        }
        throw new IllegalArgumentException("View is not a binding layout. Tag: " + tag);
    }

    public static XbU7b dUI84() {
        return null;
    }

    public static VI3TfJlk eLbhX59K(XbU7b xbU7b, View view, int i10) {
        return eszJ2B0a.getDataBinder(xbU7b, view, i10);
    }

    public static VI3TfJlk eszJ2B0a(View view) {
        return aXYSYCVY(view, null);
    }

    public static VI3TfJlk ivfTYNl(XbU7b xbU7b, ViewGroup viewGroup, int i10, int i11) {
        int childCount = viewGroup.getChildCount();
        int i12 = childCount - i10;
        if (i12 == 1) {
            return eLbhX59K(xbU7b, viewGroup.getChildAt(childCount - 1), i11);
        }
        View[] viewArr = new View[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            viewArr[i13] = viewGroup.getChildAt(i13 + i10);
        }
        return zDWsfFRp(xbU7b, viewArr, i11);
    }

    public static VI3TfJlk oZ7qYn(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10) {
        return rjljd6i(layoutInflater, i10, viewGroup, z10, null);
    }

    public static VI3TfJlk osx7Pl0E(View view) {
        return VI3TfJlk.getBinding(view);
    }

    public static VI3TfJlk qLLw0g(Activity activity, int i10, XbU7b xbU7b) {
        activity.setContentView(i10);
        return ivfTYNl(xbU7b, (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content), 0, i10);
    }

    public static VI3TfJlk rjljd6i(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, XbU7b xbU7b) {
        boolean z11 = viewGroup != null && z10;
        return z11 ? ivfTYNl(xbU7b, viewGroup, z11 ? viewGroup.getChildCount() : 0, i10) : eLbhX59K(xbU7b, layoutInflater.inflate(i10, viewGroup, z10), i10);
    }

    public static VI3TfJlk zDWsfFRp(XbU7b xbU7b, View[] viewArr, int i10) {
        return eszJ2B0a.getDataBinder(xbU7b, viewArr, i10);
    }

    public static VI3TfJlk zPJpxWz(Activity activity, int i10) {
        return qLLw0g(activity, i10, null);
    }
}
