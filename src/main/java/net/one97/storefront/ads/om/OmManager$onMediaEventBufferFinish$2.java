package net.one97.storefront.ads.om;

import com.google.android.exoplayer2.WRf.SMGb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$onMediaEventBufferFinish$2", f = "OmManager.kt", i = {}, l = {733}, m = "invokeSuspend", n = {}, s = {})
public final class OmManager$onMediaEventBufferFinish$2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $adsId;
    int label;
    final /* synthetic */ OmManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OmManager$onMediaEventBufferFinish$2(String str, OmManager omManager, Continuation<? super OmManager$onMediaEventBufferFinish$2> continuation) {
        super(2, continuation);
        this.$adsId = str;
        this.this$0 = omManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmManager$onMediaEventBufferFinish$2(this.$adsId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((OmManager$onMediaEventBufferFinish$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 != 0) {
            if (i10 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            String str = this.$adsId;
            if (str != null) {
                OmManager omManager = this.this$0;
                try {
                    com.iab.omid.library.paytm.adsession.media.AAnYcst mediaEvents = omManager.getMediaEvents(str);
                    OmManager.Companion companion = OmManager.INSTANCE;
                    companion.logMsg("onMediaEventBufferFinish called for adsID: " + str + " & mediaEvent: " + mediaEvents);
                    if (mediaEvents != null) {
                        mediaEvents.aXYSYCVY();
                        companion.logMsg("✅✅✅✅✅ Media Event Buffer Finish Fired ✅✅✅✅✅");
                    } else {
                        companion.logMsg("❌❌❌❌❌ Media Event Buffer Finish Failed as MediaEvents is null ❌❌❌❌❌");
                    }
                } catch (Exception e10) {
                    OmManager.INSTANCE.logMsg(SMGb.VtyQgvLK + e10.getMessage());
                    String message = e10.getMessage();
                    this.label = 1;
                    if (omManager.handleMediaEventExceptionCase(str, AdsSignalEventLogger.OM_MEDIA_EVENT_BUFFER_FINISH_FAILED, message, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                return null;
            }
        }
        return Unit.INSTANCE;
    }
}
