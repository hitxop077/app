package com.paytm.contactsSdk.api.model;

import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import com.paytm.contactsSdk.api.callback.ContactWithMultipleQueryCallback;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: com.paytm.contactsSdk.api.model.MultiQueryRequest, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ%\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\u000bHÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rHÆ\u0003J_\u0010\u001d\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\b\u0010#\u001a\u00020\u0004H\u0016R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0011R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/paytm/contactsSdk/api/model/MultiQueryRequest;", "Lcom/paytm/contactsSdk/api/model/ComsContactRequest;", "contactsQueryHashMap", "Ljava/util/HashMap;", "", "Lcom/paytm/contactsSdk/api/model/MultiQuery;", "Lkotlin/collections/HashMap;", "multiQueryCallback", "Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "isGrouping", "", "keywords", "", "(Ljava/util/HashMap;Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;Ljava/lang/String;ZLjava/util/List;)V", "getContactsQueryHashMap", "()Ljava/util/HashMap;", "()Z", "getKeywords", "()Ljava/util/List;", "getMultiQueryCallback", "()Lcom/paytm/contactsSdk/api/callback/ContactWithMultipleQueryCallback;", "getVerticalId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MultiQueryReq extends ComsContactRequest {
    private final HashMap<String, MultiQuery> contactsQueryHashMap;
    private final boolean isGrouping;
    private final List<String> keywords;
    private final ContactWithMultipleQueryCallback multiQueryCallback;
    private final String verticalId;

    public /* synthetic */ MultiQueryReq(HashMap map, ContactWithMultipleQueryCallback contactWithMultipleQueryCallback, String str, boolean z10, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, contactWithMultipleQueryCallback, str, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiQueryReq copy$default(MultiQueryReq multiQueryReq, HashMap map, ContactWithMultipleQueryCallback contactWithMultipleQueryCallback, String str, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = multiQueryReq.contactsQueryHashMap;
        }
        if ((i10 & 2) != 0) {
            contactWithMultipleQueryCallback = multiQueryReq.multiQueryCallback;
        }
        if ((i10 & 4) != 0) {
            str = multiQueryReq.verticalId;
        }
        if ((i10 & 8) != 0) {
            z10 = multiQueryReq.isGrouping;
        }
        if ((i10 & 16) != 0) {
            list = multiQueryReq.keywords;
        }
        List list2 = list;
        String str2 = str;
        return multiQueryReq.copy(map, contactWithMultipleQueryCallback, str2, z10, list2);
    }

    public final HashMap<String, MultiQuery> component1() {
        return this.contactsQueryHashMap;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContactWithMultipleQueryCallback getMultiQueryCallback() {
        return this.multiQueryCallback;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsGrouping() {
        return this.isGrouping;
    }

    public final List<String> component5() {
        return this.keywords;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiQueryReq)) {
            return false;
        }
        MultiQueryReq multiQueryReq = (MultiQueryReq) other;
        return Intrinsics.areEqual(this.contactsQueryHashMap, multiQueryReq.contactsQueryHashMap) && Intrinsics.areEqual(this.multiQueryCallback, multiQueryReq.multiQueryCallback) && Intrinsics.areEqual(this.verticalId, multiQueryReq.verticalId) && this.isGrouping == multiQueryReq.isGrouping && Intrinsics.areEqual(this.keywords, multiQueryReq.keywords);
    }

    public final HashMap<String, MultiQuery> getContactsQueryHashMap() {
        return this.contactsQueryHashMap;
    }

    public final List<String> getKeywords() {
        return this.keywords;
    }

    public final ContactWithMultipleQueryCallback getMultiQueryCallback() {
        return this.multiQueryCallback;
    }

    public final String getVerticalId() {
        return this.verticalId;
    }

    public int hashCode() {
        int iHashCode = (Boolean.hashCode(this.isGrouping) + ((this.verticalId.hashCode() + ((this.multiQueryCallback.hashCode() + (this.contactsQueryHashMap.hashCode() * 31)) * 31)) * 31)) * 31;
        List<String> list = this.keywords;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final boolean isGrouping() {
        return this.isGrouping;
    }

    public String toString() {
        return "MultiQueryReq(callbackId=" + this.multiQueryCallback.hashCode() + ", queryMapId=" + this.contactsQueryHashMap.hashCode() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiQueryReq(HashMap<String, MultiQuery> contactsQueryHashMap, ContactWithMultipleQueryCallback multiQueryCallback, String verticalId, boolean z10, List<String> list) {
        super(null);
        Intrinsics.checkNotNullParameter(contactsQueryHashMap, "contactsQueryHashMap");
        Intrinsics.checkNotNullParameter(multiQueryCallback, "multiQueryCallback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.contactsQueryHashMap = contactsQueryHashMap;
        this.multiQueryCallback = multiQueryCallback;
        this.verticalId = verticalId;
        this.isGrouping = z10;
        this.keywords = list;
    }

    public final MultiQueryReq copy(HashMap<String, MultiQuery> contactsQueryHashMap, ContactWithMultipleQueryCallback multiQueryCallback, String verticalId, boolean isGrouping, List<String> keywords) {
        Intrinsics.checkNotNullParameter(contactsQueryHashMap, lLImZ.fbKr);
        Intrinsics.checkNotNullParameter(multiQueryCallback, "multiQueryCallback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return new MultiQueryReq(contactsQueryHashMap, multiQueryCallback, verticalId, isGrouping, keywords);
    }
}
