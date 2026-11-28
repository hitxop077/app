package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.accountlinking.singlebank.viewmodel.uA.lkIInf;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.color.model.SFBgColor;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.ItemAnimatedPillBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.util.UpiLiteUtils;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0012H\u0016J\u0010\u0010'\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0018\u0010(\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020%H\u0002J`\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u00122\b\u0010+\u001a\u0004\u0018\u00010\u00102\b\u0010,\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00102\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\t2\u0006\u00103\u001a\u00020\tH\u0002J\b\u00104\u001a\u00020\u0012H\u0002J\u0018\u00105\u001a\u00020#2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020%H\u0002J\b\u00106\u001a\u000207H\u0002J0\u00108\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u00109\u001a\u00020\u00102\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010<\u001a\u00020\u0010H\u0002J\u0010\u0010=\u001a\u00020#2\u0006\u0010>\u001a\u00020?H\u0002J\u0010\u0010@\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010A\u001a\u00020#H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0019\u001a\u0004\b \u0010\u001d¨\u0006B"}, d2 = {"Lnet/one97/storefront/view/viewholder/AnimatedPillViewHolder;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/ItemAnimatedPillBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "isSFWidget", "", "isSubView", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "<init>", "(Lnet/one97/storefront/databinding/ItemAnimatedPillBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ZZLnet/one97/storefront/modal/sfcommon/View;)V", "RIGHT_ANIMATION_COUNT", "", "MAX_ITERATIONS", "", RkpDetection.RKP_TAG, "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "inAnimation", "Landroid/view/animation/Animation;", "getInAnimation", "()Landroid/view/animation/Animation;", "inAnimation$delegate", "outAnimation", "getOutAnimation", "outAnimation$delegate", "bindItem", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "setBorderAndBgColor", "setUpViewFlipperAndData", "createViewFlipperChild", "viewId", "primaryText", "primaryTextColor", p497q7.SFMiYa.KEY_CONTACT_IMAGEURL, "secondaryText", "secondaryTextColor", "metaDetails", "Lnet/one97/storefront/client/MetaDetails;", "isPrimaryBold", "isSecondaryBold", "defaultLabelColor", "setUpLeftSideAddMoneyAnimation", "getViewFlipper", "Landroid/widget/ViewFlipper;", "sendCustomEvent", "eventAction", "eventLabel", "eventLabel2", "getEventAction", "updateForeground", "viewGroup", "Landroid/view/ViewGroup;", "setIcon", "setupVHForHomeRevampV3", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnimatedPillViewHolder extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private int MAX_ITERATIONS;
    private final String RIGHT_ANIMATION_COUNT;
    private final String TAG;
    private final CustomAction customAction;

    /* JADX INFO: renamed from: handler$delegate, reason: from kotlin metadata */
    private final Lazy handler;

    /* JADX INFO: renamed from: inAnimation$delegate, reason: from kotlin metadata */
    private final Lazy inAnimation;

    /* JADX INFO: renamed from: outAnimation$delegate, reason: from kotlin metadata */
    private final Lazy outAnimation;
    private final View view;
    private final ItemAnimatedPillBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimatedPillViewHolder(ItemAnimatedPillBinding viewBinding, IGAHandlerListener gaListener, CustomAction customAction, boolean z10, boolean z11, View view) {
        super(viewBinding, gaListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Intrinsics.checkNotNullParameter(gaListener, "gaListener");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        Intrinsics.checkNotNullParameter(view, "view");
        this.viewBinding = viewBinding;
        this.customAction = customAction;
        this.view = view;
        this.RIGHT_ANIMATION_COUNT = "rightAnimationCount";
        this.MAX_ITERATIONS = 4;
        String simpleName = AnimatedPillViewHolder.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
        this.handler = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.RFQ3AA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AnimatedPillViewHolder.handler_delegate$lambda$0();
            }
        });
        this.inAnimation = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.LNd998w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AnimatedPillViewHolder.inAnimation_delegate$lambda$2(this.njNibPNp);
            }
        });
        this.outAnimation = LazyKt.lazy(new Function0() { // from class: net.one97.storefront.view.viewholder.N1vNRFSd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AnimatedPillViewHolder.outAnimation_delegate$lambda$4(this.njNibPNp);
            }
        });
        if (z10) {
            ViewGroup.LayoutParams layoutParams = viewBinding.accItemPill.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.bottomMargin = 0;
            }
        }
        setupVHForHomeRevampV3();
        viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0058  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:177:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:59:0x015a  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void createViewFlipperChild(int viewId, String primaryText, String primaryTextColor, String imageUrl, String secondaryText, String secondaryTextColor, MetaDetails metaDetails, boolean isPrimaryBold, boolean isSecondaryBold) {
        CharSequence charSequenceTake;
        Object obj;
        Object next;
        Object next2;
        android.view.View view;
        android.view.View view2;
        CharSequence charSequenceTake2;
        boolean z10;
        ViewFlipper viewFlipper = getViewFlipper();
        LinearLayout linearLayout = viewFlipper != null ? (LinearLayout) viewFlipper.findViewById(viewId) : null;
        String str = SFConstants.INTER_MEDIUM;
        CharSequence charSequenceTake3 = "";
        if (linearLayout != null) {
            if (secondaryText == null || secondaryText.length() == 0) {
                if (primaryText == null) {
                    charSequenceTake = "";
                } else {
                    charSequenceTake = primaryText.length() > 32 ? StringsKt.take(primaryText, 32) : primaryText;
                    if (charSequenceTake == null) {
                        charSequenceTake = "";
                    }
                }
            } else if (primaryText == null) {
                charSequenceTake = "";
            } else {
                charSequenceTake = primaryText;
            }
            Iterator it2 = androidx.core.view.D4KLUvX.aXYSYCVY(linearLayout).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object next3 = it2.next();
                android.view.View view3 = (android.view.View) next3;
                if ((view3 instanceof TextView) && Intrinsics.areEqual(((TextView) view3).getTag(), SFConstants.DYNAMIC_TEXTVIEW)) {
                    obj = next3;
                    break;
                }
            }
            TextView textView = obj instanceof TextView ? (TextView) obj : null;
            if (textView != null) {
                textView.setText(charSequenceTake);
            }
            if (textView != null) {
                ExtensionUtils.INSTANCE.setCustomFont(textView, getContext(), isPrimaryBold ? SFConstants.INTER_BOLD : SFConstants.INTER_MEDIUM);
            }
            if (textView != null) {
                setTextColor(textView, SFPalette.TEXT.ITEM_TITLE_COLOR, primaryTextColor, defaultLabelColor());
            }
            Iterator it3 = androidx.core.view.D4KLUvX.aXYSYCVY(linearLayout).iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it3.next();
                    view2 = (android.view.View) next;
                }
            } while (!((view2 instanceof TextView) && Intrinsics.areEqual(((TextView) view2).getTag(), SFConstants.DYNAMIC_TEXTVIEW_SECONDARY)));
            TextView textView2 = next instanceof TextView ? (TextView) next : null;
            if (!(secondaryText == null || secondaryText.length() == 0)) {
                if ((primaryText != null ? primaryText.length() : 0) < 32) {
                    if ((primaryText != null ? primaryText.length() : 0) + secondaryText.length() > 32) {
                        int length = 32 - (primaryText != null ? primaryText.length() : 0);
                        if (length > 0) {
                            charSequenceTake3 = StringsKt.take(secondaryText, length);
                        }
                    } else {
                        charSequenceTake3 = secondaryText;
                    }
                    if (textView2 != null) {
                        textView2.setText(charSequenceTake3);
                    }
                    if (textView2 != null) {
                        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
                        Context context = getContext();
                        if (isSecondaryBold) {
                            str = SFConstants.INTER_BOLD;
                        }
                        companion.setCustomFont(textView2, context, str);
                    }
                    if (textView2 != null) {
                        textView2.setVisibility(charSequenceTake3.length() > 0 ? 0 : 8);
                    }
                } else if (textView2 != null) {
                    textView2.setVisibility(8);
                }
            } else if (textView2 != null) {
                textView2.setVisibility(8);
            }
            Iterator it4 = androidx.core.view.D4KLUvX.aXYSYCVY(linearLayout).iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                } else {
                    next2 = it4.next();
                    view = (android.view.View) next2;
                }
            } while (!((view instanceof ImageView) && Intrinsics.areEqual(((ImageView) view).getTag(), SFConstants.DYNAMIC_IMAGEVIEW)));
            ImageView imageView = next2 instanceof ImageView ? (ImageView) next2 : null;
            if (imageView != null) {
                ImageUtility imageUtility = ImageUtility.getInstance();
                Context context2 = getContext();
                View view4 = this.view;
                imageUtility.loadImageWithOutCornerRadius(imageView, imageUrl, false, context2, view4 != null ? view4.getVerticalName() : null, metaDetails);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        linearLayout2.setId(viewId);
        linearLayout2.setOrientation(0);
        linearLayout2.setImportantForAccessibility(2);
        updateForeground(linearLayout2);
        linearLayout2.setGravity(8388627);
        if (secondaryText == null || secondaryText.length() == 0) {
            if (primaryText == null) {
                charSequenceTake2 = "";
            } else {
                charSequenceTake2 = primaryText.length() > 32 ? StringsKt.take(primaryText, 32) : primaryText;
                if (charSequenceTake2 == null) {
                    charSequenceTake2 = "";
                }
            }
        } else if (primaryText == null) {
            charSequenceTake2 = "";
        } else {
            charSequenceTake2 = primaryText;
        }
        TextView textView3 = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        textView3.setLayoutParams(layoutParams);
        textView3.setTag(SFConstants.DYNAMIC_TEXTVIEW);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView3.setEllipsize(truncateAt);
        textView3.setClickable(false);
        textView3.setImportantForAccessibility(2);
        textView3.setSingleLine(true);
        textView3.setTextSize(1, 12.0f);
        textView3.setVisibility(0);
        textView3.setText(charSequenceTake2);
        ExtensionUtils.Companion companion2 = ExtensionUtils.INSTANCE;
        companion2.setCustomFont(textView3, textView3.getContext(), isPrimaryBold ? SFConstants.INTER_BOLD : SFConstants.INTER_MEDIUM);
        setTextColor(textView3, SFPalette.TEXT.ITEM_TITLE_COLOR, primaryTextColor, defaultLabelColor());
        textView3.setGravity(16);
        linearLayout2.addView(textView3);
        if (secondaryText == null || secondaryText.length() == 0) {
            z10 = true;
        } else {
            if ((primaryText != null ? primaryText.length() : 0) < 32) {
                textView3.append(" ");
                if ((primaryText != null ? primaryText.length() : 0) + secondaryText.length() > 32) {
                    int length2 = 32 - (primaryText != null ? primaryText.length() : 0);
                    if (length2 > 0) {
                        charSequenceTake3 = StringsKt.take(secondaryText, length2);
                    }
                } else {
                    charSequenceTake3 = secondaryText;
                }
                if (charSequenceTake3.length() > 0) {
                    TextView textView4 = new TextView(getContext());
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    textView4.setLayoutParams(layoutParams2);
                    textView4.setTag(SFConstants.DYNAMIC_TEXTVIEW_SECONDARY);
                    textView4.setEllipsize(truncateAt);
                    textView4.setClickable(false);
                    textView4.setImportantForAccessibility(2);
                    z10 = true;
                    textView4.setSingleLine(true);
                    textView4.setTextSize(1, 12.0f);
                    textView4.setVisibility(0);
                    textView4.setText(charSequenceTake3);
                    Context context3 = textView4.getContext();
                    if (isSecondaryBold) {
                        str = SFConstants.INTER_BOLD;
                    }
                    companion2.setCustomFont(textView4, context3, str);
                    setTextColor(textView4, SFPalette.TEXT.ITEM_SUBTITLE_COLOR, secondaryTextColor, defaultLabelColor());
                    textView4.setGravity(16);
                    linearLayout2.addView(textView4);
                } else {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
        }
        if (!((imageUrl == null || imageUrl.length() == 0) ? z10 : false)) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            ImageView sFBaseImageView = new SFBaseImageView(context4, null);
            Resources resources = sFBaseImageView.getResources();
            int i10 = R.dimen.dimen_16dp;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(resources.getDimensionPixelSize(i10), sFBaseImageView.getResources().getDimensionPixelSize(i10));
            layoutParams3.setMarginStart(p497q7.LNd998w.osx7Pl0E(6));
            layoutParams3.gravity = 16;
            sFBaseImageView.setLayoutParams(layoutParams3);
            sFBaseImageView.setTag(SFConstants.DYNAMIC_IMAGEVIEW);
            sFBaseImageView.setVisibility(0);
            sFBaseImageView.setFocusable(false);
            sFBaseImageView.setImportantForAccessibility(2);
            ImageUtility imageUtility2 = ImageUtility.getInstance();
            Context context5 = getContext();
            View view5 = this.view;
            imageUtility2.loadImageWithOutCornerRadius(sFBaseImageView, imageUrl, false, context5, view5 != null ? view5.getVerticalName() : null, metaDetails);
            linearLayout2.addView(sFBaseImageView);
        }
        ViewFlipper viewFlipper2 = getViewFlipper();
        if (viewFlipper2 != null) {
            viewFlipper2.addView(linearLayout2);
        }
    }

    public static /* synthetic */ void createViewFlipperChild$default(AnimatedPillViewHolder animatedPillViewHolder, int i10, String str, String str2, String str3, String str4, String str5, MetaDetails metaDetails, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str4 = null;
        }
        if ((i11 & 32) != 0) {
            str5 = null;
        }
        animatedPillViewHolder.createViewFlipperChild(i10, str, str2, str3, str4, str5, metaDetails, z10, z11);
    }

    private final int defaultLabelColor() {
        return R.color.color_414244;
    }

    private final String getEventAction() {
        return GAUtil.SMART_ICON_SCROLL_TICKER_ANIMATION_PLAYED;
    }

    private final Handler getHandler() {
        return (Handler) this.handler.getValue();
    }

    private final Animation getInAnimation() {
        return (Animation) this.inAnimation.getValue();
    }

    private final Animation getOutAnimation() {
        return (Animation) this.outAnimation.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ViewFlipper getViewFlipper() {
        ViewFlipper viewFlipper = this.viewBinding.viewFlipper;
        Intrinsics.checkNotNullExpressionValue(viewFlipper, "viewFlipper");
        return viewFlipper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler handler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Animation inAnimation_delegate$lambda$2(AnimatedPillViewHolder animatedPillViewHolder) {
        Context context = animatedPillViewHolder.getContext();
        if (context != null) {
            return AnimationUtils.loadAnimation(context, R.anim.sf_info_bar_slide_in);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Animation outAnimation_delegate$lambda$4(AnimatedPillViewHolder animatedPillViewHolder) {
        Context context = animatedPillViewHolder.getContext();
        if (context != null) {
            return AnimationUtils.loadAnimation(context, R.anim.sf_info_bar_slide_out);
        }
        return null;
    }

    public static /* synthetic */ void sendCustomEvent$default(AnimatedPillViewHolder animatedPillViewHolder, Item item, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        animatedPillViewHolder.sendCustomEvent(item, str, str2, str3);
    }

    private final void setBorderAndBgColor(Item item) {
        int i10 = StringsKt.equals(SFConstants.RECCO_TYPE, item.getItemType(), true) ? R.color.white : R.color.color_F0F3F5;
        int i11 = i10;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        LinearLayout accItemPill = this.viewBinding.accItemPill;
        Intrinsics.checkNotNullExpressionValue(accItemPill, "accItemPill");
        SFPalette.BG bg2 = SFPalette.BG.ITEM_BG_COLOR;
        Item.LayoutData layout = item.getLayout();
        SFBgColor sFBgColorCreateSfBgColor = SFPaletteUtility.createSfBgColor(bg2, i10, layout != null ? layout.getBgColor() : null, getmCustomAction());
        SFPalette.BORDER border = SFPalette.BORDER.ITEM_BORDER;
        Item.LayoutData layout2 = item.getLayout();
        widgetUtil.updateContainerBackground((android.view.View) accItemPill, sFBgColorCreateSfBgColor, SFPaletteUtility.createSfBorderColor(border, i11, layout2 != null ? layout2.getBorderColor() : null, getmCustomAction()), (Integer) 1);
    }

    private final void setIcon(Item item) {
        String str = item.getmImageUrl();
        if (str == null || str.length() == 0) {
            this.viewBinding.thumbnail.setVisibility(8);
            return;
        }
        Object orDefault = item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        ImageUtility.getInstance().loadImageWithOutCornerRadius(this.viewBinding.thumbnail, item.getmImageUrl(), false, getContext(), item.getVerticalName(), orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null);
        this.viewBinding.thumbnail.setVisibility(0);
    }

    private final void setUpLeftSideAddMoneyAnimation(final View view, Item item) {
        if (this.viewBinding != null) {
            ViewFlipper viewFlipper = getViewFlipper();
            if (Intrinsics.areEqual(viewFlipper != null ? viewFlipper.getTag() : null, SFConstants.IS_ANIMATING)) {
                return;
            }
            ViewFlipper viewFlipper2 = getViewFlipper();
            if (viewFlipper2 != null) {
                viewFlipper2.setTag(SFConstants.IS_ANIMATING);
            }
            getHandler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    AnimatedPillViewHolder.setUpLeftSideAddMoneyAnimation$lambda$22(this.njNibPNp);
                }
            }, 250L);
            Animation inAnimation = getInAnimation();
            if (inAnimation != null) {
                inAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: net.one97.storefront.view.viewholder.AnimatedPillViewHolder.setUpLeftSideAddMoneyAnimation.2
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                        Object obj = view.getStateMap().get(this.RIGHT_ANIMATION_COUNT);
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        int iIntValue = (num != null ? num.intValue() : 0) + 1;
                        String unused = this.TAG;
                        if (this.viewBinding != null && this.MAX_ITERATIONS <= iIntValue) {
                            String unused2 = this.TAG;
                            ViewFlipper viewFlipper3 = this.getViewFlipper();
                            if (viewFlipper3 != null) {
                                viewFlipper3.stopFlipping();
                            }
                        }
                        HashMap<Object, Object> stateMap = view.getStateMap();
                        Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
                        stateMap.put(this.RIGHT_ANIMATION_COUNT, Integer.valueOf(iIntValue));
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }
                });
            }
            getHandler().postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    AnimatedPillViewHolder.setUpLeftSideAddMoneyAnimation$lambda$23(this.njNibPNp);
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLeftSideAddMoneyAnimation$lambda$22(AnimatedPillViewHolder animatedPillViewHolder) {
        String str = animatedPillViewHolder.TAG;
        if (animatedPillViewHolder.getContext() != null) {
            ViewFlipper viewFlipper = animatedPillViewHolder.getViewFlipper();
            if (viewFlipper != null) {
                viewFlipper.setInAnimation(animatedPillViewHolder.getInAnimation());
            }
            ViewFlipper viewFlipper2 = animatedPillViewHolder.getViewFlipper();
            if (viewFlipper2 != null) {
                viewFlipper2.setOutAnimation(animatedPillViewHolder.getOutAnimation());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpLeftSideAddMoneyAnimation$lambda$23(AnimatedPillViewHolder animatedPillViewHolder) {
        ViewFlipper viewFlipper = animatedPillViewHolder.getViewFlipper();
        if (viewFlipper != null) {
            viewFlipper.setDisplayedChild(1);
        }
        ViewFlipper viewFlipper2 = animatedPillViewHolder.getViewFlipper();
        if (viewFlipper2 != null) {
            viewFlipper2.setFlipInterval(2000);
        }
        ViewFlipper viewFlipper3 = animatedPillViewHolder.getViewFlipper();
        if (viewFlipper3 != null) {
            viewFlipper3.startFlipping();
        }
    }

    private final void setUpViewFlipperAndData(View view, Item item) {
        AnimatedPillViewHolder animatedPillViewHolder;
        String str;
        StringBuilder sb2;
        boolean z10;
        Item item2 = item;
        Item.LayoutData layout = item2.getLayout();
        String str2 = layout != null ? layout.getmLabel() : null;
        boolean z11 = item2.getCustomProperties().getBoolean("llabel_bold");
        boolean z12 = item2.getCustomProperties().getBoolean("rlabel_bold");
        Object orDefault = item2.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null);
        MetaDetails metaDetails = orDefault instanceof MetaDetails ? (MetaDetails) orDefault : null;
        String string = item2.getmName() + " " + str2;
        if (SFUtils.shouldAnimateLeftSideItem(item2)) {
            boolean zCheckLowBalanceAnimationFlag = SFUtils.checkLowBalanceAnimationFlag(item2);
            boolean zCheckAddMoneyAnimationFlag = SFUtils.checkAddMoneyAnimationFlag(item2);
            String str3 = item2.getmName();
            Item.LayoutData layout2 = item2.getLayout();
            createViewFlipperChild(1, str3, layout2 != null ? layout2.getTextColor() : null, item2.getmAltImageUrl(), str2, new UpiLiteUtils().getTextColorBasedOnAnimationFlags(item2, zCheckLowBalanceAnimationFlag, zCheckAddMoneyAnimationFlag), metaDetails, z11, z12);
            str = str2;
            StringBuilder sb3 = new StringBuilder(item2.getmName() + " " + str);
            if (zCheckLowBalanceAnimationFlag) {
                String itemSubtitle = item2.getItemSubtitle();
                Item.LayoutData layout3 = item2.getLayout();
                String nameTextColor = layout3 != null ? layout3.getNameTextColor() : null;
                ItemCTA cta = item2.getCta();
                z10 = zCheckAddMoneyAnimationFlag;
                sb2 = sb3;
                createViewFlipperChild$default(this, 3, itemSubtitle, nameTextColor, cta != null ? cta.getIconImageUrl() : null, null, null, metaDetails, z11, z12, 48, null);
                sb2.append(" " + item.getItemSubtitle());
            } else {
                sb2 = sb3;
                z10 = zCheckAddMoneyAnimationFlag;
            }
            if (z10) {
                String label = item.getCta().getLabel();
                ItemCTA cta2 = item.getCta();
                createViewFlipperChild$default(this, 2, label, cta2 != null ? cta2.getLabelTextColor() : null, item.getCta().getIconImageUrl(), null, null, metaDetails, z11, z12, 48, null);
                animatedPillViewHolder = this;
                sb2.append(" " + item.getCta().getLabel());
            } else {
                animatedPillViewHolder = this;
            }
            string = sb2.toString();
            ViewFlipper viewFlipper = animatedPillViewHolder.getViewFlipper();
            if (viewFlipper != null) {
                viewFlipper.setVisibility(0);
            }
            item2 = item;
            animatedPillViewHolder.MAX_ITERATIONS = new UpiLiteUtils().updateIterationCount(z10, zCheckLowBalanceAnimationFlag, item2);
            setUpLeftSideAddMoneyAnimation(view, item);
            animatedPillViewHolder.sendCustomEvent(item2, animatedPillViewHolder.getEventAction(), z10 ? "add_money" : null, zCheckLowBalanceAnimationFlag ? GAUtil.LOW_BALANCE : null);
        } else {
            animatedPillViewHolder = this;
            str = str2;
            ViewFlipper viewFlipper2 = animatedPillViewHolder.getViewFlipper();
            if (viewFlipper2 != null) {
                viewFlipper2.setVisibility(8);
            }
        }
        CommonViewBindings.setAccessibilityItemContentDescription(animatedPillViewHolder.viewBinding.accItemPill, item2, string, str);
        animatedPillViewHolder.setIcon(item2);
        animatedPillViewHolder.handleGAImpression(item2, animatedPillViewHolder.getAbsoluteAdapterPosition());
    }

    private final void updateForeground(ViewGroup viewGroup) {
        SFPaletteUtility.setSfBgColor(viewGroup, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_RIPPLE_COLOR, R.color.gray_background_color, String.valueOf(R.drawable.sf_item_list_ripple_8dp_radius), getmCustomAction()));
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item item, int position) {
        Intrinsics.checkNotNullParameter(item, "item");
        setGAData(item.getGaData());
        setBorderAndBgColor(item);
        enableItemClick();
        setUpViewFlipperAndData(this.view, item);
        this.viewBinding.setVariable(BR.item, item);
        this.viewBinding.setVariable(BR.position, Integer.valueOf(position));
        this.viewBinding.setVariable(BR.customAction, getmCustomAction());
        this.viewBinding.executePendingBindings();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        Context context = this.viewBinding.accItemPill.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewGroup.LayoutParams layoutParams = this.viewBinding.thumbnail.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = p497q7.LNd998w.osx7Pl0E(6);
        }
        this.viewBinding.thumbnail.setLayoutParams(marginLayoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.viewBinding.accItemPill.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.height = p497q7.LNd998w.osx7Pl0E(36);
        }
        this.viewBinding.accItemPill.setLayoutParams(marginLayoutParams2);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        LinearLayout accItemPill = this.viewBinding.accItemPill;
        Intrinsics.checkNotNullExpressionValue(accItemPill, "accItemPill");
        widgetUtil.setWidgetContainerPadding(accItemPill, p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(8), p497q7.LNd998w.osx7Pl0E(12), p497q7.LNd998w.osx7Pl0E(8));
        this.viewBinding.accItemPill.setBackground(widgetUtil.getCustomBackground(context, (96 & 2) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : resolveColorInVH(SFPalette.BG.ITEM_BG_COLOR, (String) null, R.color.white), (96 & 4) != 0 ? 0 : p497q7.LNd998w.osx7Pl0E(2000), (96 & 8) != 0 ? fc6oya3h.RFQ3AA8.eLbhX59K(context, R.color.transparent) : 0, (96 & 16) == 0 ? 0 : 0, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? GradientDrawable.Orientation.TOP_BOTTOM : null));
        this.viewBinding.accItemPill.setForeground(widgetUtil.setCustomForeground(context, Integer.valueOf(p497q7.LNd998w.osx7Pl0E(2000)), getmCustomAction()));
    }

    private final void sendCustomEvent(Item item, String eventAction, String eventLabel, String eventLabel2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_action", eventAction);
        if (eventLabel != null) {
            map.put("event_label", eventLabel);
        }
        if (eventLabel2 != null) {
            map.put(lkIInf.BSvwrLTBNS, eventLabel2);
        }
        map.put("vertical_name", item.getVerticalName());
        map.put("screenName", item.getScreenName());
        map.put("view_id", item.getParentId());
        map.put("item_id", item.getmId());
        map.put(GAUtil.EVENT, "custom_event");
        map.put("is_dark", Boolean.valueOf(CustomActionHelper.INSTANCE.isDarkModeEnabled(this.customAction)));
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, getContext());
    }
}
