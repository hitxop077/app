package v8wlk89;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import g13xi.RFQ3AA8;
import nozcevf.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final int[] eszJ2B0a = {R.attr.theme, RFQ3AA8.theme};
    public static final int[] aXYSYCVY = {RFQ3AA8.materialThemeOverlay};

    public static int aXYSYCVY(Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, aXYSYCVY, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static Context eLbhX59K(Context context, AttributeSet attributeSet, int i10, int i11) {
        int iAXYSYCVY = aXYSYCVY(context, attributeSet, i10, i11);
        boolean z10 = (context instanceof LNd998w) && ((LNd998w) context).eLbhX59K() == iAXYSYCVY;
        if (iAXYSYCVY == 0 || z10) {
            return context;
        }
        LNd998w lNd998w = new LNd998w(context, iAXYSYCVY);
        int iEszJ2B0a = eszJ2B0a(context, attributeSet);
        if (iEszJ2B0a != 0) {
            lNd998w.getTheme().applyStyle(iEszJ2B0a, true);
        }
        return lNd998w;
    }

    public static int eszJ2B0a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, eszJ2B0a);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? resourceId : resourceId2;
    }
}
