package com.paytm.sprint.sdk.debug;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001al\u0010\u0000\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001\"\u0004\b\u0000\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00040\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00030\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u00030\u000bH\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\f"}, d2 = {"coalesceOrPrepend", "Lkotlin/Pair;", "", "T", "", "capacity", "", "matches", "Lkotlin/Function1;", "merge", "create", "Lkotlin/Function0;", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CoalescingKt {
    public static final <T> Pair<List<T>, Boolean> coalesceOrPrepend(List<? extends T> list, int i10, Function1<? super T, Boolean> matches, Function1<? super T, ? extends T> merge, Function0<? extends T> create) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(matches, "matches");
        Intrinsics.checkNotNullParameter(merge, "merge");
        Intrinsics.checkNotNullParameter(create, "create");
        Iterator<? extends T> it2 = list.iterator();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            }
            if (matches.invoke(it2.next()).booleanValue()) {
                break;
            }
            i12++;
        }
        if (i12 < 0) {
            if (list.size() >= i10) {
                list = CollectionsKt.dropLast(list, 1);
            }
            return TuplesKt.to(CollectionsKt.plus((Collection) CollectionsKt.listOf(create.invoke()), (Iterable) list), Boolean.TRUE);
        }
        List listListOf = CollectionsKt.listOf(merge.invoke(list.get(i12)));
        ArrayList arrayList = new ArrayList();
        for (T t10 : list) {
            int i13 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (i11 != i12) {
                arrayList.add(t10);
            }
            i11 = i13;
        }
        return TuplesKt.to(CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList), Boolean.FALSE);
    }
}
