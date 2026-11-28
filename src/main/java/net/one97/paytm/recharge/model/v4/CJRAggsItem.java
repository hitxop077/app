package net.one97.paytm.recharge.model.v4;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u0001uB¿\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0006\u0010O\u001a\u00020AJ\u000e\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020AJ\u0006\u0010S\u001a\u00020AJ\u0006\u0010\n\u001a\u00020AJ\u0006\u0010T\u001a\u00020AJ\u0013\u0010U\u001a\u00020A2\b\u0010V\u001a\u0004\u0018\u00010WH\u0096\u0002J\b\u0010X\u001a\u00020YH\u0016J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010k\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0015HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0015HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÁ\u0002\u0010s\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00152\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010t\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R \u0010\n\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010!\"\u0004\b,\u0010#R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010!R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010!R\u001e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R \u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010!\"\u0004\b9\u0010#R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b:\u0010!R\u001e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u00107R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010!R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b=\u0010!R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010!R \u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010!\"\u0004\b?\u0010#R\u001e\u0010@\u001a\u00020A8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER \u0010F\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010!\"\u0004\bH\u0010#R \u0010I\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010#R\u001e\u0010L\u001a\u00020A8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010C\"\u0004\bN\u0010E¨\u0006v"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "Lnet/one97/paytm/common/entity/IJRDataModel;", "bbpsLogoUrl", "", SFMiYa.KEY_CONTACT_IMAGEURL, "image", "hideImage", "value", "displayValue", SDKConstants.KEY_BANK_CODE, "isPaytmFirst", "label", "operator", "operatorDesc", "operatorAlert", "sampleBill", "customInt4", "gasAgencyName", "gasAgencyAddress", "aggKey", "aggs", "", "schedulable", "minAndroidVersion", WXOAuthModule.OPEN_URL_PARAM_KEY_PRODUCT_LIST, "Lnet/one97/paytm/recharge/model/v4/CJRProductsItem;", "regEx", "bgImageUrl", "isDefaultSelected", "viewType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBbpsLogoUrl", "()Ljava/lang/String;", "setBbpsLogoUrl", "(Ljava/lang/String;)V", "getImageUrl", "getImage", "getHideImage", "getValue", "getDisplayValue", "setDisplayValue", "getBankCode", "setBankCode", "setPaytmFirst", "getLabel", "getOperator", "getOperatorDesc", "getOperatorAlert", "getSampleBill", "getCustomInt4", "getGasAgencyName", "getGasAgencyAddress", "getAggKey", "getAggs", "()Ljava/util/List;", "getSchedulable", "setSchedulable", "getMinAndroidVersion", "getProductList", "getRegEx", "getBgImageUrl", "getViewType", "setViewType", "shouldExpand", "", "getShouldExpand", "()Z", "setShouldExpand", "(Z)V", "tempDisplayValue", "getTempDisplayValue", "setTempDisplayValue", "tempFileterValue", "getTempFileterValue", "setTempFileterValue", "tempItemSelected", "getTempItemSelected", "setTempItemSelected", "isItemShouldBeSelectedByDefault", "setItemSelected", "", "select", "isItemSelected", "isSchedulable", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "obj", "", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "copy", "toString", "Builder", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CJRAggsItem implements IJRDataModel {

    @SerializedName("aggKey")
    private final String aggKey;

    @SerializedName("aggs")
    private final List<CJRAggsItem> aggs;

    @SerializedName("bank_code")
    private String bankCode;

    @SerializedName("bbpsLogoUrl")
    private String bbpsLogoUrl;

    @SerializedName("bgImageUrl")
    private final String bgImageUrl;

    @SerializedName("custom_int_4")
    private final String customInt4;

    @SerializedName("displayValue")
    private String displayValue;

    @SerializedName("gas_agency_address")
    private final String gasAgencyAddress;

    @SerializedName("gas_agency_name")
    private final String gasAgencyName;

    @SerializedName("hide_image")
    private final String hideImage;

    @SerializedName("image")
    private final String image;

    @SerializedName(SFMiYa.KEY_CONTACT_IMAGEURL)
    private final String imageUrl;

    @SerializedName("isDefaultSelected")
    private final String isDefaultSelected;

    @SerializedName("is_paytm_first_card")
    private String isPaytmFirst;

    @SerializedName("label")
    private final String label;

    @SerializedName("min_android_version")
    private final String minAndroidVersion;

    @SerializedName("operator")
    private final String operator;

    @SerializedName("operator_alert")
    private final String operatorAlert;

    @SerializedName("operator_desc")
    private final String operatorDesc;

    @SerializedName(WXOAuthModule.OPEN_URL_PARAM_KEY_PRODUCT_LIST)
    private final List<CJRProductsItem> productList;

    @SerializedName("regEx")
    private final String regEx;

    @SerializedName("sample_bill")
    private final String sampleBill;

    @SerializedName("schedulable")
    private String schedulable;

    @SerializedName("shouldExpand")
    private boolean shouldExpand;

    @SerializedName("tempDisplayValue")
    private String tempDisplayValue;

    @SerializedName("tempFileterValue")
    private String tempFileterValue;

    @SerializedName("tempItemSelected")
    private boolean tempItemSelected;

    @SerializedName("value")
    private final String value;

    @SerializedName("viewType")
    private String viewType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\f\u001a\u00020\u00002\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ\u0006\u0010\r\u001a\u00020\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/recharge/model/v4/CJRAggsItem$Builder;", "", "<init>", "()V", "value", "", "displayValue", "aggs", "", "Lnet/one97/paytm/recharge/model/v4/CJRAggsItem;", "setValue", "setDisplayValue", "setAggsItem", "build", "recharges_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private List<CJRAggsItem> aggs;
        private String displayValue;
        private String value;

        public final CJRAggsItem build() {
            return new CJRAggsItem(null, null, null, null, this.value, this.displayValue, null, null, null, null, null, null, null, null, null, null, null, this.aggs, null, null, null, null, null, null, null, 33423311, null);
        }

        public final Builder setAggsItem(List<CJRAggsItem> aggs) {
            this.aggs = aggs;
            return this;
        }

        public final Builder setDisplayValue(String displayValue) {
            this.displayValue = displayValue;
            return this;
        }

        public final Builder setValue(String value) {
            this.value = value;
            return this;
        }
    }

    public CJRAggsItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CJRAggsItem copy$default(CJRAggsItem cJRAggsItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, List list, String str18, String str19, List list2, String str20, String str21, String str22, String str23, int i10, Object obj) {
        String str24;
        String str25;
        String str26 = (i10 & 1) != 0 ? cJRAggsItem.bbpsLogoUrl : str;
        String str27 = (i10 & 2) != 0 ? cJRAggsItem.imageUrl : str2;
        String str28 = (i10 & 4) != 0 ? cJRAggsItem.image : str3;
        String str29 = (i10 & 8) != 0 ? cJRAggsItem.hideImage : str4;
        String str30 = (i10 & 16) != 0 ? cJRAggsItem.value : str5;
        String str31 = (i10 & 32) != 0 ? cJRAggsItem.displayValue : str6;
        String str32 = (i10 & 64) != 0 ? cJRAggsItem.bankCode : str7;
        String str33 = (i10 & 128) != 0 ? cJRAggsItem.isPaytmFirst : str8;
        String str34 = (i10 & 256) != 0 ? cJRAggsItem.label : str9;
        String str35 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? cJRAggsItem.operator : str10;
        String str36 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? cJRAggsItem.operatorDesc : str11;
        String str37 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? cJRAggsItem.operatorAlert : str12;
        String str38 = (i10 & 4096) != 0 ? cJRAggsItem.sampleBill : str13;
        String str39 = (i10 & 8192) != 0 ? cJRAggsItem.customInt4 : str14;
        String str40 = str26;
        String str41 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? cJRAggsItem.gasAgencyName : str15;
        String str42 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? cJRAggsItem.gasAgencyAddress : str16;
        String str43 = (i10 & 65536) != 0 ? cJRAggsItem.aggKey : str17;
        List list3 = (i10 & 131072) != 0 ? cJRAggsItem.aggs : list;
        String str44 = (i10 & 262144) != 0 ? cJRAggsItem.schedulable : str18;
        String str45 = (i10 & 524288) != 0 ? cJRAggsItem.minAndroidVersion : str19;
        List list4 = (i10 & 1048576) != 0 ? cJRAggsItem.productList : list2;
        String str46 = (i10 & 2097152) != 0 ? cJRAggsItem.regEx : str20;
        String str47 = (i10 & 4194304) != 0 ? cJRAggsItem.bgImageUrl : str21;
        String str48 = (i10 & 8388608) != 0 ? cJRAggsItem.isDefaultSelected : str22;
        if ((i10 & 16777216) != 0) {
            str25 = str48;
            str24 = cJRAggsItem.viewType;
        } else {
            str24 = str23;
            str25 = str48;
        }
        return cJRAggsItem.copy(str40, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str41, str42, str43, list3, str44, str45, list4, str46, str47, str25, str24);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBbpsLogoUrl() {
        return this.bbpsLogoUrl;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOperator() {
        return this.operator;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOperatorDesc() {
        return this.operatorDesc;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOperatorAlert() {
        return this.operatorAlert;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSampleBill() {
        return this.sampleBill;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getCustomInt4() {
        return this.customInt4;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getGasAgencyName() {
        return this.gasAgencyName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getGasAgencyAddress() {
        return this.gasAgencyAddress;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAggKey() {
        return this.aggKey;
    }

    public final List<CJRAggsItem> component18() {
        return this.aggs;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSchedulable() {
        return this.schedulable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getMinAndroidVersion() {
        return this.minAndroidVersion;
    }

    public final List<CJRProductsItem> component21() {
        return this.productList;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getRegEx() {
        return this.regEx;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getBgImageUrl() {
        return this.bgImageUrl;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getIsDefaultSelected() {
        return this.isDefaultSelected;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getViewType() {
        return this.viewType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHideImage() {
        return this.hideImage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayValue() {
        return this.displayValue;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBankCode() {
        return this.bankCode;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIsPaytmFirst() {
        return this.isPaytmFirst;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public final CJRAggsItem copy(String bbpsLogoUrl, String imageUrl, String image, String hideImage, String value, String displayValue, String bankCode, String isPaytmFirst, String label, String operator, String operatorDesc, String operatorAlert, String sampleBill, String customInt4, String gasAgencyName, String gasAgencyAddress, String aggKey, List<CJRAggsItem> aggs, String schedulable, String minAndroidVersion, List<CJRProductsItem> productList, String regEx, String bgImageUrl, String isDefaultSelected, String viewType) {
        return new CJRAggsItem(bbpsLogoUrl, imageUrl, image, hideImage, value, displayValue, bankCode, isPaytmFirst, label, operator, operatorDesc, operatorAlert, sampleBill, customInt4, gasAgencyName, gasAgencyAddress, aggKey, aggs, schedulable, minAndroidVersion, productList, regEx, bgImageUrl, isDefaultSelected, viewType);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof CJRAggsItem) {
            return StringsKt.equals(this.value, ((CJRAggsItem) obj).value, true);
        }
        return false;
    }

    public final String getAggKey() {
        return this.aggKey;
    }

    public final List<CJRAggsItem> getAggs() {
        return this.aggs;
    }

    public final String getBankCode() {
        return this.bankCode;
    }

    public final String getBbpsLogoUrl() {
        return this.bbpsLogoUrl;
    }

    public final String getBgImageUrl() {
        return this.bgImageUrl;
    }

    public final String getCustomInt4() {
        return this.customInt4;
    }

    public final String getDisplayValue() {
        return this.displayValue;
    }

    public final String getGasAgencyAddress() {
        return this.gasAgencyAddress;
    }

    public final String getGasAgencyName() {
        return this.gasAgencyName;
    }

    public final String getHideImage() {
        return this.hideImage;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getMinAndroidVersion() {
        return this.minAndroidVersion;
    }

    public final String getOperator() {
        return this.operator;
    }

    public final String getOperatorAlert() {
        return this.operatorAlert;
    }

    public final String getOperatorDesc() {
        return this.operatorDesc;
    }

    public final List<CJRProductsItem> getProductList() {
        return this.productList;
    }

    public final String getRegEx() {
        return this.regEx;
    }

    public final String getSampleBill() {
        return this.sampleBill;
    }

    public final String getSchedulable() {
        return this.schedulable;
    }

    public final boolean getShouldExpand() {
        return this.shouldExpand;
    }

    public final String getTempDisplayValue() {
        return this.tempDisplayValue;
    }

    public final String getTempFileterValue() {
        return this.tempFileterValue;
    }

    public final boolean getTempItemSelected() {
        return this.tempItemSelected;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getViewType() {
        return this.viewType;
    }

    public int hashCode() {
        String str = this.bbpsLogoUrl;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.imageUrl;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.image;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.value;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.displayValue;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.bankCode;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.label;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.operator;
        int iHashCode8 = (iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.operatorDesc;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.operatorAlert;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.sampleBill;
        int iHashCode11 = (iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.customInt4;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.gasAgencyName;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.gasAgencyAddress;
        int iHashCode14 = (iHashCode13 + (str14 != null ? str14.hashCode() : 0)) * 31;
        String str15 = this.aggKey;
        int iHashCode15 = (iHashCode14 + (str15 != null ? str15.hashCode() : 0)) * 31;
        List<CJRAggsItem> list = this.aggs;
        int iHashCode16 = (iHashCode15 + (list != null ? list.hashCode() : 0)) * 31;
        String str16 = this.schedulable;
        int iHashCode17 = (iHashCode16 + (str16 != null ? str16.hashCode() : 0)) * 31;
        String str17 = this.minAndroidVersion;
        int iHashCode18 = (iHashCode17 + (str17 != null ? str17.hashCode() : 0)) * 31;
        List<CJRProductsItem> list2 = this.productList;
        int iHashCode19 = (iHashCode18 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str18 = this.regEx;
        int iHashCode20 = (iHashCode19 + (str18 != null ? str18.hashCode() : 0)) * 31;
        String str19 = this.bgImageUrl;
        int iHashCode21 = (iHashCode20 + (str19 != null ? str19.hashCode() : 0)) * 31;
        String str20 = this.isDefaultSelected;
        int iHashCode22 = (iHashCode21 + (str20 != null ? str20.hashCode() : 0)) * 31;
        String str21 = this.viewType;
        int iHashCode23 = (((iHashCode22 + (str21 != null ? str21.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldExpand)) * 31;
        String str22 = this.tempDisplayValue;
        int iHashCode24 = (iHashCode23 + (str22 != null ? str22.hashCode() : 0)) * 31;
        String str23 = this.tempFileterValue;
        return iHashCode24 + (str23 != null ? str23.hashCode() : 0);
    }

    public final String isDefaultSelected() {
        return this.isDefaultSelected;
    }

    public final boolean isItemSelected() {
        return this.tempItemSelected;
    }

    public final boolean isItemShouldBeSelectedByDefault() {
        return StringsKt.equals("true", this.isDefaultSelected, true);
    }

    public final String isPaytmFirst() {
        return this.isPaytmFirst;
    }

    public final boolean isSchedulable() {
        return StringsKt.equals("1", this.schedulable, true);
    }

    public final void setBankCode(String str) {
        this.bankCode = str;
    }

    public final void setBbpsLogoUrl(String str) {
        this.bbpsLogoUrl = str;
    }

    public final void setDisplayValue(String str) {
        this.displayValue = str;
    }

    public final void setItemSelected(boolean select) {
        this.tempItemSelected = select;
    }

    public final void setPaytmFirst(String str) {
        this.isPaytmFirst = str;
    }

    public final void setSchedulable(String str) {
        this.schedulable = str;
    }

    public final void setShouldExpand(boolean z10) {
        this.shouldExpand = z10;
    }

    public final void setTempDisplayValue(String str) {
        this.tempDisplayValue = str;
    }

    public final void setTempFileterValue(String str) {
        this.tempFileterValue = str;
    }

    public final void setTempItemSelected(boolean z10) {
        this.tempItemSelected = z10;
    }

    public final void setViewType(String str) {
        this.viewType = str;
    }

    public String toString() {
        return "CJRAggsItem(bbpsLogoUrl=" + this.bbpsLogoUrl + ", imageUrl=" + this.imageUrl + ", image=" + this.image + ", hideImage=" + this.hideImage + ", value=" + this.value + ", displayValue=" + this.displayValue + ", bankCode=" + this.bankCode + ", isPaytmFirst=" + this.isPaytmFirst + ", label=" + this.label + ", operator=" + this.operator + ", operatorDesc=" + this.operatorDesc + ", operatorAlert=" + this.operatorAlert + ", sampleBill=" + this.sampleBill + ", customInt4=" + this.customInt4 + ", gasAgencyName=" + this.gasAgencyName + ", gasAgencyAddress=" + this.gasAgencyAddress + ", aggKey=" + this.aggKey + ", aggs=" + this.aggs + ", schedulable=" + this.schedulable + ", minAndroidVersion=" + this.minAndroidVersion + ", productList=" + this.productList + ", regEx=" + this.regEx + ", bgImageUrl=" + this.bgImageUrl + ", isDefaultSelected=" + this.isDefaultSelected + ", viewType=" + this.viewType + ")";
    }

    public CJRAggsItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, List<CJRAggsItem> list, String str18, String str19, List<CJRProductsItem> list2, String str20, String str21, String str22, String str23) {
        this.bbpsLogoUrl = str;
        this.imageUrl = str2;
        this.image = str3;
        this.hideImage = str4;
        this.value = str5;
        this.displayValue = str6;
        this.bankCode = str7;
        this.isPaytmFirst = str8;
        this.label = str9;
        this.operator = str10;
        this.operatorDesc = str11;
        this.operatorAlert = str12;
        this.sampleBill = str13;
        this.customInt4 = str14;
        this.gasAgencyName = str15;
        this.gasAgencyAddress = str16;
        this.aggKey = str17;
        this.aggs = list;
        this.schedulable = str18;
        this.minAndroidVersion = str19;
        this.productList = list2;
        this.regEx = str20;
        this.bgImageUrl = str21;
        this.isDefaultSelected = str22;
        this.viewType = str23;
    }

    /* JADX INFO: renamed from: isPaytmFirst, reason: collision with other method in class */
    public final boolean m1990isPaytmFirst() {
        return StringsKt.equals("1", this.isPaytmFirst, true);
    }

    public /* synthetic */ CJRAggsItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, List list, String str18, String str19, List list2, String str20, String str21, String str22, String str23, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : str8, (i10 & 256) != 0 ? null : str9, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str10, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str12, (i10 & 4096) != 0 ? null : str13, (i10 & 8192) != 0 ? null : str14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str15, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? null : str16, (i10 & 65536) != 0 ? null : str17, (i10 & 131072) != 0 ? null : list, (i10 & 262144) != 0 ? null : str18, (i10 & 524288) != 0 ? null : str19, (i10 & 1048576) != 0 ? null : list2, (i10 & 2097152) != 0 ? null : str20, (i10 & 4194304) != 0 ? null : str21, (i10 & 8388608) != 0 ? null : str22, (i10 & 16777216) != 0 ? null : str23);
    }
}
