package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003JQ\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010#\u001a\u00020\u0006J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000e\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001e\u0010\n\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0011R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006&"}, d2 = {"Lcom/paytm/contactsSdk/models/ContactPhone;", "", "id", "", PaytmDbTables$ContactLogColumns.CONTACT_ID, HicDZW.KEY_PHONE, "", "sanitisedNumber", "isPrimary", "", "profileSynced", "hasWhatsapp", "(IILjava/lang/String;Ljava/lang/String;ZII)V", "getContact_id", "()I", "getHasWhatsapp", "setHasWhatsapp", "(I)V", "getId", "()Z", "getPhone", "()Ljava/lang/String;", "getProfileSynced", "setProfileSynced", "getSanitisedNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "getContactPhoneData", "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactPhone {
    private final int contact_id;
    private int hasWhatsapp;
    private final int id;
    private final boolean isPrimary;
    private final String phone;
    private int profileSynced;
    private final String sanitisedNumber;

    public ContactPhone(int i10, int i11, String phone, String str, boolean z10, int i12, int i13) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.id = i10;
        this.contact_id = i11;
        this.phone = phone;
        this.sanitisedNumber = str;
        this.isPrimary = z10;
        this.profileSynced = i12;
        this.hasWhatsapp = i13;
    }

    public static /* synthetic */ ContactPhone copy$default(ContactPhone contactPhone, int i10, int i11, String str, String str2, boolean z10, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = contactPhone.id;
        }
        if ((i14 & 2) != 0) {
            i11 = contactPhone.contact_id;
        }
        if ((i14 & 4) != 0) {
            str = contactPhone.phone;
        }
        if ((i14 & 8) != 0) {
            str2 = contactPhone.sanitisedNumber;
        }
        if ((i14 & 16) != 0) {
            z10 = contactPhone.isPrimary;
        }
        if ((i14 & 32) != 0) {
            i12 = contactPhone.profileSynced;
        }
        if ((i14 & 64) != 0) {
            i13 = contactPhone.hasWhatsapp;
        }
        int i15 = i12;
        int i16 = i13;
        boolean z11 = z10;
        String str3 = str;
        return contactPhone.copy(i10, i11, str3, str2, z11, i15, i16);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getContact_id() {
        return this.contact_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSanitisedNumber() {
        return this.sanitisedNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getProfileSynced() {
        return this.profileSynced;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getHasWhatsapp() {
        return this.hasWhatsapp;
    }

    public final ContactPhone copy(int id2, int contact_id, String phone, String sanitisedNumber, boolean isPrimary, int profileSynced, int hasWhatsapp) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        return new ContactPhone(id2, contact_id, phone, sanitisedNumber, isPrimary, profileSynced, hasWhatsapp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactPhone)) {
            return false;
        }
        ContactPhone contactPhone = (ContactPhone) other;
        return this.id == contactPhone.id && this.contact_id == contactPhone.contact_id && Intrinsics.areEqual(this.phone, contactPhone.phone) && Intrinsics.areEqual(this.sanitisedNumber, contactPhone.sanitisedNumber) && this.isPrimary == contactPhone.isPrimary && this.profileSynced == contactPhone.profileSynced && this.hasWhatsapp == contactPhone.hasWhatsapp;
    }

    public final String getContactPhoneData() {
        return this.contact_id + " " + this.phone + " " + this.isPrimary;
    }

    public final int getContact_id() {
        return this.contact_id;
    }

    public final int getHasWhatsapp() {
        return this.hasWhatsapp;
    }

    public final int getId() {
        return this.id;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final int getProfileSynced() {
        return this.profileSynced;
    }

    public final String getSanitisedNumber() {
        return this.sanitisedNumber;
    }

    public int hashCode() {
        int iHashCode = (this.phone.hashCode() + ((Integer.hashCode(this.contact_id) + (Integer.hashCode(this.id) * 31)) * 31)) * 31;
        String str = this.sanitisedNumber;
        return Integer.hashCode(this.hasWhatsapp) + ((Integer.hashCode(this.profileSynced) + ((Boolean.hashCode(this.isPrimary) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31);
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    public final void setHasWhatsapp(int i10) {
        this.hasWhatsapp = i10;
    }

    public final void setProfileSynced(int i10) {
        this.profileSynced = i10;
    }

    public String toString() {
        return "ContactPhone(id=" + this.id + ", contact_id=" + this.contact_id + ", phone=" + this.phone + ", sanitisedNumber=" + this.sanitisedNumber + ", isPrimary=" + this.isPrimary + ", profileSynced=" + this.profileSynced + ", hasWhatsapp=" + this.hasWhatsapp + ")";
    }

    public /* synthetic */ ContactPhone(int i10, int i11, String str, String str2, boolean z10, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? 0 : i10, i11, str, (i14 & 8) != 0 ? ContactPhoneKt.sanitiseNumber(str) : str2, (i14 & 16) != 0 ? false : z10, (i14 & 32) != 0 ? 0 : i12, i13);
    }
}
