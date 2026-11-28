package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import Ac.RFQ3AA8;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0007\n\u0002\b4\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u009b\u00012\u00020\u0001:\u0002\u009b\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0005¢\u0006\u0002\u0010\u0005J\t\u0010\u0097\u0001\u001a\u00020\u001dH\u0016J\u001b\u0010\u0098\u0001\u001a\u00030\u0099\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0007\u0010\u009a\u0001\u001a\u00020\u001dH\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\u0011R\u001a\u0010%\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010(\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001f\"\u0004\b*\u0010!R\u001c\u0010+\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u0011R\u001a\u0010.\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001a\u00104\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001f\"\u0004\b6\u0010!R\u001c\u00107\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u000f\"\u0004\b9\u0010\u0011R\u001a\u0010:\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u001f\"\u0004\b<\u0010!R\u001c\u0010=\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u000f\"\u0004\b?\u0010\u0011R\u001a\u0010@\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001a\u0010F\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u000f\"\u0004\bH\u0010\u0011R\u001a\u0010I\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001f\"\u0004\bK\u0010!R\u001c\u0010L\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u000f\"\u0004\bM\u0010\u0011R\u001a\u0010N\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u001f\"\u0004\bP\u0010!R\u001c\u0010Q\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u000f\"\u0004\bS\u0010\u0011R\u001c\u0010T\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u000f\"\u0004\bV\u0010\u0011R\u001c\u0010W\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u000f\"\u0004\bY\u0010\u0011R\u001c\u0010Z\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u000f\"\u0004\b\\\u0010\u0011R\u001c\u0010]\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u000f\"\u0004\b_\u0010\u0011R\u001c\u0010`\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u000f\"\u0004\bb\u0010\u0011R\u001a\u0010c\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u000f\"\u0004\be\u0010\u0011R\u001c\u0010f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\u000f\"\u0004\bh\u0010\u0011R\u001c\u0010i\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\u000f\"\u0004\bk\u0010\u0011R\u001e\u0010l\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u0010\n\u0002\u0010q\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001c\u0010r\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\u000f\"\u0004\bt\u0010\u0011R&\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020w0vX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001a\u0010|\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\u001f\"\u0004\b~\u0010!R\u001e\u0010\u007f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u000f\"\u0005\b\u0081\u0001\u0010\u0011R\u001d\u0010\u0082\u0001\u001a\u00020\u001dX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u001f\"\u0005\b\u0084\u0001\u0010!R!\u0010\u0085\u0001\u001a\u0004\u0018\u00010/X\u0086\u000e¢\u0006\u0012\n\u0002\u0010q\u001a\u0005\b\u0086\u0001\u0010n\"\u0005\b\u0087\u0001\u0010pR\u001f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0089\u0001\u0010\u000f\"\u0005\b\u008a\u0001\u0010\u0011R\u001f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u000f\"\u0005\b\u008d\u0001\u0010\u0011R\u001f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u000f\"\u0005\b\u0090\u0001\u0010\u0011R\u001f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u000f\"\u0005\b\u0093\u0001\u0010\u0011R\u001f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u000f\"\u0005\b\u0096\u0001\u0010\u0011¨\u0006\u009c\u0001"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "()V", "adaptiveConfig", "Lai/protectt/app/security/shouldnotobfuscated/dto/AdaptiveConfigResponse;", "getAdaptiveConfig", "()Lai/protectt/app/security/shouldnotobfuscated/dto/AdaptiveConfigResponse;", "setAdaptiveConfig", "(Lai/protectt/app/security/shouldnotobfuscated/dto/AdaptiveConfigResponse;)V", "adaptiveFlag", "", "getAdaptiveFlag", "()Ljava/lang/String;", "setAdaptiveFlag", "(Ljava/lang/String;)V", "addparams", "getAddparams", "setAddparams", "addparmsList", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Params;", "getAddparmsList", "()Ljava/util/List;", "setAddparmsList", "(Ljava/util/List;)V", "alertSkipDuration", "", "getAlertSkipDuration", "()I", "setAlertSkipDuration", "(I)V", "bootCheckerFlag", "getBootCheckerFlag", "setBootCheckerFlag", "callbackFlag", "getCallbackFlag", "setCallbackFlag", "channelId", "getChannelId", "setChannelId", "classname", "getClassname", "setClassname", "clearDataFlag", "", "getClearDataFlag", "()Z", "setClearDataFlag", "(Z)V", "clientId", "getClientId", "setClientId", "command", "getCommand", "setCommand", "custId", "getCustId", "setCustId", "defaultValue", "getDefaultValue", "setDefaultValue", "executionorder", "", "getExecutionorder", "()F", "setExecutionorder", "(F)V", "forceAccept", "getForceAccept", "setForceAccept", "forceCloseTime", "getForceCloseTime", "setForceCloseTime", SFMiYa.KEY_IS_DELETED, "setDeleted", "mapperId", "getMapperId", "setMapperId", "mdyDate", "getMdyDate", "setMdyDate", "methodname", "getMethodname", "setMethodname", "mobileSessionID", "getMobileSessionID", "setMobileSessionID", "msg", "getMsg", "setMsg", "parentflag", "getParentflag", "setParentflag", "permissionStatus", "getPermissionStatus", "setPermissionStatus", "postStatus", "getPostStatus", "setPostStatus", RFQ3AA8.GTM_AMOUNT_ENTRY_TYPE_RECOMMENDATION, "getRecommendation", "setRecommendation", "redirecturl", "getRedirecturl", "setRedirecturl", "response", "getResponse", "()Ljava/lang/Boolean;", "setResponse", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "result", "getResult", "setResult", "ruleMessage", "", "Lai/protectt/app/security/shouldnotobfuscated/dto/Language;", "getRuleMessage", "()Ljava/util/Map;", "setRuleMessage", "(Ljava/util/Map;)V", "ruleRequestId", "getRuleRequestId", "setRuleRequestId", "ruleaction", "getRuleaction", "setRuleaction", "ruleid", "getRuleid", "setRuleid", "rulesResult", "getRulesResult", "setRulesResult", "shortdescription", "getShortdescription", "setShortdescription", "skipTimeStamp", "getSkipTimeStamp", "setSkipTimeStamp", "threatDateAndTime", "getThreatDateAndTime", "setThreatDateAndTime", "threatDetectedFlag", "getThreatDetectedFlag", "setThreatDetectedFlag", "title", "getTitle", "setTitle", "describeContents", "writeToParcel", "", "flags", "CREATOR", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Rule implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private AdaptiveConfigResponse adaptiveConfig;
    private String adaptiveFlag;
    private String addparams;
    private List<Params> addparmsList;
    private int alertSkipDuration;
    private String bootCheckerFlag;
    private int callbackFlag;
    private int channelId;
    private String classname;
    private boolean clearDataFlag;
    private int clientId;
    private String command;
    private int custId;
    private String defaultValue;
    private float executionorder;
    private String forceAccept;
    private int forceCloseTime;
    private String isDeleted;
    private int mapperId;
    private String mdyDate;
    private String methodname;
    private String mobileSessionID;
    private String msg;
    private String parentflag;
    private String permissionStatus;
    private String postStatus;
    private String recommendation;
    private String redirecturl;
    private Boolean response;
    private String result;
    private Map<String, Language> ruleMessage;
    private int ruleRequestId;
    private String ruleaction;
    private int ruleid;
    private Boolean rulesResult;
    private String shortdescription;
    private String skipTimeStamp;
    private String threatDateAndTime;
    private String threatDetectedFlag;
    private String title;

    /* JADX INFO: renamed from: ai.protectt.app.security.shouldnotobfuscated.dto.Rule$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/Rule$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lai/protectt/app/security/shouldnotobfuscated/dto/Rule;", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<Rule> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Rule createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Rule(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Rule[] newArray(int size) {
            return new Rule[size];
        }
    }

    public Rule() {
        Boolean bool = Boolean.FALSE;
        this.response = bool;
        this.rulesResult = bool;
        this.postStatus = "N";
        this.forceCloseTime = 5000;
        this.forceAccept = "N";
        this.executionorder = 1000.0f;
        this.bootCheckerFlag = "N";
        this.ruleMessage = new HashMap();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final AdaptiveConfigResponse getAdaptiveConfig() {
        return this.adaptiveConfig;
    }

    public final String getAdaptiveFlag() {
        return this.adaptiveFlag;
    }

    public final String getAddparams() {
        return this.addparams;
    }

    public final List<Params> getAddparmsList() {
        return this.addparmsList;
    }

    public final int getAlertSkipDuration() {
        return this.alertSkipDuration;
    }

    public final String getBootCheckerFlag() {
        return this.bootCheckerFlag;
    }

    public final int getCallbackFlag() {
        return this.callbackFlag;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final String getClassname() {
        return this.classname;
    }

    public final boolean getClearDataFlag() {
        return this.clearDataFlag;
    }

    public final int getClientId() {
        return this.clientId;
    }

    public final String getCommand() {
        return this.command;
    }

    public final int getCustId() {
        return this.custId;
    }

    public final String getDefaultValue() {
        return this.defaultValue;
    }

    public final float getExecutionorder() {
        return this.executionorder;
    }

    public final String getForceAccept() {
        return this.forceAccept;
    }

    public final int getForceCloseTime() {
        return this.forceCloseTime;
    }

    public final int getMapperId() {
        return this.mapperId;
    }

    public final String getMdyDate() {
        return this.mdyDate;
    }

    public final String getMethodname() {
        return this.methodname;
    }

    public final String getMobileSessionID() {
        return this.mobileSessionID;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getParentflag() {
        return this.parentflag;
    }

    public final String getPermissionStatus() {
        return this.permissionStatus;
    }

    public final String getPostStatus() {
        return this.postStatus;
    }

    public final String getRecommendation() {
        return this.recommendation;
    }

    public final String getRedirecturl() {
        return this.redirecturl;
    }

    public final Boolean getResponse() {
        return this.response;
    }

    public final String getResult() {
        return this.result;
    }

    public final Map<String, Language> getRuleMessage() {
        return this.ruleMessage;
    }

    public final int getRuleRequestId() {
        return this.ruleRequestId;
    }

    public final String getRuleaction() {
        return this.ruleaction;
    }

    public final int getRuleid() {
        return this.ruleid;
    }

    public final Boolean getRulesResult() {
        return this.rulesResult;
    }

    public final String getShortdescription() {
        return this.shortdescription;
    }

    public final String getSkipTimeStamp() {
        return this.skipTimeStamp;
    }

    public final String getThreatDateAndTime() {
        return this.threatDateAndTime;
    }

    public final String getThreatDetectedFlag() {
        return this.threatDetectedFlag;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isDeleted, reason: from getter */
    public final String getIsDeleted() {
        return this.isDeleted;
    }

    public final void setAdaptiveConfig(AdaptiveConfigResponse adaptiveConfigResponse) {
        this.adaptiveConfig = adaptiveConfigResponse;
    }

    public final void setAdaptiveFlag(String str) {
        this.adaptiveFlag = str;
    }

    public final void setAddparams(String str) {
        this.addparams = str;
    }

    public final void setAddparmsList(List<Params> list) {
        this.addparmsList = list;
    }

    public final void setAlertSkipDuration(int i10) {
        this.alertSkipDuration = i10;
    }

    public final void setBootCheckerFlag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.bootCheckerFlag = str;
    }

    public final void setCallbackFlag(int i10) {
        this.callbackFlag = i10;
    }

    public final void setChannelId(int i10) {
        this.channelId = i10;
    }

    public final void setClassname(String str) {
        this.classname = str;
    }

    public final void setClearDataFlag(boolean z10) {
        this.clearDataFlag = z10;
    }

    public final void setClientId(int i10) {
        this.clientId = i10;
    }

    public final void setCommand(String str) {
        this.command = str;
    }

    public final void setCustId(int i10) {
        this.custId = i10;
    }

    public final void setDefaultValue(String str) {
        this.defaultValue = str;
    }

    public final void setDeleted(String str) {
        this.isDeleted = str;
    }

    public final void setExecutionorder(float f10) {
        this.executionorder = f10;
    }

    public final void setForceAccept(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.forceAccept = str;
    }

    public final void setForceCloseTime(int i10) {
        this.forceCloseTime = i10;
    }

    public final void setMapperId(int i10) {
        this.mapperId = i10;
    }

    public final void setMdyDate(String str) {
        this.mdyDate = str;
    }

    public final void setMethodname(String str) {
        this.methodname = str;
    }

    public final void setMobileSessionID(String str) {
        this.mobileSessionID = str;
    }

    public final void setMsg(String str) {
        this.msg = str;
    }

    public final void setParentflag(String str) {
        this.parentflag = str;
    }

    public final void setPermissionStatus(String str) {
        this.permissionStatus = str;
    }

    public final void setPostStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.postStatus = str;
    }

    public final void setRecommendation(String str) {
        this.recommendation = str;
    }

    public final void setRedirecturl(String str) {
        this.redirecturl = str;
    }

    public final void setResponse(Boolean bool) {
        this.response = bool;
    }

    public final void setResult(String str) {
        this.result = str;
    }

    public final void setRuleMessage(Map<String, Language> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.ruleMessage = map;
    }

    public final void setRuleRequestId(int i10) {
        this.ruleRequestId = i10;
    }

    public final void setRuleaction(String str) {
        this.ruleaction = str;
    }

    public final void setRuleid(int i10) {
        this.ruleid = i10;
    }

    public final void setRulesResult(Boolean bool) {
        this.rulesResult = bool;
    }

    public final void setShortdescription(String str) {
        this.shortdescription = str;
    }

    public final void setSkipTimeStamp(String str) {
        this.skipTimeStamp = str;
    }

    public final void setThreatDateAndTime(String str) {
        this.threatDateAndTime = str;
    }

    public final void setThreatDetectedFlag(String str) {
        this.threatDetectedFlag = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.methodname);
        parcel.writeString(this.classname);
        parcel.writeValue(this.response);
        parcel.writeString(this.title);
        parcel.writeString(this.msg);
        parcel.writeInt(this.ruleid);
        parcel.writeValue(this.rulesResult);
        parcel.writeInt(this.ruleRequestId);
        parcel.writeInt(this.custId);
        parcel.writeInt(this.clientId);
        parcel.writeInt(this.channelId);
        parcel.writeString(this.parentflag);
        parcel.writeString(this.command);
        parcel.writeInt(this.callbackFlag);
        parcel.writeString(this.result);
        parcel.writeString(this.ruleaction);
        parcel.writeInt(this.mapperId);
        parcel.writeString(this.threatDateAndTime);
        parcel.writeString(this.threatDetectedFlag);
        parcel.writeString(this.mobileSessionID);
        parcel.writeString(this.addparams);
        parcel.writeTypedList(this.addparmsList);
        parcel.writeString(this.defaultValue);
        parcel.writeString(this.shortdescription);
        parcel.writeString(this.recommendation);
        parcel.writeString(this.redirecturl);
        parcel.writeString(this.adaptiveFlag);
        parcel.writeParcelable(this.adaptiveConfig, flags);
        parcel.writeString(this.skipTimeStamp);
        parcel.writeString(this.postStatus);
        parcel.writeString(this.isDeleted);
        parcel.writeString(this.mdyDate);
        parcel.writeInt(this.forceCloseTime);
        parcel.writeValue(Boolean.valueOf(this.clearDataFlag));
        parcel.writeString(this.permissionStatus);
        parcel.writeString(this.forceAccept);
        parcel.writeInt(this.alertSkipDuration);
        parcel.writeFloat(this.executionorder);
        parcel.writeString(this.bootCheckerFlag);
        parcel.writeInt(this.ruleMessage.size());
        for (Map.Entry<String, Language> entry : this.ruleMessage.entrySet()) {
            String key = entry.getKey();
            Language value = entry.getValue();
            parcel.writeString(key);
            parcel.writeParcelable(value, flags);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Rule(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.methodname = parcel.readString();
        this.classname = parcel.readString();
        Class cls = Boolean.TYPE;
        Object value = parcel.readValue(cls.getClassLoader());
        this.response = value instanceof Boolean ? (Boolean) value : null;
        this.title = parcel.readString();
        this.msg = parcel.readString();
        this.ruleid = parcel.readInt();
        Object value2 = parcel.readValue(cls.getClassLoader());
        this.rulesResult = value2 instanceof Boolean ? (Boolean) value2 : null;
        this.ruleRequestId = parcel.readInt();
        this.custId = parcel.readInt();
        this.clientId = parcel.readInt();
        this.channelId = parcel.readInt();
        this.parentflag = parcel.readString();
        this.command = parcel.readString();
        this.callbackFlag = parcel.readInt();
        this.result = parcel.readString();
        this.ruleaction = parcel.readString();
        this.mapperId = parcel.readInt();
        this.threatDateAndTime = parcel.readString();
        this.threatDetectedFlag = parcel.readString();
        this.mobileSessionID = parcel.readString();
        this.addparams = parcel.readString();
        this.addparmsList = parcel.createTypedArrayList(Params.INSTANCE);
        this.defaultValue = parcel.readString();
        this.shortdescription = parcel.readString();
        this.recommendation = parcel.readString();
        this.redirecturl = parcel.readString();
        this.adaptiveFlag = parcel.readString();
        this.adaptiveConfig = (AdaptiveConfigResponse) parcel.readParcelable(AdaptiveConfigResponse.class.getClassLoader());
        this.skipTimeStamp = parcel.readString();
        this.postStatus = String.valueOf(parcel.readString());
        this.isDeleted = String.valueOf(parcel.readString());
        this.mdyDate = String.valueOf(parcel.readString());
        this.forceCloseTime = parcel.readInt();
        Object value3 = parcel.readValue(cls.getClassLoader());
        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Boolean");
        this.clearDataFlag = ((Boolean) value3).booleanValue();
        this.permissionStatus = parcel.readString();
        this.forceAccept = String.valueOf(parcel.readString());
        this.alertSkipDuration = parcel.readInt();
        this.executionorder = parcel.readFloat();
        this.bootCheckerFlag = String.valueOf(parcel.readString());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i10 = parcel.readInt();
        for (int i11 = 0; i11 < i10; i11++) {
            String string = parcel.readString();
            Intrinsics.checkNotNull(string);
            Parcelable parcelable = parcel.readParcelable(Language.class.getClassLoader());
            Intrinsics.checkNotNull(parcelable);
            linkedHashMap.put(string, (Language) parcelable);
        }
    }
}
