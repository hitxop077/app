package net.one97.paytm.common.entity.replacement;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.cst.CSTForm;
import net.one97.paytm.common.entity.cst.cstWidget.CJRCSTDeepLink;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CSTReasonsMetaData implements IJRDataModel, Cloneable {

    @SerializedName("api_url_android")
    private CJRReasonsAPIUrl apiUrl;

    @SerializedName("community")
    private CJRReasonsAPIUrl community;

    @SerializedName("deeplink")
    private CJRCSTDeepLink deeplink;

    @SerializedName("form")
    private CSTForm form;

    @SerializedName("ivr")
    private CJRReasonsAPIUrl ivr;

    @SerializedName("our_suggestion")
    private CJRReasonsAPIUrl ourSuggestion;

    @SerializedName("api_url_android_recentorders_homepage")
    private CJRReasonsAPIUrl recentOrderUrl;

    @SerializedName("toggle_display")
    private CJRCSTDeepLink toggleDisplay;

    public CJRReasonsAPIUrl getApiUrl() {
        return this.apiUrl;
    }

    public CJRReasonsAPIUrl getCommunity() {
        return this.community;
    }

    public CJRCSTDeepLink getDeeplink() {
        return this.deeplink;
    }

    public CSTForm getForm() {
        return this.form;
    }

    public CJRReasonsAPIUrl getIvr() {
        return this.ivr;
    }

    public CJRReasonsAPIUrl getOurSuggestion() {
        return this.ourSuggestion;
    }

    public CJRReasonsAPIUrl getRecentOrderUrl() {
        return this.recentOrderUrl;
    }

    public CJRCSTDeepLink getToggleDisplay() {
        return this.toggleDisplay;
    }

    public void setApiUrl(CJRReasonsAPIUrl cJRReasonsAPIUrl) {
        this.apiUrl = cJRReasonsAPIUrl;
    }

    public void setCommunity(CJRReasonsAPIUrl cJRReasonsAPIUrl) {
        this.community = cJRReasonsAPIUrl;
    }

    public void setDeeplink(CJRCSTDeepLink cJRCSTDeepLink) {
        this.deeplink = cJRCSTDeepLink;
    }

    public void setForm(CSTForm cSTForm) {
        this.form = cSTForm;
    }

    public void setIvr(CJRReasonsAPIUrl cJRReasonsAPIUrl) {
        this.ivr = cJRReasonsAPIUrl;
    }

    public void setOurSuggestion(CJRReasonsAPIUrl cJRReasonsAPIUrl) {
        this.ourSuggestion = cJRReasonsAPIUrl;
    }

    public void setRecentOrderUrl(CJRReasonsAPIUrl cJRReasonsAPIUrl) {
        this.recentOrderUrl = cJRReasonsAPIUrl;
    }

    public void setToggleDisplay(CJRCSTDeepLink cJRCSTDeepLink) {
        this.toggleDisplay = cJRCSTDeepLink;
    }

    public CJRReplacementReason clone() throws CloneNotSupportedException {
        return (CJRReplacementReason) super.clone();
    }
}
