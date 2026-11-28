package com.paytm.contactsSdk.api;

import com.paytm.contactsSdk.api.model.ContactSDKProfileData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProviderHelper$setProfileMetaData$1", f = "ContactsProviderHelper.kt", i = {0, 0, 0}, l = {441, 467}, m = "invokeSuspend", n = {"contactList", "synchronizedContactModelList", "batchCount"}, s = {"L$0", "L$3", "I$0"})
public final class ContactsProviderHelper$setProfileMetaData$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ ContactSDKProfileData $data;
    final /* synthetic */ boolean $isGrouping;
    final /* synthetic */ boolean $isSortBy;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $verticalName;
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProviderHelper$setProfileMetaData$1(ContactSDKProfileData contactSDKProfileData, String str, long j10, boolean z10, boolean z11, Continuation<? super ContactsProviderHelper$setProfileMetaData$1> continuation) {
        super(2, continuation);
        this.$data = contactSDKProfileData;
        this.$verticalName = str;
        this.$startTime = j10;
        this.$isSortBy = z10;
        this.$isGrouping = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactsProviderHelper$setProfileMetaData$1(this.$data, this.$verticalName, this.$startTime, this.$isSortBy, this.$isGrouping, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0231 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ed A[PHI: r1
  0x00ed: PHI (r1v4 java.lang.Integer) = (r1v3 java.lang.Integer), (r1v10 java.lang.Integer) binds: [B:38:0x00d8, B:44:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:67:0x0151  */
    /* JADX WARN: Code duplicated, block: B:69:0x015b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0166  */
    /* JADX WARN: Code duplicated, block: B:81:0x0186  */
    /* JADX WARN: Code duplicated, block: B:82:0x018f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ad A[LOOP:0: B:52:0x010f->B:86:0x01ad, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x022f, code lost:
    
        if (r0.publishProfileData(r2, r2, r3, r22) == r6) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.contactsSdk.api.ContactsProviderHelper$setProfileMetaData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProviderHelper$setProfileMetaData$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
