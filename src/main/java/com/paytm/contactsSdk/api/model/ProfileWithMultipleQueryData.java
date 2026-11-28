package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.models.ContactModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u00122\u0010\u0002\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005`\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ5\u0010\u0019\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005`\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003JS\u0010\u001c\u001a\u00020\u000024\b\u0002\u0010\u0002\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005`\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\tHÖ\u0001J\b\u0010!\u001a\u00020\u0004H\u0016RF\u0010\u0002\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\""}, d2 = {"Lcom/paytm/contactsSdk/api/model/ProfileWithMultipleQueryData;", "", "contactHashMap", "Ljava/util/HashMap;", "", "", "Lcom/paytm/contactsSdk/models/ContactModel;", "Lkotlin/collections/HashMap;", "progress", "", "errorType", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "(Ljava/util/HashMap;ILcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;)V", "getContactHashMap", "()Ljava/util/HashMap;", "setContactHashMap", "(Ljava/util/HashMap;)V", "getErrorType", "()Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "setErrorType", "(Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;)V", "getProgress", "()I", "setProgress", "(I)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ProfileWithMultipleQueryData {
    private HashMap<String, List<ContactModel>> contactHashMap;
    private ContactsErrorType errorType;
    private int progress;

    public ProfileWithMultipleQueryData(HashMap<String, List<ContactModel>> contactHashMap, int i10, ContactsErrorType errorType) {
        Intrinsics.checkNotNullParameter(contactHashMap, "contactHashMap");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        this.contactHashMap = contactHashMap;
        this.progress = i10;
        this.errorType = errorType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileWithMultipleQueryData copy$default(ProfileWithMultipleQueryData profileWithMultipleQueryData, HashMap map, int i10, ContactsErrorType contactsErrorType, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = profileWithMultipleQueryData.contactHashMap;
        }
        if ((i11 & 2) != 0) {
            i10 = profileWithMultipleQueryData.progress;
        }
        if ((i11 & 4) != 0) {
            contactsErrorType = profileWithMultipleQueryData.errorType;
        }
        return profileWithMultipleQueryData.copy(map, i10, contactsErrorType);
    }

    public final HashMap<String, List<ContactModel>> component1() {
        return this.contactHashMap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContactsErrorType getErrorType() {
        return this.errorType;
    }

    public final ProfileWithMultipleQueryData copy(HashMap<String, List<ContactModel>> contactHashMap, int progress, ContactsErrorType errorType) {
        Intrinsics.checkNotNullParameter(contactHashMap, "contactHashMap");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        return new ProfileWithMultipleQueryData(contactHashMap, progress, errorType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileWithMultipleQueryData)) {
            return false;
        }
        ProfileWithMultipleQueryData profileWithMultipleQueryData = (ProfileWithMultipleQueryData) other;
        return Intrinsics.areEqual(this.contactHashMap, profileWithMultipleQueryData.contactHashMap) && this.progress == profileWithMultipleQueryData.progress && this.errorType == profileWithMultipleQueryData.errorType;
    }

    public final HashMap<String, List<ContactModel>> getContactHashMap() {
        return this.contactHashMap;
    }

    public final ContactsErrorType getErrorType() {
        return this.errorType;
    }

    public final int getProgress() {
        return this.progress;
    }

    public int hashCode() {
        return this.errorType.hashCode() + ((Integer.hashCode(this.progress) + (this.contactHashMap.hashCode() * 31)) * 31);
    }

    public final void setContactHashMap(HashMap<String, List<ContactModel>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.contactHashMap = map;
    }

    public final void setErrorType(ContactsErrorType contactsErrorType) {
        Intrinsics.checkNotNullParameter(contactsErrorType, "<set-?>");
        this.errorType = contactsErrorType;
    }

    public final void setProgress(int i10) {
        this.progress = i10;
    }

    public String toString() {
        return "ProfileWithMultipleQueryData(contactHashMap = " + this.contactHashMap + " , progress = " + this.progress + " , errorType = " + this.errorType + ")";
    }
}
