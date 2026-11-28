package p269io.ktor.utils.io.jvm.javaio;

import java.io.InputStream;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import p269io.ktor.utils.io.LNd998w;
import p738ya.MY3jR;
import p738ya.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 {
    public static final LNd998w aXYSYCVY(InputStream inputStream, CoroutineContext context, XbU7b pool) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pool, "pool");
        return new AAnYcst(p591tb.XbU7b.eszJ2B0a(inputStream), context);
    }

    public static /* synthetic */ LNd998w eLbhX59K(InputStream inputStream, CoroutineContext coroutineContext, XbU7b xbU7b, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = Q5YIo.aXYSYCVY();
        }
        if ((i10 & 2) != 0) {
            xbU7b = MY3jR.eszJ2B0a();
        }
        return aXYSYCVY(inputStream, coroutineContext, xbU7b);
    }

    public static final LNd998w eszJ2B0a(InputStream inputStream, CoroutineContext context, XbU7b pool) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pool, "pool");
        return new AAnYcst(p591tb.XbU7b.eszJ2B0a(inputStream), context);
    }
}
