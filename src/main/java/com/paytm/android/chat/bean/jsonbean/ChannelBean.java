package com.paytm.android.chat.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: com.paytm.android.chat.bean.jsonbean.AAnYcst, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ<\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001f\u0010\n\"\u0004\b \u0010\u001cR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b!\u0010\n\"\u0004\b\"\u0010\u001c¨\u0006#"}, d2 = {"Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "", "channel_url", "name", "data", "custom_type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/android/chat/bean/jsonbean/AAnYcst;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChannel_url", "setChannel_url", "(Ljava/lang/String;)V", "getName", "setName", "getData", "setData", "getCustom_type", "setCustom_type", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChannelBean implements IJRDataModel {
    public static final int $stable = 8;

    @SerializedName("channel_url")
    private String channel_url;

    @SerializedName("custom_type")
    private String custom_type;

    @SerializedName("data")
    private String data;

    @SerializedName("name")
    private String name;

    public ChannelBean(String channel_url, String name, String str, String str2) {
        Intrinsics.checkNotNullParameter(channel_url, "channel_url");
        Intrinsics.checkNotNullParameter(name, "name");
        this.channel_url = channel_url;
        this.name = name;
        this.data = str;
        this.custom_type = str2;
    }

    public static /* synthetic */ ChannelBean copy$default(ChannelBean channelBean, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = channelBean.channel_url;
        }
        if ((i10 & 2) != 0) {
            str2 = channelBean.name;
        }
        if ((i10 & 4) != 0) {
            str3 = channelBean.data;
        }
        if ((i10 & 8) != 0) {
            str4 = channelBean.custom_type;
        }
        return channelBean.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChannel_url() {
        return this.channel_url;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCustom_type() {
        return this.custom_type;
    }

    public final ChannelBean copy(String channel_url, String name, String data, String custom_type) {
        Intrinsics.checkNotNullParameter(channel_url, "channel_url");
        Intrinsics.checkNotNullParameter(name, "name");
        return new ChannelBean(channel_url, name, data, custom_type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelBean)) {
            return false;
        }
        ChannelBean channelBean = (ChannelBean) other;
        return Intrinsics.areEqual(this.channel_url, channelBean.channel_url) && Intrinsics.areEqual(this.name, channelBean.name) && Intrinsics.areEqual(this.data, channelBean.data) && Intrinsics.areEqual(this.custom_type, channelBean.custom_type);
    }

    public final String getChannel_url() {
        return this.channel_url;
    }

    public final String getCustom_type() {
        return this.custom_type;
    }

    public final String getData() {
        return this.data;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((this.channel_url.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.data;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.custom_type;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setChannel_url(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.channel_url = str;
    }

    public final void setCustom_type(String str) {
        this.custom_type = str;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public String toString() {
        return "ChannelBean(channel_url=" + this.channel_url + ", name=" + this.name + ", data=" + this.data + ", custom_type=" + this.custom_type + ")";
    }

    public /* synthetic */ ChannelBean(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
