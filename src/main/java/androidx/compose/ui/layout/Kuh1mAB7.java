package androidx.compose.ui.layout;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 implements UvR31Td {
    public final FsJiNjAN eszJ2B0a;

    public Kuh1mAB7(FsJiNjAN fsJiNjAN) {
        this.eszJ2B0a = fsJiNjAN;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Kuh1mAB7) && Intrinsics.areEqual(this.eszJ2B0a, ((Kuh1mAB7) obj).eszJ2B0a);
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode();
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicHeight(NUIvmoc nUIvmoc, List list, int i10) {
        return this.eszJ2B0a.maxIntrinsicHeight(nUIvmoc, androidx.compose.ui.node.FsJiNjAN.eszJ2B0a(nUIvmoc), i10);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int maxIntrinsicWidth(NUIvmoc nUIvmoc, List list, int i10) {
        return this.eszJ2B0a.maxIntrinsicWidth(nUIvmoc, androidx.compose.ui.node.FsJiNjAN.eszJ2B0a(nUIvmoc), i10);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    /* JADX INFO: renamed from: measure-3p2s80s */
    public O0DWnU mo12measure3p2s80s(QLaNltKD qLaNltKD, List list, long j10) {
        return this.eszJ2B0a.mo83measure3p2s80s(qLaNltKD, androidx.compose.ui.node.FsJiNjAN.eszJ2B0a(qLaNltKD), j10);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicHeight(NUIvmoc nUIvmoc, List list, int i10) {
        return this.eszJ2B0a.minIntrinsicHeight(nUIvmoc, androidx.compose.ui.node.FsJiNjAN.eszJ2B0a(nUIvmoc), i10);
    }

    @Override // androidx.compose.ui.layout.UvR31Td
    public int minIntrinsicWidth(NUIvmoc nUIvmoc, List list, int i10) {
        return this.eszJ2B0a.minIntrinsicWidth(nUIvmoc, androidx.compose.ui.node.FsJiNjAN.eszJ2B0a(nUIvmoc), i10);
    }

    public String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.eszJ2B0a + ')';
    }
}
