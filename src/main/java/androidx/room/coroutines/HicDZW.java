package androidx.room.coroutines;

import java.util.Iterator;
import kotlin.ExceptionsKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HicDZW implements subv8.AAnYcst, p349lb.MY3jR {
    public CoroutineContext gmzPK;
    public final subv8.AAnYcst njNibPNp;
    public final p349lb.MY3jR vo5p9AUA;
    public Throwable zYD7SXW6;

    public HicDZW(subv8.AAnYcst delegate, p349lb.MY3jR lock) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.njNibPNp = delegate;
        this.vo5p9AUA = lock;
    }

    @Override // subv8.AAnYcst, java.lang.AutoCloseable
    public void close() {
        this.njNibPNp.close();
    }

    @Override // p349lb.MY3jR
    public void dUI84(Object obj) {
        this.vo5p9AUA.dUI84(obj);
    }

    @Override // p349lb.MY3jR
    public boolean eszJ2B0a(Object obj) {
        return this.vo5p9AUA.eszJ2B0a(obj);
    }

    @Override // subv8.AAnYcst
    public subv8.LNd998w iqeJCB(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        return this.njNibPNp.iqeJCB(sql);
    }

    @Override // p349lb.MY3jR
    public boolean ivfTYNl() {
        return this.vo5p9AUA.ivfTYNl();
    }

    public final void oZ7qYn(StringBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.gmzPK == null && this.zYD7SXW6 == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
            return;
        }
        builder.append("\t\tStatus: Acquired connection");
        builder.append('\n');
        CoroutineContext coroutineContext = this.gmzPK;
        if (coroutineContext != null) {
            builder.append("\t\tCoroutine: " + coroutineContext);
            builder.append('\n');
        }
        Throwable th2 = this.zYD7SXW6;
        if (th2 != null) {
            builder.append("\t\tAcquired:");
            builder.append('\n');
            Iterator it2 = CollectionsKt.drop(StringsKt.lines(ExceptionsKt.stackTraceToString(th2)), 1).iterator();
            while (it2.hasNext()) {
                builder.append("\t\t" + ((String) it2.next()));
                builder.append('\n');
            }
        }
    }

    @Override // p349lb.MY3jR
    public Object osx7Pl0E(Object obj, Continuation continuation) {
        return this.vo5p9AUA.osx7Pl0E(obj, continuation);
    }

    public final HicDZW rjljd6i(CoroutineContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.gmzPK = context;
        this.zYD7SXW6 = new Throwable();
        return this;
    }

    public String toString() {
        return this.njNibPNp.toString();
    }

    public final HicDZW zPJpxWz() {
        this.gmzPK = null;
        this.zYD7SXW6 = null;
        return this;
    }

    public /* synthetic */ HicDZW(subv8.AAnYcst aAnYcst, p349lb.MY3jR mY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aAnYcst, (i10 & 2) != 0 ? p349lb.W7Cnq5.aXYSYCVY(false, 1, null) : mY3jR);
    }
}
