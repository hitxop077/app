package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class BlankData extends IJRPaytmDataModel {
    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        return new BlankData();
    }
}
