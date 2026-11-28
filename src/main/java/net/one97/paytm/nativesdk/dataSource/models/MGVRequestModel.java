package net.one97.paytm.nativesdk.dataSource.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lnet/one97/paytm/nativesdk/dataSource/models/MGVRequestModel;", "Lnet/one97/paytm/nativesdk/dataSource/models/PaymentRequestModel;", "paymentFlow", "", "templateId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTemplateId", "()Ljava/lang/String;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MGVRequestModel extends PaymentRequestModel {
    public static final int $stable = 0;
    private final String templateId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MGVRequestModel(String paymentFlow, String templateId) {
        super(paymentFlow);
        Intrinsics.checkNotNullParameter(paymentFlow, "paymentFlow");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        this.templateId = templateId;
    }

    public final String getTemplateId() {
        return this.templateId;
    }
}
