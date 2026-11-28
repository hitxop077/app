package com.paytm.android.chat.data.db.room.entry;

import Jq.nWf.npHpAFFKC;
import com.paytm.android.chat.bean.UserMetaData;
import com.paytm.android.chat.contact.XbU7b;
import com.paytm.android.chat.data.models.sync.base.CPCSyncState;
import com.paytm.android.chat.data.models.sync.base.MPCSyncInfo;
import com.paytm.android.chat.data.models.sync.user.MPCUserSyncStatus;
import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import easypay.manager.Constants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.ChatUserType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import p497q7.SFMiYa;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class DBUserEntry {
    public final Boolean aNB31q;
    public final String aXYSYCVY;
    public final String bsO5Vo;
    public final byte[] c1pvtY;
    public final Boolean ceTXybVl;
    public final ChatContact d3penA;
    public final MPCSyncInfo dUI84;
    public final String eImdmIyv;
    public final String eLbhX59K;
    public final String eTQUrp;
    public final ChatPaymentMetadata egsKh;
    public final String eszJ2B0a;
    public final Long f4bPf;
    public XbU7b fIz14cTt;
    public final VerifiedNameModel fk0tr;
    public final String gA0EO;
    public final boolean ivfTYNl;
    public final String jAM6dcNA;
    public final String jdF33N;
    public final String mK94T;
    public final String mTWLV;
    public final String myMyVU;
    public final boolean n84TFkA9;
    public final String nyeBEo;
    public final MPCUserSyncStatus oZ7qYn;
    public final CPCSyncState osx7Pl0E;
    public final boolean oyaOvpOs;
    public final String q1ORKN;
    public final boolean qLLw0g;
    public final Boolean rJCQt16;
    public final String rjljd6i;
    public final String rtsRj;
    public final boolean sMxPLer;
    public Integer sVizei;
    public final String sgXstV;
    public final String uTIfLNK0;
    public final String uYRSwDm;
    public final UserMetaData wtGiK9b;
    public final String ydGaB1bU;
    public final String yxejkub;
    public final PrimaryBankNameModel z3luKc;
    public final long zDWsfFRp;
    public final String zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/paytm/android/chat/data/db/room/entry/DBUserEntry$ChatContact;", "", "id", "", "name", "phoneNumber", "profileImageUri", "featureJson", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getPhoneNumber", "getProfileImageUri", "getFeatureJson", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ChatContact {
        public static final int $stable = 0;
        private final String featureJson;
        private final String id;
        private final String name;
        private final String phoneNumber;
        private final String profileImageUri;

        public ChatContact(String str, String str2, String str3, String str4, String str5) {
            this.id = str;
            this.name = str2;
            this.phoneNumber = str3;
            this.profileImageUri = str4;
            this.featureJson = str5;
        }

        public static /* synthetic */ ChatContact copy$default(ChatContact chatContact, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = chatContact.id;
            }
            if ((i10 & 2) != 0) {
                str2 = chatContact.name;
            }
            if ((i10 & 4) != 0) {
                str3 = chatContact.phoneNumber;
            }
            if ((i10 & 8) != 0) {
                str4 = chatContact.profileImageUri;
            }
            if ((i10 & 16) != 0) {
                str5 = chatContact.featureJson;
            }
            String str6 = str5;
            String str7 = str3;
            return chatContact.copy(str, str2, str7, str4, str6);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getProfileImageUri() {
            return this.profileImageUri;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getFeatureJson() {
            return this.featureJson;
        }

        public final ChatContact copy(String id2, String name, String phoneNumber, String profileImageUri, String featureJson) {
            return new ChatContact(id2, name, phoneNumber, profileImageUri, featureJson);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatContact)) {
                return false;
            }
            ChatContact chatContact = (ChatContact) other;
            return Intrinsics.areEqual(this.id, chatContact.id) && Intrinsics.areEqual(this.name, chatContact.name) && Intrinsics.areEqual(this.phoneNumber, chatContact.phoneNumber) && Intrinsics.areEqual(this.profileImageUri, chatContact.profileImageUri) && Intrinsics.areEqual(this.featureJson, chatContact.featureJson);
        }

        public final String getFeatureJson() {
            return this.featureJson;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getPhoneNumber() {
            return this.phoneNumber;
        }

        public final String getProfileImageUri() {
            return this.profileImageUri;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.name;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.phoneNumber;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.profileImageUri;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.featureJson;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "ChatContact(id=" + this.id + ", name=" + this.name + ", phoneNumber=" + this.phoneNumber + ", profileImageUri=" + this.profileImageUri + ", featureJson=" + this.featureJson + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b;\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010$J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¶\u0001\u0010B\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010CJ\u0013\u0010D\u001a\u00020\u000b2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010F\u001a\u00020GHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b\n\u0010$\"\u0004\b%\u0010&R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\u0017R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017¨\u0006I"}, d2 = {"Lcom/paytm/android/chat/data/db/room/entry/DBUserEntry$ChatPaymentMetadata;", "", "name", "", Constants.EVENTS_BANK_NAME, HicDZW.KEY_ACC_REF_ID, "mobileNo", "mid", HicDZW.KEY_TXN_CATEGORY, "vpa", "isVerifiedMerchant", "", "bankLogoUrl", "ifsc", "displayName", "displayPicture", "displayColorHex", "maskedAccNo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getBankName", "setBankName", "getAccRefId", "setAccRefId", "getMobileNo", "setMobileNo", "getMid", "setMid", "getTxnCategory", "setTxnCategory", "getVpa", "setVpa", "()Ljava/lang/Boolean;", "setVerifiedMerchant", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getBankLogoUrl", "setBankLogoUrl", "getIfsc", "setIfsc", "getDisplayName", "setDisplayName", "getDisplayPicture", "setDisplayPicture", "getDisplayColorHex", "setDisplayColorHex", "getMaskedAccNo", "setMaskedAccNo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/paytm/android/chat/data/db/room/entry/DBUserEntry$ChatPaymentMetadata;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ChatPaymentMetadata {
        public static final int $stable = 8;
        private String accRefId;
        private String bankLogoUrl;
        private String bankName;
        private String displayColorHex;
        private String displayName;
        private String displayPicture;
        private String ifsc;
        private Boolean isVerifiedMerchant;
        private String maskedAccNo;
        private String mid;
        private String mobileNo;
        private String name;
        private String txnCategory;
        private String vpa;

        public ChatPaymentMetadata() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getIfsc() {
            return this.ifsc;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getDisplayPicture() {
            return this.displayPicture;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getDisplayColorHex() {
            return this.displayColorHex;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getMaskedAccNo() {
            return this.maskedAccNo;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBankName() {
            return this.bankName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAccRefId() {
            return this.accRefId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMobileNo() {
            return this.mobileNo;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getMid() {
            return this.mid;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getTxnCategory() {
            return this.txnCategory;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getVpa() {
            return this.vpa;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Boolean getIsVerifiedMerchant() {
            return this.isVerifiedMerchant;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getBankLogoUrl() {
            return this.bankLogoUrl;
        }

        public final ChatPaymentMetadata copy(String name, String bankName, String accRefId, String mobileNo, String mid, String txnCategory, String vpa, Boolean isVerifiedMerchant, String bankLogoUrl, String ifsc, String displayName, String displayPicture, String displayColorHex, String maskedAccNo) {
            return new ChatPaymentMetadata(name, bankName, accRefId, mobileNo, mid, txnCategory, vpa, isVerifiedMerchant, bankLogoUrl, ifsc, displayName, displayPicture, displayColorHex, maskedAccNo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatPaymentMetadata)) {
                return false;
            }
            ChatPaymentMetadata chatPaymentMetadata = (ChatPaymentMetadata) other;
            return Intrinsics.areEqual(this.name, chatPaymentMetadata.name) && Intrinsics.areEqual(this.bankName, chatPaymentMetadata.bankName) && Intrinsics.areEqual(this.accRefId, chatPaymentMetadata.accRefId) && Intrinsics.areEqual(this.mobileNo, chatPaymentMetadata.mobileNo) && Intrinsics.areEqual(this.mid, chatPaymentMetadata.mid) && Intrinsics.areEqual(this.txnCategory, chatPaymentMetadata.txnCategory) && Intrinsics.areEqual(this.vpa, chatPaymentMetadata.vpa) && Intrinsics.areEqual(this.isVerifiedMerchant, chatPaymentMetadata.isVerifiedMerchant) && Intrinsics.areEqual(this.bankLogoUrl, chatPaymentMetadata.bankLogoUrl) && Intrinsics.areEqual(this.ifsc, chatPaymentMetadata.ifsc) && Intrinsics.areEqual(this.displayName, chatPaymentMetadata.displayName) && Intrinsics.areEqual(this.displayPicture, chatPaymentMetadata.displayPicture) && Intrinsics.areEqual(this.displayColorHex, chatPaymentMetadata.displayColorHex) && Intrinsics.areEqual(this.maskedAccNo, chatPaymentMetadata.maskedAccNo);
        }

        public final String getAccRefId() {
            return this.accRefId;
        }

        public final String getBankLogoUrl() {
            return this.bankLogoUrl;
        }

        public final String getBankName() {
            return this.bankName;
        }

        public final String getDisplayColorHex() {
            return this.displayColorHex;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getDisplayPicture() {
            return this.displayPicture;
        }

        public final String getIfsc() {
            return this.ifsc;
        }

        public final String getMaskedAccNo() {
            return this.maskedAccNo;
        }

        public final String getMid() {
            return this.mid;
        }

        public final String getMobileNo() {
            return this.mobileNo;
        }

        public final String getName() {
            return this.name;
        }

        public final String getTxnCategory() {
            return this.txnCategory;
        }

        public final String getVpa() {
            return this.vpa;
        }

        public int hashCode() {
            String str = this.name;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.bankName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.accRefId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.mobileNo;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.mid;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.txnCategory;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.vpa;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            Boolean bool = this.isVerifiedMerchant;
            int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
            String str8 = this.bankLogoUrl;
            int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.ifsc;
            int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.displayName;
            int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.displayPicture;
            int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.displayColorHex;
            int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.maskedAccNo;
            return iHashCode13 + (str13 != null ? str13.hashCode() : 0);
        }

        public final Boolean isVerifiedMerchant() {
            return this.isVerifiedMerchant;
        }

        public final void setAccRefId(String str) {
            this.accRefId = str;
        }

        public final void setBankLogoUrl(String str) {
            this.bankLogoUrl = str;
        }

        public final void setBankName(String str) {
            this.bankName = str;
        }

        public final void setDisplayColorHex(String str) {
            this.displayColorHex = str;
        }

        public final void setDisplayName(String str) {
            this.displayName = str;
        }

        public final void setDisplayPicture(String str) {
            this.displayPicture = str;
        }

        public final void setIfsc(String str) {
            this.ifsc = str;
        }

        public final void setMaskedAccNo(String str) {
            this.maskedAccNo = str;
        }

        public final void setMid(String str) {
            this.mid = str;
        }

        public final void setMobileNo(String str) {
            this.mobileNo = str;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setTxnCategory(String str) {
            this.txnCategory = str;
        }

        public final void setVerifiedMerchant(Boolean bool) {
            this.isVerifiedMerchant = bool;
        }

        public final void setVpa(String str) {
            this.vpa = str;
        }

        public String toString() {
            return "ChatPaymentMetadata(name=" + this.name + ", bankName=" + this.bankName + ", accRefId=" + this.accRefId + ", mobileNo=" + this.mobileNo + ", mid=" + this.mid + ", txnCategory=" + this.txnCategory + ", vpa=" + this.vpa + ", isVerifiedMerchant=" + this.isVerifiedMerchant + ", bankLogoUrl=" + this.bankLogoUrl + ", ifsc=" + this.ifsc + ", displayName=" + this.displayName + ", displayPicture=" + this.displayPicture + ", displayColorHex=" + this.displayColorHex + ", maskedAccNo=" + this.maskedAccNo + ")";
        }

        public ChatPaymentMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13) {
            this.name = str;
            this.bankName = str2;
            this.accRefId = str3;
            this.mobileNo = str4;
            this.mid = str5;
            this.txnCategory = str6;
            this.vpa = str7;
            this.isVerifiedMerchant = bool;
            this.bankLogoUrl = str8;
            this.ifsc = str9;
            this.displayName = str10;
            this.displayPicture = str11;
            this.displayColorHex = str12;
            this.maskedAccNo = str13;
        }

        public /* synthetic */ ChatPaymentMetadata(String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, String str9, String str10, String str11, String str12, String str13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : str7, (i10 & 128) != 0 ? null : bool, (i10 & 256) != 0 ? null : str8, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str9, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : str10, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str11, (i10 & 4096) != 0 ? null : str12, (i10 & 8192) != 0 ? null : str13);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/android/chat/data/db/room/entry/DBUserEntry$PrimaryBankNameModel;", "", "primaryBankName", "", "<init>", "(Ljava/lang/String;)V", "getPrimaryBankName", "()Ljava/lang/String;", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PrimaryBankNameModel {
        public static final int $stable = 0;
        private final String primaryBankName;

        public PrimaryBankNameModel(String str) {
            this.primaryBankName = str;
        }

        public final String getPrimaryBankName() {
            return this.primaryBankName;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/paytm/android/chat/data/db/room/entry/DBUserEntry$VerifiedNameModel;", "", "verifiedName", "", "verifiedNameTimeStamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getVerifiedName", "()Ljava/lang/String;", "getVerifiedNameTimeStamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/paytm/android/chat/data/db/room/entry/DBUserEntry$VerifiedNameModel;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "imsdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VerifiedNameModel {
        public static final int $stable = 0;
        private final String verifiedName;
        private final Long verifiedNameTimeStamp;

        public VerifiedNameModel(String str, Long l10) {
            this.verifiedName = str;
            this.verifiedNameTimeStamp = l10;
        }

        public static /* synthetic */ VerifiedNameModel copy$default(VerifiedNameModel verifiedNameModel, String str, Long l10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = verifiedNameModel.verifiedName;
            }
            if ((i10 & 2) != 0) {
                l10 = verifiedNameModel.verifiedNameTimeStamp;
            }
            return verifiedNameModel.copy(str, l10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVerifiedName() {
            return this.verifiedName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getVerifiedNameTimeStamp() {
            return this.verifiedNameTimeStamp;
        }

        public final VerifiedNameModel copy(String verifiedName, Long verifiedNameTimeStamp) {
            return new VerifiedNameModel(verifiedName, verifiedNameTimeStamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VerifiedNameModel)) {
                return false;
            }
            VerifiedNameModel verifiedNameModel = (VerifiedNameModel) other;
            return Intrinsics.areEqual(this.verifiedName, verifiedNameModel.verifiedName) && Intrinsics.areEqual(this.verifiedNameTimeStamp, verifiedNameModel.verifiedNameTimeStamp);
        }

        public final String getVerifiedName() {
            return this.verifiedName;
        }

        public final Long getVerifiedNameTimeStamp() {
            return this.verifiedNameTimeStamp;
        }

        public int hashCode() {
            String str = this.verifiedName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l10 = this.verifiedNameTimeStamp;
            return iHashCode + (l10 != null ? l10.hashCode() : 0);
        }

        public String toString() {
            return "VerifiedNameModel(verifiedName=" + this.verifiedName + ", verifiedNameTimeStamp=" + this.verifiedNameTimeStamp + ")";
        }
    }

    public DBUserEntry(String uniqueIdentifier, String str, String str2, long j10, boolean z10, CPCSyncState syncState, MPCSyncInfo mPCSyncInfo, MPCUserSyncStatus syncStatus, String str3, String str4, boolean z11, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, boolean z12, boolean z13, String str12, boolean z14, byte[] bArr, String str13, String str14, String str15, String str16, UserMetaData userMetaData, String str17, String str18, VerifiedNameModel verifiedNameModel, PrimaryBankNameModel primaryBankNameModel, ChatPaymentMetadata chatPaymentMetadata, Boolean bool2, ChatContact chatContact, Long l10, String str19, String str20, String str21, Boolean bool3) {
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        Intrinsics.checkNotNullParameter(syncState, "syncState");
        Intrinsics.checkNotNullParameter(syncStatus, "syncStatus");
        this.eszJ2B0a = uniqueIdentifier;
        this.aXYSYCVY = str;
        this.eLbhX59K = str2;
        this.zDWsfFRp = j10;
        this.ivfTYNl = z10;
        this.osx7Pl0E = syncState;
        this.dUI84 = mPCSyncInfo;
        this.oZ7qYn = syncStatus;
        this.rjljd6i = str3;
        this.zPJpxWz = str4;
        this.qLLw0g = z11;
        this.q1ORKN = str5;
        this.uTIfLNK0 = str6;
        this.uYRSwDm = str7;
        this.yxejkub = str8;
        this.mTWLV = str9;
        this.rJCQt16 = bool;
        this.jAM6dcNA = str10;
        this.rtsRj = str11;
        this.oyaOvpOs = z12;
        this.n84TFkA9 = z13;
        this.bsO5Vo = str12;
        this.sMxPLer = z14;
        this.c1pvtY = bArr;
        this.eImdmIyv = str13;
        this.mK94T = str14;
        this.eTQUrp = str15;
        this.nyeBEo = str16;
        this.wtGiK9b = userMetaData;
        this.jdF33N = str17;
        this.gA0EO = str18;
        this.fk0tr = verifiedNameModel;
        this.z3luKc = primaryBankNameModel;
        this.egsKh = chatPaymentMetadata;
        this.ceTXybVl = bool2;
        this.d3penA = chatContact;
        this.f4bPf = l10;
        this.myMyVU = str19;
        this.sgXstV = str20;
        this.ydGaB1bU = str21;
        this.aNB31q = bool3;
    }

    public final Boolean aNB31q() {
        return this.rJCQt16;
    }

    public final String bsO5Vo() {
        return this.uYRSwDm;
    }

    public final String c1pvtY() {
        return this.gA0EO;
    }

    public final String ceTXybVl() {
        return this.rjljd6i;
    }

    public final String d3penA() {
        return this.eszJ2B0a;
    }

    public final ChatPaymentMetadata dUI84() {
        return this.egsKh;
    }

    public final String eImdmIyv() {
        return this.eTQUrp;
    }

    public final Integer eLbhX59K() {
        return this.sVizei;
    }

    public final PrimaryBankNameModel eTQUrp() {
        return this.z3luKc;
    }

    public final MPCUserSyncStatus egsKh() {
        return this.oZ7qYn;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DBUserEntry)) {
            return false;
        }
        DBUserEntry dBUserEntry = (DBUserEntry) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, dBUserEntry.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, dBUserEntry.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, dBUserEntry.eLbhX59K) && this.zDWsfFRp == dBUserEntry.zDWsfFRp && this.ivfTYNl == dBUserEntry.ivfTYNl && this.osx7Pl0E == dBUserEntry.osx7Pl0E && Intrinsics.areEqual(this.dUI84, dBUserEntry.dUI84) && Intrinsics.areEqual(this.oZ7qYn, dBUserEntry.oZ7qYn) && Intrinsics.areEqual(this.rjljd6i, dBUserEntry.rjljd6i) && Intrinsics.areEqual(this.zPJpxWz, dBUserEntry.zPJpxWz) && this.qLLw0g == dBUserEntry.qLLw0g && Intrinsics.areEqual(this.q1ORKN, dBUserEntry.q1ORKN) && Intrinsics.areEqual(this.uTIfLNK0, dBUserEntry.uTIfLNK0) && Intrinsics.areEqual(this.uYRSwDm, dBUserEntry.uYRSwDm) && Intrinsics.areEqual(this.yxejkub, dBUserEntry.yxejkub) && Intrinsics.areEqual(this.mTWLV, dBUserEntry.mTWLV) && Intrinsics.areEqual(this.rJCQt16, dBUserEntry.rJCQt16) && Intrinsics.areEqual(this.jAM6dcNA, dBUserEntry.jAM6dcNA) && Intrinsics.areEqual(this.rtsRj, dBUserEntry.rtsRj) && this.oyaOvpOs == dBUserEntry.oyaOvpOs && this.n84TFkA9 == dBUserEntry.n84TFkA9 && Intrinsics.areEqual(this.bsO5Vo, dBUserEntry.bsO5Vo) && this.sMxPLer == dBUserEntry.sMxPLer && Intrinsics.areEqual(this.c1pvtY, dBUserEntry.c1pvtY) && Intrinsics.areEqual(this.eImdmIyv, dBUserEntry.eImdmIyv) && Intrinsics.areEqual(this.mK94T, dBUserEntry.mK94T) && Intrinsics.areEqual(this.eTQUrp, dBUserEntry.eTQUrp) && Intrinsics.areEqual(this.nyeBEo, dBUserEntry.nyeBEo) && Intrinsics.areEqual(this.wtGiK9b, dBUserEntry.wtGiK9b) && Intrinsics.areEqual(this.jdF33N, dBUserEntry.jdF33N) && Intrinsics.areEqual(this.gA0EO, dBUserEntry.gA0EO) && Intrinsics.areEqual(this.fk0tr, dBUserEntry.fk0tr) && Intrinsics.areEqual(this.z3luKc, dBUserEntry.z3luKc) && Intrinsics.areEqual(this.egsKh, dBUserEntry.egsKh) && Intrinsics.areEqual(this.ceTXybVl, dBUserEntry.ceTXybVl) && Intrinsics.areEqual(this.d3penA, dBUserEntry.d3penA) && Intrinsics.areEqual(this.f4bPf, dBUserEntry.f4bPf) && Intrinsics.areEqual(this.myMyVU, dBUserEntry.myMyVU) && Intrinsics.areEqual(this.sgXstV, dBUserEntry.sgXstV) && Intrinsics.areEqual(this.ydGaB1bU, dBUserEntry.ydGaB1bU) && Intrinsics.areEqual(this.aNB31q, dBUserEntry.aNB31q);
    }

    public final DBUserEntry eszJ2B0a(String uniqueIdentifier, String str, String str2, long j10, boolean z10, CPCSyncState syncState, MPCSyncInfo mPCSyncInfo, MPCUserSyncStatus syncStatus, String str3, String str4, boolean z11, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, boolean z12, boolean z13, String str12, boolean z14, byte[] bArr, String str13, String str14, String str15, String str16, UserMetaData userMetaData, String str17, String str18, VerifiedNameModel verifiedNameModel, PrimaryBankNameModel primaryBankNameModel, ChatPaymentMetadata chatPaymentMetadata, Boolean bool2, ChatContact chatContact, Long l10, String str19, String str20, String str21, Boolean bool3) {
        Intrinsics.checkNotNullParameter(uniqueIdentifier, "uniqueIdentifier");
        Intrinsics.checkNotNullParameter(syncState, "syncState");
        Intrinsics.checkNotNullParameter(syncStatus, "syncStatus");
        return new DBUserEntry(uniqueIdentifier, str, str2, j10, z10, syncState, mPCSyncInfo, syncStatus, str3, str4, z11, str5, str6, str7, str8, str9, bool, str10, str11, z12, z13, str12, z14, bArr, str13, str14, str15, str16, userMetaData, str17, str18, verifiedNameModel, primaryBankNameModel, chatPaymentMetadata, bool2, chatContact, l10, str19, str20, str21, bool3);
    }

    public final UserMetaData f4bPf() {
        return this.wtGiK9b;
    }

    public final boolean fIz14cTt() {
        return this.n84TFkA9;
    }

    public final Boolean fk0tr() {
        return this.ceTXybVl;
    }

    public final Boolean gA0EO() {
        return this.aNB31q;
    }

    public final void gOqrBax(XbU7b xbU7b) {
        this.fIz14cTt = xbU7b;
    }

    public final boolean hOK23P5() {
        return this.qLLw0g;
    }

    public int hashCode() {
        int iHashCode = this.eszJ2B0a.hashCode() * 31;
        String str = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eLbhX59K;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Boolean.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode()) * 31;
        MPCSyncInfo mPCSyncInfo = this.dUI84;
        int iHashCode4 = (((iHashCode3 + (mPCSyncInfo == null ? 0 : mPCSyncInfo.hashCode())) * 31) + this.oZ7qYn.hashCode()) * 31;
        String str3 = this.rjljd6i;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.zPJpxWz;
        int iHashCode6 = (((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.qLLw0g)) * 31;
        String str5 = this.q1ORKN;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.uTIfLNK0;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.uYRSwDm;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.yxejkub;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.mTWLV;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.rJCQt16;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.jAM6dcNA;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.rtsRj;
        int iHashCode14 = (((((iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31) + Boolean.hashCode(this.oyaOvpOs)) * 31) + Boolean.hashCode(this.n84TFkA9)) * 31;
        String str12 = this.bsO5Vo;
        int iHashCode15 = (((iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31) + Boolean.hashCode(this.sMxPLer)) * 31;
        byte[] bArr = this.c1pvtY;
        int iHashCode16 = (iHashCode15 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str13 = this.eImdmIyv;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.mK94T;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.eTQUrp;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.nyeBEo;
        int iHashCode20 = (iHashCode19 + (str16 == null ? 0 : str16.hashCode())) * 31;
        UserMetaData userMetaData = this.wtGiK9b;
        int iHashCode21 = (iHashCode20 + (userMetaData == null ? 0 : userMetaData.hashCode())) * 31;
        String str17 = this.jdF33N;
        int iHashCode22 = (iHashCode21 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.gA0EO;
        int iHashCode23 = (iHashCode22 + (str18 == null ? 0 : str18.hashCode())) * 31;
        VerifiedNameModel verifiedNameModel = this.fk0tr;
        int iHashCode24 = (iHashCode23 + (verifiedNameModel == null ? 0 : verifiedNameModel.hashCode())) * 31;
        PrimaryBankNameModel primaryBankNameModel = this.z3luKc;
        int iHashCode25 = (iHashCode24 + (primaryBankNameModel == null ? 0 : primaryBankNameModel.hashCode())) * 31;
        ChatPaymentMetadata chatPaymentMetadata = this.egsKh;
        int iHashCode26 = (iHashCode25 + (chatPaymentMetadata == null ? 0 : chatPaymentMetadata.hashCode())) * 31;
        Boolean bool2 = this.ceTXybVl;
        int iHashCode27 = (iHashCode26 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ChatContact chatContact = this.d3penA;
        int iHashCode28 = (iHashCode27 + (chatContact == null ? 0 : chatContact.hashCode())) * 31;
        Long l10 = this.f4bPf;
        int iHashCode29 = (iHashCode28 + (l10 == null ? 0 : l10.hashCode())) * 31;
        String str19 = this.myMyVU;
        int iHashCode30 = (iHashCode29 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.sgXstV;
        int iHashCode31 = (iHashCode30 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.ydGaB1bU;
        int iHashCode32 = (iHashCode31 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Boolean bool3 = this.aNB31q;
        return iHashCode32 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String ivfTYNl() {
        return this.zPJpxWz;
    }

    public final MPCSyncInfo jAM6dcNA() {
        return this.dUI84;
    }

    public final String jdF33N() {
        return this.q1ORKN;
    }

    public final boolean m7KrVcu() {
        return this.ivfTYNl;
    }

    public final String mK94T() {
        return this.mK94T;
    }

    public final String mTWLV() {
        return this.eLbhX59K;
    }

    public final String myMyVU() {
        return this.sgXstV;
    }

    public final String n84TFkA9() {
        return this.uTIfLNK0;
    }

    public final byte[] nyeBEo() {
        return this.c1pvtY;
    }

    public final ChatUserType oZ7qYn() {
        for (ChatUserType chatUserType : ChatUserType.values()) {
            if (StringsKt.equals(chatUserType.toString(), this.rjljd6i, true)) {
                return chatUserType;
            }
        }
        return null;
    }

    public final String osx7Pl0E() {
        return this.myMyVU;
    }

    public final String oyaOvpOs() {
        return this.yxejkub;
    }

    public final Long q1ORKN() {
        return this.f4bPf;
    }

    public final String qLLw0g() {
        return this.nyeBEo;
    }

    public final String rJCQt16() {
        return this.mTWLV;
    }

    public final String rjljd6i() {
        return this.bsO5Vo;
    }

    public final boolean rrOpSI() {
        return this.sMxPLer;
    }

    public final String rtsRj() {
        return this.ydGaB1bU;
    }

    public final String sMxPLer() {
        return this.jdF33N;
    }

    public final boolean sVizei() {
        return this.oyaOvpOs;
    }

    public final long sgXstV() {
        return this.zDWsfFRp;
    }

    public final String uTIfLNK0() {
        return this.eImdmIyv;
    }

    public final String uYRSwDm() {
        return this.rtsRj;
    }

    public final String wtGiK9b() {
        return this.aXYSYCVY;
    }

    public final VerifiedNameModel ydGaB1bU() {
        return this.fk0tr;
    }

    public final void yiLiUsMh(Integer num) {
        this.sVizei = num;
    }

    public final String yxejkub() {
        return this.jAM6dcNA;
    }

    public final CPCSyncState z3luKc() {
        return this.osx7Pl0E;
    }

    public final XbU7b zDWsfFRp() {
        return this.fIz14cTt;
    }

    public final ChatContact zPJpxWz() {
        return this.d3penA;
    }

    public String toString() {
        return "DBUserEntry(uniqueIdentifier=" + this.eszJ2B0a + ", sendbirdUserId=" + this.aXYSYCVY + ", identifier=" + this.eLbhX59K + ", userPrimaryKey=" + this.zDWsfFRp + npHpAFFKC.wNhW + this.ivfTYNl + ", syncState=" + this.osx7Pl0E + ", lastSyncInfo=" + this.dUI84 + ", syncStatus=" + this.oZ7qYn + ", type=" + this.rjljd6i + ", avatarUrl=" + this.zPJpxWz + ", isUserFake=" + this.qLLw0g + ", sendbirdUserName=" + this.q1ORKN + ", mtDisplayName=" + this.uTIfLNK0 + ", mtDisplayPic=" + this.uYRSwDm + ", mtDisplayColorHex=" + this.yxejkub + ", lastSeenAt=" + this.mTWLV + ", isActive=" + this.rJCQt16 + ", friendName=" + this.jAM6dcNA + ", friendDiscoveryKey=" + this.rtsRj + ", isBlockingMe=" + this.oyaOvpOs + ", isBlockedByMe=" + this.n84TFkA9 + ", connectionStatus=" + this.bsO5Vo + ", isMuted=" + this.sMxPLer + ", rawMember=" + Arrays.toString(this.c1pvtY) + ", countryCode=" + this.eImdmIyv + ", phoneNumber=" + this.mK94T + ", phoneHash=" + this.eTQUrp + ", contactId=" + this.nyeBEo + ", userMetadata=" + this.wtGiK9b + ", paymentIdentifier=" + this.jdF33N + ", paymentIdentifierType=" + this.gA0EO + ", verifiedNameModel=" + this.fk0tr + ", primaryBankNameModel=" + this.z3luKc + ", chatPaymentMetadata=" + this.egsKh + ", shouldShowUnmaskedMobileNo=" + this.ceTXybVl + ", contact=" + this.d3penA + ", contactUpdatedAt=" + this.f4bPf + ", bankSubtitle=" + this.myMyVU + ", userPayStatus=" + this.sgXstV + ", masterPayStatus=" + this.ydGaB1bU + ", shouldPersistUnMaskedPhoneNo=" + this.aNB31q + ")";
    }

    public /* synthetic */ DBUserEntry(String str, String str2, String str3, long j10, boolean z10, CPCSyncState cPCSyncState, MPCSyncInfo mPCSyncInfo, MPCUserSyncStatus mPCUserSyncStatus, String str4, String str5, boolean z11, String str6, String str7, String str8, String str9, String str10, Boolean bool, String str11, String str12, boolean z12, boolean z13, String str13, boolean z14, byte[] bArr, String str14, String str15, String str16, String str17, UserMetaData userMetaData, String str18, String str19, VerifiedNameModel verifiedNameModel, PrimaryBankNameModel primaryBankNameModel, ChatPaymentMetadata chatPaymentMetadata, Boolean bool2, ChatContact chatContact, Long l10, String str20, String str21, String str22, Boolean bool3, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? 0L : j10, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? CPCSyncState.UNSYNCED : cPCSyncState, (i10 & 64) != 0 ? null : mPCSyncInfo, (i10 & 128) != 0 ? new MPCUserSyncStatus(null, null, null, null, null, null, null) : mPCUserSyncStatus, (i10 & 256) != 0 ? null : str4, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : str5, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z11, (i10 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0 ? null : str6, (i10 & 4096) != 0 ? null : str7, (i10 & 8192) != 0 ? null : str8, (i10 & SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE) != 0 ? null : str9, (32768 & i10) != 0 ? null : str10, (65536 & i10) != 0 ? null : bool, (131072 & i10) != 0 ? null : str11, (262144 & i10) != 0 ? null : str12, (524288 & i10) != 0 ? false : z12, (1048576 & i10) != 0 ? false : z13, (2097152 & i10) != 0 ? null : str13, (4194304 & i10) != 0 ? false : z14, (8388608 & i10) != 0 ? null : bArr, (16777216 & i10) != 0 ? null : str14, (33554432 & i10) != 0 ? null : str15, (67108864 & i10) != 0 ? null : str16, (134217728 & i10) != 0 ? null : str17, (268435456 & i10) != 0 ? null : userMetaData, (536870912 & i10) != 0 ? null : str18, (1073741824 & i10) != 0 ? null : str19, (i10 & Integer.MIN_VALUE) != 0 ? null : verifiedNameModel, (i11 & 1) != 0 ? null : primaryBankNameModel, (i11 & 2) != 0 ? null : chatPaymentMetadata, (i11 & 4) != 0 ? null : bool2, (i11 & 8) != 0 ? null : chatContact, (i11 & 16) != 0 ? null : l10, (i11 & 32) != 0 ? null : str20, (i11 & 64) != 0 ? null : str21, (i11 & 128) != 0 ? null : str22, (i11 & 256) != 0 ? null : bool3);
    }
}
