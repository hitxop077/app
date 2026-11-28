package net.one97.paytm.common.entity.vipcashback;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MerchantStage extends IJRPaytmDataModel {

    @SerializedName(SFConstants.VIEW_TAG_STAGE)
    private ArrayList<Integer> stage;

    @SerializedName("stage_gratification_text")
    private String stageGratificationText;

    @SerializedName("stage_screen_construct1")
    private String stageScreenConstruct1;

    @SerializedName("stage_status")
    private String stageStatus;

    @SerializedName("stage_success_txn_count")
    private int stageSuccessTxnCount;

    @SerializedName("stage_total_txn_count")
    private int stageTotalTxnCount;

    @SerializedName("tasks")
    private ArrayList<MerchantTasksItem> tasks;

    public ArrayList<Integer> getStage() {
        return this.stage;
    }

    public String getStageGratificationText() {
        return this.stageGratificationText;
    }

    public String getStageScreenConstruct1() {
        return this.stageScreenConstruct1;
    }

    public String getStageStatus() {
        return this.stageStatus;
    }

    public int getStageSuccessTxnCount() {
        return this.stageSuccessTxnCount;
    }

    public int getStageTotalTxnCount() {
        return this.stageTotalTxnCount;
    }

    public ArrayList<MerchantTasksItem> getTasks() {
        return this.tasks;
    }
}
