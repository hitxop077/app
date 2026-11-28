package net.one97.paytm.common.entity.chat.business;

import com.google.gson.JsonObject;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/common/entity/chat/business/Results;", "", "chatEligible", "", SFMiYa.ENTITY_TYPE_STORE, "Lnet/one97/paytm/common/entity/chat/business/Store;", "userDetails", "Lcom/google/gson/JsonObject;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/common/entity/chat/business/Store;Lcom/google/gson/JsonObject;)V", "getChatEligible", "()Ljava/lang/String;", "getStore", "()Lnet/one97/paytm/common/entity/chat/business/Store;", "getUserDetails", "()Lcom/google/gson/JsonObject;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "android-module-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Results {
    private final String chatEligible;
    private final Store store;
    private final JsonObject userDetails;

    public Results(String str, Store store, JsonObject jsonObject) {
        this.chatEligible = str;
        this.store = store;
        this.userDetails = jsonObject;
    }

    public static /* synthetic */ Results copy$default(Results results, String str, Store store, JsonObject jsonObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = results.chatEligible;
        }
        if ((i10 & 2) != 0) {
            store = results.store;
        }
        if ((i10 & 4) != 0) {
            jsonObject = results.userDetails;
        }
        return results.copy(str, store, jsonObject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChatEligible() {
        return this.chatEligible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Store getStore() {
        return this.store;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonObject getUserDetails() {
        return this.userDetails;
    }

    public final Results copy(String chatEligible, Store store, JsonObject userDetails) {
        return new Results(chatEligible, store, userDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Results)) {
            return false;
        }
        Results results = (Results) other;
        return Intrinsics.areEqual(this.chatEligible, results.chatEligible) && Intrinsics.areEqual(this.store, results.store) && Intrinsics.areEqual(this.userDetails, results.userDetails);
    }

    public final String getChatEligible() {
        return this.chatEligible;
    }

    public final Store getStore() {
        return this.store;
    }

    public final JsonObject getUserDetails() {
        return this.userDetails;
    }

    public int hashCode() {
        String str = this.chatEligible;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Store store = this.store;
        int iHashCode2 = (iHashCode + (store == null ? 0 : store.hashCode())) * 31;
        JsonObject jsonObject = this.userDetails;
        return iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        return "Results(chatEligible=" + this.chatEligible + ", store=" + this.store + ", userDetails=" + this.userDetails + ")";
    }
}
