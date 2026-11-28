package net.one97.storefront.client;

import com.paytm.network.CJRCommonNetworkCall;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011B5\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0012BG\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\u0004\b\u0010\u0010\u0013B?\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0014R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lnet/one97/storefront/client/SFContainerModel;", "", "verticalSFUrl", "", "verticalName", p497q7.SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "orientation", "Lnet/one97/storefront/utils/SFUtils$BannerOrientation;", "clientType", "", "sfInitEventModel", "Lkotlin/Function0;", "Lnet/one97/storefront/client/SFInitEventModel;", "vRequestModel", "Lnet/one97/storefront/client/VRequestModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/utils/SFUtils$BannerOrientation;ILkotlin/jvm/functions/Function0;Lnet/one97/storefront/client/VRequestModel;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/utils/SFUtils$BannerOrientation;I)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/utils/SFUtils$BannerOrientation;ILkotlin/jvm/functions/Function0;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;Lnet/one97/storefront/utils/SFUtils$BannerOrientation;ILnet/one97/storefront/client/VRequestModel;)V", "getVerticalSFUrl", "()Ljava/lang/String;", "setVerticalSFUrl", "(Ljava/lang/String;)V", "getVerticalName", "getVerticalId", "()Lcom/paytm/network/CJRCommonNetworkCall$VerticalId;", "getOrientation", "()Lnet/one97/storefront/utils/SFUtils$BannerOrientation;", "getClientType", "()I", "getSfInitEventModel", "()Lkotlin/jvm/functions/Function0;", "getVRequestModel", "()Lnet/one97/storefront/client/VRequestModel;", "setVRequestModel", "(Lnet/one97/storefront/client/VRequestModel;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFContainerModel {
    public static final int $stable = 8;
    private final int clientType;
    private final SFUtils.BannerOrientation orientation;
    private final Function0<SFInitEventModel> sfInitEventModel;
    private VRequestModel vRequestModel;
    private final CJRCommonNetworkCall.VerticalId verticalId;
    private final String verticalName;
    private String verticalSFUrl;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId) {
        this(verticalSFUrl, verticalName, verticalId, (SFUtils.BannerOrientation) null, 0, 24, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
    }

    public final int getClientType() {
        return this.clientType;
    }

    public final SFUtils.BannerOrientation getOrientation() {
        return this.orientation;
    }

    public final Function0<SFInitEventModel> getSfInitEventModel() {
        return this.sfInitEventModel;
    }

    public final VRequestModel getVRequestModel() {
        return this.vRequestModel;
    }

    public final CJRCommonNetworkCall.VerticalId getVerticalId() {
        return this.verticalId;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    public final String getVerticalSFUrl() {
        return this.verticalSFUrl;
    }

    public final void setVRequestModel(VRequestModel vRequestModel) {
        this.vRequestModel = vRequestModel;
    }

    public final void setVerticalSFUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.verticalSFUrl = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, Function0<SFInitEventModel> function0) {
        this(verticalSFUrl, verticalName, verticalId, (SFUtils.BannerOrientation) null, 0, function0, 24, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, Function0<SFInitEventModel> function0, VRequestModel vRequestModel) {
        this(verticalSFUrl, verticalName, verticalId, null, 0, function0, vRequestModel, 24, null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, VRequestModel vRequestModel) {
        this(verticalSFUrl, verticalName, verticalId, (SFUtils.BannerOrientation) null, 0, vRequestModel, 24, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation) {
        this(verticalSFUrl, verticalName, verticalId, orientation, 0, 16, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation, Function0<SFInitEventModel> function0) {
        this(verticalSFUrl, verticalName, verticalId, orientation, 0, function0, 16, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation, Function0<SFInitEventModel> function0, VRequestModel vRequestModel) {
        this(verticalSFUrl, verticalName, verticalId, orientation, 0, function0, vRequestModel, 16, null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation, VRequestModel vRequestModel) {
        this(verticalSFUrl, verticalName, verticalId, orientation, 0, vRequestModel, 16, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation, int i10, Function0<SFInitEventModel> function0, VRequestModel vRequestModel) {
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.verticalSFUrl = verticalSFUrl;
        this.verticalName = verticalName;
        this.verticalId = verticalId;
        this.orientation = orientation;
        this.clientType = i10;
        this.sfInitEventModel = function0;
        this.vRequestModel = vRequestModel;
    }

    public /* synthetic */ SFContainerModel(String str, String str2, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation bannerOrientation, int i10, Function0 function0, VRequestModel vRequestModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, verticalId, (i11 & 8) != 0 ? SFUtils.BannerOrientation.HORIZONTAL : bannerOrientation, (i11 & 16) != 0 ? 1004 : i10, (Function0<SFInitEventModel>) function0, vRequestModel);
    }

    public /* synthetic */ SFContainerModel(String str, String str2, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation bannerOrientation, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, verticalId, (i11 & 8) != 0 ? SFUtils.BannerOrientation.HORIZONTAL : bannerOrientation, (i11 & 16) != 0 ? 1004 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation, int i10) {
        this(verticalSFUrl, verticalName, verticalId, orientation, i10, (Function0<SFInitEventModel>) null, new VRequestModel(null, false, null, null, 15, null));
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    public /* synthetic */ SFContainerModel(String str, String str2, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation bannerOrientation, int i10, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, verticalId, (i11 & 8) != 0 ? SFUtils.BannerOrientation.HORIZONTAL : bannerOrientation, (i11 & 16) != 0 ? 1004 : i10, (Function0<SFInitEventModel>) function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation, int i10, Function0<SFInitEventModel> function0) {
        this(verticalSFUrl, verticalName, verticalId, orientation, i10, function0, new VRequestModel(null, false, null, null, 15, null));
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }

    public /* synthetic */ SFContainerModel(String str, String str2, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation bannerOrientation, int i10, VRequestModel vRequestModel, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, verticalId, (i11 & 8) != 0 ? SFUtils.BannerOrientation.HORIZONTAL : bannerOrientation, (i11 & 16) != 0 ? 1004 : i10, vRequestModel);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFContainerModel(String verticalSFUrl, String verticalName, CJRCommonNetworkCall.VerticalId verticalId, SFUtils.BannerOrientation orientation, int i10, VRequestModel vRequestModel) {
        this(verticalSFUrl, verticalName, verticalId, orientation, i10, (Function0<SFInitEventModel>) null, vRequestModel);
        Intrinsics.checkNotNullParameter(verticalSFUrl, "verticalSFUrl");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
    }
}
