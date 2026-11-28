package net.one97.paytm.common.entity.shopping;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import net.one97.paytm.common.entity.IJRDataModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRGridMeta implements IJRDataModel {

    @SerializedName("classifier")
    private String classifier;

    @SerializedName("experimentName")
    private String experimentName;

    @SerializedName(SFMiYa.INTENT_QUERY)
    private String query;

    @SerializedName("queryRepairType")
    private String queryRepairType;

    @SerializedName("spe")
    private SpellingMeta spe;

    @SerializedName("version")
    private String version;

    @SerializedName("filterCategory")
    private ArrayList<String> filterCategory = new ArrayList<>();

    @SerializedName("brand")
    private ArrayList<String> brand = new ArrayList<>();

    @SerializedName("category")
    private ArrayList<String> categories = new ArrayList<>();

    /* JADX INFO: compiled from: Obfuscated */
    public class SpellingMeta {

        @SerializedName("origQuery")
        private String origQuery;

        @SerializedName("suggQuery")
        private String suggQuery;

        public SpellingMeta() {
        }

        public String getOrigQuery() {
            return this.origQuery;
        }

        public String getSuggQuery() {
            return this.suggQuery;
        }

        public void setOrigQuery(String str) {
            this.origQuery = str;
        }

        public void setSuggQuery(String str) {
            this.suggQuery = str;
        }
    }

    public ArrayList<String> getBrand() {
        return this.brand;
    }

    public ArrayList<String> getCategories() {
        return this.categories;
    }

    public String getClassifier() {
        return this.classifier;
    }

    public String getExperimentName() {
        return this.experimentName;
    }

    public ArrayList<String> getFilterCategory() {
        return this.filterCategory;
    }

    public String getQuery() {
        return this.query;
    }

    public String getQueryRepairType() {
        return this.queryRepairType;
    }

    public String getVersion() {
        return this.version;
    }

    public void setBrand(ArrayList<String> arrayList) {
        this.brand = arrayList;
    }

    public void setCategories(ArrayList<String> arrayList) {
        this.categories = arrayList;
    }

    public void setClassifier(String str) {
        this.classifier = str;
    }

    public void setExperimentName(String str) {
        this.experimentName = str;
    }

    public void setFilterCategory(ArrayList<String> arrayList) {
        this.filterCategory = arrayList;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setQueryRepairType(String str) {
        this.queryRepairType = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
