package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemIconSmartRemainderBinding;
import net.one97.storefront.databinding.ItemRecoSmartRemainderV2Binding;
import net.one97.storefront.databinding.ItemTipSmartRemainderBinding;
import net.one97.storefront.databinding.RecoScrollReminderBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Accessibility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.actions.RecoRvClick;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u001f\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\nH\u0002¢\u0006\u0004\b&\u0010'J\u001b\u0010*\u001a\u00020%*\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u001b\u0010,\u001a\u00020%*\u00020\u00192\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b,\u0010+J'\u0010.\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010-\u001a\u00020\b¢\u0006\u0004\b.\u0010/J!\u00102\u001a\u00020\u000f2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000f00¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u000f¢\u0006\u0004\b4\u0010\u001eJ\u001d\u00106\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0004H\u0016¢\u0006\u0004\b8\u00109J\u001d\u0010=\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\u0000¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b?\u0010\u001cJ%\u0010C\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\b2\u0006\u0010B\u001a\u00020A2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\u00020%2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\bE\u0010FJ\u0011\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bH\u0010IJ\u0015\u0010J\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\bJ\u0010\u001cJ%\u0010L\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\b2\u0006\u0010K\u001a\u00020\b¢\u0006\u0004\bL\u0010MR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010OR&\u0010R\u001a\u0012\u0012\u0004\u0012\u00020\n0Pj\b\u0012\u0004\u0012\u00020\n`Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR*\u0010U\u001a\u00020%2\u0006\u0010T\u001a\u00020%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0014\u0010[\u001a\u00020%8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010X¨\u0006\\"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartReccoItem;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Landroidx/databinding/VI3TfJlk;", "viewDataBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "itemWidth", "", "storefrontUiType", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ILjava/lang/String;)V", "reco4xBinding", "", "updateItemFontForV2", "(Landroidx/databinding/VI3TfJlk;)V", "Landroid/view/ViewGroup;", "getRootLayout", "()Landroid/view/ViewGroup;", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "applyScrollReminderDimensions", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "setCtaBg", "(Lnet/one97/storefront/modal/sfcommon/Item;)V", "applyCrossButtonTint", "()V", "setGAParentPosition", "Landroidx/appcompat/widget/AppCompatTextView;", "titleText", "handleTextForTitle", "(Lnet/one97/storefront/modal/sfcommon/Item;Landroidx/appcompat/widget/AppCompatTextView;)V", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "", "isBillReminder", "(Ljava/lang/String;)Z", "Lnet/one97/storefront/modal/sfcommon/SFJsonObject;", "propertiesMap", "isImageEnabled", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/SFJsonObject;)Z", "isCTAEnabled", "position", "bindItem", "(Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/modal/sfcommon/View;I)V", "Lkotlin/Function1;", "onCrossClick", "setupCrossButton", "(Lkotlin/jvm/functions/Function1;)V", "adjustSubtitleMaxWidth", "pos", "sendGa", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/view/actions/RecoRvClick;", "recoRvClick", "holder", "onClick", "(Lnet/one97/storefront/view/actions/RecoRvClick;Lnet/one97/storefront/view/viewholder/SmartReccoItem;)V", "setTitle", "itemPos", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "layoutManager", "startOpenAnimation", "(ILandroidx/recyclerview/widget/RecyclerView$VI3TfJlk;Lnet/one97/storefront/modal/sfcommon/View;)V", "checkReccoLabelVisibility", "(Lnet/one97/storefront/modal/sfcommon/Item;)Z", "Landroid/widget/ImageView;", "getChildVHImageView", "()Landroid/widget/ImageView;", "setItemSubtitle", "totalCount", "updateAccessibilityForScrollReminder", "(Lnet/one97/storefront/modal/sfcommon/Item;II)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroidx/databinding/VI3TfJlk;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "gaList", "Ljava/util/ArrayList;", "value", "singleReminderCase", "Z", "getSingleReminderCase", "()Z", "setSingleReminderCase", "(Z)V", "isScrollReminderBinding", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SmartReccoItem extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private ArrayList<String> gaList;
    private final androidx.databinding.VI3TfJlk reco4xBinding;
    private boolean singleReminderCase;

    /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SmartReccoItem$handleTextForTitle$1, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/QLaNltKD;", "", "<anonymous>", "(Lkotlinx/coroutines/QLaNltKD;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "net.one97.storefront.view.viewholder.SmartReccoItem$handleTextForTitle$1", f = "SmartReccoItem.kt", i = {}, l = {367}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.QLaNltKD, Continuation<? super Unit>, Object> {
        final /* synthetic */ Item $item;
        final /* synthetic */ AppCompatTextView $titleText;
        int label;
        final /* synthetic */ SmartReccoItem this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Item item, SmartReccoItem smartReccoItem, AppCompatTextView appCompatTextView, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = item;
            this.this$0 = smartReccoItem;
            this.$titleText = appCompatTextView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$item, this.this$0, this.$titleText, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (StringsKt.equals(SFConstants.RECCO_TYPE, this.$item.getItemType(), true) || StringsKt.equals("otp_recco", this.$item.getItemType(), true)) {
                    SmartReccoItem smartReccoItem = this.this$0;
                    String str = this.$item.getmUrlType();
                    Intrinsics.checkNotNullExpressionValue(str, "getmUrlType(...)");
                    if (smartReccoItem.isBillReminder(str) && com.paytm.utility.permission.VVpVRy.eLbhX59K(this.this$0.itemView.getContext(), "android.permission.READ_CONTACTS")) {
                        Item item = this.$item;
                        Context context = this.$titleText.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        AppCompatTextView appCompatTextView = this.$titleText;
                        this.label = 1;
                        if (SFUtils.setContactDisplayNameByNumber$default(item, context, appCompatTextView, null, this, 8, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        this.$titleText.setText(SFUtils.getRecoTitle(this.$item.getmName(), this.$item.getmTitle()));
                    }
                }
                return Unit.INSTANCE;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartReccoItem(androidx.databinding.VI3TfJlk viewDataBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String storefrontUiType) {
        super(viewDataBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewDataBinding, "viewDataBinding");
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        this.customAction = customAction;
        this.reco4xBinding = viewDataBinding;
        this.gaList = new ArrayList<>();
        if (i10 > 0) {
            viewDataBinding.getRoot().getLayoutParams().width = i10;
        }
        if (StringsKt.equals("v2", storefrontUiType, true)) {
            updateItemFontForV2(viewDataBinding);
        }
        if (viewDataBinding instanceof RecoScrollReminderBinding) {
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            LinearLayout llRecco = ((RecoScrollReminderBinding) viewDataBinding).llRecco;
            Intrinsics.checkNotNullExpressionValue(llRecco, "llRecco");
            homeRevampV3.setForeGround(llRecco, getmCustomAction());
        }
    }

    private final void applyScrollReminderDimensions(View view) {
        MetaLayout metaLayout;
        if (this.reco4xBinding instanceof RecoScrollReminderBinding) {
            boolean z10 = true;
            if ((!StringsKt.equals(view != null ? view.getType() : null, ViewHolderFactory.TYPE_SCROLL_REMINDER, true) || view == null || (metaLayout = view.getmMetaLayout()) == null || !metaLayout.isPeakin()) && !this.singleReminderCase) {
                z10 = false;
            }
            ViewGroup.LayoutParams layoutParams = ((RecoScrollReminderBinding) this.reco4xBinding).llRecco.getLayoutParams();
            layoutParams.height = p497q7.LNd998w.osx7Pl0E(z10 ? 60 : 72);
            ((RecoScrollReminderBinding) this.reco4xBinding).llRecco.setLayoutParams(layoutParams);
            androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
            ((RecoScrollReminderBinding) vI3TfJlk).llRecco.setPadding(((RecoScrollReminderBinding) vI3TfJlk).llRecco.getPaddingStart(), ((RecoScrollReminderBinding) this.reco4xBinding).llRecco.getPaddingTop(), ((RecoScrollReminderBinding) this.reco4xBinding).llRecco.getPaddingEnd(), p497q7.LNd998w.osx7Pl0E(z10 ? 0 : 12));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bindItem$lambda$2(SmartReccoItem smartReccoItem, Item item) {
        LogUtils.d("RECCO_CTA", "recco cta disabled by default");
        androidx.databinding.VI3TfJlk vI3TfJlk = smartReccoItem.reco4xBinding;
        if (vI3TfJlk instanceof RecoScrollReminderBinding) {
            Boolean bool = Boolean.TRUE;
            ((RecoScrollReminderBinding) vI3TfJlk).setDisableImages(bool);
            ((RecoScrollReminderBinding) smartReccoItem.reco4xBinding).setDisableCTA(bool);
            smartReccoItem.applyScrollReminderDimensions(null);
        }
        smartReccoItem.reco4xBinding.executePendingBindings();
        smartReccoItem.setCtaBg(item);
        smartReccoItem.applyCrossButtonTint();
        return Unit.INSTANCE;
    }

    private final ViewGroup getRootLayout() {
        if (this.reco4xBinding instanceof RecoScrollReminderBinding) {
            android.view.View viewFindViewById = this.itemView.findViewById(R.id.llRecco);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ViewGroup) viewFindViewById;
        }
        android.view.View viewFindViewById2 = this.itemView.findViewById(R.id.clRecco);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        return (ViewGroup) viewFindViewById2;
    }

    private final void handleTextForTitle(Item item, AppCompatTextView titleText) {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(kotlinx.coroutines.Q5YIo.eLbhX59K()), null, null, new AnonymousClass1(item, this, titleText, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isBillReminder(String urlType) {
        return StringsKt.equals("mobile-prepaid", urlType, true) || StringsKt.equals("mobile-postpaid", urlType, true);
    }

    private final boolean isCTAEnabled(Item item, SFJsonObject sFJsonObject) {
        if (sFJsonObject.containsKey("hide_cta")) {
            return !SFUtils.INSTANCE.parseObject(sFJsonObject.get("hide_cta"));
        }
        if (item.getCustomProperties().containsKey("hide_cta")) {
            return !SFUtils.INSTANCE.parseObject(Boolean.valueOf(item.getCustomProperties().getBoolean("hide_cta")));
        }
        return true;
    }

    private final boolean isImageEnabled(Item item, SFJsonObject sFJsonObject) {
        if (sFJsonObject.containsKey("hide_img")) {
            return !SFUtils.INSTANCE.parseObject(sFJsonObject.get("hide_img"));
        }
        if (item.getCustomProperties().containsKey("hide_img")) {
            return !SFUtils.INSTANCE.parseObject(Boolean.valueOf(item.getCustomProperties().getBoolean("hide_img")));
        }
        return true;
    }

    private final boolean isScrollReminderBinding() {
        return this.reco4xBinding instanceof RecoScrollReminderBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClick$lambda$4(RecoRvClick recoRvClick, SmartReccoItem smartReccoItem, SmartReccoItem smartReccoItem2, android.view.View view) {
        android.view.View itemView = smartReccoItem.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        recoRvClick.onItemClick(itemView, smartReccoItem2.getAbsoluteAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onClick$lambda$5(RecoRvClick recoRvClick, SmartReccoItem smartReccoItem, SmartReccoItem smartReccoItem2, android.view.View view) {
        RecoRvClick.DefaultImpls.onItemLongClick$default(recoRvClick, smartReccoItem.getAbsoluteAdapterPosition(), false, 2, null);
        smartReccoItem2.dismissTooltipOnViewAllClick();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClick$lambda$6(RecoRvClick recoRvClick, SmartReccoItem smartReccoItem, android.view.View view) {
        recoRvClick.onItemLongClick(smartReccoItem.getAbsoluteAdapterPosition(), true);
    }

    private final void setCtaBg(Item item) {
        Object borderUi;
        androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
        if (vI3TfJlk instanceof ItemRecoSmartRemainderV2Binding) {
            ItemCTA cta = item.getCta();
            if (cta == null || (borderUi = cta.getBorderUi()) == null || SFUtils.INSTANCE.parseObject(borderUi)) {
                return;
            }
            ((ItemRecoSmartRemainderV2Binding) this.reco4xBinding).tvCta.setBackground(null);
            ((ItemRecoSmartRemainderV2Binding) this.reco4xBinding).tvCta.setTextAlignment(6);
            androidx.databinding.VI3TfJlk vI3TfJlk2 = this.reco4xBinding;
            ((ItemRecoSmartRemainderV2Binding) vI3TfJlk2).tvCta.setPadding(((ItemRecoSmartRemainderV2Binding) vI3TfJlk2).tvCta.getPaddingStart(), ((ItemRecoSmartRemainderV2Binding) this.reco4xBinding).tvCta.getPaddingTop(), 0, ((ItemRecoSmartRemainderV2Binding) this.reco4xBinding).tvCta.getPaddingBottom());
            return;
        }
        if (vI3TfJlk instanceof RecoScrollReminderBinding) {
            LinearLayout linearLayout = ((RecoScrollReminderBinding) vI3TfJlk).llCta;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            SFPalette.BG bg2 = SFPalette.BG.NON_ACTIVATE_BG_COLOR;
            int i10 = R.color.color_ECF2F8;
            ItemCTA cta2 = item.getCta();
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(bg2, i10, cta2 != null ? cta2.getBgColor() : null, this.customAction), false, 4, null);
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(40);
            int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(1);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            SFPalette.BORDER border = SFPalette.BORDER.NON_ACTIVATE_BORDER_COLOR;
            int i11 = R.color.color_D8E7F7;
            ItemCTA cta3 = item.getCta();
            linearLayout.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : iResolveColor$default, (96 & 4) != 0 ? 0 : iOsx7Pl0E, (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBorderColor(border, i11, cta3 != null ? cta3.getBorderColor() : null, this.customAction), false, 4, null), (96 & 16) == 0 ? iOsx7Pl0E2 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        }
    }

    private final void setGAParentPosition(Item item) {
        item.setParentBindPosition((item.getGaData() == null || !item.getGaData().containsKey(SFConstants.WIDGET_BIND_POSITION)) ? 0 : Integer.parseInt(String.valueOf(item.getGaData().get(SFConstants.WIDGET_BIND_POSITION))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startOpenAnimation$lambda$11(SmartReccoItem smartReccoItem, int i10, RecyclerView.VI3TfJlk vI3TfJlk, View view) {
        smartReccoItem.startOpenAnimation(i10 + 1, vI3TfJlk, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAccessibilityForScrollReminder$lambda$17(Item item, SmartReccoItem smartReccoItem, int i10, int i11) {
        CharSequence text;
        String string;
        CharSequence text2;
        String string2;
        CharSequence text3;
        String string3;
        String accessibilityLabel;
        try {
            ArrayList arrayList = new ArrayList();
            Accessibility accessibility = item.getAccessibility();
            if (accessibility != null && (accessibilityLabel = accessibility.getAccessibilityLabel()) != null && !TextUtils.isEmpty(accessibilityLabel)) {
                arrayList.add(accessibilityLabel);
            }
            androidx.databinding.VI3TfJlk vI3TfJlk = smartReccoItem.reco4xBinding;
            SFRobotoTextView sFRobotoTextView = vI3TfJlk instanceof RecoScrollReminderBinding ? ((RecoScrollReminderBinding) vI3TfJlk).tvReccoName : null;
            SFRobotoTextView sFRobotoTextView2 = vI3TfJlk instanceof RecoScrollReminderBinding ? ((RecoScrollReminderBinding) vI3TfJlk).tvReccoSubtitle : null;
            AppCompatTextView appCompatTextView = vI3TfJlk instanceof RecoScrollReminderBinding ? ((RecoScrollReminderBinding) vI3TfJlk).tvCta : null;
            if (sFRobotoTextView != null && (text3 = sFRobotoTextView.getText()) != null && (string3 = text3.toString()) != null && !TextUtils.isEmpty(string3)) {
                arrayList.add(string3);
            }
            if (sFRobotoTextView2 != null && (text2 = sFRobotoTextView2.getText()) != null && (string2 = text2.toString()) != null && !TextUtils.isEmpty(string2)) {
                arrayList.add(string2);
            }
            if (appCompatTextView != null && appCompatTextView.getVisibility() == 0 && (text = appCompatTextView.getText()) != null && (string = text.toString()) != null && !TextUtils.isEmpty(string)) {
                arrayList.add(string);
            }
            arrayList.add("position " + (i10 + 1) + " of " + i11);
            if (arrayList.isEmpty()) {
                return;
            }
            smartReccoItem.getRootLayout().setContentDescription(CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private final void updateItemFontForV2(androidx.databinding.VI3TfJlk reco4xBinding) {
        if (reco4xBinding instanceof ItemRecoSmartRemainderV2Binding) {
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            ItemRecoSmartRemainderV2Binding itemRecoSmartRemainderV2Binding = (ItemRecoSmartRemainderV2Binding) reco4xBinding;
            SFRobotoTextView tvReccoName = itemRecoSmartRemainderV2Binding.tvReccoName;
            Intrinsics.checkNotNullExpressionValue(tvReccoName, "tvReccoName");
            companion.setCustomFont(tvReccoName, getContext(), SFConstants.INTER_SEMIBOLD);
            SFRobotoTextView tvReccoSubtitle = itemRecoSmartRemainderV2Binding.tvReccoSubtitle;
            Intrinsics.checkNotNullExpressionValue(tvReccoSubtitle, "tvReccoSubtitle");
            companion.setCustomFont(tvReccoSubtitle, getContext(), SFConstants.INTER_REGULAR);
            AppCompatTextView tvCta = itemRecoSmartRemainderV2Binding.tvCta;
            Intrinsics.checkNotNullExpressionValue(tvCta, "tvCta");
            companion.setCustomFont(tvCta, getContext(), SFConstants.INTER_SEMIBOLD);
            return;
        }
        if (!(reco4xBinding instanceof RecoScrollReminderBinding)) {
            if (reco4xBinding instanceof ItemTipSmartRemainderBinding) {
                ExtensionUtils.Companion companion2 = ExtensionUtils.INSTANCE;
                AppCompatTextView tvReccoName2 = ((ItemTipSmartRemainderBinding) reco4xBinding).tvReccoName;
                Intrinsics.checkNotNullExpressionValue(tvReccoName2, "tvReccoName");
                companion2.setCustomFont(tvReccoName2, getContext(), SFConstants.INTER_SEMIBOLD);
                return;
            }
            if (reco4xBinding instanceof ItemIconSmartRemainderBinding) {
                ExtensionUtils.Companion companion3 = ExtensionUtils.INSTANCE;
                AppCompatTextView tvReccoName3 = ((ItemIconSmartRemainderBinding) reco4xBinding).tvReccoName;
                Intrinsics.checkNotNullExpressionValue(tvReccoName3, "tvReccoName");
                companion3.setCustomFont(tvReccoName3, getContext(), SFConstants.INTER_SEMIBOLD);
                return;
            }
            return;
        }
        ExtensionUtils.Companion companion4 = ExtensionUtils.INSTANCE;
        RecoScrollReminderBinding recoScrollReminderBinding = (RecoScrollReminderBinding) reco4xBinding;
        SFRobotoTextView tvReccoName4 = recoScrollReminderBinding.tvReccoName;
        Intrinsics.checkNotNullExpressionValue(tvReccoName4, "tvReccoName");
        companion4.setCustomFont(tvReccoName4, getContext(), SFConstants.INTER_SEMIBOLD);
        SFRobotoTextView tvReccoSubtitle2 = recoScrollReminderBinding.tvReccoSubtitle;
        Intrinsics.checkNotNullExpressionValue(tvReccoSubtitle2, "tvReccoSubtitle");
        companion4.setCustomFont(tvReccoSubtitle2, getContext(), SFConstants.INTER_REGULAR);
        AppCompatTextView tvCta2 = recoScrollReminderBinding.tvCta;
        Intrinsics.checkNotNullExpressionValue(tvCta2, "tvCta");
        companion4.setCustomFont(tvCta2, getContext(), SFConstants.INTER_SEMIBOLD);
        LinearLayout llRecco = recoScrollReminderBinding.llRecco;
        Intrinsics.checkNotNullExpressionValue(llRecco, "llRecco");
        ViewGroup.LayoutParams layoutParams = llRecco.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int dimensionPixelSize = WidgetUtil.INSTANCE.getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
        marginLayoutParams.setMarginStart(dimensionPixelSize);
        marginLayoutParams.setMarginEnd(dimensionPixelSize);
        llRecco.setLayoutParams(marginLayoutParams);
    }

    public final void bindItem(final Item item, View view, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        setGAData(view != null ? view.getGaData() : null);
        setGAParentPosition(item);
        enableItemClick();
        this.reco4xBinding.setVariable(BR.view, view);
        this.reco4xBinding.setVariable(BR.item, item);
        this.reco4xBinding.setVariable(BR.reccoVh, this);
        this.reco4xBinding.setVariable(BR.position, Integer.valueOf(position));
        if (view == null) {
            new Function0() { // from class: net.one97.storefront.view.viewholder.X6H9XP
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SmartReccoItem.bindItem$lambda$2(this.njNibPNp, item);
                }
            };
            return;
        }
        androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
        if (vI3TfJlk instanceof RecoScrollReminderBinding) {
            SFJsonObject propertiesMap = view.getPropertiesMap();
            Intrinsics.checkNotNullExpressionValue(propertiesMap, "getPropertiesMap(...)");
            ((RecoScrollReminderBinding) vI3TfJlk).setDisableImages(Boolean.valueOf(!isImageEnabled(item, propertiesMap)));
            RecoScrollReminderBinding recoScrollReminderBinding = (RecoScrollReminderBinding) this.reco4xBinding;
            SFJsonObject propertiesMap2 = view.getPropertiesMap();
            Intrinsics.checkNotNullExpressionValue(propertiesMap2, "getPropertiesMap(...)");
            recoScrollReminderBinding.setDisableCTA(Boolean.valueOf(!isCTAEnabled(item, propertiesMap2)));
            applyScrollReminderDimensions(view);
        }
        androidx.databinding.VI3TfJlk vI3TfJlk2 = this.reco4xBinding;
        RecoScrollReminderBinding recoScrollReminderBinding2 = vI3TfJlk2 instanceof RecoScrollReminderBinding ? (RecoScrollReminderBinding) vI3TfJlk2 : null;
        Boolean disableImages = recoScrollReminderBinding2 != null ? recoScrollReminderBinding2.getDisableImages() : null;
        androidx.databinding.VI3TfJlk vI3TfJlk3 = this.reco4xBinding;
        RecoScrollReminderBinding recoScrollReminderBinding3 = vI3TfJlk3 instanceof RecoScrollReminderBinding ? (RecoScrollReminderBinding) vI3TfJlk3 : null;
        LogUtils.d("RECCO_CTA", "recco cta disabled by code " + disableImages + " " + (recoScrollReminderBinding3 != null ? recoScrollReminderBinding3.getDisableCTA() : null));
        LogUtils.d("RECCO_CTA", view.getPropertiesMap() + " " + item.getCustomProperties());
        List<Item> items = view.getItems();
        int size = items != null ? items.size() : 1;
        this.reco4xBinding.executePendingBindings();
        setCtaBg(item);
        applyCrossButtonTint();
        updateAccessibilityForScrollReminder(item, position, size);
    }

    public final boolean checkReccoLabelVisibility(Item item) {
        if (item == null || item.getLayout() == null || !ViewHolderFactory.isReminderFamilyType(item.getParentType()) || TextUtils.isEmpty(item.getLayout().getmLabel())) {
            return false;
        }
        if (TextUtils.isEmpty(item.getLayout().getExpiryTime())) {
            return true;
        }
        if (TextUtils.isEmpty(item.getServerTime())) {
            return false;
        }
        try {
            String expiryTime = item.getLayout().getExpiryTime();
            String serverTime = item.getServerTime();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.ENGLISH);
            Date date = simpleDateFormat.parse(expiryTime);
            Date date2 = simpleDateFormat.parse(serverTime);
            return (date == null || date2 == null || !date.after(date2)) ? false : true;
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
        if (vI3TfJlk instanceof ItemRecoSmartRemainderV2Binding) {
            return ((ItemRecoSmartRemainderV2Binding) vI3TfJlk).ivRecco;
        }
        if (vI3TfJlk instanceof RecoScrollReminderBinding) {
            return ((RecoScrollReminderBinding) vI3TfJlk).ivRecco;
        }
        if (vI3TfJlk instanceof ItemTipSmartRemainderBinding) {
            return ((ItemTipSmartRemainderBinding) vI3TfJlk).ivRecco;
        }
        if (vI3TfJlk instanceof ItemIconSmartRemainderBinding) {
            return ((ItemIconSmartRemainderBinding) vI3TfJlk).ivRecco;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public IGAHandlerListener getIgaHandlerListener() {
        return getIgaHandlerListener();
    }

    public final boolean getSingleReminderCase() {
        return this.singleReminderCase;
    }

    public final void onClick(final RecoRvClick recoRvClick, final SmartReccoItem holder) {
        Intrinsics.checkNotNullParameter(recoRvClick, "recoRvClick");
        Intrinsics.checkNotNullParameter(holder, "holder");
        getRootLayout().setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.HQRREN
            @Override // android.view.View.OnClickListener
            public final void onClick(android.view.View view) {
                SmartReccoItem.onClick$lambda$4(recoRvClick, this, holder, view);
            }
        });
        getRootLayout().setOnLongClickListener(new android.view.View.OnLongClickListener() { // from class: net.one97.storefront.view.viewholder.W5mV2ako
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(android.view.View view) {
                return SmartReccoItem.onClick$lambda$5(recoRvClick, holder, this, view);
            }
        });
        androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
        if (vI3TfJlk instanceof ItemRecoSmartRemainderV2Binding) {
            ((ItemRecoSmartRemainderV2Binding) vI3TfJlk).ivReccoOption.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.QYn9P
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view) {
                    SmartReccoItem.onClick$lambda$6(recoRvClick, holder, view);
                }
            });
        }
    }

    public final void sendGa(Item item, int pos) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (checkReccoLabelVisibility(item)) {
            item.setLabelTagVisible(true);
        }
        handleGAImpression(item, pos);
        handleTooltipForItem(item, pos);
        this.gaList.add(item.getmId());
    }

    public final void setItemSubtitle(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isScrollReminderBinding()) {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
            if (vI3TfJlk instanceof RecoScrollReminderBinding) {
                SFRobotoTextView sFRobotoTextView = ((RecoScrollReminderBinding) vI3TfJlk).tvReccoSubtitle;
                Intrinsics.checkNotNull(sFRobotoTextView);
                boolean zIsEmpty = true;
                if (StringsKt.equals(SFConstants.COLLECT, item.getDataType(), true)) {
                    ItemCTA cta = item.getCta();
                    if (!TextUtils.isEmpty(cta != null ? cta.getLabel() : null)) {
                        ItemCTA cta2 = item.getCta();
                        sFRobotoTextView.setText(cta2 != null ? cta2.getLabel() : null);
                        zIsEmpty = false;
                    }
                } else if (StringsKt.equals(SFConstants.PAYMENT, item.getDataType(), true)) {
                    if (!TextUtils.isEmpty(item.getmName())) {
                        sFRobotoTextView.setText(item.getmName());
                        zIsEmpty = false;
                    }
                } else if (!StringsKt.equals(SFConstants.P2P_REMINDER, item.getDataType(), true)) {
                    sFRobotoTextView.setText(item.getReminderSubTitle());
                    zIsEmpty = TextUtils.isEmpty(item.getReminderSubTitle());
                } else if (!TextUtils.isEmpty(item.getItemSubtitle())) {
                    sFRobotoTextView.setText(item.getItemSubtitle());
                    zIsEmpty = false;
                }
                if (!zIsEmpty) {
                    sFRobotoTextView.setVisibility(0);
                    sFRobotoTextView.setMaxWidth(IntCompanionObject.MAX_VALUE);
                } else {
                    sFRobotoTextView.setVisibility(8);
                    sFRobotoTextView.setText("");
                    sFRobotoTextView.setMaxWidth(0);
                }
            }
        }
    }

    public final void setSingleReminderCase(boolean z10) {
        this.singleReminderCase = z10;
        if (z10) {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
            if (vI3TfJlk instanceof RecoScrollReminderBinding) {
                ViewGroup.LayoutParams layoutParams = ((RecoScrollReminderBinding) vI3TfJlk).llRecco.getLayoutParams();
                layoutParams.height = p497q7.LNd998w.osx7Pl0E(60);
                ((RecoScrollReminderBinding) this.reco4xBinding).llRecco.setLayoutParams(layoutParams);
                androidx.databinding.VI3TfJlk vI3TfJlk2 = this.reco4xBinding;
                ((RecoScrollReminderBinding) vI3TfJlk2).llRecco.setPadding(((RecoScrollReminderBinding) vI3TfJlk2).llRecco.getPaddingStart(), ((RecoScrollReminderBinding) this.reco4xBinding).llRecco.getPaddingTop(), ((RecoScrollReminderBinding) this.reco4xBinding).llRecco.getPaddingEnd(), 0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    public final void setTitle(Item item) {
        AppCompatTextView appCompatTextView;
        Item.LayoutData layout;
        Item.LayoutData layout2;
        String nameTextColor;
        String titleTextColor;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean zIsScrollReminderBinding = isScrollReminderBinding();
        androidx.databinding.VI3TfJlk vI3TfJlk = this.reco4xBinding;
        String str = null;
        if (vI3TfJlk instanceof RecoScrollReminderBinding) {
            appCompatTextView = ((RecoScrollReminderBinding) vI3TfJlk).tvReccoName;
        } else if (vI3TfJlk instanceof ItemIconSmartRemainderBinding) {
            appCompatTextView = ((ItemIconSmartRemainderBinding) vI3TfJlk).tvReccoName;
        } else {
            ItemRecoSmartRemainderV2Binding itemRecoSmartRemainderV2Binding = vI3TfJlk instanceof ItemRecoSmartRemainderV2Binding ? (ItemRecoSmartRemainderV2Binding) vI3TfJlk : null;
            appCompatTextView = itemRecoSmartRemainderV2Binding != null ? itemRecoSmartRemainderV2Binding.tvReccoName : null;
        }
        boolean z10 = true;
        if (zIsScrollReminderBinding && StringsKt.equals(SFConstants.COLLECT, item.getDataType(), true)) {
            if (!TextUtils.isEmpty(item.getmName())) {
                if (appCompatTextView != null) {
                    appCompatTextView.setText(item.getmName());
                }
                z10 = false;
            }
        } else if (zIsScrollReminderBinding && StringsKt.equals(SFConstants.PAYMENT, item.getDataType(), true)) {
            ItemCTA cta = item.getCta();
            if (!TextUtils.isEmpty(cta != null ? cta.getTitle() : null)) {
                if (appCompatTextView != null) {
                    ItemCTA cta2 = item.getCta();
                    appCompatTextView.setText(cta2 != null ? cta2.getTitle() : null);
                }
                z10 = false;
            }
        } else if (zIsScrollReminderBinding && StringsKt.equals(SFConstants.P2P_REMINDER, item.getDataType(), true)) {
            if (!TextUtils.isEmpty(item.getmName())) {
                if (appCompatTextView != null) {
                    appCompatTextView.setText(item.getmName());
                }
                z10 = false;
            }
            if (!z10 && (layout = item.getLayout()) != null) {
                layout.getNameTextColor();
            }
        } else {
            if (appCompatTextView != null) {
                handleTextForTitle(item, appCompatTextView);
            }
            if (zIsScrollReminderBinding && (!TextUtils.isEmpty(item.getmName()) || !TextUtils.isEmpty(item.getmTitle()))) {
                z10 = false;
            }
        }
        if (zIsScrollReminderBinding) {
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(z10 ? 8 : 0);
            }
            if (z10 || appCompatTextView == null) {
                return;
            }
            Item.LayoutData layout3 = item.getLayout();
            if (layout3 == null || (titleTextColor = layout3.getTitleTextColor()) == null) {
                layout2 = item.getLayout();
                if (layout2 != null && (nameTextColor = layout2.getNameTextColor()) != null && !TextUtils.isEmpty(nameTextColor)) {
                    str = nameTextColor;
                }
            } else {
                if (TextUtils.isEmpty(titleTextColor)) {
                    titleTextColor = null;
                }
                if (titleTextColor == null) {
                    layout2 = item.getLayout();
                    if (layout2 != null) {
                        str = nameTextColor;
                    }
                } else {
                    str = titleTextColor;
                }
            }
            SFPaletteUtility.setSfTextColor(appCompatTextView, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, str, this.customAction));
        }
    }

    public final void setupCrossButton(Function1<? super Integer, Unit> onCrossClick) {
        Intrinsics.checkNotNullParameter(onCrossClick, "onCrossClick");
    }

    public final void startOpenAnimation(final int itemPos, final RecyclerView.VI3TfJlk layoutManager, final View view) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(view, "view");
        android.view.View viewFindViewByPosition = layoutManager.findViewByPosition(itemPos);
        if (viewFindViewByPosition != null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(viewFindViewByPosition.getContext(), R.anim.sf_item_fall_down);
            final Runnable runnable = new Runnable() { // from class: net.one97.storefront.view.viewholder.PURLX
                @Override // java.lang.Runnable
                public final void run() {
                    SmartReccoItem.startOpenAnimation$lambda$11(this.njNibPNp, itemPos, layoutManager, view);
                }
            };
            viewFindViewByPosition.setAlpha(1.0f);
            viewFindViewByPosition.setVisibility(0);
            viewFindViewByPosition.startAnimation(animationLoadAnimation);
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.view.viewholder.SmartReccoItem.startOpenAnimation.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setViewAlreadyExpanded(itemPos == layoutManager.getItemCount() - 1);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    new Handler().postDelayed(runnable, 50L);
                }
            });
        }
    }

    public final void updateAccessibilityForScrollReminder(final Item item, final int position, final int totalCount) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (isScrollReminderBinding()) {
            getRootLayout().post(new Runnable() { // from class: net.one97.storefront.view.viewholder.PwmNtje
                @Override // java.lang.Runnable
                public final void run() {
                    SmartReccoItem.updateAccessibilityForScrollReminder$lambda$17(item, this, position, totalCount);
                }
            });
        }
    }

    private final void applyCrossButtonTint() {
    }

    public final void adjustSubtitleMaxWidth() {
    }
}
