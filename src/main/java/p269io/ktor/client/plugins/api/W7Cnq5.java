package p269io.ktor.client.plugins.api;

import java.io.Closeable;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.RFQ3AA8;
import p499qa.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 implements Closeable, AutoCloseable {
    public final Function1 gmzPK;
    public final MY3jR njNibPNp;
    public final Object vo5p9AUA;
    public Function0 zYD7SXW6;

    public W7Cnq5(MY3jR key, Object config, Function1 body) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(body, "body");
        this.njNibPNp = key;
        this.vo5p9AUA = config;
        this.gmzPK = body;
        this.zYD7SXW6 = new Function0() { // from class: io.ktor.client.plugins.api.XbU7b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return W7Cnq5.ivfTYNl();
            }
        };
    }

    public static final Unit ivfTYNl() {
        return Unit.INSTANCE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.zYD7SXW6.invoke();
    }

    public final void eeLOeo0r(RFQ3AA8 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        LNd998w lNd998w = new LNd998w(this.njNibPNp, scope, this.vo5p9AUA);
        this.gmzPK.invoke(lNd998w);
        this.zYD7SXW6 = lNd998w.zDWsfFRp();
        Iterator it2 = lNd998w.eLbhX59K().iterator();
        while (it2.hasNext()) {
            ((JQAVH) it2.next()).eszJ2B0a(scope);
        }
    }
}
