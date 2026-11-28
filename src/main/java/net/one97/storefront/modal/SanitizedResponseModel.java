package net.one97.storefront.modal;

import com.paytm.network.utils.RedirectTrail;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.storefront.common.StoreFrontGAHandler;
import net.one97.storefront.listeners.IGAEnableListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.blueprints.IWidgetProvider;
import net.one97.storefront.widgets.component.model.TooltipViewAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u008d\u0002\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\u0006\u0010 \u001a\u00020!\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b#\u0010$J\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003J\u0014\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R-\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010+R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b2\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b4\u0010+R\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b5\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010+R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b7\u0010+R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010+R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010<R\u0019\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010&R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\"\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b@\u0010+R\u001c\u0010A\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010+\"\u0004\bC\u0010DR\u0016\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010J\u001a\u00020KX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006P"}, d2 = {"Lnet/one97/storefront/modal/SanitizedResponseModel;", "", "rvWidgets", "", "Lnet/one97/storefront/modal/sfcommon/View;", "sfWidgets", "Ljava/util/LinkedHashMap;", "", "Lnet/one97/storefront/widgets/blueprints/IWidgetProvider;", "Lkotlin/collections/LinkedHashMap;", "nonUIWidgets", "adRequestId", "", "screenNameKey", "verticalName", "clientType", "gaEnableListener", "Lnet/one97/storefront/listeners/IGAEnableListener;", "headingImageUrl", "pageBgColor", "userId", "dataSource", "storefrontUiType", "dataParsingUIType", SFConstants.PAGE_ID, "", "langId", "isCacheResponse", "", "pageWalkthroughIndexList", "", "Lnet/one97/storefront/widgets/component/model/TooltipViewAddressModel;", "pageDataModel", "Lnet/one97/storefront/modal/PageDataModel;", "toolTipType", "<init>", "(Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILnet/one97/storefront/listeners/IGAEnableListener;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;ZLjava/util/List;Lnet/one97/storefront/modal/PageDataModel;Ljava/lang/String;)V", "getRvWidgets", "()Ljava/util/List;", "getSfWidgets", "()Ljava/util/LinkedHashMap;", "getNonUIWidgets", "getAdRequestId", "()Ljava/lang/String;", "getScreenNameKey", "getVerticalName", "getClientType", "()I", "getGaEnableListener", "()Lnet/one97/storefront/listeners/IGAEnableListener;", "getHeadingImageUrl", "getPageBgColor", "getUserId", "getDataSource", "getStorefrontUiType", "getDataParsingUIType", "getPageId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLangId", "()Z", "getPageWalkthroughIndexList", "getPageDataModel", "()Lnet/one97/storefront/modal/PageDataModel;", "getToolTipType", "sfCacheUrl", "getSfCacheUrl", "setSfCacheUrl", "(Ljava/lang/String;)V", "hybridList", "getRenderList", "setRenderList", "", "renderList", "gaListener", "Lnet/one97/storefront/common/StoreFrontGAHandler;", "getGaListener", "()Lnet/one97/storefront/common/StoreFrontGAHandler;", "setGaListener", "(Lnet/one97/storefront/common/StoreFrontGAHandler;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SanitizedResponseModel {
    public static final int $stable = 8;
    private final String adRequestId;
    private final int clientType;
    private final String dataParsingUIType;
    private final int dataSource;
    private final IGAEnableListener gaEnableListener;
    private StoreFrontGAHandler gaListener;
    private final String headingImageUrl;
    private List<? extends Object> hybridList;
    private final boolean isCacheResponse;
    private final String langId;
    private final List<View> nonUIWidgets;
    private final String pageBgColor;
    private final PageDataModel pageDataModel;
    private final Long pageId;
    private final List<TooltipViewAddressModel> pageWalkthroughIndexList;
    private final List<View> rvWidgets;
    private final String screenNameKey;
    private String sfCacheUrl;
    private final LinkedHashMap<Integer, IWidgetProvider> sfWidgets;
    private final String storefrontUiType;
    private final String toolTipType;
    private final String userId;
    private final String verticalName;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, String str7, String str8, Long l10, String str9, boolean z10, List<TooltipViewAddressModel> list, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, str6, i11, str7, str8, l10, str9, z10, list, pageDataModel, null, 524288, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    public final String getAdRequestId() {
        return this.adRequestId;
    }

    public final int getClientType() {
        return this.clientType;
    }

    public final String getDataParsingUIType() {
        return this.dataParsingUIType;
    }

    public final int getDataSource() {
        return this.dataSource;
    }

    public final IGAEnableListener getGaEnableListener() {
        return this.gaEnableListener;
    }

    public final StoreFrontGAHandler getGaListener() {
        return this.gaListener;
    }

    public final String getHeadingImageUrl() {
        return this.headingImageUrl;
    }

    public final String getLangId() {
        return this.langId;
    }

    public final List<View> getNonUIWidgets() {
        return this.nonUIWidgets;
    }

    public final String getPageBgColor() {
        return this.pageBgColor;
    }

    public final PageDataModel getPageDataModel() {
        return this.pageDataModel;
    }

    public final Long getPageId() {
        return this.pageId;
    }

    public final List<TooltipViewAddressModel> getPageWalkthroughIndexList() {
        return this.pageWalkthroughIndexList;
    }

    public final List<Object> getRenderList() {
        List<? extends Object> list = this.hybridList;
        return list == null ? this.rvWidgets : list;
    }

    public final List<View> getRvWidgets() {
        return this.rvWidgets;
    }

    public final String getScreenNameKey() {
        return this.screenNameKey;
    }

    public final String getSfCacheUrl() {
        return this.sfCacheUrl;
    }

    public final LinkedHashMap<Integer, IWidgetProvider> getSfWidgets() {
        return this.sfWidgets;
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    public final String getToolTipType() {
        return this.toolTipType;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getVerticalName() {
        return this.verticalName;
    }

    /* JADX INFO: renamed from: isCacheResponse, reason: from getter */
    public final boolean getIsCacheResponse() {
        return this.isCacheResponse;
    }

    public final void setGaListener(StoreFrontGAHandler storeFrontGAHandler) {
        Intrinsics.checkNotNullParameter(storeFrontGAHandler, "<set-?>");
        this.gaListener = storeFrontGAHandler;
    }

    public final void setRenderList(List<? extends Object> renderList) {
        Intrinsics.checkNotNullParameter(renderList, "renderList");
        this.hybridList = renderList;
    }

    public final void setSfCacheUrl(String str) {
        this.sfCacheUrl = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, String str7, String str8, Long l10, String str9, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, str6, i11, str7, str8, l10, str9, z10, null, pageDataModel, null, 655360, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, String str7, String str8, Long l10, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, str6, i11, str7, str8, l10, null, z10, null, pageDataModel, null, 688128, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, String str7, String str8, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, str6, i11, str7, str8, null, null, z10, null, pageDataModel, null, 704512, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, String str7, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, str6, i11, str7, null, null, null, z10, null, pageDataModel, null, 712704, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, str6, i11, null, null, null, null, z10, null, pageDataModel, null, 716800, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, str6, 0, null, null, null, null, z10, null, pageDataModel, null, 718848, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, str5, null, 0, null, null, null, null, z10, null, pageDataModel, null, 719872, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, str4, null, null, 0, null, null, null, null, z10, null, pageDataModel, null, 720384, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, iGAEnableListener, null, null, null, 0, null, null, null, null, z10, null, pageDataModel, null, 720640, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, i10, null, null, null, null, 0, null, null, null, null, z10, null, pageDataModel, null, 720768, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, str3, 0, null, null, null, null, 0, null, null, null, null, z10, null, pageDataModel, null, 720832, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, str2, null, 0, null, null, null, null, 0, null, null, null, null, z10, null, pageDataModel, null, 720864, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, boolean z10, PageDataModel pageDataModel) {
        this(rvWidgets, sfWidgets, nonUIWidgets, str, null, null, 0, null, null, null, null, 0, null, null, null, null, z10, null, pageDataModel, null, 720880, null);
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SanitizedResponseModel(List<? extends View> rvWidgets, LinkedHashMap<Integer, IWidgetProvider> sfWidgets, List<? extends View> nonUIWidgets, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, String str7, String str8, Long l10, String str9, boolean z10, List<TooltipViewAddressModel> list, PageDataModel pageDataModel, String str10) {
        Intrinsics.checkNotNullParameter(rvWidgets, "rvWidgets");
        Intrinsics.checkNotNullParameter(sfWidgets, "sfWidgets");
        Intrinsics.checkNotNullParameter(nonUIWidgets, "nonUIWidgets");
        Intrinsics.checkNotNullParameter(pageDataModel, "pageDataModel");
        this.rvWidgets = rvWidgets;
        this.sfWidgets = sfWidgets;
        this.nonUIWidgets = nonUIWidgets;
        this.adRequestId = str;
        this.screenNameKey = str2;
        this.verticalName = str3;
        this.clientType = i10;
        this.gaEnableListener = iGAEnableListener;
        this.headingImageUrl = str4;
        this.pageBgColor = str5;
        this.userId = str6;
        this.dataSource = i11;
        this.storefrontUiType = str7;
        this.dataParsingUIType = str8;
        this.pageId = l10;
        this.langId = str9;
        this.isCacheResponse = z10;
        this.pageWalkthroughIndexList = list;
        this.pageDataModel = pageDataModel;
        this.toolTipType = str10;
        this.gaListener = new StoreFrontGAHandler() { // from class: net.one97.storefront.modal.SanitizedResponseModel$gaListener$1
            @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAHandlerListener
            public void fireImpression(Item item, int position) {
                IGAEnableListener gaEnableListener = this.this$0.getGaEnableListener();
                if (gaEnableListener != null ? gaEnableListener.isGAEnabled() : true) {
                    super.fireImpression(item, position);
                }
            }

            @Override // net.one97.storefront.listeners.IClientListener
            public int getClient() {
                return this.this$0.getClientType();
            }

            @Override // net.one97.storefront.listeners.IAdListener
            public String getClientRequestID() {
                String adRequestId = this.this$0.getAdRequestId();
                return adRequestId == null ? "" : adRequestId;
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getScreenName() {
                String screenNameKey = this.this$0.getScreenNameKey();
                return screenNameKey == null ? "" : screenNameKey;
            }

            @Override // net.one97.storefront.listeners.IClientDataListener
            public String getVerticalID() {
                String verticalName = this.this$0.getVerticalName();
                return verticalName == null ? "" : verticalName;
            }

            @Override // net.one97.storefront.common.StoreFrontGAHandler, net.one97.storefront.listeners.IGAClickListener
            public void onItemClick(Item item, int position, boolean isCustomGA) {
                IGAEnableListener gaEnableListener = this.this$0.getGaEnableListener();
                if (gaEnableListener != null ? gaEnableListener.isGAEnabled() : true) {
                    super.onItemClick(item, position, isCustomGA);
                }
            }
        };
    }

    public /* synthetic */ SanitizedResponseModel(List list, LinkedHashMap linkedHashMap, List list2, String str, String str2, String str3, int i10, IGAEnableListener iGAEnableListener, String str4, String str5, String str6, int i11, String str7, String str8, Long l10, String str9, boolean z10, List list3, PageDataModel pageDataModel, String str10, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, linkedHashMap, list2, str, (i12 & 16) != 0 ? null : str2, (i12 & 32) != 0 ? null : str3, (i12 & 64) != 0 ? 1004 : i10, (i12 & 128) != 0 ? null : iGAEnableListener, (i12 & 256) != 0 ? null : str4, (i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5, (i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str6, (i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? HomeUtils.INSTANCE.getDATA_SOURCE_UNKNOWN() : i11, (i12 & 4096) != 0 ? null : str7, (i12 & 8192) != 0 ? null : str8, (i12 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : l10, (32768 & i12) != 0 ? null : str9, z10, (131072 & i12) != 0 ? null : list3, pageDataModel, (i12 & 524288) != 0 ? null : str10);
    }
}
