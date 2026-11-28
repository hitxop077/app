package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRContext implements IJRDataModel {

    @SerializedName("request_id")
    public String mrequestid;

    @SerializedName(PaytmDbTables$ContactLogColumns.USER)
    public CJRUser user;

    public String getMrequestid() {
        return this.mrequestid;
    }
}
