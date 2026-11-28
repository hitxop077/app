package net.one97.paytm.recharge.model.utility.v2;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.storefront.utils.ViewHolderFactory;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;
import r0kc3.RR.HKdYpEQOaC;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class CJRRechargeProductListV2 extends IJRPaytmDataModel implements IJRDataModel {
    private static final String SPECIAL_RECHARGE_TEXT = "Special Recharge";
    private static final String TAG = "CJRRechargeProductListV2";
    private static final String TALKTIME_TOPUP_TEXT = "Talktime Topup";

    @SerializedName("button_obj")
    private CJRButtonPrefetch buttonPrefetch;

    @SerializedName("dealsFastforward")
    private boolean dealsFastForward;

    @SerializedName("disclaimer_fastforward")
    private String disclaimerFastForward;

    @SerializedName("ff_text")
    private String ff_text;

    @SerializedName("group_arr")
    private List<List<String>> groupArr;

    @SerializedName("grouping")
    private CJRRechargeProductListGroupArrV2 groupingData;

    @SerializedName(ViewHolderFactory.TYPE_TEXT_HEADER)
    private String heading;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    private int f4026id;

    @SerializedName("long_rich_desc")
    private String longRichDesc;

    @SerializedName("mOperatorCircleToProductMap")
    private HashMap<RechargeProductListKeyV2, List<CJRRechargeProductV2>> mOperatorCircleToProductMap;

    @SerializedName("mOperatorIconMap")
    private Map<String, LocalizedOperatorIcon> mOperatorIconMap;

    @SerializedName("mOperatorToProductMap")
    private HashMap<String, List<CJRRechargeProductV2>> mOperatorToProductMap;

    @SerializedName("mServerResponseTime")
    private Long mServerResponseTime;

    @SerializedName("mUrlType")
    private String mUrlType;

    @SerializedName("message")
    private String message;

    @SerializedName("meta_description")
    private String metaDescription;

    @SerializedName("meta_keyword")
    private String metaKeyword;

    @SerializedName("meta_title")
    private String metaTitle;

    @SerializedName("name")
    private String name;

    @SerializedName("product_list")
    private List<CJRRechargeProductV2> productListV2;

    @SerializedName("protection_url")
    private String protectionUrl;

    @SerializedName("recents_prefill")
    private boolean recentsPrefill;

    @SerializedName("showFastforward")
    private boolean showFastForward;

    @SerializedName("showHelp")
    private boolean showHelp;

    @SerializedName("show_upgrade")
    private boolean showUpgrade;

    @SerializedName("storefront_url")
    private String storeFrontUrl;

    @SerializedName("top_level_category_header")
    private TopLevelCategoryHeader topLevelCategoryHeader;
    private static final CharSequence TALKTIME_TEXT = "Talktime";
    private static final CharSequence TOPUP_TEXT = "Topup";
    private static final CharSequence SPECIAL_TEXT = "Special";
    private static final CharSequence RECHARGE_TEXT = "Recharge";

    @SerializedName("KEY_HEADING")
    private String KEY_HEADING = ViewHolderFactory.TYPE_TEXT_HEADER;

    @SerializedName("KEY_TITLE")
    private String KEY_TITLE = "title";

    @SerializedName("KEY_PREFETCH")
    private String KEY_PREFETCH = "prefetch";

    @SerializedName("KEY_FILTER_NAME")
    private String KEY_FILTER_NAME = "filter_name";

    @SerializedName("KEY_DISPLAY_NAME")
    private String KEY_DISPLAY_NAME = "display_name";

    @SerializedName("KEY_ATTRIBUTES")
    private String KEY_ATTRIBUTES = "attributes";

    @SerializedName("KEY_IMAGE")
    private String KEY_IMAGE = "image";

    @SerializedName("KEY_MESSAGE")
    private String KEY_MESSAGE = "message";

    private CJRRechargeProductV2 populateProductsFromJson(String str, String str2, String str3, String str4, String str5, String str6, JSONObject jSONObject, String str7, String str8) throws JSONException {
        List<CJRRechargeProductV2> list;
        List<CJRRechargeProductV2> list2;
        JSONObject jSONObject2 = jSONObject.getJSONObject(SFMiYa.UTILITY_KEY_PRODUCTS);
        CJRRechargeProductV2 cJRRechargeProductV2 = new CJRRechargeProductV2();
        int iOptInt = jSONObject2.optInt("id");
        if (iOptInt != 0) {
            cJRRechargeProductV2.setProductId(String.valueOf(iOptInt));
        }
        if (jSONObject2.has(this.KEY_ATTRIBUTES)) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject(this.KEY_ATTRIBUTES);
            CJRRechargeProductAttributesV2 cJRRechargeProductAttributesV2 = new CJRRechargeProductAttributesV2();
            cJRRechargeProductAttributesV2.setRechargeTypeDisplayName(str6);
            cJRRechargeProductAttributesV2.setRechargeTypeFilterName(str5);
            if (!TextUtils.isEmpty(str5)) {
                if (str5.equalsIgnoreCase(TALKTIME_TOPUP_TEXT) || str5.contains(TALKTIME_TEXT) || str5.contains(TOPUP_TEXT)) {
                    cJRRechargeProductAttributesV2.setTalktimeTopup(true);
                } else if (str5.equalsIgnoreCase(SPECIAL_RECHARGE_TEXT) || str5.contains(SPECIAL_TEXT) || str5.contains(RECHARGE_TEXT)) {
                    cJRRechargeProductAttributesV2.setSpecialRecharge(true);
                }
            }
            String strOptString = jSONObject3.optString(this.KEY_PREFETCH);
            if (!TextUtils.isEmpty(strOptString)) {
                cJRRechargeProductAttributesV2.setPrefetch(strOptString);
            }
            String strOptString2 = jSONObject3.optString(SFMiYa.POST_ORDER_VIEW_TYPE);
            if (!TextUtils.isEmpty(strOptString2)) {
                cJRRechargeProductAttributesV2.setPostOrderViewType(strOptString2);
            }
            if (jSONObject3.has("voda_fetchbill")) {
                cJRRechargeProductAttributesV2.setVodaFetchbill(jSONObject3.getString("voda_fetchbill"));
            }
            if (jSONObject3.has("One2One_offer")) {
                cJRRechargeProductAttributesV2.setOne2OneOfferEnabled(jSONObject3.getString("One2One_offer"));
            }
            if (jSONObject3.has("dynamic_plan_category_label")) {
                cJRRechargeProductAttributesV2.setDynamicPlanCategoryLabel(jSONObject3.getString("dynamic_plan_category_label"));
            }
            if (jSONObject3.has("One2One_offer_text")) {
                cJRRechargeProductAttributesV2.setOne2OneOfferText(jSONObject3.getString("One2One_offer_text"));
            }
            if (jSONObject3.has("One2One_offer_disclaimer")) {
                cJRRechargeProductAttributesV2.setOne2OneOfferDisclaimer(jSONObject3.getString("One2One_offer_disclaimer"));
            }
            if (jSONObject3.has("service")) {
                cJRRechargeProductAttributesV2.setService(jSONObject3.getString("service"));
            }
            if (jSONObject3.has(SFMiYa.PAYTYPE_KEY_INSURANCE)) {
                cJRRechargeProductAttributesV2.setPaytype(jSONObject3.getString(SFMiYa.PAYTYPE_KEY_INSURANCE));
            }
            if (jSONObject3.has("dynamic_plan")) {
                cJRRechargeProductAttributesV2.setIsDynamicPlan(jSONObject3.getInt("dynamic_plan"));
            }
            if (jSONObject3.has("remindable")) {
                cJRRechargeProductAttributesV2.setRemindable(jSONObject3.getString("remindable"));
            }
            if (jSONObject3.has("operator_alert")) {
                cJRRechargeProductAttributesV2.setIsOperatorAlert(jSONObject3.getString("operator_alert"));
            }
            String strOptString3 = jSONObject3.optString("fetch_amount");
            if (!TextUtils.isEmpty(strOptString3)) {
                cJRRechargeProductAttributesV2.setFetch_amount(strOptString3);
            }
            String strOptString4 = jSONObject3.optString(SFMiYa.DEALS_MESSAGE);
            if (!TextUtils.isEmpty(strOptString4)) {
                cJRRechargeProductAttributesV2.setDealsMessage(strOptString4);
            }
            String strOptString5 = jSONObject3.optString("schedulable");
            if (!TextUtils.isEmpty(strOptString5)) {
                cJRRechargeProductAttributesV2.setSchedulable(strOptString5);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject(AddMoneyConstants.THIRD_PARTY_ERROR);
            if (jSONObjectOptJSONObject != null) {
                CJRRechargeProductAttributesErrorV2 cJRRechargeProductAttributesErrorV2 = new CJRRechargeProductAttributesErrorV2();
                cJRRechargeProductAttributesErrorV2.setTitle(jSONObjectOptJSONObject.optString(this.KEY_TITLE));
                cJRRechargeProductAttributesErrorV2.setProceed(jSONObjectOptJSONObject.optInt(SFMiYa.PUSH_GOLD_PROCEED));
                cJRRechargeProductAttributesErrorV2.setMessage(jSONObjectOptJSONObject.optString(this.KEY_MESSAGE));
                cJRRechargeProductAttributesErrorV2.setOkButton(jSONObjectOptJSONObject.optString("okbutton"));
                cJRRechargeProductAttributesErrorV2.setCancelButton(jSONObjectOptJSONObject.optString("cancelButton"));
                cJRRechargeProductAttributesV2.setErrorV2(cJRRechargeProductAttributesErrorV2);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("alert");
            if (jSONObjectOptJSONObject2 != null) {
                CJRRechargeProductAttributesAlertV2 cJRRechargeProductAttributesAlertV2 = new CJRRechargeProductAttributesAlertV2();
                cJRRechargeProductAttributesAlertV2.setTitle(jSONObjectOptJSONObject2.optString(this.KEY_TITLE));
                cJRRechargeProductAttributesAlertV2.setHeading(jSONObjectOptJSONObject2.optString(this.KEY_HEADING));
                cJRRechargeProductAttributesAlertV2.setMessage(jSONObjectOptJSONObject2.optString(this.KEY_MESSAGE));
                cJRRechargeProductAttributesAlertV2.setOkButton(jSONObjectOptJSONObject2.optString("okbutton"));
                cJRRechargeProductAttributesAlertV2.setCancelButton(jSONObjectOptJSONObject2.optString("cancelButton"));
                cJRRechargeProductAttributesAlertV2.setCheckBoxText(jSONObjectOptJSONObject2.optString("checkbox_text"));
                JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("rich_message");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                        arrayList.get(i10).setImage(jSONObjectOptJSONObject2.optString(this.KEY_IMAGE));
                        arrayList.get(i10).setText(jSONObjectOptJSONObject2.optString("text"));
                        arrayList.get(i10).setSub_heading(jSONObjectOptJSONObject2.optString("subheading"));
                    }
                    cJRRechargeProductAttributesAlertV2.setRichMessage(arrayList);
                }
                cJRRechargeProductAttributesV2.setAlertV2(cJRRechargeProductAttributesAlertV2);
            }
            cJRRechargeProductAttributesV2.setCircleFilter(str3);
            cJRRechargeProductAttributesV2.setCircleDisplay(str4);
            cJRRechargeProductAttributesV2.setOperatorFilter(str);
            cJRRechargeProductAttributesV2.setOperatorDisplay(str2);
            if (!TextUtils.isEmpty(str7)) {
                cJRRechargeProductAttributesV2.setRegEx(str7);
            }
            if (!TextUtils.isEmpty(str8)) {
                cJRRechargeProductAttributesV2.setMinAndroidVersion(str8);
            }
            cJRRechargeProductV2.setRechargeProductAttributesV2(cJRRechargeProductAttributesV2);
        }
        if (jSONObject2.has(SFMiYa.UTILITY_KEY_INPUT_FIELDS)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(SFMiYa.UTILITY_KEY_INPUT_FIELDS);
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                CJRRechargeInputFieldsTypeV2 cJRRechargeInputFieldsTypeV2 = new CJRRechargeInputFieldsTypeV2();
                JSONObject jSONObject4 = jSONArray.getJSONObject(i11);
                if (jSONObject4.has("config_key")) {
                    cJRRechargeInputFieldsTypeV2.setConfigKey(jSONObject4.getString("config_key"));
                }
                if (jSONObject4.has(this.KEY_TITLE)) {
                    cJRRechargeInputFieldsTypeV2.setTitle(jSONObject4.getString(this.KEY_TITLE));
                }
                if (jSONObject4.has("regex")) {
                    String string = jSONObject4.getString("regex");
                    cJRRechargeInputFieldsTypeV2.setRegex(string);
                    if (cJRRechargeProductV2.getRechargeProductAttributesV2() != null && TextUtils.isEmpty(cJRRechargeProductV2.getRechargeProductAttributesV2().getRegEx())) {
                        cJRRechargeProductV2.getRechargeProductAttributesV2().setRegEx(string);
                    }
                }
                if (jSONObject4.has("type")) {
                    cJRRechargeInputFieldsTypeV2.setType(jSONObject4.getString("type"));
                }
                if (jSONObject4.has("mandatory")) {
                    cJRRechargeInputFieldsTypeV2.setMandatory(jSONObject4.getBoolean("mandatory"));
                }
                if (jSONObject4.has("min")) {
                    String string2 = jSONObject4.getString("min");
                    cJRRechargeInputFieldsTypeV2.setMin(string2);
                    if (cJRRechargeProductV2.getRechargeProductAttributesV2() != null && TextUtils.isEmpty(cJRRechargeProductV2.getRechargeProductAttributesV2().getMin_amount())) {
                        cJRRechargeProductV2.getRechargeProductAttributesV2().setMin_amount(String.valueOf(string2));
                    }
                }
                if (jSONObject4.has("max")) {
                    String string3 = jSONObject4.getString("max");
                    cJRRechargeInputFieldsTypeV2.setMax(string3);
                    if (cJRRechargeProductV2.getRechargeProductAttributesV2() != null && TextUtils.isEmpty(cJRRechargeProductV2.getRechargeProductAttributesV2().getMax_amount())) {
                        cJRRechargeProductV2.getRechargeProductAttributesV2().setMax_amount(String.valueOf(string3));
                    }
                }
                if (jSONObject4.has(this.KEY_MESSAGE)) {
                    cJRRechargeInputFieldsTypeV2.setMessage(jSONObject4.getString(this.KEY_MESSAGE));
                }
                arrayList2.add(cJRRechargeInputFieldsTypeV2);
            }
            cJRRechargeProductV2.setInputFieldsTypeV2List(arrayList2);
        }
        this.productListV2.add(cJRRechargeProductV2);
        if (!TextUtils.isEmpty(str)) {
            RechargeProductListKeyV2 rechargeProductListKeyV2 = new RechargeProductListKeyV2(str, str3);
            if (!TextUtils.isEmpty(str3)) {
                if (this.mOperatorCircleToProductMap.containsKey(rechargeProductListKeyV2)) {
                    list2 = this.mOperatorCircleToProductMap.get(rechargeProductListKeyV2);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    this.mOperatorCircleToProductMap.put(rechargeProductListKeyV2, arrayList3);
                    list2 = arrayList3;
                }
                list2.add(cJRRechargeProductV2);
            }
            if (this.mOperatorToProductMap.containsKey(str)) {
                list = this.mOperatorToProductMap.get(str);
            } else {
                ArrayList arrayList4 = new ArrayList();
                this.mOperatorToProductMap.put(str, arrayList4);
                list = arrayList4;
            }
            list.add(cJRRechargeProductV2);
        }
        return cJRRechargeProductV2;
    }

    public CJRButtonPrefetch getButtonPrefetch() {
        return this.buttonPrefetch;
    }

    public String getDisclaimerFastForward() {
        return this.disclaimerFastForward;
    }

    public String getFf_text() {
        return this.ff_text;
    }

    public List<List<String>> getGroupArr() {
        return this.groupArr;
    }

    public CJRRechargeProductListGroupArrV2 getGroupingData() {
        return this.groupingData;
    }

    public String getHeading() {
        return this.heading;
    }

    public int getId() {
        return this.f4026id;
    }

    public String getLongRichDesc() {
        return this.longRichDesc;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMetaDescription() {
        return this.metaDescription;
    }

    public String getMetaKeyword() {
        return this.metaKeyword;
    }

    public String getMetaTitle() {
        return this.metaTitle;
    }

    public String getName() {
        return this.name;
    }

    public Map<RechargeProductListKeyV2, List<CJRRechargeProductV2>> getOperatorCircleToProductMap() {
        return this.mOperatorCircleToProductMap;
    }

    public Map<String, List<CJRRechargeProductV2>> getOperatorToProductMap() {
        return this.mOperatorToProductMap;
    }

    public List<CJRRechargeProductV2> getProductListV2() {
        return this.productListV2;
    }

    public String getProtectionUrl() {
        return this.protectionUrl;
    }

    public Long getServerResponseTime() {
        return this.mServerResponseTime;
    }

    public boolean getShowFastForward() {
        return this.showFastForward;
    }

    public String getStoreFrontUrl() {
        return this.storeFrontUrl;
    }

    public TopLevelCategoryHeader getTopLevelCategoryHeader() {
        return this.topLevelCategoryHeader;
    }

    public String getUrlType() {
        return this.mUrlType;
    }

    public Map<String, LocalizedOperatorIcon> getmOperatorIconMap() {
        return this.mOperatorIconMap;
    }

    public boolean isDealsFastForward() {
        return this.dealsFastForward;
    }

    public boolean isRecentsPrefill() {
        return this.recentsPrefill;
    }

    public boolean isShowHelp() {
        return this.showHelp;
    }

    public boolean isShowUpgrade() {
        return this.showUpgrade;
    }

    @Override // com.paytm.network.model.IJRPaytmDataModel
    public IJRPaytmDataModel parseResponse(String str, Gson gson) throws Exception {
        CJRRechargeProductListV2 cJRRechargeProductListV2 = new CJRRechargeProductListV2();
        cJRRechargeProductListV2.parseJsonData(str);
        cJRRechargeProductListV2.setUrlType(getUrlType());
        cJRRechargeProductListV2.setServerResponseTime(Long.valueOf(new Date().getTime()));
        return cJRRechargeProductListV2;
    }

    public void setDealsFastForward(boolean z10) {
        this.dealsFastForward = z10;
    }

    public void setDisclaimerFastForward(String str) {
        this.disclaimerFastForward = str;
    }

    public void setFf_text(String str) {
        this.ff_text = str;
    }

    public void setGroupArr(List<List<String>> list) {
        this.groupArr = list;
    }

    public void setGroupingData(CJRRechargeProductListGroupArrV2 cJRRechargeProductListGroupArrV2) {
        this.groupingData = cJRRechargeProductListGroupArrV2;
    }

    public void setHeading(String str) {
        this.heading = str;
    }

    public void setId(int i10) {
        this.f4026id = i10;
    }

    public void setLongRichDesc(String str) {
        this.longRichDesc = str;
    }

    public void setMetaDescription(String str) {
        this.metaDescription = str;
    }

    public void setMetaTitle(String str) {
        this.metaTitle = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOperatorCircleToProductMap(Map<RechargeProductListKeyV2, List<CJRRechargeProductV2>> map) {
        this.mOperatorCircleToProductMap = new HashMap<>(map);
    }

    public void setOperatorToProductMap(HashMap<String, List<CJRRechargeProductV2>> map) {
        this.mOperatorToProductMap = map;
    }

    public void setProductListV2(List<CJRRechargeProductV2> list) {
        this.productListV2 = list;
    }

    public void setProtectionUrl(String str) {
        this.protectionUrl = str;
    }

    public void setRecentsPrefill(boolean z10) {
        this.recentsPrefill = z10;
    }

    public void setServerResponseTime(Long l10) {
        this.mServerResponseTime = l10;
    }

    public void setShowFastForward(boolean z10) {
        this.showFastForward = z10;
    }

    public void setShowHelp(boolean z10) {
        this.showHelp = z10;
    }

    public void setShowUpgrade(boolean z10) {
        this.showUpgrade = z10;
    }

    public void setTopLevelCategoryHeader(TopLevelCategoryHeader topLevelCategoryHeader) {
        this.topLevelCategoryHeader = topLevelCategoryHeader;
    }

    public void setUrlType(String str) {
        this.mUrlType = str;
    }

    public void setmOperatorIconMap(Map<String, LocalizedOperatorIcon> map) {
        this.mOperatorIconMap = map;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0320  */
    /* JADX WARN: Code duplicated, block: B:143:0x03bc A[Catch: Exception -> 0x004a, TryCatch #0 {Exception -> 0x004a, blocks: (B:6:0x0033, B:8:0x0042, B:11:0x004d, B:13:0x0053, B:14:0x005a, B:16:0x0060, B:17:0x0067, B:19:0x006d, B:20:0x0074, B:22:0x007a, B:23:0x0081, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009f, B:31:0x00a5, B:32:0x00ac, B:34:0x00b2, B:35:0x00d9, B:37:0x00df, B:38:0x00e6, B:40:0x00ec, B:41:0x00f3, B:43:0x00f9, B:44:0x0100, B:46:0x0106, B:47:0x010d, B:49:0x0113, B:50:0x011a, B:52:0x0122, B:53:0x0129, B:55:0x0132, B:56:0x013c, B:58:0x0142, B:59:0x014c, B:61:0x0152, B:62:0x015c, B:63:0x0162, B:64:0x0165, B:66:0x016d, B:68:0x0179, B:71:0x0192, B:72:0x01b8, B:74:0x01c0, B:75:0x01e7, B:77:0x01ef, B:79:0x0200, B:81:0x0206, B:83:0x0210, B:86:0x0217, B:88:0x021d, B:90:0x0229, B:92:0x025e, B:93:0x0264, B:95:0x026c, B:96:0x0272, B:98:0x027a, B:99:0x027f, B:100:0x0282, B:102:0x0286, B:104:0x028e, B:105:0x02b1, B:107:0x02b7, B:109:0x02bf, B:111:0x02d8, B:113:0x02e6, B:114:0x02f2, B:126:0x032d, B:130:0x0351, B:132:0x0357, B:134:0x036f, B:135:0x037b, B:137:0x0383, B:138:0x038a, B:140:0x0390, B:142:0x03b6, B:141:0x03af, B:143:0x03bc, B:145:0x03c4), top: B:149:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x03c4 A[Catch: Exception -> 0x004a, TRY_LEAVE, TryCatch #0 {Exception -> 0x004a, blocks: (B:6:0x0033, B:8:0x0042, B:11:0x004d, B:13:0x0053, B:14:0x005a, B:16:0x0060, B:17:0x0067, B:19:0x006d, B:20:0x0074, B:22:0x007a, B:23:0x0081, B:25:0x0087, B:26:0x008e, B:28:0x0096, B:29:0x009f, B:31:0x00a5, B:32:0x00ac, B:34:0x00b2, B:35:0x00d9, B:37:0x00df, B:38:0x00e6, B:40:0x00ec, B:41:0x00f3, B:43:0x00f9, B:44:0x0100, B:46:0x0106, B:47:0x010d, B:49:0x0113, B:50:0x011a, B:52:0x0122, B:53:0x0129, B:55:0x0132, B:56:0x013c, B:58:0x0142, B:59:0x014c, B:61:0x0152, B:62:0x015c, B:63:0x0162, B:64:0x0165, B:66:0x016d, B:68:0x0179, B:71:0x0192, B:72:0x01b8, B:74:0x01c0, B:75:0x01e7, B:77:0x01ef, B:79:0x0200, B:81:0x0206, B:83:0x0210, B:86:0x0217, B:88:0x021d, B:90:0x0229, B:92:0x025e, B:93:0x0264, B:95:0x026c, B:96:0x0272, B:98:0x027a, B:99:0x027f, B:100:0x0282, B:102:0x0286, B:104:0x028e, B:105:0x02b1, B:107:0x02b7, B:109:0x02bf, B:111:0x02d8, B:113:0x02e6, B:114:0x02f2, B:126:0x032d, B:130:0x0351, B:132:0x0357, B:134:0x036f, B:135:0x037b, B:137:0x0383, B:138:0x038a, B:140:0x0390, B:142:0x03b6, B:141:0x03af, B:143:0x03bc, B:145:0x03c4), top: B:149:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03cd A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public void parseJsonData(String str) {
        String str2;
        String strOptString;
        boolean z10;
        int i10;
        List<String> list;
        CJRRechargeProductListV2 cJRRechargeProductListV2 = this;
        String str3 = HKdYpEQOaC.suyhbzfczmRfYJX;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("id")) {
                cJRRechargeProductListV2.setId(jSONObject.getInt("id"));
            }
            if (jSONObject.has("name")) {
                cJRRechargeProductListV2.setName(jSONObject.getString("name"));
            }
            if (jSONObject.has("meta_title")) {
                cJRRechargeProductListV2.setMetaTitle(jSONObject.getString("meta_title"));
            }
            if (jSONObject.has("recents_prefill")) {
                cJRRechargeProductListV2.setRecentsPrefill(jSONObject.getBoolean("recents_prefill"));
            }
            if (jSONObject.has("long_rich_desc")) {
                cJRRechargeProductListV2.setLongRichDesc(jSONObject.getString("long_rich_desc"));
            }
            if (jSONObject.has("meta_description")) {
                cJRRechargeProductListV2.setMetaDescription(jSONObject.getString("meta_description"));
            }
            if (jSONObject.has(cJRRechargeProductListV2.KEY_HEADING)) {
                cJRRechargeProductListV2.setHeading(jSONObject.getString(cJRRechargeProductListV2.KEY_HEADING));
            }
            if (jSONObject.has(str3)) {
                cJRRechargeProductListV2.setShowFastForward(jSONObject.getBoolean(str3));
            }
            if (jSONObject.has("top_level_category_header")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("top_level_category_header");
                TopLevelCategoryHeader topLevelCategoryHeader = new TopLevelCategoryHeader();
                topLevelCategoryHeader.setTitle(jSONObject2.optString(cJRRechargeProductListV2.KEY_TITLE));
                topLevelCategoryHeader.setDescription(jSONObject2.optString(SFMiYa.UTILITY_KEY_DESCRIPTION));
                topLevelCategoryHeader.setDeeplink(jSONObject2.optString("deeplink"));
                cJRRechargeProductListV2.setTopLevelCategoryHeader(topLevelCategoryHeader);
            }
            if (jSONObject.has("disclaimer_fastforward")) {
                cJRRechargeProductListV2.setDisclaimerFastForward(jSONObject.getString("disclaimer_fastforward"));
            }
            if (jSONObject.has("dealsFastforward")) {
                cJRRechargeProductListV2.setDealsFastForward(jSONObject.getBoolean("dealsFastforward"));
            }
            if (jSONObject.has("protection_url")) {
                cJRRechargeProductListV2.setProtectionUrl(jSONObject.getString("protection_url"));
            }
            if (jSONObject.has("ff_text")) {
                cJRRechargeProductListV2.setFf_text(jSONObject.getString("ff_text"));
            }
            if (jSONObject.has("show_upgrade")) {
                cJRRechargeProductListV2.setShowUpgrade(jSONObject.getBoolean("show_upgrade"));
            }
            if (jSONObject.has("showHelp")) {
                cJRRechargeProductListV2.setShowHelp(jSONObject.getBoolean("showHelp"));
            }
            int i11 = 0;
            if (jSONObject.has("group_arr")) {
                JSONArray jSONArray = jSONObject.getJSONArray("group_arr");
                ArrayList arrayList = new ArrayList();
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    JSONArray jSONArray2 = jSONArray.getJSONArray(i12);
                    ArrayList arrayList2 = new ArrayList();
                    for (int i13 = 0; i13 < jSONArray2.length(); i13++) {
                        arrayList2.add(jSONArray2.getString(i13));
                    }
                    arrayList.add(arrayList2);
                }
                cJRRechargeProductListV2.setGroupArr(arrayList);
            }
            if (jSONObject.has("button_obj")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("button_obj");
                if (jSONObject3.has(cJRRechargeProductListV2.KEY_PREFETCH)) {
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(cJRRechargeProductListV2.KEY_PREFETCH);
                    cJRRechargeProductListV2.buttonPrefetch = new CJRButtonPrefetch();
                    if (jSONObject4.has("0")) {
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("0");
                        String strOptString2 = jSONObject5.optString("pre");
                        String strOptString3 = jSONObject5.optString("processing");
                        String strOptString4 = jSONObject5.optString("post");
                        CJRPrefetchObj cJRPrefetchObj = new CJRPrefetchObj();
                        cJRPrefetchObj.setPreText(strOptString2);
                        cJRPrefetchObj.setProcessingText(strOptString3);
                        cJRPrefetchObj.setPostText(strOptString4);
                        cJRRechargeProductListV2.buttonPrefetch.setPrefetchObjZero(cJRPrefetchObj);
                    } else if (jSONObject4.has("1")) {
                        JSONObject jSONObject6 = jSONObject4.getJSONObject("1");
                        String strOptString5 = jSONObject6.optString("pre");
                        String strOptString6 = jSONObject6.optString("processing");
                        String strOptString7 = jSONObject6.optString("post");
                        CJRPrefetchObj cJRPrefetchObj2 = new CJRPrefetchObj();
                        cJRPrefetchObj2.setPreText(strOptString5);
                        cJRPrefetchObj2.setProcessingText(strOptString6);
                        cJRPrefetchObj2.setPostText(strOptString7);
                        cJRRechargeProductListV2.buttonPrefetch.setPrefetchObjOne(cJRPrefetchObj2);
                    }
                }
            }
            if (jSONObject.has("grouping")) {
                JSONObject jSONObject7 = jSONObject.getJSONObject("grouping");
                cJRRechargeProductListV2.groupingData = new CJRRechargeProductListGroupArrV2();
                List<List<String>> list2 = cJRRechargeProductListV2.groupArr;
                if (list2 != null && list2.size() > 0 && (list = cJRRechargeProductListV2.groupArr.get(0)) != null && list.size() > 0) {
                    for (int i14 = 0; i14 < list.size(); i14++) {
                        String str4 = list.get(i14);
                        if (jSONObject7.has(str4)) {
                            JSONObject jSONObject8 = jSONObject7.getJSONObject(str4);
                            CJRRechargeProductListGroupArrItemV2 cJRRechargeProductListGroupArrItemV2 = new CJRRechargeProductListGroupArrItemV2();
                            cJRRechargeProductListGroupArrItemV2.setKey(jSONObject8.optString("key"));
                            cJRRechargeProductListGroupArrItemV2.setBrandImage(jSONObject8.optBoolean("brandImage"));
                            cJRRechargeProductListGroupArrItemV2.setLabel(jSONObject8.optString("label"));
                            cJRRechargeProductListGroupArrItemV2.setType(jSONObject8.optString("type"));
                            if (str4.contains("operator")) {
                                cJRRechargeProductListV2.groupingData.setOperatorItem(cJRRechargeProductListGroupArrItemV2);
                            } else if (str4.contains(SFMiYa.KEY_CIRCLE)) {
                                cJRRechargeProductListV2.groupingData.setCircleItem(cJRRechargeProductListGroupArrItemV2);
                            } else if (str4.contains("product")) {
                                cJRRechargeProductListV2.groupingData.setProductTypeItem(cJRRechargeProductListGroupArrItemV2);
                            }
                        }
                    }
                }
            }
            if (cJRRechargeProductListV2.groupingData == null || !jSONObject.has("product_list")) {
                return;
            }
            JSONArray jSONArray3 = jSONObject.getJSONArray("product_list");
            cJRRechargeProductListV2.productListV2 = new ArrayList();
            cJRRechargeProductListV2.mOperatorCircleToProductMap = new HashMap<>();
            cJRRechargeProductListV2.mOperatorToProductMap = new HashMap<>();
            cJRRechargeProductListV2.mOperatorIconMap = new HashMap();
            int i15 = 0;
            while (i15 < jSONArray3.length()) {
                if (cJRRechargeProductListV2.groupingData.getOperatorItem() != null) {
                    JSONObject jSONObject9 = jSONArray3.getJSONObject(i15);
                    String strOptString8 = jSONObject9.optString(cJRRechargeProductListV2.KEY_FILTER_NAME);
                    String strOptString9 = jSONObject9.optString(cJRRechargeProductListV2.KEY_DISPLAY_NAME);
                    String strOptString10 = null;
                    if (jSONObject9.has(cJRRechargeProductListV2.KEY_ATTRIBUTES)) {
                        strOptString10 = jSONObject9.optJSONObject(cJRRechargeProductListV2.KEY_ATTRIBUTES).isNull(cJRRechargeProductListV2.KEY_IMAGE) ? null : jSONObject9.optJSONObject(cJRRechargeProductListV2.KEY_ATTRIBUTES).optString(cJRRechargeProductListV2.KEY_IMAGE);
                        String strOptString11 = jSONObject9.optJSONObject(cJRRechargeProductListV2.KEY_ATTRIBUTES).optString("regEx");
                        String strOptString12 = jSONObject9.optJSONObject(cJRRechargeProductListV2.KEY_ATTRIBUTES).optString("min_android_version");
                        try {
                            String strOptString13 = jSONObject9.optJSONObject(cJRRechargeProductListV2.KEY_ATTRIBUTES).optString("schedulable");
                            if (strOptString13 != null) {
                                i10 = Integer.parseInt(strOptString13) != 1 ? i11 : 1;
                            }
                            int i16 = i10;
                            str2 = strOptString11;
                            z10 = i16;
                            strOptString = strOptString12;
                        } catch (Exception unused) {
                            str2 = strOptString11;
                            strOptString = strOptString12;
                            z10 = i11;
                        }
                        LocalizedOperatorIcon localizedOperatorIcon = new LocalizedOperatorIcon();
                        localizedOperatorIcon.setOperatorDisplayName(strOptString9);
                        localizedOperatorIcon.setOperatorIconUrl(strOptString10);
                        localizedOperatorIcon.setSchedulable(z10);
                        cJRRechargeProductListV2.mOperatorIconMap.put(strOptString8, localizedOperatorIcon);
                        JSONArray jSONArrayOptJSONArray = jSONObject9.optJSONArray(SFMiYa.UTILITY_KEY_VARIANTS);
                        if (cJRRechargeProductListV2.groupingData.getCircleItem() == null && jSONArrayOptJSONArray != null) {
                            int i17 = i11;
                            while (i17 < jSONArrayOptJSONArray.length()) {
                                JSONObject jSONObject10 = jSONArrayOptJSONArray.getJSONObject(i17);
                                String strOptString14 = jSONObject10.optString(cJRRechargeProductListV2.KEY_FILTER_NAME);
                                String strOptString15 = jSONObject10.optString(cJRRechargeProductListV2.KEY_DISPLAY_NAME);
                                if (jSONObject10.optJSONObject(cJRRechargeProductListV2.KEY_ATTRIBUTES) != null) {
                                    strOptString = jSONObject10.optJSONObject(cJRRechargeProductListV2.KEY_ATTRIBUTES).optString("min_android_version");
                                }
                                if (cJRRechargeProductListV2.groupingData.getProductType() != null) {
                                    JSONArray jSONArray4 = jSONObject10.getJSONArray(SFMiYa.UTILITY_KEY_VARIANTS);
                                    int i18 = i11;
                                    while (i18 < jSONArray4.length()) {
                                        JSONObject jSONObject11 = jSONArray4.getJSONObject(i18);
                                        cJRRechargeProductListV2.populateProductsFromJson(strOptString8, strOptString9, strOptString14, strOptString15, jSONObject11.optString(cJRRechargeProductListV2.KEY_FILTER_NAME), jSONObject11.optString(cJRRechargeProductListV2.KEY_DISPLAY_NAME), jSONObject11, str2, strOptString);
                                        i18++;
                                        cJRRechargeProductListV2 = this;
                                    }
                                } else {
                                    populateProductsFromJson(strOptString8, strOptString9, strOptString14, strOptString15, null, null, jSONObject10, str2, strOptString);
                                }
                                i17++;
                                i11 = 0;
                                cJRRechargeProductListV2 = this;
                            }
                        } else if (jSONObject9.has(SFMiYa.UTILITY_KEY_PRODUCTS)) {
                            populateProductsFromJson(strOptString8, strOptString9, null, null, null, null, jSONObject9, str2, strOptString);
                        }
                    } else {
                        str2 = null;
                        strOptString = null;
                    }
                    z10 = i11;
                    LocalizedOperatorIcon localizedOperatorIcon2 = new LocalizedOperatorIcon();
                    localizedOperatorIcon2.setOperatorDisplayName(strOptString9);
                    localizedOperatorIcon2.setOperatorIconUrl(strOptString10);
                    localizedOperatorIcon2.setSchedulable(z10);
                    cJRRechargeProductListV2.mOperatorIconMap.put(strOptString8, localizedOperatorIcon2);
                    JSONArray jSONArrayOptJSONArray2 = jSONObject9.optJSONArray(SFMiYa.UTILITY_KEY_VARIANTS);
                    if (cJRRechargeProductListV2.groupingData.getCircleItem() == null) {
                        if (jSONObject9.has(SFMiYa.UTILITY_KEY_PRODUCTS)) {
                            populateProductsFromJson(strOptString8, strOptString9, null, null, null, null, jSONObject9, str2, strOptString);
                        }
                    } else if (jSONObject9.has(SFMiYa.UTILITY_KEY_PRODUCTS)) {
                        populateProductsFromJson(strOptString8, strOptString9, null, null, null, null, jSONObject9, str2, strOptString);
                    }
                }
                i15++;
                i11 = 0;
                cJRRechargeProductListV2 = this;
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
