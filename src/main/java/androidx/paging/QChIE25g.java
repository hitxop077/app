package androidx.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QChIE25g {
    public static final boolean eszJ2B0a(NUIvmoc nUIvmoc, NUIvmoc previous, RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(nUIvmoc, "<this>");
        Intrinsics.checkNotNullParameter(previous, "previous");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (nUIvmoc.eszJ2B0a() > previous.eszJ2B0a()) {
            return true;
        }
        if (nUIvmoc.eszJ2B0a() < previous.eszJ2B0a()) {
            return false;
        }
        return AXWzg4r.eszJ2B0a(nUIvmoc.aXYSYCVY(), previous.aXYSYCVY(), loadType);
    }
}
