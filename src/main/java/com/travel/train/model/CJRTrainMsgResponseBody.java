package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CJRTrainMsgResponseBody extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("config")
    private CJRTrainMessagingConfig messagingConfig;

    @SerializedName("notification_status_homepage")
    private String notificationStatusHomepage;

    @SerializedName("notification_status_search")
    private String notificationStatusSearch;

    public CJRTrainMessagingConfig getConfig() {
        return this.messagingConfig;
    }

    public String getNotificationStatusHomepage() {
        return this.notificationStatusHomepage;
    }

    public String getNotificationStatusSearch() {
        return this.notificationStatusSearch;
    }
}
