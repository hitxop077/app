package androidx.databinding;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends N1vNRFSd {
    private static final String TAG = "MergedDataBinderMapper";
    private Set<Class<? extends N1vNRFSd>> mExistingMappers = new HashSet();
    private List<N1vNRFSd> mMappers = new CopyOnWriteArrayList();
    private List<String> mFeatureBindingMappers = new CopyOnWriteArrayList();

    private boolean loadFeatures() {
        boolean z10 = false;
        for (String str : this.mFeatureBindingMappers) {
            try {
                Class<?> cls = Class.forName(str);
                if (N1vNRFSd.class.isAssignableFrom(cls)) {
                    addMapper((N1vNRFSd) cls.newInstance());
                    this.mFeatureBindingMappers.remove(str);
                    z10 = true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
            }
        }
        return z10;
    }

    public void addMapper(N1vNRFSd n1vNRFSd) {
        if (this.mExistingMappers.add((Class<? extends N1vNRFSd>) n1vNRFSd.getClass())) {
            this.mMappers.add(n1vNRFSd);
            Iterator<N1vNRFSd> it2 = n1vNRFSd.collectDependencies().iterator();
            while (it2.hasNext()) {
                addMapper(it2.next());
            }
        }
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        Iterator<N1vNRFSd> it2 = this.mMappers.iterator();
        while (it2.hasNext()) {
            String strConvertBrIdToString = it2.next().convertBrIdToString(i10);
            if (strConvertBrIdToString != null) {
                return strConvertBrIdToString;
            }
        }
        if (loadFeatures()) {
            return convertBrIdToString(i10);
        }
        return null;
    }

    @Override // androidx.databinding.N1vNRFSd
    public VI3TfJlk getDataBinder(XbU7b xbU7b, View view, int i10) {
        Iterator<N1vNRFSd> it2 = this.mMappers.iterator();
        while (it2.hasNext()) {
            VI3TfJlk dataBinder = it2.next().getDataBinder(xbU7b, view, i10);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (loadFeatures()) {
            return getDataBinder(xbU7b, view, i10);
        }
        return null;
    }

    @Override // androidx.databinding.N1vNRFSd
    public int getLayoutId(String str) {
        Iterator<N1vNRFSd> it2 = this.mMappers.iterator();
        while (it2.hasNext()) {
            int layoutId = it2.next().getLayoutId(str);
            if (layoutId != 0) {
                return layoutId;
            }
        }
        if (loadFeatures()) {
            return getLayoutId(str);
        }
        return 0;
    }

    @Override // androidx.databinding.N1vNRFSd
    public VI3TfJlk getDataBinder(XbU7b xbU7b, View[] viewArr, int i10) {
        Iterator<N1vNRFSd> it2 = this.mMappers.iterator();
        while (it2.hasNext()) {
            VI3TfJlk dataBinder = it2.next().getDataBinder(xbU7b, viewArr, i10);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (loadFeatures()) {
            return getDataBinder(xbU7b, viewArr, i10);
        }
        return null;
    }

    public void addMapper(String str) {
        this.mFeatureBindingMappers.add(str + ".DataBinderMapperImpl");
    }
}
