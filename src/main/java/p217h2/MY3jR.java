package p217h2;

import com.paytm.android.chat.data.models.users.payments.MobileNumberChatPayeeUser;
import com.paytm.network.utils.RedirectTrail;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.chat.ChatLaunchOption;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatPayeeUser;
import net.one97.paytm.common.entity.chat.moneytransfer.SubTitleDetails;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;
import net.one97.paytm.common.entity.wallet.chatintegration.MTSDKPostPaymentResponse;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements IJRDataModel {
    public static final int $stable = 8;
    private Integer activityStartFlag;
    private String channelUrl;
    private final com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 deepLinkType;
    private final String deeplinkUrl;
    private final String dlSource;
    private final com.paytm.android.chat.managers.channel.MY3jR.LNd998w fallbackNavigation;
    private final boolean hasLastMessage;
    private final Boolean isBackFromMT;
    private final Boolean isEnteredMobileNo;
    private final boolean isFromChatHome;
    private final boolean isFromContact;
    private final boolean isFromDeeplink;
    private final boolean isFromFCM;
    private final boolean isFromMT;
    private final boolean isFromNotification;
    private final boolean isFromSplit;
    private final boolean isPreTxnFromMT;
    private final boolean isVpaEntered;
    private final ChatLaunchOption launchOption;
    private final String messageIdToScroll;
    private final IJRDataModel paymentOption;
    private final String phoneName;
    private final String phoneNumber;
    private final String phoneProfilePic;
    private final ChatPayeeUser receiver;
    private final String refId;
    private final String sendBirdId;
    private final ChatPayeeUser sender;
    private final MPCChatSourceTracker source;
    private final String sourceMethod;
    private final ZQB7k splitData;
    private final SubTitleDetails subTitleDetails;
    private final MTSDKPostPaymentResponse txDetail;
    private final MobileNumberChatPayeeUser vpaFlowMobilePayeeUser;

    public MY3jR() {
        this(null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, null, false, -1, 3, null);
    }

    public static /* synthetic */ MY3jR copy$default(MY3jR mY3jR, String str, String str2, String str3, String str4, String str5, ChatLaunchOption chatLaunchOption, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, IJRDataModel iJRDataModel, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Integer num, Boolean bool, Boolean bool2, String str6, String str7, String str8, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, SubTitleDetails subTitleDetails, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, boolean z16, boolean z17, MPCChatSourceTracker mPCChatSourceTracker, String str9, String str10, boolean z18, ZQB7k zQB7k, boolean z19, int i10, int i11, Object obj) {
        boolean z20;
        ZQB7k zQB7k2;
        String str11 = (i10 & 1) != 0 ? mY3jR.channelUrl : str;
        String str12 = (i10 & 2) != 0 ? mY3jR.phoneNumber : str2;
        String str13 = (i10 & 4) != 0 ? mY3jR.phoneName : str3;
        String str14 = (i10 & 8) != 0 ? mY3jR.phoneProfilePic : str4;
        String str15 = (i10 & 16) != 0 ? mY3jR.deeplinkUrl : str5;
        ChatLaunchOption chatLaunchOption2 = (i10 & 32) != 0 ? mY3jR.launchOption : chatLaunchOption;
        ChatPayeeUser chatPayeeUser3 = (i10 & 64) != 0 ? mY3jR.sender : chatPayeeUser;
        ChatPayeeUser chatPayeeUser4 = (i10 & 128) != 0 ? mY3jR.receiver : chatPayeeUser2;
        MTSDKPostPaymentResponse mTSDKPostPaymentResponse2 = (i10 & 256) != 0 ? mY3jR.txDetail : mTSDKPostPaymentResponse;
        IJRDataModel iJRDataModel2 = (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? mY3jR.paymentOption : iJRDataModel;
        boolean z21 = (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? mY3jR.isFromDeeplink : z10;
        boolean z22 = (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? mY3jR.isFromFCM : z11;
        boolean z23 = (i10 & 4096) != 0 ? mY3jR.isFromNotification : z12;
        boolean z24 = (i10 & 8192) != 0 ? mY3jR.isFromContact : z13;
        String str16 = str11;
        boolean z25 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? mY3jR.isFromMT : z14;
        boolean z26 = (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? mY3jR.isPreTxnFromMT : z15;
        Integer num2 = (i10 & 65536) != 0 ? mY3jR.activityStartFlag : num;
        Boolean bool3 = (i10 & 131072) != 0 ? mY3jR.isBackFromMT : bool;
        Boolean bool4 = (i10 & 262144) != 0 ? mY3jR.isEnteredMobileNo : bool2;
        String str17 = (i10 & 524288) != 0 ? mY3jR.messageIdToScroll : str6;
        String str18 = (i10 & 1048576) != 0 ? mY3jR.refId : str7;
        String str19 = (i10 & 2097152) != 0 ? mY3jR.sendBirdId : str8;
        com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa9 = (i10 & 4194304) != 0 ? mY3jR.deepLinkType : rfq3aa8;
        com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w2 = (i10 & 8388608) != 0 ? mY3jR.fallbackNavigation : lNd998w;
        SubTitleDetails subTitleDetails2 = (i10 & 16777216) != 0 ? mY3jR.subTitleDetails : subTitleDetails;
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser2 = (i10 & 33554432) != 0 ? mY3jR.vpaFlowMobilePayeeUser : mobileNumberChatPayeeUser;
        boolean z27 = (i10 & 67108864) != 0 ? mY3jR.hasLastMessage : z16;
        boolean z28 = (i10 & 134217728) != 0 ? mY3jR.isFromChatHome : z17;
        MPCChatSourceTracker mPCChatSourceTracker2 = (i10 & 268435456) != 0 ? mY3jR.source : mPCChatSourceTracker;
        String str20 = (i10 & 536870912) != 0 ? mY3jR.dlSource : str9;
        String str21 = (i10 & 1073741824) != 0 ? mY3jR.sourceMethod : str10;
        boolean z29 = (i10 & Integer.MIN_VALUE) != 0 ? mY3jR.isFromSplit : z18;
        ZQB7k zQB7k3 = (i11 & 1) != 0 ? mY3jR.splitData : zQB7k;
        if ((i11 & 2) != 0) {
            zQB7k2 = zQB7k3;
            z20 = mY3jR.isVpaEntered;
        } else {
            z20 = z19;
            zQB7k2 = zQB7k3;
        }
        return mY3jR.copy(str16, str12, str13, str14, str15, chatLaunchOption2, chatPayeeUser3, chatPayeeUser4, mTSDKPostPaymentResponse2, iJRDataModel2, z21, z22, z23, z24, z25, z26, num2, bool3, bool4, str17, str18, str19, rfq3aa9, lNd998w2, subTitleDetails2, mobileNumberChatPayeeUser2, z27, z28, mPCChatSourceTracker2, str20, str21, z29, zQB7k2, z20);
    }

    public final String component1() {
        return this.channelUrl;
    }

    public final IJRDataModel component10() {
        return this.paymentOption;
    }

    public final boolean component11() {
        return this.isFromDeeplink;
    }

    public final boolean component12() {
        return this.isFromFCM;
    }

    public final boolean component13() {
        return this.isFromNotification;
    }

    public final boolean component14() {
        return this.isFromContact;
    }

    public final boolean component15() {
        return this.isFromMT;
    }

    public final boolean component16() {
        return this.isPreTxnFromMT;
    }

    public final Integer component17() {
        return this.activityStartFlag;
    }

    public final Boolean component18() {
        return this.isBackFromMT;
    }

    public final Boolean component19() {
        return this.isEnteredMobileNo;
    }

    public final String component2() {
        return this.phoneNumber;
    }

    public final String component20() {
        return this.messageIdToScroll;
    }

    public final String component21() {
        return this.refId;
    }

    public final String component22() {
        return this.sendBirdId;
    }

    public final com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 component23() {
        return this.deepLinkType;
    }

    public final com.paytm.android.chat.managers.channel.MY3jR.LNd998w component24() {
        return this.fallbackNavigation;
    }

    public final SubTitleDetails component25() {
        return this.subTitleDetails;
    }

    public final MobileNumberChatPayeeUser component26() {
        return this.vpaFlowMobilePayeeUser;
    }

    public final boolean component27() {
        return this.hasLastMessage;
    }

    public final boolean component28() {
        return this.isFromChatHome;
    }

    public final MPCChatSourceTracker component29() {
        return this.source;
    }

    public final String component3() {
        return this.phoneName;
    }

    public final String component30() {
        return this.dlSource;
    }

    public final String component31() {
        return this.sourceMethod;
    }

    public final boolean component32() {
        return this.isFromSplit;
    }

    public final ZQB7k component33() {
        return this.splitData;
    }

    public final boolean component34() {
        return this.isVpaEntered;
    }

    public final String component4() {
        return this.phoneProfilePic;
    }

    public final String component5() {
        return this.deeplinkUrl;
    }

    public final ChatLaunchOption component6() {
        return this.launchOption;
    }

    public final ChatPayeeUser component7() {
        return this.sender;
    }

    public final ChatPayeeUser component8() {
        return this.receiver;
    }

    public final MTSDKPostPaymentResponse component9() {
        return this.txDetail;
    }

    public final MY3jR copy(String str, String str2, String str3, String str4, String str5, ChatLaunchOption chatLaunchOption, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, IJRDataModel iJRDataModel, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Integer num, Boolean bool, Boolean bool2, String str6, String str7, String str8, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, SubTitleDetails subTitleDetails, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, boolean z16, boolean z17, MPCChatSourceTracker mPCChatSourceTracker, String str9, String sourceMethod, boolean z18, ZQB7k zQB7k, boolean z19) {
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        return new MY3jR(str, str2, str3, str4, str5, chatLaunchOption, chatPayeeUser, chatPayeeUser2, mTSDKPostPaymentResponse, iJRDataModel, z10, z11, z12, z13, z14, z15, num, bool, bool2, str6, str7, str8, rfq3aa8, lNd998w, subTitleDetails, mobileNumberChatPayeeUser, z16, z17, mPCChatSourceTracker, str9, sourceMethod, z18, zQB7k, z19);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.channelUrl, mY3jR.channelUrl) && Intrinsics.areEqual(this.phoneNumber, mY3jR.phoneNumber) && Intrinsics.areEqual(this.phoneName, mY3jR.phoneName) && Intrinsics.areEqual(this.phoneProfilePic, mY3jR.phoneProfilePic) && Intrinsics.areEqual(this.deeplinkUrl, mY3jR.deeplinkUrl) && Intrinsics.areEqual(this.launchOption, mY3jR.launchOption) && Intrinsics.areEqual(this.sender, mY3jR.sender) && Intrinsics.areEqual(this.receiver, mY3jR.receiver) && Intrinsics.areEqual(this.txDetail, mY3jR.txDetail) && Intrinsics.areEqual(this.paymentOption, mY3jR.paymentOption) && this.isFromDeeplink == mY3jR.isFromDeeplink && this.isFromFCM == mY3jR.isFromFCM && this.isFromNotification == mY3jR.isFromNotification && this.isFromContact == mY3jR.isFromContact && this.isFromMT == mY3jR.isFromMT && this.isPreTxnFromMT == mY3jR.isPreTxnFromMT && Intrinsics.areEqual(this.activityStartFlag, mY3jR.activityStartFlag) && Intrinsics.areEqual(this.isBackFromMT, mY3jR.isBackFromMT) && Intrinsics.areEqual(this.isEnteredMobileNo, mY3jR.isEnteredMobileNo) && Intrinsics.areEqual(this.messageIdToScroll, mY3jR.messageIdToScroll) && Intrinsics.areEqual(this.refId, mY3jR.refId) && Intrinsics.areEqual(this.sendBirdId, mY3jR.sendBirdId) && this.deepLinkType == mY3jR.deepLinkType && Intrinsics.areEqual(this.fallbackNavigation, mY3jR.fallbackNavigation) && Intrinsics.areEqual(this.subTitleDetails, mY3jR.subTitleDetails) && Intrinsics.areEqual(this.vpaFlowMobilePayeeUser, mY3jR.vpaFlowMobilePayeeUser) && this.hasLastMessage == mY3jR.hasLastMessage && this.isFromChatHome == mY3jR.isFromChatHome && Intrinsics.areEqual(this.source, mY3jR.source) && Intrinsics.areEqual(this.dlSource, mY3jR.dlSource) && Intrinsics.areEqual(this.sourceMethod, mY3jR.sourceMethod) && this.isFromSplit == mY3jR.isFromSplit && Intrinsics.areEqual(this.splitData, mY3jR.splitData) && this.isVpaEntered == mY3jR.isVpaEntered;
    }

    public final Integer getActivityStartFlag() {
        return this.activityStartFlag;
    }

    public final String getChannelUrl() {
        return this.channelUrl;
    }

    public final com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 getDeepLinkType() {
        return this.deepLinkType;
    }

    public final String getDeeplinkUrl() {
        return this.deeplinkUrl;
    }

    public final String getDlSource() {
        return this.dlSource;
    }

    public final com.paytm.android.chat.managers.channel.MY3jR.LNd998w getFallbackNavigation() {
        return this.fallbackNavigation;
    }

    public final boolean getHasLastMessage() {
        return this.hasLastMessage;
    }

    public final ChatLaunchOption getLaunchOption() {
        return this.launchOption;
    }

    public final String getMessageIdToScroll() {
        return this.messageIdToScroll;
    }

    public final IJRDataModel getPaymentOption() {
        return this.paymentOption;
    }

    public final String getPhoneName() {
        return this.phoneName;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public final String getPhoneProfilePic() {
        return this.phoneProfilePic;
    }

    public final ChatPayeeUser getReceiver() {
        return this.receiver;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getSendBirdId() {
        return this.sendBirdId;
    }

    public final ChatPayeeUser getSender() {
        return this.sender;
    }

    public final MPCChatSourceTracker getSource() {
        return this.source;
    }

    public final String getSourceMethod() {
        return this.sourceMethod;
    }

    public final ZQB7k getSplitData() {
        return this.splitData;
    }

    public final SubTitleDetails getSubTitleDetails() {
        return this.subTitleDetails;
    }

    public final MTSDKPostPaymentResponse getTxDetail() {
        return this.txDetail;
    }

    public final MobileNumberChatPayeeUser getVpaFlowMobilePayeeUser() {
        return this.vpaFlowMobilePayeeUser;
    }

    public int hashCode() {
        String str = this.channelUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.phoneNumber;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.phoneName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.phoneProfilePic;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.deeplinkUrl;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        ChatLaunchOption chatLaunchOption = this.launchOption;
        int iHashCode6 = (iHashCode5 + (chatLaunchOption == null ? 0 : chatLaunchOption.hashCode())) * 31;
        ChatPayeeUser chatPayeeUser = this.sender;
        int iHashCode7 = (iHashCode6 + (chatPayeeUser == null ? 0 : chatPayeeUser.hashCode())) * 31;
        ChatPayeeUser chatPayeeUser2 = this.receiver;
        int iHashCode8 = (iHashCode7 + (chatPayeeUser2 == null ? 0 : chatPayeeUser2.hashCode())) * 31;
        MTSDKPostPaymentResponse mTSDKPostPaymentResponse = this.txDetail;
        int iHashCode9 = (iHashCode8 + (mTSDKPostPaymentResponse == null ? 0 : mTSDKPostPaymentResponse.hashCode())) * 31;
        IJRDataModel iJRDataModel = this.paymentOption;
        int iHashCode10 = (((((((((((((iHashCode9 + (iJRDataModel == null ? 0 : iJRDataModel.hashCode())) * 31) + Boolean.hashCode(this.isFromDeeplink)) * 31) + Boolean.hashCode(this.isFromFCM)) * 31) + Boolean.hashCode(this.isFromNotification)) * 31) + Boolean.hashCode(this.isFromContact)) * 31) + Boolean.hashCode(this.isFromMT)) * 31) + Boolean.hashCode(this.isPreTxnFromMT)) * 31;
        Integer num = this.activityStartFlag;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isBackFromMT;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isEnteredMobileNo;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str6 = this.messageIdToScroll;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.refId;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sendBirdId;
        int iHashCode16 = (iHashCode15 + (str8 == null ? 0 : str8.hashCode())) * 31;
        com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8 = this.deepLinkType;
        int iHashCode17 = (iHashCode16 + (rfq3aa8 == null ? 0 : rfq3aa8.hashCode())) * 31;
        com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w = this.fallbackNavigation;
        int iHashCode18 = (iHashCode17 + (lNd998w == null ? 0 : lNd998w.hashCode())) * 31;
        SubTitleDetails subTitleDetails = this.subTitleDetails;
        int iHashCode19 = (iHashCode18 + (subTitleDetails == null ? 0 : subTitleDetails.hashCode())) * 31;
        MobileNumberChatPayeeUser mobileNumberChatPayeeUser = this.vpaFlowMobilePayeeUser;
        int iHashCode20 = (((((iHashCode19 + (mobileNumberChatPayeeUser == null ? 0 : mobileNumberChatPayeeUser.hashCode())) * 31) + Boolean.hashCode(this.hasLastMessage)) * 31) + Boolean.hashCode(this.isFromChatHome)) * 31;
        MPCChatSourceTracker mPCChatSourceTracker = this.source;
        int iHashCode21 = (iHashCode20 + (mPCChatSourceTracker == null ? 0 : mPCChatSourceTracker.hashCode())) * 31;
        String str9 = this.dlSource;
        int iHashCode22 = (((((iHashCode21 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.sourceMethod.hashCode()) * 31) + Boolean.hashCode(this.isFromSplit)) * 31;
        ZQB7k zQB7k = this.splitData;
        return ((iHashCode22 + (zQB7k != null ? zQB7k.hashCode() : 0)) * 31) + Boolean.hashCode(this.isVpaEntered);
    }

    public final Boolean isBackFromMT() {
        return this.isBackFromMT;
    }

    public final Boolean isEnteredMobileNo() {
        return this.isEnteredMobileNo;
    }

    public final boolean isFromChatHome() {
        return this.isFromChatHome;
    }

    public final boolean isFromContact() {
        return this.isFromContact;
    }

    public final boolean isFromDeeplink() {
        return this.isFromDeeplink;
    }

    public final boolean isFromFCM() {
        return this.isFromFCM;
    }

    public final boolean isFromMT() {
        return this.isFromMT;
    }

    public final boolean isFromNotification() {
        return this.isFromNotification;
    }

    public final boolean isFromSplit() {
        return this.isFromSplit;
    }

    public final boolean isPreTxnFromMT() {
        return this.isPreTxnFromMT;
    }

    public final boolean isVpaEntered() {
        return this.isVpaEntered;
    }

    public final void setActivityStartFlag(Integer num) {
        this.activityStartFlag = num;
    }

    public final void setChannelUrl(String str) {
        this.channelUrl = str;
    }

    public String toString() {
        return "APCChatActivityLaunchParams(channelUrl=" + this.channelUrl + ", phoneNumber=" + this.phoneNumber + ", phoneName=" + this.phoneName + ", phoneProfilePic=" + this.phoneProfilePic + ", deeplinkUrl=" + this.deeplinkUrl + ", launchOption=" + this.launchOption + ", sender=" + this.sender + ", receiver=" + this.receiver + ", txDetail=" + this.txDetail + ", paymentOption=" + this.paymentOption + ", isFromDeeplink=" + this.isFromDeeplink + ", isFromFCM=" + this.isFromFCM + ", isFromNotification=" + this.isFromNotification + ", isFromContact=" + this.isFromContact + ", isFromMT=" + this.isFromMT + ", isPreTxnFromMT=" + this.isPreTxnFromMT + ", activityStartFlag=" + this.activityStartFlag + ", isBackFromMT=" + this.isBackFromMT + ", isEnteredMobileNo=" + this.isEnteredMobileNo + ", messageIdToScroll=" + this.messageIdToScroll + ", refId=" + this.refId + ", sendBirdId=" + this.sendBirdId + ", deepLinkType=" + this.deepLinkType + ", fallbackNavigation=" + this.fallbackNavigation + ", subTitleDetails=" + this.subTitleDetails + ", vpaFlowMobilePayeeUser=" + this.vpaFlowMobilePayeeUser + ", hasLastMessage=" + this.hasLastMessage + ", isFromChatHome=" + this.isFromChatHome + ", source=" + this.source + ", dlSource=" + this.dlSource + ", sourceMethod=" + this.sourceMethod + ", isFromSplit=" + this.isFromSplit + ", splitData=" + this.splitData + ", isVpaEntered=" + this.isVpaEntered + ")";
    }

    public MY3jR(String str, String str2, String str3, String str4, String str5, ChatLaunchOption chatLaunchOption, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, IJRDataModel iJRDataModel, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Integer num, Boolean bool, Boolean bool2, String str6, String str7, String str8, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, SubTitleDetails subTitleDetails, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, boolean z16, boolean z17, MPCChatSourceTracker mPCChatSourceTracker, String str9, String sourceMethod, boolean z18, ZQB7k zQB7k, boolean z19) {
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        this.channelUrl = str;
        this.phoneNumber = str2;
        this.phoneName = str3;
        this.phoneProfilePic = str4;
        this.deeplinkUrl = str5;
        this.launchOption = chatLaunchOption;
        this.sender = chatPayeeUser;
        this.receiver = chatPayeeUser2;
        this.txDetail = mTSDKPostPaymentResponse;
        this.paymentOption = iJRDataModel;
        this.isFromDeeplink = z10;
        this.isFromFCM = z11;
        this.isFromNotification = z12;
        this.isFromContact = z13;
        this.isFromMT = z14;
        this.isPreTxnFromMT = z15;
        this.activityStartFlag = num;
        this.isBackFromMT = bool;
        this.isEnteredMobileNo = bool2;
        this.messageIdToScroll = str6;
        this.refId = str7;
        this.sendBirdId = str8;
        this.deepLinkType = rfq3aa8;
        this.fallbackNavigation = lNd998w;
        this.subTitleDetails = subTitleDetails;
        this.vpaFlowMobilePayeeUser = mobileNumberChatPayeeUser;
        this.hasLastMessage = z16;
        this.isFromChatHome = z17;
        this.source = mPCChatSourceTracker;
        this.dlSource = str9;
        this.sourceMethod = sourceMethod;
        this.isFromSplit = z18;
        this.splitData = zQB7k;
        this.isVpaEntered = z19;
    }

    public /* synthetic */ MY3jR(String str, String str2, String str3, String str4, String str5, ChatLaunchOption chatLaunchOption, ChatPayeeUser chatPayeeUser, ChatPayeeUser chatPayeeUser2, MTSDKPostPaymentResponse mTSDKPostPaymentResponse, IJRDataModel iJRDataModel, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, Integer num, Boolean bool, Boolean bool2, String str6, String str7, String str8, com.paytm.android.chat.managers.channel.MY3jR.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.channel.MY3jR.LNd998w lNd998w, SubTitleDetails subTitleDetails, MobileNumberChatPayeeUser mobileNumberChatPayeeUser, boolean z16, boolean z17, MPCChatSourceTracker mPCChatSourceTracker, String str9, String str10, boolean z18, ZQB7k zQB7k, boolean z19, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : chatLaunchOption, (i10 & 64) != 0 ? null : chatPayeeUser, (i10 & 128) != 0 ? null : chatPayeeUser2, (i10 & 256) != 0 ? null : mTSDKPostPaymentResponse, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : iJRDataModel, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? false : z11, (i10 & 4096) != 0 ? false : z12, (i10 & 8192) != 0 ? false : z13, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? false : z14, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_SET_PASSCODE) != 0 ? false : z15, (i10 & 65536) != 0 ? null : num, (i10 & 131072) != 0 ? null : bool, (i10 & 262144) != 0 ? null : bool2, (i10 & 524288) != 0 ? null : str6, (i10 & 1048576) != 0 ? null : str7, (i10 & 2097152) != 0 ? null : str8, (i10 & 4194304) != 0 ? null : rfq3aa8, (i10 & 8388608) != 0 ? null : lNd998w, (i10 & 16777216) != 0 ? null : subTitleDetails, (i10 & 33554432) != 0 ? null : mobileNumberChatPayeeUser, (i10 & 67108864) != 0 ? false : z16, (i10 & 134217728) != 0 ? false : z17, (i10 & 268435456) != 0 ? null : mPCChatSourceTracker, (i10 & 536870912) != 0 ? null : str9, (i10 & 1073741824) != 0 ? "interface" : str10, (i10 & Integer.MIN_VALUE) != 0 ? false : z18, (i11 & 1) != 0 ? null : zQB7k, (i11 & 2) != 0 ? false : z19);
    }
}
