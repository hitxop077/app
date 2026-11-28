package cozkde5;

import android.util.SparseArray;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class LNd998w {
    public static final SparseArray eszJ2B0a = new SparseArray();

    public static Object eszJ2B0a(View view, Object obj, int i10) {
        Object tag = view.getTag(i10);
        view.setTag(i10, obj);
        return tag;
    }
}
