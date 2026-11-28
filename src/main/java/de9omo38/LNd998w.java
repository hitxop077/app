package de9omo38;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements AAnYcst {
    public static final LNd998w aXYSYCVY = new LNd998w();

    @Override // de9omo38.AAnYcst
    public Rect eszJ2B0a(Activity activity) throws Exception {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (MY3jR.eszJ2B0a.eszJ2B0a(activity)) {
                Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke);
            } else {
                Object objInvoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type android.graphics.Rect");
                rect.set((Rect) objInvoke2);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof NoSuchFieldException ? true : e10 instanceof NoSuchMethodException ? true : e10 instanceof IllegalAccessException ? true : e10 instanceof InvocationTargetException)) {
                throw e10;
            }
            AAnYcst.eszJ2B0a.aXYSYCVY();
            HicDZW.osx7Pl0E(activity, rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        MY3jR mY3jR = MY3jR.eszJ2B0a;
        if (!mY3jR.eszJ2B0a(activity)) {
            int iIvfTYNl = HicDZW.ivfTYNl(activity);
            int i10 = rect.bottom;
            if (i10 + iIvfTYNl == point.y) {
                rect.bottom = i10 + iIvfTYNl;
            } else {
                int i11 = rect.right;
                if (i11 + iIvfTYNl == point.x) {
                    rect.right = i11 + iIvfTYNl;
                } else if (rect.left == iIvfTYNl) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !mY3jR.eszJ2B0a(activity)) {
            Intrinsics.checkNotNull(defaultDisplay);
            DisplayCutout displayCutoutZDWsfFRp = HicDZW.zDWsfFRp(defaultDisplay);
            if (displayCutoutZDWsfFRp != null) {
                int i12 = rect.left;
                NUIvmoc nUIvmoc = NUIvmoc.eszJ2B0a;
                if (i12 == nUIvmoc.aXYSYCVY(displayCutoutZDWsfFRp)) {
                    rect.left = 0;
                }
                if (point.x - rect.right == nUIvmoc.eLbhX59K(displayCutoutZDWsfFRp)) {
                    rect.right += nUIvmoc.eLbhX59K(displayCutoutZDWsfFRp);
                }
                if (rect.top == nUIvmoc.zDWsfFRp(displayCutoutZDWsfFRp)) {
                    rect.top = 0;
                }
                if (point.y - rect.bottom == nUIvmoc.eszJ2B0a(displayCutoutZDWsfFRp)) {
                    rect.bottom += nUIvmoc.eszJ2B0a(displayCutoutZDWsfFRp);
                }
            }
        }
        return rect;
    }
}
