package net.one97.storefront.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0012\u0012\u0004\u0012\u0002H\u00010\u0002j\b\u0012\u0004\u0012\u0002H\u0001`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR-\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fj\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/utils/SmartArrayList;", "T", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "<init>", "()V", "hashSet", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "getHashSet", "()Ljava/util/HashSet;", "refreshTags", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getRefreshTags", "()Ljava/util/HashMap;", "add", "", "element", "(Ljava/lang/Object;)Z", "remove", "addTagsForView", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartArrayList<T> extends ArrayList<T> {
    public static final int $stable = 8;
    private final HashSet<T> hashSet = new HashSet<>();
    private final HashMap<String, Integer> refreshTags = new HashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T element) {
        if (this.hashSet.contains(element)) {
            return false;
        }
        this.hashSet.add(element);
        if (element instanceof View) {
            addTagsForView((View) element);
        }
        return super.add(element);
    }

    public final void addTagsForView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList<String> refreshTags = view.getRefreshTags();
        Intrinsics.checkNotNullExpressionValue(refreshTags, "getRefreshTags(...)");
        for (String str : refreshTags) {
            HashMap<String, Integer> map = this.refreshTags;
            Integer num = map.get(str);
            if (num == null) {
                num = 0;
                map.put(str, num);
            }
            map.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    public final HashSet<T> getHashSet() {
        return this.hashSet;
    }

    public final HashMap<String, Integer> getRefreshTags() {
        return this.refreshTags;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i10) {
        return (T) removeAt(i10);
    }

    public /* bridge */ Object removeAt(int i10) {
        return super.remove(i10);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        if (!this.hashSet.contains(element)) {
            return false;
        }
        this.hashSet.remove(element);
        return super.remove(element);
    }
}
