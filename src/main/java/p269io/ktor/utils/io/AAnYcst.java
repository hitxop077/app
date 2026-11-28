package p269io.ktor.utils.io;

import kotlin.jvm.internal.Intrinsics;
import p591tb.Gyx10a;
import p591tb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static final LNd998w aXYSYCVY(byte[] content, int i10, int i11) {
        Intrinsics.checkNotNullParameter(content, "content");
        MY3jR mY3jR = new MY3jR();
        mY3jR.write(content, i10, i11 + i10);
        return eszJ2B0a(mY3jR);
    }

    public static /* synthetic */ LNd998w eLbhX59K(byte[] bArr, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = bArr.length;
        }
        return aXYSYCVY(bArr, i10, i11);
    }

    public static final LNd998w eszJ2B0a(Gyx10a source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return new PGzD6265(source);
    }
}
