package p269io.ktor.client.plugins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import p269io.ktor.client.statement.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class UjGBKKw extends O0DWnU {
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UjGBKKw(RFQ3AA8 response, String cachedResponseText) {
        super(response, cachedResponseText);
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(cachedResponseText, "cachedResponseText");
        this.message = "Unhandled redirect: " + response.d2pAT().zDWsfFRp().getMethod().rjljd6i() + ' ' + response.d2pAT().zDWsfFRp().getUrl() + ". Status: " + response.ivfTYNl() + ". Text: \"" + cachedResponseText + Typography.quote;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
