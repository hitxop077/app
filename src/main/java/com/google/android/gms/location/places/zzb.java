package com.google.android.gms.location.places;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public abstract class zzb extends AbstractSafeParcelable {
    public static Set q1ORKN(List list) {
        return (list == null || list.isEmpty()) ? Collections.EMPTY_SET : Collections.unmodifiableSet(new HashSet(list));
    }

    public static List qLLw0g(Collection collection) {
        return (collection == null || collection.isEmpty()) ? Collections.EMPTY_LIST : new ArrayList(collection);
    }
}
