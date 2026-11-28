package com.travel.train.model;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.travel.train.utils.U080F;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\"\u0010\u0012\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0019\u001a\u0004\u0018\u00010\u00188F@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/travel/train/model/CJRTrainSmartIcons;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "<init>", "()V", "", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", SFMiYa.KEY_CONTACT_IMAGEURL, "getImageUrl", "setImageUrl", "urlInfo", "getUrlInfo", "setUrlInfo", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "getUrlType", "setUrlType", "url", "getUrl", "setUrl", "Lcom/travel/train/utils/U080F;", "clickActionType", "Lcom/travel/train/utils/U080F;", "getClickActionType", "()Lcom/travel/train/utils/U080F;", "setClickActionType", "(Lcom/travel/train/utils/U080F;)V", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CJRTrainSmartIcons extends IJRPaytmDataModel implements IJRDataModel {

    @SerializedName("clickActionType")
    private U080F clickActionType;

    @SerializedName("name")
    private String name = "";

    @SerializedName("image_url")
    private String imageUrl = "";

    @SerializedName("url_info")
    private String urlInfo = "";

    @SerializedName("url_type")
    private String urlType = "";

    @SerializedName("url")
    private String url = "";

    public final U080F getClickActionType() {
        U080F u080fEszJ2B0a = U080F.Companion.eszJ2B0a(this.urlType);
        this.clickActionType = u080fEszJ2B0a;
        return u080fEszJ2B0a;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlInfo() {
        return this.urlInfo;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public final void setClickActionType(U080F u080f) {
        this.clickActionType = u080f;
    }

    public final void setImageUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageUrl = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }

    public final void setUrlInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.urlInfo = str;
    }

    public final void setUrlType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.urlType = str;
    }
}
