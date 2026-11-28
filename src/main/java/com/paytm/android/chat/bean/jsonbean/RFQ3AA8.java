package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.scanner.database.PaytmDbTables$EventLogColumns;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class RFQ3AA8 implements IJRDataModel {

    @SerializedName("hf")
    public List<String> hideForArrayList;

    @SerializedName("isForward")
    public boolean isForward;

    @SerializedName("message")
    public String message = "";

    @SerializedName("path")
    public String path = "";

    @SerializedName(PaytmDbTables$EventLogColumns.COLUMN_TIME)
    public long time;
}
