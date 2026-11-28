package com.paytm.android.pd.tobank.states;

import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {
    public static final ComposeList aXYSYCVY(List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return ComposeList.INSTANCE.eszJ2B0a(list);
    }

    public static final ComposeList eszJ2B0a(Object... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return ComposeList.INSTANCE.eszJ2B0a(ArraysKt.toList(elements));
    }
}
