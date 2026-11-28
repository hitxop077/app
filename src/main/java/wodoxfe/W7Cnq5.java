package wodoxfe;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements XbU7b {
    public int aXYSYCVY;
    public final Object[] eszJ2B0a;

    public W7Cnq5(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.eszJ2B0a = new Object[i10];
    }

    public final boolean aXYSYCVY(Object obj) {
        int i10 = this.aXYSYCVY;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.eszJ2B0a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // wodoxfe.XbU7b
    public Object acquire() {
        int i10 = this.aXYSYCVY;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.eszJ2B0a[i11];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.eszJ2B0a[i11] = null;
        this.aXYSYCVY--;
        return obj;
    }

    @Override // wodoxfe.XbU7b
    public boolean eszJ2B0a(Object instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (aXYSYCVY(instance)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.aXYSYCVY;
        Object[] objArr = this.eszJ2B0a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = instance;
        this.aXYSYCVY = i10 + 1;
        return true;
    }
}
