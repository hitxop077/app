package com.paytm.android.pd.tomobilenew.usecase;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class FtRxP0tp {
    public final List aXYSYCVY;
    public final List eszJ2B0a;

    public FtRxP0tp(List mainList, List backupList) {
        Intrinsics.checkNotNullParameter(mainList, "mainList");
        Intrinsics.checkNotNullParameter(backupList, "backupList");
        this.eszJ2B0a = mainList;
        this.aXYSYCVY = backupList;
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FtRxP0tp)) {
            return false;
        }
        FtRxP0tp ftRxP0tp = (FtRxP0tp) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, ftRxP0tp.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, ftRxP0tp.aXYSYCVY);
    }

    public final List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "SuggestionResponse(mainList=" + this.eszJ2B0a + ", backupList=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ FtRxP0tp(List list, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? CollectionsKt.emptyList() : list, (i10 & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
