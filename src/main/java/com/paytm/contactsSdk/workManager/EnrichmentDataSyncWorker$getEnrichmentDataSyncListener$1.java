package com.paytm.contactsSdk.workManager;

import androidx.work.XR9Xco;
import com.paytm.contactsSdk.api.ContactsProviderHelper;
import com.paytm.contactsSdk.api.PublishQueryResult;
import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.api.enumeration.SyncStage;
import com.paytm.contactsSdk.listener.EnrichmentDataSyncListener;
import com.paytm.contactsSdk.utils.ContactUtil;
import com.paytm.contactsSdk.utils.SafeContinuation;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1 implements EnrichmentDataSyncListener {
    public final /* synthetic */ SafeContinuation $continuationResult;
    public final /* synthetic */ EnrichmentDataSyncWorker this$0;

    public EnrichmentDataSyncWorker$getEnrichmentDataSyncListener$1(EnrichmentDataSyncWorker enrichmentDataSyncWorker, SafeContinuation safeContinuation) {
        this.this$0 = enrichmentDataSyncWorker;
        this.$continuationResult = safeContinuation;
    }

    @Override // com.paytm.contactsSdk.listener.EnrichmentDataSyncListener
    public final void onBatchComplete(double d10) {
        int i10 = EnrichmentDataSyncWorker.$r8$clinit;
        if (this.this$0.queryType == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
        }
        PublishQueryResult.INSTANCE.notifyEnrichmentSyncStatus$contacts_sdk_release((int) d10, ContactsErrorType.NO_ERROR);
    }

    @Override // com.paytm.contactsSdk.listener.EnrichmentDataSyncListener
    public final void onComplete() {
        int i10 = EnrichmentDataSyncWorker.$r8$clinit;
        System.currentTimeMillis();
        Long l10 = this.this$0.startTime;
        Intrinsics.checkNotNull(l10);
        l10.longValue();
        if (this.this$0.queryType == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
        }
        ContactUtil contactUtil = ContactUtil.INSTANCE;
        contactUtil.sendMetaInfo$contacts_sdk_release(SyncStage.ENRICHMENT_SYNC, 100.0d, 0);
        String str = this.this$0.queryType;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException(SFMiYa.KEY_CONTACT_QUERYTYPE);
            str = null;
        }
        if (Intrinsics.areEqual(str, "GET_CONTACT_ENRICHMENT_BY_NUMBER_ON_BG")) {
            ContactsErrorType contactsErrorType = ContactsErrorType.NO_ERROR;
            String str3 = this.this$0.verticalName;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("verticalName");
            } else {
                str2 = str3;
            }
            contactUtil.sendSpecificContactCallback$contacts_sdk_release(contactsErrorType, str2);
        }
        Objects.toString(ContactsProviderHelper.INSTANCE.getSyncStartMode$contacts_sdk_release());
        PublishQueryResult.INSTANCE.notifyEnrichmentSyncStatus$contacts_sdk_release(100, ContactsErrorType.NO_ERROR);
        EnrichmentDataSyncWorker enrichmentDataSyncWorker = this.this$0;
        XR9Xco.MY3jR mY3jRELbhX59K = XR9Xco.MY3jR.eLbhX59K();
        Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K, "success(...)");
        enrichmentDataSyncWorker.getClass();
        Intrinsics.checkNotNullParameter(mY3jRELbhX59K, "<set-?>");
        enrichmentDataSyncWorker.workerResult = mY3jRELbhX59K;
        SafeContinuation safeContinuation = this.$continuationResult;
        if (safeContinuation != null) {
            XR9Xco.MY3jR mY3jRELbhX59K2 = XR9Xco.MY3jR.eLbhX59K();
            Intrinsics.checkNotNullExpressionValue(mY3jRELbhX59K2, "success(...)");
            safeContinuation.resumeSafely(mY3jRELbhX59K2);
        }
    }

    @Override // com.paytm.contactsSdk.listener.EnrichmentDataSyncListener
    public final void onError(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        this.this$0.handleApiFailure(i10, networkCustomError, this.$continuationResult);
    }
}
