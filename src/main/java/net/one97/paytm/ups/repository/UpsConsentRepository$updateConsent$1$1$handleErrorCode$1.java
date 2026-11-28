package net.one97.paytm.ups.repository;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.ups.db.ConsentItem;
import net.one97.paytm.ups.manager.DatabaseManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "net.one97.paytm.ups.repository.UpsConsentRepository$updateConsent$1$1$handleErrorCode$1", f = "UpsConsentRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class UpsConsentRepository$updateConsent$1$1$handleErrorCode$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $consentKey;
    final /* synthetic */ boolean $isConsentOn;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpsConsentRepository$updateConsent$1$1$handleErrorCode$1(String str, boolean z10, Continuation<? super UpsConsentRepository$updateConsent$1$1$handleErrorCode$1> continuation) {
        super(2, continuation);
        this.$consentKey = str;
        this.$isConsentOn = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UpsConsentRepository$updateConsent$1$1$handleErrorCode$1(this.$consentKey, this.$isConsentOn, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        new ConsentItem(this.$consentKey, String.valueOf(this.$isConsentOn), false, null, 0L, 24, null);
        DatabaseManager.INSTANCE.getDatabase().getUpsDao();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((UpsConsentRepository$updateConsent$1$1$handleErrorCode$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
