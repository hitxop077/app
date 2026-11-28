package Pc;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AAnYcst {
    public static final MY3jR eszJ2B0a(Iterable iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        return MY3jR.vo5p9AUA.eszJ2B0a(iterable instanceof List ? (List) iterable : CollectionsKt.toList(iterable));
    }
}
