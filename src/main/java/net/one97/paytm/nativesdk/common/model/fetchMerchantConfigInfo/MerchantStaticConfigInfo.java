package net.one97.paytm.nativesdk.common.model.fetchMerchantConfigInfo;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/MerchantStaticConfigInfo;", "Lcom/paytm/network/model/IJRPaytmDataModel;", ScanNPayPaymentsConstants.BODY, "Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Body;", ScanNPayPaymentsConstants.HEAD, "Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Head;", "<init>", "(Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Body;Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Head;)V", "getBody", "()Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Body;", "getHead", "()Lnet/one97/paytm/nativesdk/common/model/fetchMerchantConfigInfo/Head;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MerchantStaticConfigInfo extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private final Body body;

    @SerializedName(ScanNPayPaymentsConstants.HEAD)
    private final Head head;

    public MerchantStaticConfigInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Body getBody() {
        return this.body;
    }

    public final Head getHead() {
        return this.head;
    }

    public /* synthetic */ MerchantStaticConfigInfo(Body body, Head head, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : body, (i10 & 2) != 0 ? null : head);
    }

    public MerchantStaticConfigInfo(Body body, Head head) {
        this.body = body;
        this.head = head;
    }
}
