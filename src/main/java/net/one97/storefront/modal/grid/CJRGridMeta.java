package net.one97.storefront.modal.grid;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CJRGridMeta implements Serializable {

    @SerializedName("classifier")
    private String classifier;

    @SerializedName("experimentName")
    private String experimentName;

    @SerializedName(SFMiYa.INTENT_QUERY)
    private String query;

    @SerializedName("version")
    private String version;

    @SerializedName("filterCategory")
    private List<String> filterCategory = new ArrayList();

    @SerializedName("brand")
    private List<String> brand = new ArrayList();

    @SerializedName("category")
    private List<String> categories = new ArrayList();

    public List<String> getBrand() {
        return this.brand;
    }

    public List<String> getCategories() {
        return this.categories;
    }

    public String getClassifier() {
        return this.classifier;
    }

    public String getExperimentName() {
        return this.experimentName;
    }

    public List<String> getFilterCategory() {
        return this.filterCategory;
    }

    public String getQuery() {
        return this.query;
    }

    public String getVersion() {
        return this.version;
    }

    public void setBrand(List<String> list) {
        this.brand = list;
    }

    public void setCategories(List<String> list) {
        this.categories = list;
    }

    public void setClassifier(String str) {
        this.classifier = str;
    }

    public void setExperimentName(String str) {
        this.experimentName = str;
    }

    public void setFilterCategory(List<String> list) {
        this.filterCategory = list;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
