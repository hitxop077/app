package net.one97.paytm.pd.search;

import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback;
import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.models.ContactModel;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.SFMiYa;
import kotlinx.coroutines.VI3TfJlk;
import net.one97.paytm.common.entity.chat.sourcetracker.MPCChatSourceTracker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ContactLazilyQueryCallback {
        public final /* synthetic */ SFMiYa eszJ2B0a;

        public MY3jR(SFMiYa sFMiYa) {
            this.eszJ2B0a = sFMiYa;
        }

        @Override // com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback
        public void onContactBatchAvailable(ContactSDKProfileData contactSDKProfileData) {
            List<ContactModel> listEmptyList;
            if (this.eszJ2B0a.isActive()) {
                if (contactSDKProfileData == null || (listEmptyList = contactSDKProfileData.getContacts()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                this.eszJ2B0a.resumeWith(Result.m429constructorimpl(listEmptyList));
            }
        }
    }

    public final Object eszJ2B0a(String str, int i10, MPCChatSourceTracker mPCChatSourceTracker, Continuation continuation) throws Throwable {
        VI3TfJlk vI3TfJlk = new VI3TfJlk(IntrinsicsKt.intercepted(continuation), 1);
        vI3TfJlk.z3luKc();
        ContactsQuery contactsQueryBuild = new ContactsQuery.Builder().searchKey(str).pageSize(i10).offset(0).isIndianMobNumOnly(true).build();
        ContactsProvider.fetchContactsLazily$default(ContactsProvider.INSTANCE, new MY3jR(vI3TfJlk), contactsQueryBuild, mPCChatSourceTracker.getVerticalID(), 0, false, 24, null);
        Object objSMxPLer = vI3TfJlk.sMxPLer();
        if (objSMxPLer == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objSMxPLer;
    }
}
