package net.one97.paytm.common.entity.cst.cstWidget;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCSTWidgetTemplateResponse implements IJRDataModel {

    @SerializedName("pageType")
    private String pageType;

    @SerializedName("serialVersionUID")
    private final Long serialVersionUID = 1L;

    @SerializedName("template")
    private List<CJRCSTTemplate> template;

    public String getPageType() {
        return this.pageType;
    }

    public Long getSerialVersionUID() {
        return this.serialVersionUID;
    }

    public List<CJRCSTTemplate> getTemplate() {
        return this.template;
    }

    public void setPageType(String str) {
        this.pageType = str;
    }

    public void setTemplate(List<CJRCSTTemplate> list) {
        this.template = list;
    }
}
