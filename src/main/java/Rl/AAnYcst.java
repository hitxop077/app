package Rl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.common.utils.AL02fFI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends ArrayList {
    private final MY3jR getCJRDynamicDependencyItemForCatId(String str) {
        Iterator<E> it2 = iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(null);
        return null;
    }

    private final String getMaxVersion(String str) {
        getCJRDynamicDependencyItemForCatId(str);
        return null;
    }

    private final String getMinVersion(String str) {
        getCJRDynamicDependencyItemForCatId(str);
        return null;
    }

    public /* bridge */ boolean contains(MY3jR mY3jR) {
        return super.contains((Object) mY3jR);
    }

    public final List<String> getAllSupportedCategoryIds() {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it2 = iterator();
        if (!it2.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        throw null;
    }

    public final List<String> getAllSupportedUrlTypes() {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it2 = iterator();
        if (!it2.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        throw null;
    }

    public final String getDataUrlForCategoryId(String str) {
        getCJRDynamicDependencyItemForCatId(str);
        return null;
    }

    public final String getH5UniqueIdForCategoryId(String str) {
        getCJRDynamicDependencyItemForCatId(str);
        return null;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public final String getUrlTypeForCategoryId(String str) {
        getCJRDynamicDependencyItemForCatId(str);
        return null;
    }

    public final String getVerticalName(String str) {
        getCJRDynamicDependencyItemForCatId(str);
        return null;
    }

    public final String getWebUrlForCategoryId(String str) {
        getCJRDynamicDependencyItemForCatId(str);
        return null;
    }

    public /* bridge */ int indexOf(MY3jR mY3jR) {
        return super.indexOf((Object) mY3jR);
    }

    public final boolean isCompatibleWithMaxVersion(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        String maxVersion = getMaxVersion(str);
        if (maxVersion == null || maxVersion.length() == 0) {
            return true;
        }
        return AL02fFI.wtGiK9b(maxVersion, context);
    }

    public final boolean isCompatibleWithMinVersion(String str, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null) {
            return false;
        }
        String minVersion = getMinVersion(str);
        if (minVersion == null || minVersion.length() == 0) {
            return true;
        }
        return AL02fFI.nyeBEo(minVersion, context);
    }

    public /* bridge */ int lastIndexOf(MY3jR mY3jR) {
        return super.lastIndexOf((Object) mY3jR);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ MY3jR remove(int i10) {
        removeAt(i10);
        return null;
    }

    public /* bridge */ MY3jR removeAt(int i10) {
        android.support.v4.media.MY3jR.eszJ2B0a(super.remove(i10));
        return null;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        return -1;
    }

    public /* bridge */ boolean remove(MY3jR mY3jR) {
        return super.remove((Object) mY3jR);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        return false;
    }
}
