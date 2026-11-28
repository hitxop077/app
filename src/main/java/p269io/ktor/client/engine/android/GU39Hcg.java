package p269io.ktor.client.engine.android;

import java.net.HttpURLConnection;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.engine.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class GU39Hcg extends JQAVH {
    public int zDWsfFRp = 100000;
    public int ivfTYNl = 100000;
    public Function1 osx7Pl0E = new Function1() { // from class: io.ktor.client.engine.android.XbU7b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return GU39Hcg.zPJpxWz((HttpsURLConnection) obj);
        }
    };
    public Function1 dUI84 = new Function1() { // from class: io.ktor.client.engine.android.W7Cnq5
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return GU39Hcg.rjljd6i((HttpURLConnection) obj);
        }
    };

    public static final Unit rjljd6i(HttpURLConnection httpURLConnection) {
        Intrinsics.checkNotNullParameter(httpURLConnection, "<this>");
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(HttpsURLConnection it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public final int dUI84() {
        return this.ivfTYNl;
    }

    public final int ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final Function1 oZ7qYn() {
        return this.osx7Pl0E;
    }

    public final Function1 osx7Pl0E() {
        return this.dUI84;
    }
}
