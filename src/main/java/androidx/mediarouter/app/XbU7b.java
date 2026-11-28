package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static int aXYSYCVY(Context context) {
        float fraction;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        boolean z10 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(z10 ? o27dfwyf.LNd998w.mr_dialog_fixed_width_minor : o27dfwyf.LNd998w.mr_dialog_fixed_width_major, typedValue, true);
        int i10 = typedValue.type;
        if (i10 == 5) {
            fraction = typedValue.getDimension(displayMetrics);
        } else {
            if (i10 != 6) {
                return -2;
            }
            int i11 = displayMetrics.widthPixels;
            fraction = typedValue.getFraction(i11, i11);
        }
        return (int) fraction;
    }

    public static Set dUI84(List list, List list2) {
        HashSet hashSet = new HashSet(list);
        hashSet.removeAll(list2);
        return hashSet;
    }

    public static int eLbhX59K(Context context) {
        if (context.getResources().getBoolean(o27dfwyf.AAnYcst.is_tablet)) {
            return aXYSYCVY(context);
        }
        return -1;
    }

    public static int eszJ2B0a(Context context) {
        return !context.getResources().getBoolean(o27dfwyf.AAnYcst.is_tablet) ? -1 : -2;
    }

    public static HashMap ivfTYNl(ListView listView, ArrayAdapter arrayAdapter) {
        HashMap map = new HashMap();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        for (int i10 = 0; i10 < listView.getChildCount(); i10++) {
            Object item = arrayAdapter.getItem(firstVisiblePosition + i10);
            View childAt = listView.getChildAt(i10);
            map.put(item, new Rect(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom()));
        }
        return map;
    }

    public static BitmapDrawable oZ7qYn(Context context, View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        view.draw(new Canvas(bitmapCreateBitmap));
        return new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
    }

    public static Set osx7Pl0E(List list, List list2) {
        HashSet hashSet = new HashSet(list2);
        hashSet.removeAll(list);
        return hashSet;
    }

    public static boolean rjljd6i(List list, List list2) {
        return new HashSet(list).equals(new HashSet(list2));
    }

    public static HashMap zDWsfFRp(Context context, ListView listView, ArrayAdapter arrayAdapter) {
        HashMap map = new HashMap();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        for (int i10 = 0; i10 < listView.getChildCount(); i10++) {
            map.put(arrayAdapter.getItem(firstVisiblePosition + i10), oZ7qYn(context, listView.getChildAt(i10)));
        }
        return map;
    }
}
