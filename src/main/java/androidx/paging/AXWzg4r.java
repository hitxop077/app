package androidx.paging;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {
    public static final boolean eszJ2B0a(ROakya rOakya, ROakya rOakya2, RkdvoZ loadType) {
        Intrinsics.checkNotNullParameter(rOakya, "<this>");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (rOakya2 == null) {
            return true;
        }
        if ((rOakya2 instanceof ROakya.AAnYcst) && (rOakya instanceof ROakya.MY3jR)) {
            return true;
        }
        if ((rOakya instanceof ROakya.AAnYcst) && (rOakya2 instanceof ROakya.MY3jR)) {
            return false;
        }
        return (rOakya.eszJ2B0a() == rOakya2.eszJ2B0a() && rOakya.aXYSYCVY() == rOakya2.aXYSYCVY() && rOakya2.ivfTYNl(loadType) <= rOakya.ivfTYNl(loadType)) ? false : true;
    }
}
