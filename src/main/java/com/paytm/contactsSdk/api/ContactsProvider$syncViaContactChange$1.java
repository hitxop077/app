package com.paytm.contactsSdk.api;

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
@DebugMetadata(c = "com.paytm.contactsSdk.api.ContactsProvider$syncViaContactChange$1", f = "ContactsProvider.kt", i = {}, l = {240, 243}, m = "invokeSuspend", n = {}, s = {})
public final class ContactsProvider$syncViaContactChange$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $verticalName;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactsProvider$syncViaContactChange$1(String str, Continuation<? super ContactsProvider$syncViaContactChange$1> continuation) {
        super(2, continuation);
        this.$verticalName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContactsProvider$syncViaContactChange$1 contactsProvider$syncViaContactChange$1 = new ContactsProvider$syncViaContactChange$1(this.$verticalName, continuation);
        contactsProvider$syncViaContactChange$1.L$0 = obj;
        return contactsProvider$syncViaContactChange$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (kotlinx.coroutines.VX4rr.aXYSYCVY(r7, r20) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r1 = r20
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r1.label
            r3 = 0
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L24
            if (r2 == r4) goto L20
            if (r2 != r5) goto L18
            kotlin.ResultKt.throwOnFailure(r21)     // Catch: java.lang.Exception -> L16
            goto L61
        L16:
            r0 = move-exception
            goto L77
        L18:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L20:
            kotlin.ResultKt.throwOnFailure(r21)     // Catch: java.lang.Exception -> L16
            goto L47
        L24:
            kotlin.ResultKt.throwOnFailure(r21)
            java.lang.Object r2 = r1.L$0
            r7 = r2
            kotlinx.coroutines.QLaNltKD r7 = (kotlinx.coroutines.QLaNltKD) r7
            com.paytm.contactsSdk.ContactsSdk r2 = com.paytm.contactsSdk.ContactsSdk.INSTANCE     // Catch: java.lang.Exception -> L16
            r2.setDeltaSyncInProgress$contacts_sdk_release(r4)     // Catch: java.lang.Exception -> L16
            com.paytm.contactsSdk.api.ContactsProvider$syncViaContactChange$1$resyncTask$1 r10 = new com.paytm.contactsSdk.api.ContactsProvider$syncViaContactChange$1$resyncTask$1     // Catch: java.lang.Exception -> L16
            r10.<init>(r3)     // Catch: java.lang.Exception -> L16
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            kotlinx.coroutines.ZTkvew3 r2 = kotlinx.coroutines.HicDZW.aXYSYCVY(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L16
            r1.label = r4     // Catch: java.lang.Exception -> L16
            java.lang.Object r2 = r2.rjljd6i(r1)     // Catch: java.lang.Exception -> L16
            if (r2 != r0) goto L47
            goto L60
        L47:
            com.paytm.contactsSdk.api.ContactsProvider r2 = com.paytm.contactsSdk.api.ContactsProvider.INSTANCE     // Catch: java.lang.Exception -> L16
            java.lang.String r4 = r1.$verticalName     // Catch: java.lang.Exception -> L16
            com.paytm.contactsSdk.api.ContactsProvider.syncContactsForDelta$contacts_sdk_release$default(r2, r4, r6, r5, r3)     // Catch: java.lang.Exception -> L16
            com.paytm.contactsSdk.ContactsSdk r2 = com.paytm.contactsSdk.ContactsSdk.INSTANCE     // Catch: java.lang.Exception -> L16
            com.paytm.contactsSdk.ContactsSDKApplicationInterface r2 = r2.getContactsSDKApplicationInterface$contacts_sdk_release()     // Catch: java.lang.Exception -> L16
            long r7 = r2.deltaSyncDelayTimeInMillis()     // Catch: java.lang.Exception -> L16
            r1.label = r5     // Catch: java.lang.Exception -> L16
            java.lang.Object r2 = kotlinx.coroutines.VX4rr.aXYSYCVY(r7, r1)     // Catch: java.lang.Exception -> L16
            if (r2 != r0) goto L61
        L60:
            return r0
        L61:
            com.paytm.contactsSdk.ContactsSdk r0 = com.paytm.contactsSdk.ContactsSdk.INSTANCE     // Catch: java.lang.Exception -> L16
            boolean r2 = r0.isDeltaSyncCalled$contacts_sdk_release()     // Catch: java.lang.Exception -> L16
            if (r2 == 0) goto L73
            com.paytm.contactsSdk.api.ContactsProvider r2 = com.paytm.contactsSdk.api.ContactsProvider.INSTANCE     // Catch: java.lang.Exception -> L16
            java.lang.String r4 = r1.$verticalName     // Catch: java.lang.Exception -> L16
            com.paytm.contactsSdk.api.ContactsProvider.syncContactsForDelta$contacts_sdk_release$default(r2, r4, r6, r5, r3)     // Catch: java.lang.Exception -> L16
            r0.setDeltaSyncCalled$contacts_sdk_release(r6)     // Catch: java.lang.Exception -> L16
        L73:
            r0.setDeltaSyncInProgress$contacts_sdk_release(r6)     // Catch: java.lang.Exception -> L16
            goto Lb9
        L77:
            r0.getMessage()
            Ac.HicDZW.zDWsfFRp(r0)
            com.paytm.contactsSdk.ContactsSdk r2 = com.paytm.contactsSdk.ContactsSdk.INSTANCE
            r2.setDeltaSyncInProgress$contacts_sdk_release(r6)
            com.paytm.contactsSdk.utils.ContactUtil r7 = com.paytm.contactsSdk.utils.ContactUtil.INSTANCE
            java.lang.String r0 = r0.getMessage()
            boolean r2 = r7.hasReadContactsPermission$contacts_sdk_release()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "crashed due to "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = " and the permission is : "
            r3.append(r0)
            r3.append(r2)
            java.lang.String r9 = r3.toString()
            r18 = 480(0x1e0, float:6.73E-43)
            r19 = 0
            java.lang.String r8 = "COMS"
            java.lang.String r10 = "ComsDbException"
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            com.paytm.contactsSdk.utils.ContactUtil.sendHawkEyeModel$contacts_sdk_release$default(r7, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r19)
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.paytm.contactsSdk.api.ContactsProvider$syncViaContactChange$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactsProvider$syncViaContactChange$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
