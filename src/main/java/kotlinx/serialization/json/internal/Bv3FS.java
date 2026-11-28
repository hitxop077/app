package kotlinx.serialization.json.internal;

import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class Bv3FS {
    public int aXYSYCVY;
    public final ArrayDeque eszJ2B0a = new ArrayDeque();

    public final char[] aXYSYCVY(int i10) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.eszJ2B0a.removeLastOrNull();
            if (cArr != null) {
                this.aXYSYCVY -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i10] : cArr;
    }

    public final void eszJ2B0a(char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        synchronized (this) {
            try {
                if (this.aXYSYCVY + array.length < JQAVH.eszJ2B0a) {
                    this.aXYSYCVY += array.length;
                    this.eszJ2B0a.addLast(array);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
