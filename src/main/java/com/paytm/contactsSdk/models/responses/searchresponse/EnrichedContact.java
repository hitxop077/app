package com.paytm.contactsSdk.models.responses.searchresponse;

import com.paytm.network.utils.RedirectTrail;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0011J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010$\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0019J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0017\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0019J\u009e\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b \u0010\u0019R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b!\u0010\u0019¨\u00065"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/searchresponse/EnrichedContact;", "", "contactId", "", "contactRefId", "name", "nickName", "status", "contactType", "contactInfo", "Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchContactInfo;", "profiles", "", "creationTime", "", "updateDate", "timestamp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchContactInfo;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "getContactId", "()Ljava/lang/String;", "getContactInfo", "()Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchContactInfo;", "getContactRefId", "getContactType", "getCreationTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getName", "getNickName", "getProfiles", "()Ljava/util/Map;", "getStatus", "getTimestamp", "getUpdateDate", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchContactInfo;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/paytm/contactsSdk/models/responses/searchresponse/EnrichedContact;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class EnrichedContact {
    private final String contactId;
    private final SearchContactInfo contactInfo;
    private final String contactRefId;
    private final String contactType;
    private final Long creationTime;
    private final String name;
    private final String nickName;
    private final Map<String, Object> profiles;
    private final String status;
    private final Long timestamp;
    private final Long updateDate;

    public EnrichedContact() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EnrichedContact copy$default(EnrichedContact enrichedContact, String str, String str2, String str3, String str4, String str5, String str6, SearchContactInfo searchContactInfo, Map map, Long l10, Long l11, Long l12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = enrichedContact.contactId;
        }
        if ((i10 & 2) != 0) {
            str2 = enrichedContact.contactRefId;
        }
        if ((i10 & 4) != 0) {
            str3 = enrichedContact.name;
        }
        if ((i10 & 8) != 0) {
            str4 = enrichedContact.nickName;
        }
        if ((i10 & 16) != 0) {
            str5 = enrichedContact.status;
        }
        if ((i10 & 32) != 0) {
            str6 = enrichedContact.contactType;
        }
        if ((i10 & 64) != 0) {
            searchContactInfo = enrichedContact.contactInfo;
        }
        if ((i10 & 128) != 0) {
            map = enrichedContact.profiles;
        }
        if ((i10 & 256) != 0) {
            l10 = enrichedContact.creationTime;
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            l11 = enrichedContact.updateDate;
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            l12 = enrichedContact.timestamp;
        }
        Long l13 = l11;
        Long l14 = l12;
        Map map2 = map;
        Long l15 = l10;
        String str7 = str6;
        SearchContactInfo searchContactInfo2 = searchContactInfo;
        String str8 = str5;
        String str9 = str3;
        return enrichedContact.copy(str, str2, str9, str4, str8, str7, searchContactInfo2, map2, l15, l13, l14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactId() {
        return this.contactId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getUpdateDate() {
        return this.updateDate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContactRefId() {
        return this.contactRefId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SearchContactInfo getContactInfo() {
        return this.contactInfo;
    }

    public final Map<String, Object> component8() {
        return this.profiles;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Long getCreationTime() {
        return this.creationTime;
    }

    public final EnrichedContact copy(String contactId, String contactRefId, String name, String nickName, String status, String contactType, SearchContactInfo contactInfo, Map<String, ? extends Object> profiles, Long creationTime, Long updateDate, Long timestamp) {
        return new EnrichedContact(contactId, contactRefId, name, nickName, status, contactType, contactInfo, profiles, creationTime, updateDate, timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrichedContact)) {
            return false;
        }
        EnrichedContact enrichedContact = (EnrichedContact) other;
        return Intrinsics.areEqual(this.contactId, enrichedContact.contactId) && Intrinsics.areEqual(this.contactRefId, enrichedContact.contactRefId) && Intrinsics.areEqual(this.name, enrichedContact.name) && Intrinsics.areEqual(this.nickName, enrichedContact.nickName) && Intrinsics.areEqual(this.status, enrichedContact.status) && Intrinsics.areEqual(this.contactType, enrichedContact.contactType) && Intrinsics.areEqual(this.contactInfo, enrichedContact.contactInfo) && Intrinsics.areEqual(this.profiles, enrichedContact.profiles) && Intrinsics.areEqual(this.creationTime, enrichedContact.creationTime) && Intrinsics.areEqual(this.updateDate, enrichedContact.updateDate) && Intrinsics.areEqual(this.timestamp, enrichedContact.timestamp);
    }

    public final String getContactId() {
        return this.contactId;
    }

    public final SearchContactInfo getContactInfo() {
        return this.contactInfo;
    }

    public final String getContactRefId() {
        return this.contactRefId;
    }

    public final String getContactType() {
        return this.contactType;
    }

    public final Long getCreationTime() {
        return this.creationTime;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final Map<String, Object> getProfiles() {
        return this.profiles;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public final Long getUpdateDate() {
        return this.updateDate;
    }

    public int hashCode() {
        String str = this.contactId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contactRefId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nickName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.contactType;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        SearchContactInfo searchContactInfo = this.contactInfo;
        int iHashCode7 = (iHashCode6 + (searchContactInfo == null ? 0 : searchContactInfo.hashCode())) * 31;
        Map<String, Object> map = this.profiles;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        Long l10 = this.creationTime;
        int iHashCode9 = (iHashCode8 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.updateDate;
        int iHashCode10 = (iHashCode9 + (l11 == null ? 0 : l11.hashCode())) * 31;
        Long l12 = this.timestamp;
        return iHashCode10 + (l12 != null ? l12.hashCode() : 0);
    }

    public String toString() {
        return "EnrichedContact(contactId=" + this.contactId + ", contactRefId=" + this.contactRefId + ", name=" + this.name + ", nickName=" + this.nickName + ", status=" + this.status + ", contactType=" + this.contactType + ", contactInfo=" + this.contactInfo + ", profiles=" + this.profiles + ", creationTime=" + this.creationTime + ", updateDate=" + this.updateDate + ", timestamp=" + this.timestamp + ")";
    }

    public EnrichedContact(String str, String str2, String str3, String str4, String str5, String str6, SearchContactInfo searchContactInfo, Map<String, ? extends Object> map, Long l10, Long l11, Long l12) {
        this.contactId = str;
        this.contactRefId = str2;
        this.name = str3;
        this.nickName = str4;
        this.status = str5;
        this.contactType = str6;
        this.contactInfo = searchContactInfo;
        this.profiles = map;
        this.creationTime = l10;
        this.updateDate = l11;
        this.timestamp = l12;
    }

    public /* synthetic */ EnrichedContact(String str, String str2, String str3, String str4, String str5, String str6, SearchContactInfo searchContactInfo, Map map, Long l10, Long l11, Long l12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : searchContactInfo, (i10 & 128) != 0 ? null : map, (i10 & 256) != 0 ? null : l10, (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : l11, (i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? null : l12);
    }
}
