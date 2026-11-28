package giothpj5;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w extends MY3jR {
    public LNd998w() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void eLbhX59K(MY3jR.RFQ3AA8 key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        aXYSYCVY().put(key, obj);
    }

    @Override // giothpj5.MY3jR
    public Object eszJ2B0a(MY3jR.RFQ3AA8 key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return aXYSYCVY().get(key);
    }

    public LNd998w(Map initialExtras) {
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
        aXYSYCVY().putAll(initialExtras);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LNd998w(MY3jR initialExtras) {
        this(initialExtras.aXYSYCVY());
        Intrinsics.checkNotNullParameter(initialExtras, "initialExtras");
    }

    public /* synthetic */ LNd998w(MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? MY3jR.AAnYcst.eLbhX59K : mY3jR);
    }
}
