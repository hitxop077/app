package net.one97.paytm.local.notification;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0011\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u001b\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u001e\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR*\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0006\u001a\u0004\b)\u0010\b\"\u0004\b*\u0010\nR\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u0010-\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R\"\u00105\u001a\u00020+8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u0010-\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R$\u00108\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u0010\u0006\u001a\u0004\b9\u0010\b\"\u0004\b:\u0010\nR$\u0010;\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\b\"\u0004\b=\u0010\nR$\u0010>\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\b\"\u0004\b@\u0010\nR$\u0010B\u001a\u0004\u0018\u00010A8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR2\u0010K\u001a\u0012\u0012\u0004\u0012\u00020I0Hj\b\u0012\u0004\u0012\u00020I`J8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR2\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020\u00140Hj\b\u0012\u0004\u0012\u00020\u0014`J8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010N\"\u0004\bS\u0010PR$\u0010T\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006Z"}, d2 = {"Lnet/one97/paytm/local/notification/LNd998w;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "<init>", "()V", "", "mId", "Ljava/lang/String;", "getMId", "()Ljava/lang/String;", "setMId", "(Ljava/lang/String;)V", "mTitle", "getMTitle", "setMTitle", "mDescription", "getMDescription", "setMDescription", "mUrl", "getMUrl", "setMUrl", "", "mFirstStartHrs", "J", "getMFirstStartHrs", "()J", "setMFirstStartHrs", "(J)V", "mRemindStartHrs", "getMRemindStartHrs", "setMRemindStartHrs", "mExpireAfterHrs", "getMExpireAfterHrs", "setMExpireAfterHrs", "", "mProviderVerticalList", "Ljava/util/List;", "getMProviderVerticalList", "()Ljava/util/List;", "setMProviderVerticalList", "(Ljava/util/List;)V", "mEventType", "getMEventType", "setMEventType", "", "showForLoggedin", "Z", "getShowForLoggedin", "()Z", "setShowForLoggedin", "(Z)V", "showForNonLoggedIn", "getShowForNonLoggedIn", "setShowForNonLoggedIn", "dontShowAfterSingleLogin", "getDontShowAfterSingleLogin", "setDontShowAfterSingleLogin", "mMultipleEventHandleStrategy", "getMMultipleEventHandleStrategy", "setMMultipleEventHandleStrategy", "mMinimumAppVersion", "getMMinimumAppVersion", "setMMinimumAppVersion", "mScreenName", "getMScreenName", "setMScreenName", "Lnet/one97/paytm/local/notification/MY3jR;", "doNotDisturb", "Lnet/one97/paytm/local/notification/MY3jR;", "getDoNotDisturb", "()Lnet/one97/paytm/local/notification/MY3jR;", "setDoNotDisturb", "(Lnet/one97/paytm/local/notification/MY3jR;)V", "Ljava/util/ArrayList;", "Lnet/one97/paytm/local/notification/XbU7b;", "Lkotlin/collections/ArrayList;", "messages", "Ljava/util/ArrayList;", "getMessages", "()Ljava/util/ArrayList;", "setMessages", "(Ljava/util/ArrayList;)V", "remindAfterMin", "getRemindAfterMin", "setRemindAfterMin", "expireAfterTimes", "Ljava/lang/Long;", "getExpireAfterTimes", "()Ljava/lang/Long;", "setExpireAfterTimes", "(Ljava/lang/Long;)V", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LNd998w extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("dnd")
    private MY3jR doNotDisturb;

    @SerializedName("dont_show_after_single_login")
    private boolean dontShowAfterSingleLogin;

    @SerializedName(GAUtil.EVENT_TYPE)
    private String mEventType;

    @SerializedName("expire_after_hrs")
    private long mExpireAfterHrs;

    @SerializedName("first_start_hrs")
    private long mFirstStartHrs;

    @SerializedName("minimum_version")
    private String mMinimumAppVersion;

    @SerializedName("multiple_events_handle_strategy")
    private String mMultipleEventHandleStrategy;

    @SerializedName("provider")
    private List<String> mProviderVerticalList;

    @SerializedName("remind_after_hrs")
    private long mRemindStartHrs;

    @SerializedName("allow_for_login")
    private boolean showForLoggedin;

    @SerializedName("allow_for_logout")
    private boolean showForNonLoggedIn;

    @SerializedName("campaign_id")
    private String mId = "";

    @SerializedName("title")
    private String mTitle = "";

    @SerializedName("subtitle")
    private String mDescription = "";

    @SerializedName("deeplink")
    private String mUrl = "";

    @SerializedName("screen_name")
    private String mScreenName = "";

    @SerializedName("messages")
    private ArrayList<XbU7b> messages = new ArrayList<>();

    @SerializedName("remind_after_min")
    private ArrayList<Long> remindAfterMin = new ArrayList<>();

    @SerializedName("expire_after_times")
    private Long expireAfterTimes = 0L;

    public final MY3jR getDoNotDisturb() {
        return this.doNotDisturb;
    }

    public final boolean getDontShowAfterSingleLogin() {
        return this.dontShowAfterSingleLogin;
    }

    public final Long getExpireAfterTimes() {
        return this.expireAfterTimes;
    }

    public final String getMDescription() {
        return this.mDescription;
    }

    public final String getMEventType() {
        return this.mEventType;
    }

    public final long getMExpireAfterHrs() {
        return this.mExpireAfterHrs;
    }

    public final long getMFirstStartHrs() {
        return this.mFirstStartHrs;
    }

    public final String getMId() {
        return this.mId;
    }

    public final String getMMinimumAppVersion() {
        return this.mMinimumAppVersion;
    }

    public final String getMMultipleEventHandleStrategy() {
        return this.mMultipleEventHandleStrategy;
    }

    public final List<String> getMProviderVerticalList() {
        return this.mProviderVerticalList;
    }

    public final long getMRemindStartHrs() {
        return this.mRemindStartHrs;
    }

    public final String getMScreenName() {
        return this.mScreenName;
    }

    public final String getMTitle() {
        return this.mTitle;
    }

    public final String getMUrl() {
        return this.mUrl;
    }

    public final ArrayList<XbU7b> getMessages() {
        return this.messages;
    }

    public final ArrayList<Long> getRemindAfterMin() {
        return this.remindAfterMin;
    }

    public final boolean getShowForLoggedin() {
        return this.showForLoggedin;
    }

    public final boolean getShowForNonLoggedIn() {
        return this.showForNonLoggedIn;
    }

    public final void setDoNotDisturb(MY3jR mY3jR) {
        this.doNotDisturb = mY3jR;
    }

    public final void setDontShowAfterSingleLogin(boolean z10) {
        this.dontShowAfterSingleLogin = z10;
    }

    public final void setExpireAfterTimes(Long l10) {
        this.expireAfterTimes = l10;
    }

    public final void setMDescription(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mDescription = str;
    }

    public final void setMEventType(String str) {
        this.mEventType = str;
    }

    public final void setMExpireAfterHrs(long j10) {
        this.mExpireAfterHrs = j10;
    }

    public final void setMFirstStartHrs(long j10) {
        this.mFirstStartHrs = j10;
    }

    public final void setMId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mId = str;
    }

    public final void setMMinimumAppVersion(String str) {
        this.mMinimumAppVersion = str;
    }

    public final void setMMultipleEventHandleStrategy(String str) {
        this.mMultipleEventHandleStrategy = str;
    }

    public final void setMProviderVerticalList(List<String> list) {
        this.mProviderVerticalList = list;
    }

    public final void setMRemindStartHrs(long j10) {
        this.mRemindStartHrs = j10;
    }

    public final void setMScreenName(String str) {
        this.mScreenName = str;
    }

    public final void setMTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mTitle = str;
    }

    public final void setMUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mUrl = str;
    }

    public final void setMessages(ArrayList<XbU7b> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.messages = arrayList;
    }

    public final void setRemindAfterMin(ArrayList<Long> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.remindAfterMin = arrayList;
    }

    public final void setShowForLoggedin(boolean z10) {
        this.showForLoggedin = z10;
    }

    public final void setShowForNonLoggedIn(boolean z10) {
        this.showForNonLoggedIn = z10;
    }
}
