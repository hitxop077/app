package com.paytm.contactsSdk.utils;

import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.models.HawkEyeModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.paytm.contactsSdk.utils.ContactUtil$sendHawkEyeModel$1", f = "ContactUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class ContactUtil$sendHawkEyeModel$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $customMessage;
    final /* synthetic */ int $customVal1;
    final /* synthetic */ int $customVal2;
    final /* synthetic */ String $errorMsg;
    final /* synthetic */ String $flowName;
    final /* synthetic */ Integer $responseCode;
    final /* synthetic */ long $responseTime;
    final /* synthetic */ String $screenName;
    final /* synthetic */ String $uri;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUtil$sendHawkEyeModel$1(String str, String str2, String str3, String str4, String str5, Integer num, long j10, int i10, int i11, Continuation<? super ContactUtil$sendHawkEyeModel$1> continuation) {
        super(2, continuation);
        this.$flowName = str;
        this.$screenName = str2;
        this.$customMessage = str3;
        this.$errorMsg = str4;
        this.$uri = str5;
        this.$responseCode = num;
        this.$responseTime = j10;
        this.$customVal1 = i10;
        this.$customVal2 = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactUtil$sendHawkEyeModel$1(this.$flowName, this.$screenName, this.$customMessage, this.$errorMsg, this.$uri, this.$responseCode, this.$responseTime, this.$customVal1, this.$customVal2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().logHawkEyeEvent(new HawkEyeModel(this.$flowName, this.$screenName, this.$customMessage, this.$errorMsg, this.$uri, this.$responseCode, this.$responseTime, this.$customVal1, this.$customVal2));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((ContactUtil$sendHawkEyeModel$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
