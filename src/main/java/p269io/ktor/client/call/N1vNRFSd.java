package p269io.ktor.client.call;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.RFQ3AA8;
import p317ka.AAnYcst;
import p409na.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class N1vNRFSd extends AAnYcst {
    public final boolean dNE3s;
    public final byte[] pz7TsV;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N1vNRFSd(RFQ3AA8 client, AAnYcst request, p269io.ktor.client.statement.RFQ3AA8 response, byte[] responseBody) {
        super(client);
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        this.pz7TsV = responseBody;
        oZ7qYn(new XbU7b(this, request));
        rjljd6i(new W7Cnq5(this, responseBody, response));
        GU39Hcg.eszJ2B0a(LksRT6.aXYSYCVY(response), responseBody.length, request.getMethod());
        this.dNE3s = true;
    }

    @Override // p269io.ktor.client.call.AAnYcst
    public boolean aXYSYCVY() {
        return this.dNE3s;
    }

    @Override // p269io.ktor.client.call.AAnYcst
    public Object osx7Pl0E(Continuation continuation) {
        return p269io.ktor.utils.io.AAnYcst.eLbhX59K(this.pz7TsV, 0, 0, 6, null);
    }
}
