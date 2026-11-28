package net.one97.storefront.modal.cart;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRTrackingInfo implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName(SFMiYa.CONTAINER_ID)
    private String mContainerID;

    @SerializedName("experimentName")
    private String mExperimentName;

    @SerializedName("list_id_type")
    private String mListId;

    @SerializedName(SFMiYa.LIST_NAME)
    private String mListName;

    @SerializedName(SFMiYa.LIST_POSITION)
    private int mListPosition;

    @SerializedName("originGAData")
    private CJROriginGAData mOriginGaData;

    @SerializedName("parent_id")
    private String mParentId;

    @SerializedName(SFMiYa.SEARCH_AB_VALUE)
    private String mSearchABValue;

    @SerializedName("search_category")
    private String mSearchCategory;

    @SerializedName("search_result_type")
    private String mSearchResultType;

    @SerializedName("search_term")
    private String mSearchTerm;

    @SerializedName("search_type")
    private String mSearchType;

    @SerializedName(SFMiYa.SOURCE_CONTAINER_ID_KEY)
    private String mSourceContainerId;

    @SerializedName(SFMiYa.SOURCE_CONTAINER_INSTANCE_ID_KEY)
    private String mSourceContainerInstanceId;

    @SerializedName(SFMiYa.SOURCE_ID_KEY)
    private String mSourceId;

    @SerializedName("source_position")
    private String mSourcePosition;

    public String getContainerID() {
        return this.mContainerID;
    }

    public String getListId() {
        return this.mListId;
    }

    public String getListName() {
        return this.mListName;
    }

    public int getListPosition() {
        return this.mListPosition;
    }

    public CJROriginGAData getOriginGaData() {
        return this.mOriginGaData;
    }

    public String getParentId() {
        return this.mParentId;
    }

    public String getSearchABValue() {
        return this.mSearchABValue;
    }

    public String getSearchCategory() {
        return this.mSearchCategory;
    }

    public String getSearchResultType() {
        return this.mSearchResultType;
    }

    public String getSearchTerm() {
        return this.mSearchTerm;
    }

    public String getSearchType() {
        return this.mSearchType;
    }

    public String getmExperimentName() {
        return this.mExperimentName;
    }

    public String getmSourceContainerId() {
        return this.mSourceContainerId;
    }

    public String getmSourceContainerInstanceId() {
        return this.mSourceContainerInstanceId;
    }

    public String getmSourceId() {
        return this.mSourceId;
    }

    public String getmSourcePosition() {
        return this.mSourcePosition;
    }

    public void setListName(String str) {
        this.mListName = str;
    }

    public void setListPosition(int i10) {
        this.mListPosition = i10;
    }

    public void setOriginGaData(CJROriginGAData cJROriginGAData) {
        this.mOriginGaData = cJROriginGAData;
    }

    public void setSearchABValue(String str) {
        this.mSearchABValue = str;
    }

    public void setSearchCategory(String str) {
        this.mSearchCategory = str;
    }

    public void setSearchResultType(String str) {
        this.mSearchResultType = str;
    }

    public void setSearchTerm(String str) {
        this.mSearchTerm = str;
    }

    public void setSearchType(String str) {
        this.mSearchType = str;
    }

    public void setmExperimentName(String str) {
        this.mExperimentName = str;
    }
}
