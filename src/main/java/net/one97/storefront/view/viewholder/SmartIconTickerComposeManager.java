package net.one97.storefront.view.viewholder;

import androidx.compose.ui.platform.ComposeView;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J \u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartIconTickerComposeManager;", "", "baseVh", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "subView", "Lnet/one97/storefront/modal/sfcommon/View;", "items", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "<init>", "(Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;)V", "setupComposeView", "", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "handleItemEvent", TooltipItemAddressModel.TYPE_ITEM, "position", "", GAUtil.EVENT, "", "handleCtaClick", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconTickerComposeManager {
    private static final String TAG = "SmartIconTickerManager";
    private final ClickableRVChildViewHolder baseVh;
    private final List<Item> items;
    private final View subView;
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public SmartIconTickerComposeManager(ClickableRVChildViewHolder baseVh, View subView, List<? extends Item> items) {
        Intrinsics.checkNotNullParameter(baseVh, "baseVh");
        Intrinsics.checkNotNullParameter(subView, "subView");
        Intrinsics.checkNotNullParameter(items, "items");
        this.baseVh = baseVh;
        this.subView = subView;
        this.items = items;
    }

    private final void handleCtaClick(Item item, int position) {
        ItemCTA cta = item.getCta();
        if (cta == null) {
            return;
        }
        cta.getLabel();
        cta.getUrl();
        Item item2 = new Item();
        item2.setUrl(cta.getUrl());
        item2.setmName(cta.getLabel());
        item2.setUrlType(cta.getUrlType());
        item2.setmId(item.getmId());
        item2.setGparentPos(this.subView.getParentPos());
        item2.setBannerId(item.getBannerId());
        item2.setStorefrontUiType(item.getStorefrontUiType());
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.baseVh;
        HashMap map = new HashMap();
        map.put(SFConstants.WIDGET_BIND_POSITION, 0);
        clickableRVChildViewHolder.setGAData(map);
        this.baseVh.handleDeepLink(item2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleItemEvent(Item item, int position, String event) {
        item.getmName();
        item.setGparentPos(this.subView.getParentPos());
        ClickableRVChildViewHolder clickableRVChildViewHolder = this.baseVh;
        HashMap map = new HashMap();
        map.put(SFConstants.WIDGET_BIND_POSITION, 0);
        clickableRVChildViewHolder.setGAData(map);
        if (StringsKt.equals(SFConstants.GA, event, true)) {
            if (CollectionsKt.getOrNull(this.items, position) != null) {
                this.baseVh.handleGAImpression(this.items.get(position), 0);
            }
        } else {
            if (!StringsKt.equals(SFConstants.CLICK, event, true) || CollectionsKt.getOrNull(this.items, position) == null) {
                return;
            }
            this.baseVh.handleDeepLink(this.items.get(position), 0);
        }
    }

    public final void setupComposeView(ComposeView composeView, final CustomAction customAction) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
        this.items.size();
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(855339731, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SmartIconTickerComposeManager$setupComposeView$1$1

            /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartIconTickerComposeManager$setupComposeView$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                final /* synthetic */ CustomAction $customAction;
                final /* synthetic */ SmartIconTickerComposeManager this$0;

                public AnonymousClass1(SmartIconTickerComposeManager smartIconTickerComposeManager, CustomAction customAction) {
                    this.this$0 = smartIconTickerComposeManager;
                    this.$customAction = customAction;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(SmartIconTickerComposeManager smartIconTickerComposeManager, Item item, int i10, String event) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(event, "event");
                    smartIconTickerComposeManager.handleItemEvent(item, i10, event);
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
                        androidx.compose.runtime.Gyx10a.rrOpSI(-797184535, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeManager.setupComposeView.<anonymous>.<anonymous>.<anonymous> (SmartIconTickerComposeManager.kt:30)");
                    }
                    SmartIconTickerComposeComponents smartIconTickerComposeComponents = SmartIconTickerComposeComponents.INSTANCE;
                    com.google.common.collect.UhFXwfhx uhFXwfhxCopyOf = com.google.common.collect.UhFXwfhx.copyOf((Collection) this.this$0.items);
                    Intrinsics.checkNotNullExpressionValue(uhFXwfhxCopyOf, "copyOf(...)");
                    CustomAction customAction = this.$customAction;
                    sFMiYa.rJCQt16(-1701071244);
                    boolean zANB31q = sFMiYa.aNB31q(this.this$0);
                    final SmartIconTickerComposeManager smartIconTickerComposeManager = this.this$0;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0052: CONSTRUCTOR (r1v2 'objSgXstV' java.lang.Object) = 
                              (r0v2 'smartIconTickerComposeManager' net.one97.storefront.view.viewholder.SmartIconTickerComposeManager A[DONT_INLINE])
                             A[MD:(net.one97.storefront.view.viewholder.SmartIconTickerComposeManager):void (m)] (LINE:10) call: net.one97.storefront.view.viewholder.SQB1Upd.<init>(net.one97.storefront.view.viewholder.SmartIconTickerComposeManager):void type: CONSTRUCTOR in method: net.one97.storefront.view.viewholder.SmartIconTickerComposeManager$setupComposeView$1$1.1.invoke(androidx.compose.runtime.SFMiYa, int):void, file: classes5.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: net.one97.storefront.view.viewholder.SQB1Upd, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            this = this;
                            r0 = r11 & 3
                            r1 = 2
                            if (r0 != r1) goto L10
                            boolean r0 = r10.aXYSYCVY()
                            if (r0 != 0) goto Lc
                            goto L10
                        Lc:
                            r10.qLLw0g()
                            return
                        L10:
                            boolean r0 = androidx.compose.runtime.Gyx10a.d3penA()
                            if (r0 == 0) goto L1f
                            r0 = -1
                            java.lang.String r1 = "net.one97.storefront.view.viewholder.SmartIconTickerComposeManager.setupComposeView.<anonymous>.<anonymous>.<anonymous> (SmartIconTickerComposeManager.kt:30)"
                            r2 = -797184535(0xffffffffd07bede9, float:-1.6906692E10)
                            androidx.compose.runtime.Gyx10a.rrOpSI(r2, r11, r0, r1)
                        L1f:
                            net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents r3 = net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.INSTANCE
                            net.one97.storefront.view.viewholder.SmartIconTickerComposeManager r11 = r9.this$0
                            java.util.List r11 = net.one97.storefront.view.viewholder.SmartIconTickerComposeManager.access$getItems$p(r11)
                            java.util.Collection r11 = (java.util.Collection) r11
                            com.google.common.collect.UhFXwfhx r4 = com.google.common.collect.UhFXwfhx.copyOf(r11)
                            java.lang.String r11 = "copyOf(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r11)
                            net.one97.storefront.widgets.callback.CustomAction r5 = r9.$customAction
                            r11 = -1701071244(0xffffffff9a9bb674, float:-6.4401266E-23)
                            r10.rJCQt16(r11)
                            net.one97.storefront.view.viewholder.SmartIconTickerComposeManager r11 = r9.this$0
                            boolean r11 = r10.aNB31q(r11)
                            net.one97.storefront.view.viewholder.SmartIconTickerComposeManager r0 = r9.this$0
                            java.lang.Object r1 = r10.sgXstV()
                            if (r11 != 0) goto L50
                            androidx.compose.runtime.SFMiYa$MY3jR r11 = androidx.compose.runtime.SFMiYa.eszJ2B0a
                            java.lang.Object r11 = r11.eszJ2B0a()
                            if (r1 != r11) goto L58
                        L50:
                            net.one97.storefront.view.viewholder.SQB1Upd r1 = new net.one97.storefront.view.viewholder.SQB1Upd
                            r1.<init>(r0)
                            r10.z3luKc(r1)
                        L58:
                            r6 = r1
                            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
                            r10.uYRSwDm()
                            int r11 = net.one97.storefront.widgets.callback.CustomAction.$stable
                            int r11 = r11 << 3
                            r8 = r11 | 3072(0xc00, float:4.305E-42)
                            r7 = r10
                            r3.SmartIconTickerContent(r4, r5, r6, r7, r8)
                            boolean r10 = androidx.compose.runtime.Gyx10a.d3penA()
                            if (r10 == 0) goto L71
                            androidx.compose.runtime.Gyx10a.m7KrVcu()
                        L71:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.SmartIconTickerComposeManager$setupComposeView$1$1.AnonymousClass1.invoke(androidx.compose.runtime.SFMiYa, int):void");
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
                        androidx.compose.runtime.Gyx10a.rrOpSI(855339731, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeManager.setupComposeView.<anonymous>.<anonymous> (SmartIconTickerComposeManager.kt:29)");
                    }
                    SmartIconTickerComposeManagerKt.SmartIconTickerTheme(androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-797184535, true, new AnonymousClass1(this.this$0, customAction), sFMiYa, 54), sFMiYa, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }));
        }
    }
