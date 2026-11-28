package net.one97.storefront.ads.utils;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.ads.utils.AdsViewability$recheckViewabilityOnExistingAdsView$1", f = "AdsViewability.kt", i = {}, l = {49, 55}, m = "invokeSuspend", n = {}, s = {})
public final class AdsViewability$recheckViewabilityOnExistingAdsView$1 extends SuspendLambda implements Function2<QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $screenName;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdsViewability$recheckViewabilityOnExistingAdsView$1(String str, Continuation<? super AdsViewability$recheckViewabilityOnExistingAdsView$1> continuation) {
        super(2, continuation);
        this.$screenName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdsViewability$recheckViewabilityOnExistingAdsView$1(this.$screenName, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:7:0x0012, B:35:0x00c6, B:37:0x00cc, B:14:0x002a, B:23:0x006e, B:20:0x0059, B:22:0x005f, B:25:0x0074, B:17:0x0032, B:19:0x0043, B:28:0x008c, B:30:0x00ac, B:34:0x00be, B:33:0x00b9, B:40:0x00e2), top: B:45:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0074 A[Catch: Exception -> 0x0017, TryCatch #0 {Exception -> 0x0017, blocks: (B:7:0x0012, B:35:0x00c6, B:37:0x00cc, B:14:0x002a, B:23:0x006e, B:20:0x0059, B:22:0x005f, B:25:0x0074, B:17:0x0032, B:19:0x0043, B:28:0x008c, B:30:0x00ac, B:34:0x00be, B:33:0x00b9, B:40:0x00e2), top: B:45:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:? A[LOOP:1: B:23:0x006e->B:53:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005f -> B:23:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.ads.utils.AdsViewability$recheckViewabilityOnExistingAdsView$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((AdsViewability$recheckViewabilityOnExistingAdsView$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
