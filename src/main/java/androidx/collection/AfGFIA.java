package androidx.collection;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA extends QLaNltKD {
    public /* synthetic */ AfGFIA(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 16 : i10);
    }

    public final void dUI84(int i10) {
        Object[] objArr = this.eszJ2B0a;
        if (objArr.length < i10) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i10, (objArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.eszJ2B0a = objArrCopyOf;
        }
    }

    public final boolean ivfTYNl(Object obj) {
        dUI84(this.aXYSYCVY + 1);
        Object[] objArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY;
        objArr[i10] = obj;
        this.aXYSYCVY = i10 + 1;
        return true;
    }

    public final boolean oZ7qYn(Object obj) {
        int iAXYSYCVY = aXYSYCVY(obj);
        if (iAXYSYCVY < 0) {
            return false;
        }
        rjljd6i(iAXYSYCVY);
        return true;
    }

    public final void osx7Pl0E() {
        ArraysKt.fill(this.eszJ2B0a, (Object) null, 0, this.aXYSYCVY);
        this.aXYSYCVY = 0;
    }

    public final Object rjljd6i(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.aXYSYCVY)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Index ");
            sb2.append(i10);
            sb2.append(" must be in 0..");
            sb2.append(this.aXYSYCVY - 1);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        Object[] objArr = this.eszJ2B0a;
        Object obj = objArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.copyInto(objArr, objArr, i10, i10 + 1, i11);
        }
        int i12 = this.aXYSYCVY - 1;
        this.aXYSYCVY = i12;
        objArr[i12] = null;
        return obj;
    }

    public AfGFIA(int i10) {
        super(i10, null);
    }
}
