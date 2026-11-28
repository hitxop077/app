package p269io.ktor.client.call;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import p269io.ktor.client.statement.N1vNRFSd;
import p409na.JmXmcSi;
import p409na.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends UnsupportedOperationException {
    private final String message;

    public RFQ3AA8(p269io.ktor.client.statement.RFQ3AA8 response, KClass<?> from, KClass<?> to2) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n        Expected response body of the type '");
        sb2.append(to2);
        sb2.append("' but was '");
        sb2.append(from);
        sb2.append("'\n        In response from `");
        sb2.append(N1vNRFSd.zDWsfFRp(response).getUrl());
        sb2.append("`\n        Response status `");
        sb2.append(response.ivfTYNl());
        sb2.append("`\n        Response header `ContentType: ");
        U080F u080fEszJ2B0a = response.eszJ2B0a();
        JmXmcSi jmXmcSi = JmXmcSi.eszJ2B0a;
        sb2.append(u080fEszJ2B0a.get(jmXmcSi.dUI84()));
        sb2.append("` \n        Request header `Accept: ");
        sb2.append(N1vNRFSd.zDWsfFRp(response).eszJ2B0a().get(jmXmcSi.eLbhX59K()));
        sb2.append("`\n        \n        You can read how to resolve NoTransformationFoundException at FAQ: \n        https://ktor.io/docs/faq.html#no-transformation-found-exception\n    ");
        this.message = StringsKt.trimIndent(sb2.toString());
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
