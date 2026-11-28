package com.paytm.contactsSdk.models.requests;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/models/requests/ContactDetail;", "", "contactId", "", "name", "nickName", "contactInfo", "Lcom/paytm/contactsSdk/models/requests/ContactInfo;", "isFavourite", "", "hasContactBookImage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/paytm/contactsSdk/models/requests/ContactInfo;ZZ)V", "getContactId", "()Ljava/lang/String;", "getContactInfo", "()Lcom/paytm/contactsSdk/models/requests/ContactInfo;", "getHasContactBookImage", "()Z", "getName", "getNickName", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ContactDetail {

    @SerializedName("contactId")
    private final String contactId;

    @SerializedName("contactInfo")
    private final ContactInfo contactInfo;

    @SerializedName("hasContactBookImage")
    private final boolean hasContactBookImage;

    @SerializedName("isFavourite")
    private final boolean isFavourite;

    @SerializedName("name")
    private final String name;

    @SerializedName("nickName")
    private final String nickName;

    public ContactDetail(String contactId, String name, String nickName, ContactInfo contactInfo, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(contactId, "contactId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(contactInfo, "contactInfo");
        this.contactId = contactId;
        this.name = name;
        this.nickName = nickName;
        this.contactInfo = contactInfo;
        this.isFavourite = z10;
        this.hasContactBookImage = z11;
    }

    public final String getContactId() {
        return this.contactId;
    }

    public final ContactInfo getContactInfo() {
        return this.contactInfo;
    }

    public final boolean getHasContactBookImage() {
        return this.hasContactBookImage;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: isFavourite, reason: from getter */
    public final boolean getIsFavourite() {
        return this.isFavourite;
    }
}
