package p524r4;

import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import com.paytm.network.utils.RedirectTrail;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.moneytransfer.LastMessage;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class HicDZW implements IJRDataModel {
    public static final String FEATURE_TYPE_START_CHAT = "start_chat";
    public static final String FEATURE_TYPE_START_EXISTING_CHAT = "startExistingChat";
    public static final String KEY_ACC_REF_ID = "accRefId";
    public static final String KEY_CHANNEL_URL = "groupChannelUrl";
    public static final String KEY_CUST_ID = "custId";
    public static final String KEY_FEATURE_TYPE = "featuretype";
    public static final String KEY_MID = "mid";
    public static final String KEY_NAME = "name";
    public static final String KEY_PHONE = "phone";
    public static final String KEY_SOURCE = "source";
    public static final String KEY_TXN_CATEGORY = "txnCategory";
    public static final String KEY_USER_TYPE = "userType";
    public static final String KEY_VPA = "vpa";
    private final Double amount;
    private final String channelUrl;
    private final String combinedRuleIds;
    private final String constructedFromSource;
    private final String contactId;
    private final String contactName;
    private final String customType;
    private final String deeplink;
    private final String displayName;
    private final String experimentID;
    private final Long expiryTimeMillis;
    private final String identifier;
    private final String imageURL;
    private final Boolean isChannelMuted;
    private final Boolean isChannelPinned;
    private final LastMessage lastMessage;
    private final Long lastTxnTimeMillis;
    private final Map<String, Object> metadata;
    private final String payeeAccountRefId;
    private final String payeeMid;
    private final String payeeVpa;
    private final String phoneNumber;
    private final Integer recurrenceDay;
    private final Integer recurrenceType;
    private final Integer remType;
    private final String reminderIdentifier;
    private final Integer reminderType;
    private final String ruleID;
    private final Integer score;
    private final String source;
    private final Integer unreadCount;
    private final String userId;
    private final int weight;
    public static final MY3jR Companion = new MY3jR(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    public HicDZW(String experimentID, String ruleID, int i10, String source, String identifier, String deeplink, String combinedRuleIds, String displayName, String str, String str2, String str3, String str4, String str5, Integer num, LastMessage lastMessage, Boolean bool, Boolean bool2, String str6, Integer num2, Integer num3, Integer num4, Integer num5, Double d10, String str7, String str8, String str9, Long l10, Long l11, Integer num6, String str10, String str11, Map<String, ? extends Object> metadata, String constructedFromSource) {
        Intrinsics.checkNotNullParameter(experimentID, "experimentID");
        Intrinsics.checkNotNullParameter(ruleID, "ruleID");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(combinedRuleIds, "combinedRuleIds");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(constructedFromSource, "constructedFromSource");
        this.experimentID = experimentID;
        this.ruleID = ruleID;
        this.weight = i10;
        this.source = source;
        this.identifier = identifier;
        this.deeplink = deeplink;
        this.combinedRuleIds = combinedRuleIds;
        this.displayName = displayName;
        this.phoneNumber = str;
        this.imageURL = str2;
        this.userId = str3;
        this.channelUrl = str4;
        this.customType = str5;
        this.unreadCount = num;
        this.lastMessage = lastMessage;
        this.isChannelPinned = bool;
        this.isChannelMuted = bool2;
        this.reminderIdentifier = str6;
        this.reminderType = num2;
        this.remType = num3;
        this.recurrenceDay = num4;
        this.recurrenceType = num5;
        this.amount = d10;
        this.payeeVpa = str7;
        this.payeeAccountRefId = str8;
        this.payeeMid = str9;
        this.lastTxnTimeMillis = l10;
        this.expiryTimeMillis = l11;
        this.score = num6;
        this.contactName = str10;
        this.contactId = str11;
        this.metadata = metadata;
        this.constructedFromSource = constructedFromSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HicDZW copy$default(HicDZW hicDZW, String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num, LastMessage lastMessage, Boolean bool, Boolean bool2, String str13, Integer num2, Integer num3, Integer num4, Integer num5, Double d10, String str14, String str15, String str16, Long l10, Long l11, Integer num6, String str17, String str18, Map map, String str19, int i11, int i12, Object obj) {
        String str20;
        Map map2;
        String str21 = (i11 & 1) != 0 ? hicDZW.experimentID : str;
        String str22 = (i11 & 2) != 0 ? hicDZW.ruleID : str2;
        int i13 = (i11 & 4) != 0 ? hicDZW.weight : i10;
        String str23 = (i11 & 8) != 0 ? hicDZW.source : str3;
        String str24 = (i11 & 16) != 0 ? hicDZW.identifier : str4;
        String str25 = (i11 & 32) != 0 ? hicDZW.deeplink : str5;
        String str26 = (i11 & 64) != 0 ? hicDZW.combinedRuleIds : str6;
        String str27 = (i11 & 128) != 0 ? hicDZW.displayName : str7;
        String str28 = (i11 & 256) != 0 ? hicDZW.phoneNumber : str8;
        String str29 = (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? hicDZW.imageURL : str9;
        String str30 = (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? hicDZW.userId : str10;
        String str31 = (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? hicDZW.channelUrl : str11;
        String str32 = (i11 & 4096) != 0 ? hicDZW.customType : str12;
        Integer num7 = (i11 & 8192) != 0 ? hicDZW.unreadCount : num;
        String str33 = str21;
        LastMessage lastMessage2 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? hicDZW.lastMessage : lastMessage;
        Boolean bool3 = (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? hicDZW.isChannelPinned : bool;
        Boolean bool4 = (i11 & 65536) != 0 ? hicDZW.isChannelMuted : bool2;
        String str34 = (i11 & 131072) != 0 ? hicDZW.reminderIdentifier : str13;
        Integer num8 = (i11 & 262144) != 0 ? hicDZW.reminderType : num2;
        Integer num9 = (i11 & 524288) != 0 ? hicDZW.remType : num3;
        Integer num10 = (i11 & 1048576) != 0 ? hicDZW.recurrenceDay : num4;
        Integer num11 = (i11 & 2097152) != 0 ? hicDZW.recurrenceType : num5;
        Double d11 = (i11 & 4194304) != 0 ? hicDZW.amount : d10;
        String str35 = (i11 & 8388608) != 0 ? hicDZW.payeeVpa : str14;
        String str36 = (i11 & 16777216) != 0 ? hicDZW.payeeAccountRefId : str15;
        String str37 = (i11 & 33554432) != 0 ? hicDZW.payeeMid : str16;
        Long l12 = (i11 & 67108864) != 0 ? hicDZW.lastTxnTimeMillis : l10;
        Long l13 = (i11 & 134217728) != 0 ? hicDZW.expiryTimeMillis : l11;
        Integer num12 = (i11 & 268435456) != 0 ? hicDZW.score : num6;
        String str38 = (i11 & 536870912) != 0 ? hicDZW.contactName : str17;
        String str39 = (i11 & 1073741824) != 0 ? hicDZW.contactId : str18;
        Map map3 = (i11 & Integer.MIN_VALUE) != 0 ? hicDZW.metadata : map;
        if ((i12 & 1) != 0) {
            map2 = map3;
            str20 = hicDZW.constructedFromSource;
        } else {
            str20 = str19;
            map2 = map3;
        }
        return hicDZW.copy(str33, str22, i13, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, num7, lastMessage2, bool3, bool4, str34, num8, num9, num10, num11, d11, str35, str36, str37, l12, l13, num12, str38, str39, map2, str20);
    }

    public final String component1() {
        return this.experimentID;
    }

    public final String component10() {
        return this.imageURL;
    }

    public final String component11() {
        return this.userId;
    }

    public final String component12() {
        return this.channelUrl;
    }

    public final String component13() {
        return this.customType;
    }

    public final Integer component14() {
        return this.unreadCount;
    }

    public final LastMessage component15() {
        return this.lastMessage;
    }

    public final Boolean component16() {
        return this.isChannelPinned;
    }

    public final Boolean component17() {
        return this.isChannelMuted;
    }

    public final String component18() {
        return this.reminderIdentifier;
    }

    public final Integer component19() {
        return this.reminderType;
    }

    public final String component2() {
        return this.ruleID;
    }

    public final Integer component20() {
        return this.remType;
    }

    public final Integer component21() {
        return this.recurrenceDay;
    }

    public final Integer component22() {
        return this.recurrenceType;
    }

    public final Double component23() {
        return this.amount;
    }

    public final String component24() {
        return this.payeeVpa;
    }

    public final String component25() {
        return this.payeeAccountRefId;
    }

    public final String component26() {
        return this.payeeMid;
    }

    public final Long component27() {
        return this.lastTxnTimeMillis;
    }

    public final Long component28() {
        return this.expiryTimeMillis;
    }

    public final Integer component29() {
        return this.score;
    }

    public final int component3() {
        return this.weight;
    }

    public final String component30() {
        return this.contactName;
    }

    public final String component31() {
        return this.contactId;
    }

    public final Map<String, Object> component32() {
        return this.metadata;
    }

    public final String component33() {
        return this.constructedFromSource;
    }

    public final String component4() {
        return this.source;
    }

    public final String component5() {
        return this.identifier;
    }

    public final String component6() {
        return this.deeplink;
    }

    public final String component7() {
        return this.combinedRuleIds;
    }

    public final String component8() {
        return this.displayName;
    }

    public final String component9() {
        return this.phoneNumber;
    }

    public final HicDZW copy(String experimentID, String ruleID, int i10, String source, String identifier, String deeplink, String combinedRuleIds, String displayName, String str, String str2, String str3, String str4, String str5, Integer num, LastMessage lastMessage, Boolean bool, Boolean bool2, String str6, Integer num2, Integer num3, Integer num4, Integer num5, Double d10, String str7, String str8, String str9, Long l10, Long l11, Integer num6, String str10, String str11, Map<String, ? extends Object> metadata, String constructedFromSource) {
        Intrinsics.checkNotNullParameter(experimentID, "experimentID");
        Intrinsics.checkNotNullParameter(ruleID, "ruleID");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        Intrinsics.checkNotNullParameter(combinedRuleIds, "combinedRuleIds");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(constructedFromSource, "constructedFromSource");
        return new HicDZW(experimentID, ruleID, i10, source, identifier, deeplink, combinedRuleIds, displayName, str, str2, str3, str4, str5, num, lastMessage, bool, bool2, str6, num2, num3, num4, num5, d10, str7, str8, str9, l10, l11, num6, str10, str11, metadata, constructedFromSource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HicDZW)) {
            return false;
        }
        HicDZW hicDZW = (HicDZW) obj;
        return Intrinsics.areEqual(this.experimentID, hicDZW.experimentID) && Intrinsics.areEqual(this.ruleID, hicDZW.ruleID) && this.weight == hicDZW.weight && Intrinsics.areEqual(this.source, hicDZW.source) && Intrinsics.areEqual(this.identifier, hicDZW.identifier) && Intrinsics.areEqual(this.deeplink, hicDZW.deeplink) && Intrinsics.areEqual(this.combinedRuleIds, hicDZW.combinedRuleIds) && Intrinsics.areEqual(this.displayName, hicDZW.displayName) && Intrinsics.areEqual(this.phoneNumber, hicDZW.phoneNumber) && Intrinsics.areEqual(this.imageURL, hicDZW.imageURL) && Intrinsics.areEqual(this.userId, hicDZW.userId) && Intrinsics.areEqual(this.channelUrl, hicDZW.channelUrl) && Intrinsics.areEqual(this.customType, hicDZW.customType) && Intrinsics.areEqual(this.unreadCount, hicDZW.unreadCount) && Intrinsics.areEqual(this.lastMessage, hicDZW.lastMessage) && Intrinsics.areEqual(this.isChannelPinned, hicDZW.isChannelPinned) && Intrinsics.areEqual(this.isChannelMuted, hicDZW.isChannelMuted) && Intrinsics.areEqual(this.reminderIdentifier, hicDZW.reminderIdentifier) && Intrinsics.areEqual(this.reminderType, hicDZW.reminderType) && Intrinsics.areEqual(this.remType, hicDZW.remType) && Intrinsics.areEqual(this.recurrenceDay, hicDZW.recurrenceDay) && Intrinsics.areEqual(this.recurrenceType, hicDZW.recurrenceType) && Intrinsics.areEqual((Object) this.amount, (Object) hicDZW.amount) && Intrinsics.areEqual(this.payeeVpa, hicDZW.payeeVpa) && Intrinsics.areEqual(this.payeeAccountRefId, hicDZW.payeeAccountRefId) && Intrinsics.areEqual(this.payeeMid, hicDZW.payeeMid) && Intrinsics.areEqual(this.lastTxnTimeMillis, hicDZW.lastTxnTimeMillis) && Intrinsics.areEqual(this.expiryTimeMillis, hicDZW.expiryTimeMillis) && Intrinsics.areEqual(this.score, hicDZW.score) && Intrinsics.areEqual(this.contactName, hicDZW.contactName) && Intrinsics.areEqual(this.contactId, hicDZW.contactId) && Intrinsics.areEqual(this.metadata, hicDZW.metadata) && Intrinsics.areEqual(this.constructedFromSource, hicDZW.constructedFromSource);
    }

    public final Double getAmount() {
        return this.amount;
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final String getCombinedRuleIds() {
        return this.combinedRuleIds;
    }

    public final String getConstructedFromSource() {
        return this.constructedFromSource;
    }

    public final String getContactId() {
        return this.contactId;
    }

    public final String getContactName() {
        return this.contactName;
    }

    public final String getCustomType() {
        return this.customType;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getExperimentID() {
        return this.experimentID;
    }

    public final Long getExpiryTimeMillis() {
        return this.expiryTimeMillis;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final LastMessage getLastMessage() {
        return this.lastMessage;
    }

    public final Long getLastTxnTimeMillis() {
        return this.lastTxnTimeMillis;
    }

    public final Map<String, Object> getMetadata() {
        return this.metadata;
    }

    public final String getPayeeAccountRefId() {
        return this.payeeAccountRefId;
    }

    public final String getPayeeMid() {
        return this.payeeMid;
    }

    public final String getPayeeVpa() {
        return this.payeeVpa;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final Integer getRecurrenceDay() {
        return this.recurrenceDay;
    }

    public final Integer getRecurrenceType() {
        return this.recurrenceType;
    }

    public final Integer getRemType() {
        return this.remType;
    }

    public final String getReminderIdentifier() {
        return this.reminderIdentifier;
    }

    public final Integer getReminderType() {
        return this.reminderType;
    }

    public final String getRuleID() {
        return this.ruleID;
    }

    public final Integer getScore() {
        return this.score;
    }

    public final String getSource() {
        return this.source;
    }

    public final Integer getUnreadCount() {
        return this.unreadCount;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final int getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.experimentID.hashCode() * 31) + this.ruleID.hashCode()) * 31) + Integer.hashCode(this.weight)) * 31) + this.source.hashCode()) * 31) + this.identifier.hashCode()) * 31) + this.deeplink.hashCode()) * 31) + this.combinedRuleIds.hashCode()) * 31) + this.displayName.hashCode()) * 31;
        String str = this.phoneNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imageURL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.userId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.channelUrl;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.customType;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.unreadCount;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        LastMessage lastMessage = this.lastMessage;
        int iHashCode8 = (iHashCode7 + (lastMessage == null ? 0 : lastMessage.hashCode())) * 31;
        Boolean bool = this.isChannelPinned;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isChannelMuted;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.reminderIdentifier;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.reminderType;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.remType;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.recurrenceDay;
        int iHashCode14 = (iHashCode13 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.recurrenceType;
        int iHashCode15 = (iHashCode14 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Double d10 = this.amount;
        int iHashCode16 = (iHashCode15 + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str7 = this.payeeVpa;
        int iHashCode17 = (iHashCode16 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.payeeAccountRefId;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.payeeMid;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Long l10 = this.lastTxnTimeMillis;
        int iHashCode20 = (iHashCode19 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.expiryTimeMillis;
        int iHashCode21 = (iHashCode20 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Integer num6 = this.score;
        int iHashCode22 = (iHashCode21 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str10 = this.contactName;
        int iHashCode23 = (iHashCode22 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.contactId;
        return ((((iHashCode23 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.metadata.hashCode()) * 31) + this.constructedFromSource.hashCode();
    }

    public final Boolean isChannelMuted() {
        return this.isChannelMuted;
    }

    public final Boolean isChannelPinned() {
        return this.isChannelPinned;
    }

    public String toString() {
        return "JRDiscoverySuggestion(experimentID=" + this.experimentID + ", ruleID=" + this.ruleID + ", weight=" + this.weight + ", source=" + this.source + ", identifier=" + this.identifier + ", deeplink=" + this.deeplink + ", combinedRuleIds=" + this.combinedRuleIds + ", displayName=" + this.displayName + ", phoneNumber=" + this.phoneNumber + ", imageURL=" + this.imageURL + ", userId=" + this.userId + ", channelUrl=" + this.channelUrl + ", customType=" + this.customType + ", unreadCount=" + this.unreadCount + ", lastMessage=" + this.lastMessage + ", isChannelPinned=" + this.isChannelPinned + ", isChannelMuted=" + this.isChannelMuted + ", reminderIdentifier=" + this.reminderIdentifier + ", reminderType=" + this.reminderType + ", remType=" + this.remType + ", recurrenceDay=" + this.recurrenceDay + ", recurrenceType=" + this.recurrenceType + ", amount=" + this.amount + ", payeeVpa=" + this.payeeVpa + ", payeeAccountRefId=" + this.payeeAccountRefId + ", payeeMid=" + this.payeeMid + ", lastTxnTimeMillis=" + this.lastTxnTimeMillis + ", expiryTimeMillis=" + this.expiryTimeMillis + ", score=" + this.score + ", contactName=" + this.contactName + fhlIYZ.zVCdVYXYvNikyz + this.contactId + ", metadata=" + this.metadata + ", constructedFromSource=" + this.constructedFromSource + ")";
    }

    public /* synthetic */ HicDZW(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Integer num, LastMessage lastMessage, Boolean bool, Boolean bool2, String str13, Integer num2, Integer num3, Integer num4, Integer num5, Double d10, String str14, String str15, String str16, Long l10, Long l11, Integer num6, String str17, String str18, Map map, String str19, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i10, str3, str4, str5, str6, str7, (i11 & 256) != 0 ? null : str8, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i11 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i11 & 4096) != 0 ? null : str12, (i11 & 8192) != 0 ? null : num, (i11 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : lastMessage, (32768 & i11) != 0 ? null : bool, (65536 & i11) != 0 ? null : bool2, (131072 & i11) != 0 ? null : str13, (262144 & i11) != 0 ? null : num2, (524288 & i11) != 0 ? null : num3, (1048576 & i11) != 0 ? null : num4, (2097152 & i11) != 0 ? null : num5, (4194304 & i11) != 0 ? null : d10, (8388608 & i11) != 0 ? null : str14, (16777216 & i11) != 0 ? null : str15, (33554432 & i11) != 0 ? null : str16, (67108864 & i11) != 0 ? null : l10, (134217728 & i11) != 0 ? null : l11, (268435456 & i11) != 0 ? null : num6, (536870912 & i11) != 0 ? null : str17, (1073741824 & i11) != 0 ? null : str18, (i11 & Integer.MIN_VALUE) != 0 ? MapsKt.emptyMap() : map, (i12 & 1) != 0 ? "" : str19);
    }
}
