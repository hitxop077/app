package com.paytm.contactsSdk.models;

import Yc.W7Cnq5;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001$BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0003\u0010\t\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0003\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0016¨\u0006%"}, d2 = {"Lcom/paytm/contactsSdk/models/Contact;", "", "id", "", "name", "", "starred", "syncType", "initials", "nameBgColor", "photoUri", "(ILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()I", "getInitials", "()Ljava/lang/String;", "getName", "getNameBgColor", "getPhotoUri", "getStarred", "getSyncType", "setSyncType", "(I)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "SyncType", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Contact {
    private final int id;
    private final String initials;
    private final String name;
    private final String nameBgColor;
    private final String photoUri;
    private final int starred;
    private int syncType;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/paytm/contactsSdk/models/Contact$SyncType;", "", "value", "", "(Ljava/lang/String;II)V", "SYNC_NONE", "SYNC_ADD_UPDATE", "SYNC_DELETE", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum SyncType {
        SYNC_NONE(0),
        SYNC_ADD_UPDATE(1),
        SYNC_DELETE(2);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        SyncType(int i10) {
        }

        public static EnumEntries<SyncType> getEntries() {
            return $ENTRIES;
        }
    }

    public Contact(int i10, String name, int i11, int i12, String initials, String nameBgColor, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(nameBgColor, "nameBgColor");
        this.id = i10;
        this.name = name;
        this.starred = i11;
        this.syncType = i12;
        this.initials = initials;
        this.nameBgColor = nameBgColor;
        this.photoUri = str;
    }

    public static /* synthetic */ Contact copy$default(Contact contact, int i10, String str, int i11, int i12, String str2, String str3, String str4, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = contact.id;
        }
        if ((i13 & 2) != 0) {
            str = contact.name;
        }
        if ((i13 & 4) != 0) {
            i11 = contact.starred;
        }
        if ((i13 & 8) != 0) {
            i12 = contact.syncType;
        }
        if ((i13 & 16) != 0) {
            str2 = contact.initials;
        }
        if ((i13 & 32) != 0) {
            str3 = contact.nameBgColor;
        }
        if ((i13 & 64) != 0) {
            str4 = contact.photoUri;
        }
        String str5 = str3;
        String str6 = str4;
        String str7 = str2;
        int i14 = i11;
        return contact.copy(i10, str, i14, i12, str7, str5, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStarred() {
        return this.starred;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSyncType() {
        return this.syncType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getInitials() {
        return this.initials;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNameBgColor() {
        return this.nameBgColor;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPhotoUri() {
        return this.photoUri;
    }

    public final Contact copy(int id2, String name, int starred, int syncType, String initials, String nameBgColor, String photoUri) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(nameBgColor, "nameBgColor");
        return new Contact(id2, name, starred, syncType, initials, nameBgColor, photoUri);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Contact)) {
            return false;
        }
        Contact contact = (Contact) other;
        return this.id == contact.id && Intrinsics.areEqual(this.name, contact.name) && this.starred == contact.starred && this.syncType == contact.syncType && Intrinsics.areEqual(this.initials, contact.initials) && Intrinsics.areEqual(this.nameBgColor, contact.nameBgColor) && Intrinsics.areEqual(this.photoUri, contact.photoUri);
    }

    public final int getId() {
        return this.id;
    }

    public final String getInitials() {
        return this.initials;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameBgColor() {
        return this.nameBgColor;
    }

    public final String getPhotoUri() {
        return this.photoUri;
    }

    public final int getStarred() {
        return this.starred;
    }

    public final int getSyncType() {
        return this.syncType;
    }

    public int hashCode() {
        int iHashCode = (this.nameBgColor.hashCode() + ((this.initials.hashCode() + ((Integer.hashCode(this.syncType) + ((Integer.hashCode(this.starred) + ((this.name.hashCode() + (Integer.hashCode(this.id) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.photoUri;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final void setSyncType(int i10) {
        this.syncType = i10;
    }

    public String toString() {
        return "Contact(id=" + this.id + ", name=" + this.name + ", starred=" + this.starred + ", syncType=" + this.syncType + ", initials=" + this.initials + ", nameBgColor=" + this.nameBgColor + ", photoUri=" + this.photoUri + ")";
    }

    public /* synthetic */ Contact(int i10, String str, int i11, int i12, String str2, String str3, String str4, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, i11, i12, (i13 & 16) != 0 ? ContactKt.getInitials(str) : str2, (i13 & 32) != 0 ? W7Cnq5.eszJ2B0a(str) : str3, str4);
    }
}
