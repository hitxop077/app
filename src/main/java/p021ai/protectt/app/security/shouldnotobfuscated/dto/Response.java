package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import Ac.RFQ3AA8;
import android.content.Intent;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b!\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\tBM\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011B/\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0012B_\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0016B\u0099\u0001\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u001c\b\u0002\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u001fB£\u0001\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u001c\b\u0002\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001e\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010 BU\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R.\u0010\u001b\u001a\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cj\n\u0012\u0004\u0012\u00020\u001d\u0018\u0001`\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010$\"\u0004\b<\u0010&R\u001c\u0010=\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010$\"\u0004\b?\u0010&R&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010$\"\u0004\bE\u0010&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010$\"\u0004\bG\u0010&R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010$\"\u0004\bI\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010$\"\u0004\bK\u0010&R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010O\u001a\u0004\bL\u0010M\"\u0004\bN\u0010\u0004R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010$\"\u0004\bQ\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010$\"\u0004\bS\u0010&R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010$\"\u0004\bU\u0010&¨\u0006V"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/Response;", "", "vulnerabilityCode", "", "(Ljava/lang/Integer;)V", "status", "", "statusDesc", "(Ljava/lang/String;Ljava/lang/String;)V", "(ILjava/lang/String;Ljava/lang/String;)V", "vulnerabilityTitle", "vulnerabilityResponse", "vulnerabilityMessage", "vulnerabilityActionRequired", "ruleMessage", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Language;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "vulnerabilityApps", "clearDataFlag", "", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)V", "shortdescription", "recommendationText", "navigationUrl", "forceCloseTiming", "listOfAppPkgName", "Ljava/util/ArrayList;", "Lai/protectt/app/security/shouldnotobfuscated/dto/HarmfulAppInfo;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/util/ArrayList;Ljava/util/Map;)V", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/util/ArrayList;Ljava/util/Map;)V", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/Map;)V", "blockListApp", "getBlockListApp", "()Ljava/lang/String;", "setBlockListApp", "(Ljava/lang/String;)V", "getClearDataFlag", "()Z", "setClearDataFlag", "(Z)V", "forceCloseTime", "getForceCloseTime", "()I", "setForceCloseTime", "(I)V", "getListOfAppPkgName", "()Ljava/util/ArrayList;", "setListOfAppPkgName", "(Ljava/util/ArrayList;)V", "navigationIntent", "Landroid/content/Intent;", "getNavigationIntent", "()Landroid/content/Intent;", "setNavigationIntent", "(Landroid/content/Intent;)V", RFQ3AA8.GTM_AMOUNT_ENTRY_TYPE_RECOMMENDATION, "getRecommendation", "setRecommendation", "redirecturl", "getRedirecturl", "setRedirecturl", "getRuleMessage", "()Ljava/util/Map;", "setRuleMessage", "(Ljava/util/Map;)V", "getShortdescription", "setShortdescription", "getStatus", "setStatus", "getStatusDesc", "setStatusDesc", "getVulnerabilityActionRequired", "setVulnerabilityActionRequired", "getVulnerabilityCode", "()Ljava/lang/Integer;", "setVulnerabilityCode", "Ljava/lang/Integer;", "getVulnerabilityMessage", "setVulnerabilityMessage", "getVulnerabilityResponse", "setVulnerabilityResponse", "getVulnerabilityTitle", "setVulnerabilityTitle", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Response {
    private String blockListApp;
    private boolean clearDataFlag;
    private int forceCloseTime;
    private ArrayList<HarmfulAppInfo> listOfAppPkgName;
    private Intent navigationIntent;
    private String recommendation;
    private String redirecturl;
    private Map<String, Language> ruleMessage;
    private String shortdescription;
    private String status;
    private String statusDesc;
    private String vulnerabilityActionRequired;
    private Integer vulnerabilityCode;
    private String vulnerabilityMessage;
    private String vulnerabilityResponse;
    private String vulnerabilityTitle;

    public Response(Integer num) {
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        this.ruleMessage = new HashMap();
        this.vulnerabilityCode = num;
    }

    public final String getBlockListApp() {
        return this.blockListApp;
    }

    public final boolean getClearDataFlag() {
        return this.clearDataFlag;
    }

    public final int getForceCloseTime() {
        return this.forceCloseTime;
    }

    public final ArrayList<HarmfulAppInfo> getListOfAppPkgName() {
        return this.listOfAppPkgName;
    }

    public final Intent getNavigationIntent() {
        return this.navigationIntent;
    }

    public final String getRecommendation() {
        return this.recommendation;
    }

    public final String getRedirecturl() {
        return this.redirecturl;
    }

    public final Map<String, Language> getRuleMessage() {
        return this.ruleMessage;
    }

    public final String getShortdescription() {
        return this.shortdescription;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public final String getVulnerabilityActionRequired() {
        return this.vulnerabilityActionRequired;
    }

    public final Integer getVulnerabilityCode() {
        return this.vulnerabilityCode;
    }

    public final String getVulnerabilityMessage() {
        return this.vulnerabilityMessage;
    }

    public final String getVulnerabilityResponse() {
        return this.vulnerabilityResponse;
    }

    public final String getVulnerabilityTitle() {
        return this.vulnerabilityTitle;
    }

    public final void setBlockListApp(String str) {
        this.blockListApp = str;
    }

    public final void setClearDataFlag(boolean z10) {
        this.clearDataFlag = z10;
    }

    public final void setForceCloseTime(int i10) {
        this.forceCloseTime = i10;
    }

    public final void setListOfAppPkgName(ArrayList<HarmfulAppInfo> arrayList) {
        this.listOfAppPkgName = arrayList;
    }

    public final void setNavigationIntent(Intent intent) {
        this.navigationIntent = intent;
    }

    public final void setRecommendation(String str) {
        this.recommendation = str;
    }

    public final void setRedirecturl(String str) {
        this.redirecturl = str;
    }

    public final void setRuleMessage(Map<String, Language> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.ruleMessage = map;
    }

    public final void setShortdescription(String str) {
        this.shortdescription = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public final void setVulnerabilityActionRequired(String str) {
        this.vulnerabilityActionRequired = str;
    }

    public final void setVulnerabilityCode(Integer num) {
        this.vulnerabilityCode = num;
    }

    public final void setVulnerabilityMessage(String str) {
        this.vulnerabilityMessage = str;
    }

    public final void setVulnerabilityResponse(String str) {
        this.vulnerabilityResponse = str;
    }

    public final void setVulnerabilityTitle(String str) {
        this.vulnerabilityTitle = str;
    }

    public Response(String str, String str2) {
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        this.ruleMessage = new HashMap();
        this.status = str;
        this.statusDesc = str2;
    }

    public Response(int i10, String str, String str2) {
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        this.ruleMessage = new HashMap();
        this.vulnerabilityCode = Integer.valueOf(i10);
        this.status = str;
        this.statusDesc = str2;
    }

    public Response(Integer num, String str, String str2, String str3, String str4, Map<String, Language> ruleMessage) {
        Intrinsics.checkNotNullParameter(ruleMessage, "ruleMessage");
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        new HashMap();
        this.vulnerabilityCode = num;
        this.vulnerabilityTitle = str;
        this.vulnerabilityResponse = str2;
        this.vulnerabilityMessage = str3;
        this.vulnerabilityActionRequired = str4;
        this.ruleMessage = ruleMessage;
    }

    public Response(Integer num, String str, String str2, String str3) {
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        this.ruleMessage = new HashMap();
        this.vulnerabilityCode = num;
        this.vulnerabilityResponse = str;
        this.vulnerabilityTitle = str2;
        this.statusDesc = str3;
    }

    public Response(Integer num, String str, String str2, String str3, String str4, String str5, boolean z10, Map<String, Language> ruleMessage) {
        Intrinsics.checkNotNullParameter(ruleMessage, "ruleMessage");
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        new HashMap();
        this.vulnerabilityCode = num;
        this.vulnerabilityTitle = str;
        this.vulnerabilityResponse = str2;
        this.vulnerabilityMessage = str3;
        this.vulnerabilityActionRequired = str4;
        this.blockListApp = str5;
        this.clearDataFlag = z10;
        this.ruleMessage = ruleMessage;
    }

    public /* synthetic */ Response(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, boolean z10, ArrayList arrayList, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, str2, str3, str4, str5, str6, str7, i10, z10, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : arrayList, map);
    }

    public Response(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, boolean z10, ArrayList<HarmfulAppInfo> arrayList, Map<String, Language> ruleMessage) {
        Intrinsics.checkNotNullParameter(ruleMessage, "ruleMessage");
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        new HashMap();
        this.vulnerabilityCode = num;
        this.vulnerabilityTitle = str;
        this.vulnerabilityResponse = str2;
        this.vulnerabilityMessage = str3;
        this.vulnerabilityActionRequired = str4;
        this.shortdescription = str5;
        this.recommendation = str6;
        this.redirecturl = str7;
        this.forceCloseTime = i10;
        this.clearDataFlag = z10;
        this.listOfAppPkgName = arrayList;
        this.ruleMessage = ruleMessage;
    }

    public /* synthetic */ Response(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, boolean z10, ArrayList arrayList, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, str2, str3, str4, str5, str6, str7, str8, i10, z10, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : arrayList, map);
    }

    public Response(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, boolean z10, ArrayList<HarmfulAppInfo> arrayList, Map<String, Language> ruleMessage) {
        Intrinsics.checkNotNullParameter(ruleMessage, "ruleMessage");
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        new HashMap();
        this.vulnerabilityCode = num;
        this.vulnerabilityTitle = str;
        this.vulnerabilityResponse = str2;
        this.vulnerabilityMessage = str3;
        this.vulnerabilityActionRequired = str4;
        this.blockListApp = str5;
        this.shortdescription = str6;
        this.recommendation = str7;
        this.redirecturl = str8;
        this.forceCloseTime = i10;
        this.clearDataFlag = z10;
        this.listOfAppPkgName = arrayList;
        this.ruleMessage = ruleMessage;
    }

    public Response(Integer num, String str, String str2, String str3, String str4, boolean z10, Map<String, Language> ruleMessage) {
        Intrinsics.checkNotNullParameter(ruleMessage, "ruleMessage");
        this.vulnerabilityCode = 0;
        this.forceCloseTime = 5000;
        new HashMap();
        this.vulnerabilityCode = num;
        this.vulnerabilityTitle = str;
        this.vulnerabilityResponse = str2;
        this.vulnerabilityMessage = str3;
        this.vulnerabilityActionRequired = str4;
        this.clearDataFlag = z10;
        this.ruleMessage = ruleMessage;
    }
}
