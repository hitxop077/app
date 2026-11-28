package net.one97.storefront.view.viewholder;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1", f = "SFReminderBaseVH.kt", i = {}, l = {58, 63}, m = "invokeSuspend", n = {}, s = {})
public final class SFReminderBaseVH$refreshReminder$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $it;
    int label;
    final /* synthetic */ SFReminderBaseVH this$0;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$1", f = "SFReminderBaseVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ SFReminderBaseVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SFReminderBaseVH sFReminderBaseVH, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sFReminderBaseVH;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SFReminderBaseVH sFReminderBaseVH = this.this$0;
            View view = sFReminderBaseVH.getView();
            Intrinsics.checkNotNull(view);
            sFReminderBaseVH.removeWidget(view);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$2", f = "SFReminderBaseVH.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<Item> $filteredList;
        final /* synthetic */ View $it;
        int label;
        final /* synthetic */ SFReminderBaseVH this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SFReminderBaseVH sFReminderBaseVH, ArrayList<Item> arrayList, View view, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = sFReminderBaseVH;
            this.$filteredList = arrayList;
            this.$it = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$filteredList, this.$it, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.updateItemsAfterRefreshReminder(this.$filteredList, this.$it);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFReminderBaseVH$refreshReminder$1$1(SFReminderBaseVH sFReminderBaseVH, View view, Continuation<? super SFReminderBaseVH$refreshReminder$1$1> continuation) {
        super(2, continuation);
        this.this$0 = sFReminderBaseVH;
        this.$it = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SFReminderBaseVH$refreshReminder$1$1(this.this$0, this.$it, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0092, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r8, r1, r7) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00bc, code lost:
    
        if (kotlinx.coroutines.HicDZW.dUI84(r1, r2, r7) == r0) goto L25;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L20
            if (r1 == r2) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lbf
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L95
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            net.one97.storefront.view.viewholder.SFReminderBaseVH r8 = r7.this$0
            java.util.ArrayList r8 = r8.getReminderItemList()
            r1 = 0
            r4 = 0
            if (r8 == 0) goto L46
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L34
            goto L46
        L34:
            net.one97.storefront.view.viewholder.SFReminderBaseVH r8 = r7.this$0
            net.one97.storefront.view.viewholder.SFReminderBaseVH.access$getTAG$p(r8)
            net.one97.storefront.utils.RecoUtils$Companion r8 = net.one97.storefront.utils.RecoUtils.INSTANCE
            net.one97.storefront.view.viewholder.SFReminderBaseVH r5 = r7.this$0
            java.util.ArrayList r5 = r5.getReminderItemList()
            java.util.ArrayList r8 = net.one97.storefront.utils.RecoUtils.Companion.getFilterItemListInternal$default(r8, r5, r1, r3, r4)
            goto L65
        L46:
            net.one97.storefront.view.viewholder.SFReminderBaseVH r8 = r7.this$0
            net.one97.storefront.view.viewholder.SFReminderBaseVH.access$getTAG$p(r8)
            net.one97.storefront.utils.RecoUtils r8 = new net.one97.storefront.utils.RecoUtils
            r8.<init>()
            net.one97.storefront.modal.sfcommon.View r5 = r7.$it
            java.util.List<net.one97.storefront.modal.sfcommon.Item> r5 = r5.mItems
            java.lang.String r6 = "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            java.util.ArrayList r8 = r8.getReminderItemTypeList(r5)
            net.one97.storefront.utils.RecoUtils$Companion r5 = net.one97.storefront.utils.RecoUtils.INSTANCE
            java.util.ArrayList r8 = net.one97.storefront.utils.RecoUtils.Companion.getFilterItemListInternal$default(r5, r8, r1, r3, r4)
        L65:
            net.one97.storefront.view.viewholder.SFReminderBaseVH r1 = r7.this$0
            net.one97.storefront.view.viewholder.SFReminderBaseVH.access$getTAG$p(r1)
            r8.size()
            int r1 = r8.size()
            if (r1 != 0) goto L9b
            net.one97.storefront.view.viewholder.SFReminderBaseVH r8 = r7.this$0
            net.one97.storefront.view.viewholder.SFReminderBaseVH.access$getTAG$p(r8)
            net.one97.storefront.view.viewholder.SFReminderBaseVH r8 = r7.this$0
            net.one97.storefront.client.internal.SFFluxManager r8 = net.one97.storefront.view.viewholder.SFReminderBaseVH.access$getSfFluxManager$p(r8)
            java.util.Objects.toString(r8)
            kotlinx.coroutines.MNBnd r8 = kotlinx.coroutines.Q5YIo.eLbhX59K()
            net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$1 r1 = new net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$1
            net.one97.storefront.view.viewholder.SFReminderBaseVH r3 = r7.this$0
            r1.<init>(r3, r4)
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.HicDZW.dUI84(r8, r1, r7)
            if (r8 != r0) goto L95
            goto Lbe
        L95:
            net.one97.storefront.view.viewholder.SFReminderBaseVH r8 = r7.this$0
            net.one97.storefront.view.viewholder.SFReminderBaseVH.access$unregisterFluxManager(r8)
            goto Lbf
        L9b:
            net.one97.storefront.view.viewholder.SFReminderBaseVH r1 = r7.this$0
            net.one97.storefront.view.viewholder.SFReminderBaseVH.access$getTAG$p(r1)
            net.one97.storefront.view.viewholder.SFReminderBaseVH r1 = r7.this$0
            net.one97.storefront.client.internal.SFFluxManager r1 = net.one97.storefront.view.viewholder.SFReminderBaseVH.access$getSfFluxManager$p(r1)
            java.util.Objects.toString(r1)
            kotlinx.coroutines.MNBnd r1 = kotlinx.coroutines.Q5YIo.eLbhX59K()
            net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$2 r2 = new net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1$2
            net.one97.storefront.view.viewholder.SFReminderBaseVH r5 = r7.this$0
            net.one97.storefront.modal.sfcommon.View r6 = r7.$it
            r2.<init>(r5, r8, r6, r4)
            r7.label = r3
            java.lang.Object r8 = kotlinx.coroutines.HicDZW.dUI84(r1, r2, r7)
            if (r8 != r0) goto Lbf
        Lbe:
            return r0
        Lbf:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.SFReminderBaseVH$refreshReminder$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
        return ((SFReminderBaseVH$refreshReminder$1$1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
