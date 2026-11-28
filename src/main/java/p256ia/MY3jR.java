package p256ia;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p269io.ktor.client.RFQ3AA8;
import p269io.ktor.client.call.AAnYcst;
import p409na.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends AAnYcst {
    public /* synthetic */ MY3jR(RFQ3AA8 rfq3aa8, Function0 function0, AAnYcst aAnYcst, U080F u080f, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(rfq3aa8, function0, aAnYcst, (i10 & 8) != 0 ? aAnYcst.ivfTYNl().eszJ2B0a() : u080f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(RFQ3AA8 client, Function0 block, AAnYcst originCall, U080F responseHeaders) {
        super(client);
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(originCall, "originCall");
        Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
        oZ7qYn(new RFQ3AA8(this, originCall.zDWsfFRp()));
        rjljd6i(new LNd998w(this, block, originCall.ivfTYNl(), responseHeaders));
    }
}
