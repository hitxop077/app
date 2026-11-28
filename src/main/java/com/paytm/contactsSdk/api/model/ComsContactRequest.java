package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.api.enumeration.FirstSyncState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0007\b\u0004¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/paytm/contactsSdk/api/model/ComsContactRequest;", "", "()V", "firstSyncState", "Lcom/paytm/contactsSdk/api/enumeration/FirstSyncState;", "getFirstSyncState$contacts_sdk_release", "()Lcom/paytm/contactsSdk/api/enumeration/FirstSyncState;", "setFirstSyncState$contacts_sdk_release", "(Lcom/paytm/contactsSdk/api/enumeration/FirstSyncState;)V", "startTime", "", "getStartTime$contacts_sdk_release", "()J", "setStartTime$contacts_sdk_release", "(J)V", "Lcom/paytm/contactsSdk/api/model/FetchLazilyRequest;", "Lcom/paytm/contactsSdk/api/model/MultiQueryRequest;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ComsContactRequest {
    private FirstSyncState firstSyncState;
    private long startTime;

    public /* synthetic */ ComsContactRequest(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: getFirstSyncState$contacts_sdk_release, reason: from getter */
    public final FirstSyncState getFirstSyncState() {
        return this.firstSyncState;
    }

    /* JADX INFO: renamed from: getStartTime$contacts_sdk_release, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    public final void setFirstSyncState$contacts_sdk_release(FirstSyncState firstSyncState) {
        Intrinsics.checkNotNullParameter(firstSyncState, "<set-?>");
        this.firstSyncState = firstSyncState;
    }

    public final void setStartTime$contacts_sdk_release(long j10) {
        this.startTime = j10;
    }

    private ComsContactRequest() {
        this.startTime = System.currentTimeMillis();
        this.firstSyncState = FirstSyncState.COMPLETED;
    }
}
