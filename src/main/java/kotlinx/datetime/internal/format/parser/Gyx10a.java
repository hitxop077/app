package kotlinx.datetime.internal.format.parser;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a {
    public final List aXYSYCVY;
    public final List eszJ2B0a;

    public Gyx10a(List operations, List followedBy) {
        Intrinsics.checkNotNullParameter(operations, "operations");
        Intrinsics.checkNotNullParameter(followedBy, "followedBy");
        this.eszJ2B0a = operations;
        this.aXYSYCVY = followedBy;
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final List eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.eszJ2B0a, ", ", null, null, 0, null, null, 62, null) + '(' + CollectionsKt.joinToString$default(this.aXYSYCVY, ";", null, null, 0, null, null, 62, null) + ')';
    }
}
