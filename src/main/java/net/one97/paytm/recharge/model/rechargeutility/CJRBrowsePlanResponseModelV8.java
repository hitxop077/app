package net.one97.paytm.recharge.model.rechargeutility;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRBrowsePlanResponseModelV8 extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("categoryHeader")
    @Expose
    private String categoryHeader;

    @SerializedName(SFMiYa.RECHARGE_DEALS_FAST_FORWARD)
    @Expose
    private Integer dealsFastForward;

    @SerializedName(SFMiYa.UTILITY_KEY_DESCRIPTION)
    @Expose
    private String description;

    @SerializedName("disclaimer")
    @Expose
    private String disclaimer;

    @SerializedName("disclaimerHtml")
    @Expose
    private String disclaimerHtml;

    @SerializedName("displayName")
    @Expose
    private String displayName;

    @SerializedName("fastForwardText")
    @Expose
    private String fastForwardText;

    @SerializedName("gaKey")
    @Expose
    private String gaKey;

    @SerializedName("recentsPrefill")
    @Expose
    private Integer recentsPrefill;

    @SerializedName("showFastForward")
    @Expose
    private Integer showFastForward;

    @SerializedName("showHelp")
    @Expose
    private Integer showHelp;

    @SerializedName("showUpgrade")
    @Expose
    private Integer showUpgrade;

    @SerializedName("skipDeals")
    @Expose
    private Integer skipDeals;

    @SerializedName("staticForm")
    @Expose
    private Integer staticForm;

    @SerializedName(SFMiYa.CST_NEW_FLOW_VERTICAL_ID)
    @Expose
    private Integer verticalId;

    @SerializedName("bottomStripUtilities")
    @Expose
    private List<Object> bottomStripUtilities = null;

    @SerializedName("inputFields")
    @Expose
    private List<Object> inputFields = null;

    @SerializedName("groupings")
    @Expose
    private List<CJRBowsePlanGroupingListV8> groupings = null;

    public List<Object> getBottomStripUtilities() {
        return this.bottomStripUtilities;
    }

    public String getCategoryHeader() {
        return this.categoryHeader;
    }

    public Integer getDealsFastForward() {
        return this.dealsFastForward;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDisclaimer() {
        return this.disclaimer;
    }

    public String getDisclaimerHtml() {
        return this.disclaimerHtml;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getFastForwardText() {
        return this.fastForwardText;
    }

    public String getGaKey() {
        return this.gaKey;
    }

    public List<CJRBowsePlanGroupingListV8> getGroupings() {
        return this.groupings;
    }

    public List<Object> getInputFields() {
        return this.inputFields;
    }

    public Integer getRecentsPrefill() {
        return this.recentsPrefill;
    }

    public Integer getShowFastForward() {
        return this.showFastForward;
    }

    public Integer getShowHelp() {
        return this.showHelp;
    }

    public Integer getShowUpgrade() {
        return this.showUpgrade;
    }

    public Integer getSkipDeals() {
        return this.skipDeals;
    }

    public Integer getStaticForm() {
        return this.staticForm;
    }

    public Integer getVerticalId() {
        return this.verticalId;
    }

    public void setBottomStripUtilities(List<Object> list) {
        this.bottomStripUtilities = list;
    }

    public void setCategoryHeader(String str) {
        this.categoryHeader = str;
    }

    public void setDealsFastForward(Integer num) {
        this.dealsFastForward = num;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDisclaimer(String str) {
        this.disclaimer = str;
    }

    public void setDisclaimerHtml(String str) {
        this.disclaimerHtml = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setFastForwardText(String str) {
        this.fastForwardText = str;
    }

    public void setGaKey(String str) {
        this.gaKey = str;
    }

    public void setGroupings(List<CJRBowsePlanGroupingListV8> list) {
        this.groupings = list;
    }

    public void setInputFields(List<Object> list) {
        this.inputFields = list;
    }

    public void setRecentsPrefill(Integer num) {
        this.recentsPrefill = num;
    }

    public void setShowFastForward(Integer num) {
        this.showFastForward = num;
    }

    public void setShowHelp(Integer num) {
        this.showHelp = num;
    }

    public void setShowUpgrade(Integer num) {
        this.showUpgrade = num;
    }

    public void setSkipDeals(Integer num) {
        this.skipDeals = num;
    }

    public void setStaticForm(Integer num) {
        this.staticForm = num;
    }

    public void setVerticalId(Integer num) {
        this.verticalId = num;
    }
}
