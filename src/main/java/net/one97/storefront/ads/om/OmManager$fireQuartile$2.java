package net.one97.storefront.ads.om;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;
import net.one97.storefront.ads.utils.AdsSignalEventLogger;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.ads.om.OmManager$fireQuartile$2", f = "OmManager.kt", i = {}, l = {SFMiYa.UTILITY_DEFAULT_API_REQ_CODE}, m = "invokeSuspend", n = {}, s = {})
public final class OmManager$fireQuartile$2 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $adsId;
    final /* synthetic */ AdsSignalEventLogger.Companion.VideoWidgetQuartile $quartile;
    int label;
    final /* synthetic */ OmManager this$0;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdsSignalEventLogger.Companion.VideoWidgetQuartile.values().length];
            try {
                iArr[AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_25.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_50.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_75.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdsSignalEventLogger.Companion.VideoWidgetQuartile.QUARTILE_100.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OmManager$fireQuartile$2(String str, OmManager omManager, AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile, Continuation<? super OmManager$fireQuartile$2> continuation) {
        super(2, continuation);
        this.$adsId = str;
        this.this$0 = omManager;
        this.$quartile = videoWidgetQuartile;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OmManager$fireQuartile$2(this.$adsId, this.this$0, this.$quartile, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$adsId;
            if (str == null) {
                return null;
            }
            OmManager omManager = this.this$0;
            AdsSignalEventLogger.Companion.VideoWidgetQuartile videoWidgetQuartile = this.$quartile;
            try {
                com.iab.omid.library.paytm.adsession.media.AAnYcst mediaEvents = omManager.getMediaEvents(str);
                OmManager.Companion companion = OmManager.INSTANCE;
                companion.logMsg("fireQuartile called for adsID: " + str + " & mediaEvent: " + mediaEvents + " & quartile: " + videoWidgetQuartile.getValue());
                if (mediaEvents != null) {
                    int i11 = WhenMappings.$EnumSwitchMapping$0[videoWidgetQuartile.ordinal()];
                    if (i11 == 1) {
                        mediaEvents.oZ7qYn();
                    } else if (i11 == 2) {
                        mediaEvents.rjljd6i();
                    } else if (i11 == 3) {
                        mediaEvents.uTIfLNK0();
                    } else {
                        if (i11 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        mediaEvents.zDWsfFRp();
                    }
                    companion.logMsg("✅✅✅✅✅ Quartile Event Fired for " + videoWidgetQuartile + " ✅✅✅✅✅");
                } else {
                    companion.logMsg("❌❌❌❌❌ Quartile Event Failed for " + videoWidgetQuartile + " as MediaEvents is null ❌❌❌❌❌");
                }
            } catch (Exception e10) {
                OmManager.INSTANCE.logMsg("fireQuartile exception: " + e10.getMessage());
                String str2 = videoWidgetQuartile.getValue() + AdsSignalEventLogger.FAILED_;
                this.label = 1;
                if (omManager.handleMediaEventExceptionCase(str, str2, "e.message", this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((OmManager$fireQuartile$2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
