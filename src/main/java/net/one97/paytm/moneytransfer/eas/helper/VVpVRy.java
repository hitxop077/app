package net.one97.paytm.moneytransfer.eas.helper;

import com.paytm.network.model.NetworkCustomError;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface VVpVRy extends IJRDataModel {
    void onDeviceBindingSuccess();

    void onFailure(boolean z10, String str, NetworkCustomError networkCustomError);

    void onPasscodeSuccess(String str);
}
