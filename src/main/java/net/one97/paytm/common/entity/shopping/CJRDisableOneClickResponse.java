package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRDisableOneClickResponse extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName(ScanNPayPaymentsConstants.BODY)
    private DisableVSBodyObject bodyObject;

    public DisableVSBodyObject getBodyObject() {
        return this.bodyObject;
    }

    public void setBodyObject(DisableVSBodyObject disableVSBodyObject) {
        this.bodyObject = disableVSBodyObject;
    }
}
