package net.one97.storefront.view.viewholder;

import android.view.ViewParent;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.common.VHLifecycleEventObserver;
import net.one97.storefront.constant.TimerPosition;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.databinding.LytBannerItemBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.view.customviews.TimerView;
import net.one97.storefront.view.util.TimerUtils;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lnet/one97/storefront/view/viewholder/BannerItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "Lnet/one97/storefront/databinding/LytBannerItemBinding;", "childBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "igaHandlerListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "recycledType", "<init>", "(Lnet/one97/storefront/databinding/LytBannerItemBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;I)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "updateComposeView", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lnet/one97/storefront/view/customviews/TimerView;", "timerView", "initialize", "(Landroidx/compose/ui/platform/ComposeView;Lnet/one97/storefront/view/customviews/TimerView;Lnet/one97/storefront/modal/sfcommon/Item;)V", "", "timerPosition", "placeTimer", "(Landroidx/compose/ui/platform/ComposeView;Ljava/lang/String;)V", "Landroidx/constraintlayout/widget/RFQ3AA8;", "constraintSet", "constraintPos", "margin", "handleConstraintsAndMargins", "(Landroidx/constraintlayout/widget/RFQ3AA8;Landroidx/compose/ui/platform/ComposeView;II)V", "", "isSuccessful", "imageLoadedSuccessfully", "(Lnet/one97/storefront/modal/sfcommon/Item;Z)V", "position", "handleDeepLink", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "Lnet/one97/storefront/databinding/LytBannerItemBinding;", "getChildBinding", "()Lnet/one97/storefront/databinding/LytBannerItemBinding;", "I", "getRecycledType", "()I", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BannerItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final LytBannerItemBinding childBinding;
    private final int recycledType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerItemVH(LytBannerItemBinding childBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(childBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(childBinding, "childBinding");
        this.childBinding = childBinding;
        this.recycledType = i10;
        if (i10 == 1347) {
            getVHLifecycle().addSFVHLifecycleObserver(new VHLifecycleEventObserver() { // from class: net.one97.storefront.view.viewholder.BannerItemVH.1
                @Override // net.one97.storefront.common.VHLifecycleEventObserver
                public void onStateChanged(androidx.lifecycle.RkdvoZ source, int event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Item item = BannerItemVH.this.getChildBinding().getItem();
                    TimerUtils timerUtils = TimerUtils.INSTANCE;
                    timerUtils.timerLogs$storefront_release("TimerVisibility", "EVENT in on state changed =====> = image state " + (item != null ? Integer.valueOf(item.getImageDownloadedState()) : null) + " , " + event + " , item pos == " + (item != null ? Integer.valueOf(item.getPosition()) : null));
                    if (event != 3) {
                        if (event == 4 || event == 5) {
                            timerUtils.timerLogs$storefront_release("BannerItemVH", "detachItem pos" + (item != null ? Integer.valueOf(item.getPosition()) : null));
                            if (item != null) {
                                TimerView timer = timerUtils.getTimer(item);
                                timerUtils.timerLogs$storefront_release("BannerItemVH", "detachItem timerView == " + timer);
                                if (timer != null) {
                                    timer.setAttached(false);
                                    timer.stopRunning();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (item != null) {
                        item.setPosition(BannerItemVH.this.getAbsoluteAdapterPosition());
                    }
                    timerUtils.timerLogs$storefront_release("BannerItemVH", "attachItem called for pos = " + (item != null ? Integer.valueOf(item.getPosition()) : null));
                    if (item != null) {
                        BannerItemVH bannerItemVH = BannerItemVH.this;
                        TimerView timer2 = timerUtils.getTimer(item);
                        timerUtils.timerLogs$storefront_release("TimerVisibility", "timerView and pos =====> = " + timer2 + ", " + item.getPosition());
                        if (timer2 != null) {
                            timer2.setAttached(true);
                            if (timerUtils.getTimeDifference(item.getmExpiryDate()) <= 0 || item.getImageDownloadedState() != 1003) {
                                timerUtils.timerLogs$storefront_release("TimerVisibility", "timerView onAttach but timer is expired wrt current time.. Hence VISIBILITY GONE " + Integer.valueOf(item.getPosition()));
                                bannerItemVH.getChildBinding().tickerComposeView.setVisibility(8);
                                return;
                            }
                            timer2.startRunning(true);
                            bannerItemVH.getChildBinding().tickerComposeView.setVisibility(0);
                            timerUtils.timerLogs$storefront_release("TimerVisibility", "timerView is visible for item = " + item.getPosition());
                            return;
                        }
                        timerUtils.timerLogs$storefront_release("TimerPulse", "ON ATTACH isFromCache == " + Boolean.valueOf(item.isCacheResponse()));
                        if (item.getImageDownloadedState() != 1003 || item.isCacheResponse()) {
                            timerUtils.timerLogs$storefront_release("TimerVisibility", "timerView null condition VISIBILITY GONE ELSE CONDITION " + Integer.valueOf(item.getPosition()));
                            bannerItemVH.getChildBinding().tickerComposeView.setVisibility(8);
                            return;
                        }
                        timerUtils.timerLogs$storefront_release("TimerVisibility", "imageLoadedSuccessfully timerView null but image is loaded. So check if timer can be shown for " + Integer.valueOf(item.getPosition()));
                        bannerItemVH.updateComposeView(item);
                    }
                }
            });
        }
    }

    private final void handleConstraintsAndMargins(androidx.constraintlayout.widget.RFQ3AA8 constraintSet, ComposeView composeView, int constraintPos, int margin) {
        constraintSet.rtsRj(composeView.getId(), constraintPos, 0, constraintPos);
        constraintSet.akPTh9t(composeView.getId(), constraintPos, margin);
    }

    private final void initialize(ComposeView composeView, final TimerView timerView, Item item) {
        try {
            composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-566000911, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.BannerItemVH.initialize.1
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
                        androidx.compose.runtime.Gyx10a.rrOpSI(-566000911, i10, -1, "net.one97.storefront.view.viewholder.BannerItemVH.initialize.<anonymous> (BannerItemVH.kt:246)");
                    }
                    final BannerItemVH bannerItemVH = BannerItemVH.this;
                    final TimerView timerView2 = timerView;
                    ThemeKt.AndroidmodulestorefrontTheme(false, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(385793990, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.BannerItemVH.initialize.1.1

                        /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.BannerItemVH$initialize$1$1$1, reason: invalid class name and collision with other inner class name */
                        /* JADX INFO: compiled from: Obfuscated */
                        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                        public static final class C21231 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                            final /* synthetic */ TimerView $timerView;
                            final /* synthetic */ BannerItemVH this$0;

                            public C21231(BannerItemVH bannerItemVH, TimerView timerView) {
                                this.this$0 = bannerItemVH;
                                this.$timerView = timerView;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(BannerItemVH bannerItemVH) {
                                bannerItemVH.getChildBinding().accViewPagerLayout.setPressed(true);
                                bannerItemVH.getChildBinding().accViewPagerLayout.performClick();
                                bannerItemVH.getChildBinding().accViewPagerLayout.setPressed(false);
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
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-1840956063, i10, -1, "net.one97.storefront.view.viewholder.BannerItemVH.initialize.<anonymous>.<anonymous>.<anonymous> (BannerItemVH.kt:248)");
                                }
                                this.this$0.getChildBinding().tickerComposeView.setVisibility(0);
                                TimerUtils.INSTANCE.timerLogs$storefront_release("TimerVisibility", "INIT Timer view ");
                                TimerView timerView = this.$timerView;
                                sFMiYa.rJCQt16(1688856716);
                                boolean zANB31q = sFMiYa.aNB31q(this.this$0);
                                final BannerItemVH bannerItemVH = this.this$0;
                                Object objSgXstV = sFMiYa.sgXstV();
                                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV = new Function0() { // from class: net.one97.storefront.view.viewholder.HicDZW
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return BannerItemVH.C27951.C21221.C21231.invoke$lambda$1$lambda$0(bannerItemVH);
                                        }
                                    };
                                    sFMiYa.z3luKc(objSgXstV);
                                }
                                sFMiYa.uYRSwDm();
                                timerView.TimerApp((Function0) objSgXstV, null, null, false, sFMiYa, 0, 14);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                            invoke(sFMiYa2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i11) {
                            if ((i11 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                                sFMiYa2.qLLw0g();
                                return;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(385793990, i11, -1, "net.one97.storefront.view.viewholder.BannerItemVH.initialize.<anonymous>.<anonymous> (BannerItemVH.kt:247)");
                            }
                            androidx.compose.material3.CPitRVD.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null), null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl(), 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1840956063, true, new C21231(bannerItemVH, timerView2), sFMiYa2, 54), sFMiYa2, 12583302, 122);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }, sFMiYa, 54), sFMiYa, 384, 3);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }));
        } catch (Exception e10) {
            TimerUtils.INSTANCE.timerLogs$storefront_release("TimerVisibility", "Exception in initialize timer view " + e10.getMessage());
        }
    }

    private final void placeTimer(ComposeView composeView, String timerPosition) {
        TimerUtils.timerLogs$storefront_release$default(TimerUtils.INSTANCE, null, "placeTimer " + timerPosition, 1, null);
        if (composeView.getParent() instanceof ConstraintLayout) {
            androidx.constraintlayout.widget.RFQ3AA8 rfq3aa8 = new androidx.constraintlayout.widget.RFQ3AA8();
            ViewParent parent = composeView.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            rfq3aa8.mTWLV((ConstraintLayout) parent);
            rfq3aa8.uYRSwDm(composeView.getId(), 3);
            rfq3aa8.uYRSwDm(composeView.getId(), 4);
            rfq3aa8.uYRSwDm(composeView.getId(), 6);
            rfq3aa8.uYRSwDm(composeView.getId(), 7);
            int dimensionPixelSize = composeView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_12);
            int dimensionPixelSize2 = composeView.getContext().getResources().getDimensionPixelSize(R.dimen.dimen_38dp);
            String upperCase = timerPosition.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (Intrinsics.areEqual(upperCase, TimerPosition.LEFT_TOP.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 6, dimensionPixelSize2);
                handleConstraintsAndMargins(rfq3aa8, composeView, 3, dimensionPixelSize);
            } else if (Intrinsics.areEqual(upperCase, TimerPosition.LEFT_CENTER.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 6, dimensionPixelSize2);
                handleConstraintsAndMargins(rfq3aa8, composeView, 3, 0);
                handleConstraintsAndMargins(rfq3aa8, composeView, 4, 0);
            } else if (Intrinsics.areEqual(upperCase, TimerPosition.LEFT_BOTTOM.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 6, dimensionPixelSize2);
                handleConstraintsAndMargins(rfq3aa8, composeView, 4, dimensionPixelSize);
            } else if (Intrinsics.areEqual(upperCase, TimerPosition.CENTER_TOP.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 3, dimensionPixelSize);
                handleConstraintsAndMargins(rfq3aa8, composeView, 6, dimensionPixelSize2);
                handleConstraintsAndMargins(rfq3aa8, composeView, 7, dimensionPixelSize2);
            } else if (Intrinsics.areEqual(upperCase, TimerPosition.CENTER.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 6, 0);
                handleConstraintsAndMargins(rfq3aa8, composeView, 4, 0);
                handleConstraintsAndMargins(rfq3aa8, composeView, 3, 0);
                handleConstraintsAndMargins(rfq3aa8, composeView, 7, 0);
            } else if (Intrinsics.areEqual(upperCase, TimerPosition.CENTER_BOTTOM.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 4, dimensionPixelSize);
                handleConstraintsAndMargins(rfq3aa8, composeView, 6, dimensionPixelSize2);
                handleConstraintsAndMargins(rfq3aa8, composeView, 7, dimensionPixelSize2);
            } else if (Intrinsics.areEqual(upperCase, TimerPosition.RIGHT_CENTER.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 3, 0);
                handleConstraintsAndMargins(rfq3aa8, composeView, 7, dimensionPixelSize2);
                handleConstraintsAndMargins(rfq3aa8, composeView, 4, 0);
            } else if (Intrinsics.areEqual(upperCase, TimerPosition.RIGHT_BOTTOM.getPos())) {
                handleConstraintsAndMargins(rfq3aa8, composeView, 4, dimensionPixelSize);
                handleConstraintsAndMargins(rfq3aa8, composeView, 7, dimensionPixelSize2);
            } else {
                handleConstraintsAndMargins(rfq3aa8, composeView, 3, dimensionPixelSize);
                handleConstraintsAndMargins(rfq3aa8, composeView, 7, dimensionPixelSize2);
            }
            ViewParent parent2 = composeView.getParent();
            Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
            rfq3aa8.rjljd6i((ConstraintLayout) parent2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateComposeView(Item item) {
        if (item.isCacheResponse() || item.getImageDownloadedState() != 1003) {
            return;
        }
        TimerUtils timerUtils = TimerUtils.INSTANCE;
        if (!timerUtils.hasValidTimerData(item)) {
            timerUtils.timerLogs$storefront_release("TimerVisibility", "timerView updateComposeView invalid for item. Hence mark it GONE = " + item.getPosition());
            this.childBinding.tickerComposeView.setVisibility(8);
            return;
        }
        SFImageView avatar = this.childBinding.avatar;
        Intrinsics.checkNotNullExpressionValue(avatar, "avatar");
        int iCalculateBannerHeight = timerUtils.calculateBannerHeight(avatar);
        TimerView timer = timerUtils.getTimer(item);
        if (timer == null) {
            timer = new TimerView();
        }
        TimerView timerView = timer;
        HashMap<Object, Object> stateMap = item.getStateMap();
        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
        stateMap.put(TimerUtils.SF_TIMER_OBJ_KEY, timerView);
        timerUtils.timerLogs$storefront_release("TimerVisibility", " imageLoadedSuccessfully timerView updateComposeView visible for item = " + item.getPosition() + ", timer == " + timerView);
        timerView.setAttached(true);
        ComposeView tickerComposeView = this.childBinding.tickerComposeView;
        Intrinsics.checkNotNullExpressionValue(tickerComposeView, "tickerComposeView");
        String string = item.getCustomProperties().getString("label_alignment");
        Intrinsics.checkNotNull(string);
        placeTimer(tickerComposeView, string);
        Item.LayoutData layoutData = item.mLayout;
        String labelBgColor = layoutData != null ? layoutData.getLabelBgColor() : null;
        Item.LayoutData layoutData2 = item.mLayout;
        String labelColor = layoutData2 != null ? layoutData2.getLabelColor() : null;
        boolean z10 = item.getCustomProperties().getBoolean("show_label");
        String string2 = item.getCustomProperties().getString(p497q7.SFMiYa.DATE_FORMAT);
        Intrinsics.checkNotNull(string2);
        String str = item.getmExpiryDate();
        Intrinsics.checkNotNullExpressionValue(str, "getmExpiryDate(...)");
        timerView.dataBinding(labelBgColor, labelColor, (768 & 4) != 0 ? true : z10, string2, str, iCalculateBannerHeight, true, getmCustomAction(), (768 & 256) != 0 ? null : null, (768 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? null : null);
        timerView.startRunning(true);
        ComposeView tickerComposeView2 = this.childBinding.tickerComposeView;
        Intrinsics.checkNotNullExpressionValue(tickerComposeView2, "tickerComposeView");
        initialize(tickerComposeView2, timerView, item);
        IGAHandlerListener igaHandlerListener = getIgaHandlerListener();
        if (igaHandlerListener != null) {
            TimerUtils.fireCustomPulseForTimer$default(timerUtils, item, false, igaHandlerListener, 2, null);
        }
    }

    public final LytBannerItemBinding getChildBinding() {
        return this.childBinding;
    }

    public final int getRecycledType() {
        return this.recycledType;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public void handleDeepLink(Item item, int position) {
        super.handleDeepLink(item, position);
        if (this.recycledType != 1347 || item == null) {
            return;
        }
        TimerUtils timerUtils = TimerUtils.INSTANCE;
        if (timerUtils.getTimer(item) == null || timerUtils.getTimeDifference(item.getmExpiryDate()) <= 0) {
            return;
        }
        timerUtils.timerLogs$storefront_release("BannerItemVH", "handleCustom click pulse pos == " + item.getPosition());
        IGAHandlerListener igaHandlerListener = getIgaHandlerListener();
        if (igaHandlerListener != null) {
            timerUtils.fireCustomPulseForTimer(item, true, igaHandlerListener);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void imageLoadedSuccessfully(Item item, boolean isSuccessful) {
        HashMap<Object, Object> stateMap;
        super.imageLoadedSuccessfully(item, isSuccessful);
        if (this.recycledType == 1347) {
            if (!isSuccessful) {
                this.childBinding.tickerComposeView.setVisibility(8);
                return;
            }
            TimerUtils timerUtils = TimerUtils.INSTANCE;
            timerUtils.timerLogs$storefront_release("BannerItemVH", "imageLoadedSuccessfully " + (item != null ? item.getmName() : null) + " is downloaded == " + ((item == null || (stateMap = item.getStateMap()) == null) ? null : stateMap.get(TimerUtils.SF_TIMER_OBJ_KEY)));
            if (item != null) {
                Object obj = item.getStateMap().get(TimerUtils.SF_TIMER_OBJ_PULSE_KEY);
                Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                timerUtils.timerLogs$storefront_release("TimerPulse", "Pulse firing initiated for " + item.getmName() + " , " + item.getPosition() + " is fired == " + bool);
                updateComposeView(item);
                Boolean boolValueOf = Boolean.valueOf(item.isCacheResponse());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" isFromCache == ");
                sb2.append(boolValueOf);
                timerUtils.timerLogs$storefront_release("TimerPulse", sb2.toString());
            }
        }
    }
}
