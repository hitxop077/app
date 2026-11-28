package p269io.ktor.client.plugins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import p269io.ktor.client.statement.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class O0DWnU extends IllegalStateException {
    private final transient RFQ3AA8 response;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O0DWnU(RFQ3AA8 response, String cachedResponseText) {
        super("Bad response: " + response + ". Text: \"" + cachedResponseText + Typography.quote);
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(cachedResponseText, "cachedResponseText");
        this.response = response;
    }

    public final RFQ3AA8 getResponse() {
        return this.response;
    }
}
