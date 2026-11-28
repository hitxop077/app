package net.one97.storefront.view.viewholder;

import android.content.Context;
import androidx.compose.ui.platform.ComposeView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.customviews.RecoBottomSheetFragment;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.view.viewholde.BillReminderComposeComponents;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lnet/one97/storefront/view/viewholder/BillReminderComposeManager;", "Lnet/one97/storefront/customviews/RecoBottomSheetFragment$OnDismissActionListener;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "baseVh", "Lnet/one97/storefront/modal/sfcommon/View;", "subView", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "items", "", "isCacheResponse", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "smartRemainderListener", "<init>", "(Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;ZLnet/one97/storefront/view/actions/SmartRemainderListener;)V", "", "position", "", "onItemClosed", "(I)V", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "setupComposeView", "(Landroidx/compose/ui/platform/ComposeView;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "pos", "onActionPressed", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/modal/sfcommon/View;", "Ljava/util/List;", "Z", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "Landroidx/compose/runtime/FjjWA4N;", "_items", "Landroidx/compose/runtime/FjjWA4N;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BillReminderComposeManager implements RecoBottomSheetFragment.OnDismissActionListener {
    public static final int $stable = 8;
    private final androidx.compose.runtime.FjjWA4N _items;
    private final ClickableRVChildViewHolder baseVh;
    private final boolean isCacheResponse;
    private List<Item> items;
    private final SmartRemainderListener smartRemainderListener;
    private final View subView;

    public BillReminderComposeManager(ClickableRVChildViewHolder baseVh, View subView, List<Item> items, boolean z10, SmartRemainderListener smartRemainderListener) {
        Intrinsics.checkNotNullParameter(baseVh, "baseVh");
        Intrinsics.checkNotNullParameter(subView, "subView");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(smartRemainderListener, "smartRemainderListener");
        this.baseVh = baseVh;
        this.subView = subView;
        this.items = items;
        this.isCacheResponse = z10;
        this.smartRemainderListener = smartRemainderListener;
        this._items = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(items, null, 2, null);
    }

    private final void onItemClosed(int position) {
        if (position < 0 || position >= ((List) this._items.getValue()).size()) {
            return;
        }
        this.smartRemainderListener.updateAdapter(position);
        Item item = (Item) ((List) this._items.getValue()).get(position);
        Iterable iterable = (Iterable) this._items.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (!Intrinsics.areEqual(((Item) obj).getUniqueId(), item.getUniqueId())) {
                arrayList.add(obj);
            }
        }
        List<Item> mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        this._items.setValue(mutableList);
        this.items = mutableList;
    }

    @Override // net.one97.storefront.customviews.RecoBottomSheetFragment.OnDismissActionListener
    public void onActionPressed(int pos) {
        onItemClosed(pos);
    }

    public final void setupComposeView(ComposeView composeView, final CustomAction customAction) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
        this.items.size();
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-179103105, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.BillReminderComposeManager$setupComposeView$1$1

            /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.BillReminderComposeManager$setupComposeView$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                final /* synthetic */ CustomAction $customAction;
                final /* synthetic */ BillReminderComposeManager this$0;

                public AnonymousClass1(BillReminderComposeManager billReminderComposeManager, CustomAction customAction) {
                    this.this$0 = billReminderComposeManager;
                    this.$customAction = customAction;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1(BillReminderComposeManager billReminderComposeManager, CustomAction customAction, Item item, int i10, String event) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(event, "event");
                    Objects.toString(item);
                    ((Item) billReminderComposeManager.items.get(i10)).setGparentPos(billReminderComposeManager.subView.getParentPos());
                    ClickableRVChildViewHolder clickableRVChildViewHolder = billReminderComposeManager.baseVh;
                    HashMap map = new HashMap();
                    map.put(SFConstants.WIDGET_BIND_POSITION, 0);
                    clickableRVChildViewHolder.setGAData(map);
                    if (StringsKt.equals(SFConstants.GA, event, true)) {
                        if (CollectionsKt.getOrNull(billReminderComposeManager.items, i10) != null) {
                            billReminderComposeManager.baseVh.handleGAImpression((Item) billReminderComposeManager.items.get(i10), 0);
                        }
                    } else if (StringsKt.equals(SFConstants.CLICK, event, true)) {
                        if (CollectionsKt.getOrNull(billReminderComposeManager.items, i10) != null) {
                            billReminderComposeManager.baseVh.handleDeepLink((Item) billReminderComposeManager.items.get(i10), 0);
                        }
                    } else if (StringsKt.equals("long", event, true) && StringsKt.equals(SFConstants.RECCO_TYPE, item.getItemType(), true)) {
                        billReminderComposeManager.baseVh.dismissTooltipOnViewAllClick();
                        RecoUtils recoUtils = new RecoUtils();
                        Context context = billReminderComposeManager.baseVh.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        List list = billReminderComposeManager.items;
                        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type java.util.ArrayList<net.one97.storefront.modal.sfcommon.Item>");
                        recoUtils.openDismissalBottomSheet(context, (ArrayList) list, i10, billReminderComposeManager, customAction);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                    invoke(sFMiYa, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(482105946, i10, -1, "net.one97.storefront.view.viewholder.BillReminderComposeManager.setupComposeView.<anonymous>.<anonymous>.<anonymous> (BillReminderComposeManager.kt:42)");
                    }
                    BillReminderComposeComponents billReminderComposeComponents = BillReminderComposeComponents.INSTANCE;
                    com.google.common.collect.UhFXwfhx uhFXwfhxCopyOf = com.google.common.collect.UhFXwfhx.copyOf((Collection) this.this$0._items.getValue());
                    Intrinsics.checkNotNullExpressionValue(uhFXwfhxCopyOf, "copyOf(...)");
                    View view = this.this$0.subView;
                    boolean z10 = this.this$0.isCacheResponse;
                    CustomAction customAction = this.$customAction;
                    sFMiYa.rJCQt16(-624961838);
                    boolean zANB31q = sFMiYa.aNB31q(this.this$0) | sFMiYa.aNB31q(this.$customAction);
                    final BillReminderComposeManager billReminderComposeManager = this.this$0;
                    final CustomAction customAction2 = this.$customAction;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x006b: CONSTRUCTOR (r2v1 'objSgXstV' java.lang.Object) = 
                              (r0v4 'billReminderComposeManager' net.one97.storefront.view.viewholder.BillReminderComposeManager A[DONT_INLINE])
                              (r1v1 'customAction2' net.one97.storefront.widgets.callback.CustomAction A[DONT_INLINE])
                             A[MD:(net.one97.storefront.view.viewholder.BillReminderComposeManager, net.one97.storefront.widgets.callback.CustomAction):void (m)] (LINE:12) call: net.one97.storefront.view.viewholder.Bv3FS.<init>(net.one97.storefront.view.viewholder.BillReminderComposeManager, net.one97.storefront.widgets.callback.CustomAction):void type: CONSTRUCTOR in method: net.one97.storefront.view.viewholder.BillReminderComposeManager$setupComposeView$1$1.1.invoke(androidx.compose.runtime.SFMiYa, int):void, file: classes5.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: net.one97.storefront.view.viewholder.Bv3FS, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            this = this;
                            r0 = r13 & 3
                            r1 = 2
                            if (r0 != r1) goto L10
                            boolean r0 = r12.aXYSYCVY()
                            if (r0 != 0) goto Lc
                            goto L10
                        Lc:
                            r12.qLLw0g()
                            return
                        L10:
                            boolean r0 = androidx.compose.runtime.Gyx10a.d3penA()
                            if (r0 == 0) goto L1f
                            r0 = -1
                            java.lang.String r1 = "net.one97.storefront.view.viewholder.BillReminderComposeManager.setupComposeView.<anonymous>.<anonymous>.<anonymous> (BillReminderComposeManager.kt:42)"
                            r2 = 482105946(0x1cbc5a5a, float:1.2464152E-21)
                            androidx.compose.runtime.Gyx10a.rrOpSI(r2, r13, r0, r1)
                        L1f:
                            net.one97.storefront.view.viewholde.BillReminderComposeComponents r3 = net.one97.storefront.view.viewholde.BillReminderComposeComponents.INSTANCE
                            net.one97.storefront.view.viewholder.BillReminderComposeManager r13 = r11.this$0
                            androidx.compose.runtime.FjjWA4N r13 = net.one97.storefront.view.viewholder.BillReminderComposeManager.access$get_items$p(r13)
                            java.lang.Object r13 = r13.getValue()
                            java.util.Collection r13 = (java.util.Collection) r13
                            com.google.common.collect.UhFXwfhx r4 = com.google.common.collect.UhFXwfhx.copyOf(r13)
                            java.lang.String r13 = "copyOf(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r13)
                            net.one97.storefront.view.viewholder.BillReminderComposeManager r13 = r11.this$0
                            net.one97.storefront.modal.sfcommon.View r5 = net.one97.storefront.view.viewholder.BillReminderComposeManager.access$getSubView$p(r13)
                            net.one97.storefront.view.viewholder.BillReminderComposeManager r13 = r11.this$0
                            boolean r6 = net.one97.storefront.view.viewholder.BillReminderComposeManager.access$isCacheResponse$p(r13)
                            net.one97.storefront.widgets.callback.CustomAction r7 = r11.$customAction
                            r13 = -624961838(0xffffffffdabfd6d2, float:-2.699896E16)
                            r12.rJCQt16(r13)
                            net.one97.storefront.view.viewholder.BillReminderComposeManager r13 = r11.this$0
                            boolean r13 = r12.aNB31q(r13)
                            net.one97.storefront.widgets.callback.CustomAction r0 = r11.$customAction
                            boolean r0 = r12.aNB31q(r0)
                            r13 = r13 | r0
                            net.one97.storefront.view.viewholder.BillReminderComposeManager r0 = r11.this$0
                            net.one97.storefront.widgets.callback.CustomAction r1 = r11.$customAction
                            java.lang.Object r2 = r12.sgXstV()
                            if (r13 != 0) goto L69
                            androidx.compose.runtime.SFMiYa$MY3jR r13 = androidx.compose.runtime.SFMiYa.eszJ2B0a
                            java.lang.Object r13 = r13.eszJ2B0a()
                            if (r2 != r13) goto L71
                        L69:
                            net.one97.storefront.view.viewholder.Bv3FS r2 = new net.one97.storefront.view.viewholder.Bv3FS
                            r2.<init>(r0, r1)
                            r12.z3luKc(r2)
                        L71:
                            r8 = r2
                            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
                            r12.uYRSwDm()
                            int r13 = net.one97.storefront.widgets.callback.CustomAction.$stable
                            int r13 = r13 << 9
                            r0 = 196608(0x30000, float:2.75506E-40)
                            r10 = r13 | r0
                            r9 = r12
                            r3.BillReminderContent(r4, r5, r6, r7, r8, r9, r10)
                            boolean r12 = androidx.compose.runtime.Gyx10a.d3penA()
                            if (r12 == 0) goto L8c
                            androidx.compose.runtime.Gyx10a.m7KrVcu()
                        L8c:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.BillReminderComposeManager$setupComposeView$1$1.AnonymousClass1.invoke(androidx.compose.runtime.SFMiYa, int):void");
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                    invoke(sFMiYa, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-179103105, i10, -1, "net.one97.storefront.view.viewholder.BillReminderComposeManager.setupComposeView.<anonymous>.<anonymous> (BillReminderComposeManager.kt:40)");
                    }
                    BillReminderComposeManagerKt.BillReminderTheme(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(482105946, true, new AnonymousClass1(this.this$0, customAction), sFMiYa, 54), sFMiYa, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }));
        }
    }
