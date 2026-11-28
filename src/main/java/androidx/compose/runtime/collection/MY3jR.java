package androidx.compose.runtime.collection;

import android.util.SparseArray;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public final SparseArray eszJ2B0a;

    public MY3jR(SparseArray sparseArray) {
        this.eszJ2B0a = sparseArray;
    }

    public final void aXYSYCVY(int i10, Object obj) {
        this.eszJ2B0a.put(i10, obj);
    }

    public final Object eszJ2B0a(int i10) {
        return this.eszJ2B0a.get(i10);
    }

    public MY3jR(int i10) {
        this(new SparseArray(i10));
    }

    public /* synthetic */ MY3jR(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 10 : i10);
    }
}
