package net.one97.paytm.common.entity.cst;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTRaiseIssueNode implements IJRDataModel {

    @SerializedName("action")
    @Expose
    private String action;

    @SerializedName("attributes")
    @Expose
    private ArrayList<CSTAttributes> attributes;

    @SerializedName("display_text")
    @Expose
    private String display_text;

    @SerializedName(ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON)
    @Expose
    private String icon;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    private int f3890id;

    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("tags")
    @Expose
    private List<Integer> tags = null;

    @SerializedName("template")
    @Expose
    private String template;

    @SerializedName("value")
    @Expose
    private String value;

    public String getAction() {
        return this.action;
    }

    public ArrayList<CSTAttributes> getAttributes() {
        return this.attributes;
    }

    public String getDisplayText() {
        return this.display_text;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f3890id;
    }

    public String getName() {
        return this.name;
    }

    public List<Integer> getTags() {
        return this.tags;
    }

    public String getTemplate() {
        return this.template;
    }

    public String getValue() {
        return this.value;
    }

    public void setAction(String str) {
        this.action = str;
    }

    public void setAttributes(ArrayList<CSTAttributes> arrayList) {
        this.attributes = arrayList;
    }

    public void setDisplayText(String str) {
        this.display_text = str;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setId(int i10) {
        this.f3890id = i10;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTags(List<Integer> list) {
        this.tags = list;
    }

    public void setTemplate(String str) {
        this.template = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
