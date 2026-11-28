package net.one97.paytm.scanner.models.singleapi;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/scanner/models/singleapi/VpaDetailsV2;", "Lnet/one97/paytm/scanner/models/singleapi/CJRScanPayDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "name", "", "pspName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getPspName", "setPspName", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VpaDetailsV2 extends CJRScanPayDataModel implements IJRDataModel {

    @SerializedName("name")
    private String name;

    @SerializedName("pspName")
    private String pspName;

    public VpaDetailsV2() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final String getName() {
        return this.name;
    }

    public final String getPspName() {
        return this.pspName;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setPspName(String str) {
        this.pspName = str;
    }

    public /* synthetic */ VpaDetailsV2(String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public VpaDetailsV2(String str, String str2) {
        this.name = str;
        this.pspName = str2;
    }
}
