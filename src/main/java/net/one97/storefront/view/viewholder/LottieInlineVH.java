package net.one97.storefront.view.viewholder;

import android.graphics.Color;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.LytLottieInlineBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u001a\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lnet/one97/storefront/view/viewholder/LottieInlineVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/LytLottieInlineBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LytLottieInlineBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "container", "Landroid/widget/FrameLayout;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "applyContainerMargins", "viewClass", "", "cornerRadiusPx", "", "applyCornerRadiusOutline", "applyContainerBgColor", "bgColorHex", "parseAspectRatio", "", "ratioStr", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LottieInlineVH extends ClickableRVChildViewHolder {
    private static final float DEFAULT_ASPECT_RATIO = 7.02f;
    private static final int HOME_MARGIN_LEFT_RIGHT_DP = 12;
    private static final int HOME_MARGIN_TOP_BOTTOM_DP = 6;
    private static final String KEY_LOTTIE_URL = "lottie_url";
    private static final String TAG = "LottieInlineVH";
    private final ComposeView composeView;
    private final FrameLayout container;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final LytLottieInlineBinding viewBinding;
    public static final int $stable = 8;

    private final void applyContainerBgColor(String bgColorHex) {
        String str;
        if (bgColorHex == null || StringsKt.isBlank(bgColorHex)) {
            return;
        }
        try {
            if (StringsKt.startsWith$default(bgColorHex, "#", false, 2, (Object) null)) {
                str = bgColorHex;
            } else {
                str = "#" + bgColorHex;
            }
            this.container.setBackgroundColor(Color.parseColor(str));
        } catch (Exception e10) {
            LogUtils.e(TAG, "Invalid bg_color: " + bgColorHex, e10);
        }
    }

    private final void applyContainerMargins(String viewClass, int cornerRadiusPx) {
        ViewGroup.LayoutParams layoutParams = this.composeView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams == null) {
            return;
        }
        boolean zEquals = StringsKt.equals(ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE, viewClass, true);
        boolean zEquals2 = StringsKt.equals("home", viewClass, true);
        if (zEquals) {
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            this.composeView.setOutlineProvider(ViewOutlineProvider.BOUNDS);
            this.composeView.setClipToOutline(false);
        } else if (zEquals2) {
            marginLayoutParams.setMarginStart(p497q7.LNd998w.osx7Pl0E(16));
            marginLayoutParams.setMarginEnd(p497q7.LNd998w.osx7Pl0E(16));
            marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(6);
            marginLayoutParams.bottomMargin = p497q7.LNd998w.osx7Pl0E(6);
            applyCornerRadiusOutline(cornerRadiusPx);
        } else {
            marginLayoutParams.setMarginStart(p497q7.LNd998w.osx7Pl0E(16));
            marginLayoutParams.setMarginEnd(p497q7.LNd998w.osx7Pl0E(16));
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            marginLayoutParams.topMargin = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
            marginLayoutParams.bottomMargin = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
            applyCornerRadiusOutline(cornerRadiusPx);
        }
        this.composeView.setLayoutParams(marginLayoutParams);
    }

    private final void applyCornerRadiusOutline(int cornerRadiusPx) {
        final float f10 = cornerRadiusPx;
        this.composeView.setOutlineProvider(new ViewOutlineProvider() { // from class: net.one97.storefront.view.viewholder.LottieInlineVH.applyCornerRadiusOutline.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), f10);
            }
        });
        this.composeView.setClipToOutline(cornerRadiusPx > 0);
    }

    private final float parseAspectRatio(String ratioStr) {
        if (ratioStr != null && !StringsKt.isBlank(ratioStr)) {
            try {
                float f10 = Float.parseFloat(ratioStr);
                return f10 > 0.0f ? f10 : DEFAULT_ASPECT_RATIO;
            } catch (NumberFormatException e10) {
                LogUtils.e(TAG, "Invalid aspect ratio: " + ratioStr, e10);
            }
        }
        return DEFAULT_ASPECT_RATIO;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(view);
        if (view == null) {
            return;
        }
        List<Item> items = view.getItems();
        List<Item> list = items;
        if (list == null || list.isEmpty()) {
            this.composeView.setContent(ComposableSingletons$LottieInlineVHKt.INSTANCE.m2094getLambda1$storefront_release());
            return;
        }
        final Item item = items.get(0);
        final boolean z10 = !StringUtils.isEmpty(item.getUrl());
        SFJsonObject customProperties = item.getCustomProperties();
        final String string = customProperties != null ? customProperties.getString("lottie_url") : null;
        final String str = item.getmImageUrl();
        MetaLayout metaLayout = view.getmMetaLayout();
        final float aspectRatio = parseAspectRatio(metaLayout != null ? metaLayout.getAspectRatio() : null);
        String bgColor = metaLayout != null ? metaLayout.getBgColor() : null;
        SFJsonObject propertiesMap = view.getPropertiesMap();
        final boolean z11 = propertiesMap != null ? propertiesMap.getBoolean(SFConstants.LOOP) : false;
        String className = view.getClassName();
        final int iResolveLottieInlineCornerRadiusPx = LottieInlineVHKt.resolveLottieInlineCornerRadiusPx(StringsKt.equals(ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE, className, true), this, item);
        applyContainerMargins(className, iResolveLottieInlineCornerRadiusPx);
        applyContainerBgColor(bgColor);
        ComposeView composeView = this.composeView;
        composeView.setViewCompositionStrategy(androidx.compose.ui.platform.A1EmNsWL.N1vNRFSd.aXYSYCVY);
        composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-321660328, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.LottieInlineVH$doBinding$1$1

            /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.LottieInlineVH$doBinding$1$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: Obfuscated */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public static final class AnonymousClass1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                final /* synthetic */ float $aspectRatio;
                final /* synthetic */ int $cornerRadiusPx;
                final /* synthetic */ Item $firstItem;
                final /* synthetic */ boolean $hasClickableUrl;
                final /* synthetic */ String $imageUrl;
                final /* synthetic */ boolean $isLoop;
                final /* synthetic */ String $lottieUrl;
                final /* synthetic */ LottieInlineVH this$0;

                public AnonymousClass1(String str, String str2, float f10, boolean z10, boolean z11, int i10, LottieInlineVH lottieInlineVH, Item item) {
                    this.$lottieUrl = str;
                    this.$imageUrl = str2;
                    this.$aspectRatio = f10;
                    this.$isLoop = z10;
                    this.$hasClickableUrl = z11;
                    this.$cornerRadiusPx = i10;
                    this.this$0 = lottieInlineVH;
                    this.$firstItem = item;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(LottieInlineVH lottieInlineVH, Item item) {
                    lottieInlineVH.handleDeepLink(item, 0);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(LottieInlineVH lottieInlineVH, Item item) {
                    lottieInlineVH.handleGAImpression(item, 0);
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
                        androidx.compose.runtime.Gyx10a.rrOpSI(672544173, i10, -1, "net.one97.storefront.view.viewholder.LottieInlineVH.doBinding.<anonymous>.<anonymous>.<anonymous> (LottieInlineVH.kt:97)");
                    }
                    String str = this.$lottieUrl;
                    String str2 = this.$imageUrl;
                    float f10 = this.$aspectRatio;
                    boolean z10 = this.$isLoop;
                    boolean z11 = this.$hasClickableUrl;
                    int i11 = this.$cornerRadiusPx;
                    sFMiYa.rJCQt16(1794858886);
                    boolean zANB31q = sFMiYa.aNB31q(this.this$0) | sFMiYa.aNB31q(this.$firstItem);
                    final LottieInlineVH lottieInlineVH = this.this$0;
                    final Item item = this.$firstItem;
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0052: CONSTRUCTOR (r2v1 'objSgXstV' java.lang.Object) = 
                              (r0v4 'lottieInlineVH' net.one97.storefront.view.viewholder.LottieInlineVH A[DONT_INLINE])
                              (r1v1 'item' net.one97.storefront.modal.sfcommon.Item A[DONT_INLINE])
                             A[MD:(net.one97.storefront.view.viewholder.LottieInlineVH, net.one97.storefront.modal.sfcommon.Item):void (m)] (LINE:14) call: net.one97.storefront.view.viewholder.VaiTyLF.<init>(net.one97.storefront.view.viewholder.LottieInlineVH, net.one97.storefront.modal.sfcommon.Item):void type: CONSTRUCTOR in method: net.one97.storefront.view.viewholder.LottieInlineVH$doBinding$1$1.1.invoke(androidx.compose.runtime.SFMiYa, int):void, file: classes5.dex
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
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: net.one97.storefront.view.viewholder.VaiTyLF, state: NOT_LOADED
                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                            	... 25 more
                            */
                        /*
                            this = this;
                            r0 = r15 & 3
                            r1 = 2
                            if (r0 != r1) goto L10
                            boolean r0 = r14.aXYSYCVY()
                            if (r0 != 0) goto Lc
                            goto L10
                        Lc:
                            r14.qLLw0g()
                            return
                        L10:
                            boolean r0 = androidx.compose.runtime.Gyx10a.d3penA()
                            if (r0 == 0) goto L1f
                            r0 = -1
                            java.lang.String r1 = "net.one97.storefront.view.viewholder.LottieInlineVH.doBinding.<anonymous>.<anonymous>.<anonymous> (LottieInlineVH.kt:97)"
                            r2 = 672544173(0x281635ad, float:8.338312E-15)
                            androidx.compose.runtime.Gyx10a.rrOpSI(r2, r15, r0, r1)
                        L1f:
                            java.lang.String r3 = r13.$lottieUrl
                            java.lang.String r4 = r13.$imageUrl
                            float r5 = r13.$aspectRatio
                            boolean r6 = r13.$isLoop
                            boolean r7 = r13.$hasClickableUrl
                            int r8 = r13.$cornerRadiusPx
                            r15 = 1794858886(0x6afb5f86, float:1.5194574E26)
                            r14.rJCQt16(r15)
                            net.one97.storefront.view.viewholder.LottieInlineVH r15 = r13.this$0
                            boolean r15 = r14.aNB31q(r15)
                            net.one97.storefront.modal.sfcommon.Item r0 = r13.$firstItem
                            boolean r0 = r14.aNB31q(r0)
                            r15 = r15 | r0
                            net.one97.storefront.view.viewholder.LottieInlineVH r0 = r13.this$0
                            net.one97.storefront.modal.sfcommon.Item r1 = r13.$firstItem
                            java.lang.Object r2 = r14.sgXstV()
                            if (r15 != 0) goto L50
                            androidx.compose.runtime.SFMiYa$MY3jR r15 = androidx.compose.runtime.SFMiYa.eszJ2B0a
                            java.lang.Object r15 = r15.eszJ2B0a()
                            if (r2 != r15) goto L58
                        L50:
                            net.one97.storefront.view.viewholder.VaiTyLF r2 = new net.one97.storefront.view.viewholder.VaiTyLF
                            r2.<init>(r0, r1)
                            r14.z3luKc(r2)
                        L58:
                            r9 = r2
                            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
                            r14.uYRSwDm()
                            r15 = 1794862890(0x6afb6f2a, float:1.5198267E26)
                            r14.rJCQt16(r15)
                            net.one97.storefront.view.viewholder.LottieInlineVH r15 = r13.this$0
                            boolean r15 = r14.aNB31q(r15)
                            net.one97.storefront.modal.sfcommon.Item r0 = r13.$firstItem
                            boolean r0 = r14.aNB31q(r0)
                            r15 = r15 | r0
                            net.one97.storefront.view.viewholder.LottieInlineVH r0 = r13.this$0
                            net.one97.storefront.modal.sfcommon.Item r1 = r13.$firstItem
                            java.lang.Object r2 = r14.sgXstV()
                            if (r15 != 0) goto L83
                            androidx.compose.runtime.SFMiYa$MY3jR r15 = androidx.compose.runtime.SFMiYa.eszJ2B0a
                            java.lang.Object r15 = r15.eszJ2B0a()
                            if (r2 != r15) goto L8b
                        L83:
                            net.one97.storefront.view.viewholder.ROakya r2 = new net.one97.storefront.view.viewholder.ROakya
                            r2.<init>(r0, r1)
                            r14.z3luKc(r2)
                        L8b:
                            r10 = r2
                            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
                            r14.uYRSwDm()
                            r12 = 0
                            r11 = r14
                            net.one97.storefront.view.viewholder.LottieInlineVHKt.access$LottieInlineContent(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                            boolean r14 = androidx.compose.runtime.Gyx10a.d3penA()
                            if (r14 == 0) goto L9f
                            androidx.compose.runtime.Gyx10a.m7KrVcu()
                        L9f:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.LottieInlineVH$doBinding$1$1.AnonymousClass1.invoke(androidx.compose.runtime.SFMiYa, int):void");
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
                        androidx.compose.runtime.Gyx10a.rrOpSI(-321660328, i10, -1, "net.one97.storefront.view.viewholder.LottieInlineVH.doBinding.<anonymous>.<anonymous> (LottieInlineVH.kt:96)");
                    }
                    ThemeKt.AndroidmodulestorefrontTheme(false, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(672544173, true, new AnonymousClass1(string, str, aspectRatio, z11, z10, iResolveLottieInlineCornerRadiusPx, this, item), sFMiYa, 54), sFMiYa, 384, 3);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LottieInlineVH(LytLottieInlineBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
            super(viewBinding, iGAHandlerListener, customAction);
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            this.viewBinding = viewBinding;
            this.gaListener = iGAHandlerListener;
            this.customAction = customAction;
            FrameLayout frameLayout = viewBinding.lottieInlineContainer;
            Intrinsics.checkNotNullExpressionValue(frameLayout, pJAFbdR.HYyQDOnKULSStv);
            this.container = frameLayout;
            ComposeView lottieComposeView = viewBinding.lottieComposeView;
            Intrinsics.checkNotNullExpressionValue(lottieComposeView, "lottieComposeView");
            this.composeView = lottieComposeView;
        }
    }
