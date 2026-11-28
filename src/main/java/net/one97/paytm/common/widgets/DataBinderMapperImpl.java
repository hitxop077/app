package net.one97.paytm.common.widgets;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a = new HashMap(0);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(1);
            eszJ2B0a = sparseArray;
            sparseArray.put(0, "_all");
        }
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        return (String) MY3jR.eszJ2B0a.get(i10);
    }

    @Override // androidx.databinding.N1vNRFSd
    public androidx.databinding.VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View view, int i10) {
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.N1vNRFSd
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = (Integer) AAnYcst.eszJ2B0a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.N1vNRFSd
    public androidx.databinding.VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
