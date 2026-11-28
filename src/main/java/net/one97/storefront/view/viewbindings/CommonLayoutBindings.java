package net.one97.storefront.view.viewbindings;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.constraintlayout.widget.RFQ3AA8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFImageView;
import net.one97.storefront.modal.AnimationDataModel;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFClientUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.Utils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewholder.ClickableRVChildViewHolder;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;
import net.one97.storefront.widgets.callback.CustomAction;
import p497q7.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CommonLayoutBindings {
    private CommonLayoutBindings() {
    }

    public static /* synthetic */ void aXYSYCVY(View view, TextView textView, TextView textView2, AnimationDataModel animationDataModel, ViewSwitcher viewSwitcher) {
        Objects.toString(view.getStateMap());
        textView.setVisibility(0);
        textView2.setVisibility(0);
        int rightAnimationCount = animationDataModel.getRightAnimationCount();
        boolean firstTimeAnimation = animationDataModel.getFirstTimeAnimation();
        int i10 = rightAnimationCount + 1;
        animationDataModel.setRightAnimationCount(i10);
        Objects.toString(view.getStateMap());
        viewSwitcher.showNext();
        boolean z10 = i10 % 2 == 0;
        textView2.setClickable(z10);
        textView.setClickable(!z10);
        if (!firstTimeAnimation && i10 < 4) {
            Utils.runOnMainThreadWithDelay(returnRunnable(view, viewSwitcher, textView2, textView, animationDataModel), 2000L);
            return;
        }
        animationDataModel.setFirstTimeAnimation(true);
        textView.setVisibility(8);
        textView.setClickable(false);
    }

    public static /* synthetic */ void eszJ2B0a(Context context, ViewSwitcher viewSwitcher) {
        if (context != null) {
            viewSwitcher.setInAnimation(AnimationUtils.loadAnimation(context, R.anim.sf_info_bar_slide_in));
            viewSwitcher.setOutAnimation(AnimationUtils.loadAnimation(context, R.anim.sf_info_bar_slide_out));
        }
    }

    private static Runnable returnRunnable(final View view, final ViewSwitcher viewSwitcher, final TextView textView, final TextView textView2, final AnimationDataModel animationDataModel) {
        return new Runnable() { // from class: net.one97.storefront.view.viewbindings.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                CommonLayoutBindings.aXYSYCVY(view, textView2, textView, animationDataModel, viewSwitcher);
            }
        };
    }

    public static void setBannerDimensionRatio(ConstraintLayout constraintLayout, String str) {
        if (constraintLayout != null) {
            android.view.View childAt = constraintLayout.getChildCount() > 0 ? constraintLayout.getChildAt(0) : null;
            if (childAt != null) {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8();
                rfq3aa8.mTWLV(constraintLayout);
                rfq3aa8.gOqrBax(childAt.getId(), CommonViewBindings.getRatio(str));
                rfq3aa8.rjljd6i(constraintLayout);
            }
        }
    }

    public static void setBannerMargins(android.view.View view, String str, String str2) {
        int dimension;
        float dimension2;
        if ("v2".equalsIgnoreCase(str2)) {
            Resources resources = view.getResources();
            int i10 = R.dimen.wLeftRightMarginV2;
            dimension = (int) resources.getDimension(i10);
            dimension2 = view.getResources().getDimension(i10);
        } else {
            Resources resources2 = view.getResources();
            int i11 = R.dimen.banner_left_right_margin;
            dimension = (int) resources2.getDimension(i11);
            dimension2 = view.getResources().getDimension(i11);
        }
        int i12 = (int) dimension2;
        if (ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE.equalsIgnoreCase(str)) {
            dimension = 0;
            i12 = 0;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = dimension;
            marginLayoutParams.rightMargin = i12;
        }
    }

    private static void setClickableNonScrollableMovement(TextView textView) {
        textView.setMovementMethod(new LinkMovementMethod() { // from class: net.one97.storefront.view.viewbindings.CommonLayoutBindings.2
            @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
            public boolean onTouchEvent(TextView textView2, Spannable spannable, MotionEvent motionEvent) {
                int action;
                if ((textView2.getText() instanceof Spanned) && ((action = motionEvent.getAction()) == 1 || action == 0)) {
                    int x10 = (int) motionEvent.getX();
                    int y10 = (int) motionEvent.getY();
                    int totalPaddingLeft = x10 - textView2.getTotalPaddingLeft();
                    int totalPaddingTop = y10 - textView2.getTotalPaddingTop();
                    int scrollX = totalPaddingLeft + textView2.getScrollX();
                    int scrollY = totalPaddingTop + textView2.getScrollY();
                    Layout layout = textView2.getLayout();
                    int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
                    ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                    if (clickableSpanArr.length != 0) {
                        if (action == 1) {
                            clickableSpanArr[0].onClick(textView2);
                        }
                        return true;
                    }
                }
                return false;
            }
        });
    }

    public static void setFooter(TextView textView, final View view, final ClickableRVChildViewHolder clickableRVChildViewHolder, CustomAction customAction) {
        SpannableString spannableString;
        SpannableString spannableString2;
        if (view == null || view.getFooter() == null) {
            return;
        }
        if (view.getFooter().getTitle() == null && view.getFooter().getCtaLabel() == null) {
            return;
        }
        textView.setText("");
        if (TextUtils.isEmpty(view.getFooter().getTitle())) {
            spannableString = null;
        } else {
            int i10 = R.color.title_color_regular;
            spannableString = new SpannableString(view.getFooter().getTitle());
            spannableString.setSpan(new ForegroundColorSpan(SFSColorUtils.getParsedColor(view.getFooter().getTextColor(), textView.getContext(), i10)), 0, spannableString.length(), 33);
            textView.setText(spannableString);
            CommonAccessibilityBindings.setAccessibilityTitleContentDescription(textView, view, spannableString.toString());
        }
        if (TextUtils.isEmpty(view.getFooter().getCtaLabel())) {
            return;
        }
        if (spannableString == null) {
            spannableString2 = new SpannableString(view.getFooter().getCtaLabel());
        } else {
            spannableString2 = new SpannableString(" " + view.getFooter().getCtaLabel());
        }
        if (!TextUtils.isEmpty(view.getFooter().getCtaUrl())) {
            spannableString2.setSpan(new ClickableSpan() { // from class: net.one97.storefront.view.viewbindings.CommonLayoutBindings.1
                @Override // android.text.style.ClickableSpan
                public void onClick(android.view.View view2) {
                    clickableRVChildViewHolder.handleFooterClick(view);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    textPaint.setUnderlineText(false);
                }
            }, 0, spannableString2.length(), 33);
            setClickableNonScrollableMovement(textView);
        }
        spannableString2.setSpan(new ForegroundColorSpan(SFSColorUtils.getParsedColor(view.getFooter().getCtaLabelColor(), textView.getContext(), R.color.cta_color_regular)), 0, spannableString2.length(), 33);
        textView.append(spannableString2);
        CommonAccessibilityBindings.setAccessibilityTitleContentDescription(textView, view, ((Object) textView.getContentDescription()) + " " + ((Object) spannableString2));
    }

    public static void setGuidelineEnd(Guideline guideline, View view, ClickableRVChildViewHolder clickableRVChildViewHolder) {
        if (view == null || view.getViewTab() == null) {
            return;
        }
        if (TextUtils.isEmpty(view.getViewTab().getBgColor())) {
            guideline.setGuidelineEnd(LNd998w.osx7Pl0E(12));
            return;
        }
        if (!TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
            guideline.setGuidelineEnd(LNd998w.osx7Pl0E(16));
        } else if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
            guideline.setGuidelineEnd(LNd998w.osx7Pl0E(20));
        } else {
            guideline.setGuidelineEnd(LNd998w.osx7Pl0E(12));
        }
    }

    public static void setLayoutMarginVertical(SFImageView sFImageView, Item item) {
        float itemLeftMargin = (ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN.equalsIgnoreCase(item.getParentType()) && "v1".equalsIgnoreCase(item.getStorefrontUiType())) ? WidgetUtil.INSTANCE.getItemLeftMargin() : 0.0f;
        if (sFImageView.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) sFImageView.getLayoutParams();
            int i10 = (int) itemLeftMargin;
            layoutParams.setMargins(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i10, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i10);
            sFImageView.setLayoutParams(layoutParams);
        }
    }

    public static void setPillTabBackground(android.view.View view, View view2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(60.0f);
        String borderColor = null;
        String bgColor = (view2 == null || view2.getViewTab() == null) ? null : view2.getViewTab().getBgColor();
        if (view2 != null && view2.getViewTab() != null) {
            borderColor = view2.getViewTab().getBorderColor();
        }
        if (TextUtils.isEmpty(bgColor)) {
            gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(view.getContext(), R.color.transparent));
        } else {
            gradientDrawable.setColor(SFSColorUtils.getParsedColor(bgColor, view.getContext(), R.color.transparent));
        }
        if (!TextUtils.isEmpty(borderColor)) {
            gradientDrawable.setStroke(1, SFSColorUtils.getParsedColor(borderColor, view.getContext(), R.color.transparent));
        }
        view.setBackground(gradientDrawable);
    }

    public static Boolean setScrollerVisibility(SeekBar seekBar, View view, CustomAction customAction) {
        ArrayList<Item> arrayList = null;
        if (seekBar == null) {
            return null;
        }
        if (view == null) {
            seekBar.setVisibility(8);
            return Boolean.FALSE;
        }
        boolean zIsEmpty = ViewHolderFactory.TYPE_CAROUSEL_4.equals(view.getType()) || ViewHolderFactory.CAROUSEL_PORTRAIT_SMALL.equalsIgnoreCase(view.getType()) || ViewHolderFactory.TYPE_SMART_CAROUSEL_CARD_2XN.equalsIgnoreCase(view.getType()) || (ViewHolderFactory.TYPE_CAROUSEL_TICKER.equalsIgnoreCase(view.getType()) && "v1".equalsIgnoreCase(view.getStorefrontUiType()));
        if (zIsEmpty && ViewHolderFactory.TYPE_CAROUSEL_TICKER.equalsIgnoreCase(view.getType())) {
            try {
                if (view.getSubViews() != null && !view.getSubViews().isEmpty() && view.getSubViews().get(0) != null) {
                    arrayList = (ArrayList) view.getSubViews().get(0).getItems();
                }
                zIsEmpty = RecoUtils.INSTANCE.getFilterItemListInternal(arrayList, false).isEmpty();
            } catch (Exception e10) {
                LogUtils.e("CommonLayoutBindings", "Unexpected exception", e10);
            }
        }
        if (zIsEmpty && view.getmMetaLayout() != null && view.getmMetaLayout().getShowScrollIndicator()) {
            seekBar.setVisibility(0);
        } else {
            seekBar.setVisibility(8);
        }
        return Boolean.valueOf(seekBar.getVisibility() == 0);
    }

    public static void setTitleItemMargin(android.view.View view, View view2, SFItemVHWithRV sFItemVHWithRV) {
        if (view2 != null) {
            if ((ViewHolderFactory.TYPE_CAROUSEL_4.equalsIgnoreCase(view2.getType()) || ViewHolderFactory.TYPE_CAROUSEL_TICKER.equalsIgnoreCase(view2.getType())) && sFItemVHWithRV != null && SFClientUtils.isHomeClient(sFItemVHWithRV.getIgaHandlerListener())) {
                view.setVisibility(0);
            }
        }
    }

    public static void setTopMargin(android.view.View view, float f10) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) f10;
        }
    }

    public static void setUpAnimation(final ViewSwitcher viewSwitcher, View view, TextView textView, TextView textView2, ClickableRVChildViewHolder clickableRVChildViewHolder) {
        AnimationDataModel animationDataModel;
        if (view == null) {
            return;
        }
        clickableRVChildViewHolder.setIsRecyclable(false);
        view.isCacheResponse();
        if (TextUtils.isEmpty(textView.getText()) || TextUtils.isEmpty(textView2.getText())) {
            HashMap<Object, Object> stateMap = view.getStateMap();
            Boolean bool = SFConstants.SF_BILL_PENDING_STATIC_EVENT_SENT;
            if (stateMap.get(bool) != null && ((Boolean) view.getStateMap().getOrDefault(bool, Boolean.FALSE)).booleanValue()) {
                return;
            }
            Utils.removeHandlerTask();
            if (TextUtils.isEmpty(textView.getText())) {
                textView.setVisibility(8);
                textView.setClickable(false);
                textView2.setVisibility(0);
                textView2.setClickable(true);
                viewSwitcher.setDisplayedChild(1);
            } else {
                textView.setVisibility(0);
                textView.setClickable(true);
                textView2.setVisibility(8);
                textView2.setClickable(false);
                viewSwitcher.setDisplayedChild(0);
            }
            view.getStateMap().put(bool, Boolean.TRUE);
            clickableRVChildViewHolder.sendCustomEventForCommonTabVCta(view, SFConstants.SF_BILL_PENDING_STATIC_TEXT, viewSwitcher.getContext());
            return;
        }
        if (view.getStateMap().containsKey(SFConstants.ANIMATION_DATA_MODEL) && (view.getStateMap().get(SFConstants.ANIMATION_DATA_MODEL) instanceof AnimationDataModel)) {
            animationDataModel = (AnimationDataModel) view.getStateMap().get(SFConstants.ANIMATION_DATA_MODEL);
        } else {
            animationDataModel = new AnimationDataModel(false, 0, false);
            view.getStateMap().put(SFConstants.ANIMATION_DATA_MODEL, animationDataModel);
        }
        final Context context = viewSwitcher.getContext();
        Objects.toString(viewSwitcher.getTag());
        Objects.toString(textView.getText());
        Objects.toString(textView2.getText());
        if (animationDataModel.isAnimationInProgress()) {
            Objects.toString(viewSwitcher.getTag());
            return;
        }
        Objects.toString(viewSwitcher.getTag());
        animationDataModel.setAnimationInProgress(true);
        if (viewSwitcher.getTag() == SFConstants.IS_ANIMATING) {
            Objects.toString(viewSwitcher.getTag());
            textView2.setVisibility(8);
            textView2.setClickable(false);
            animationDataModel.setAnimationInProgress(false);
            return;
        }
        Objects.toString(viewSwitcher.getTag());
        viewSwitcher.setTag(SFConstants.IS_ANIMATING);
        viewSwitcher.setDisplayedChild(0);
        Utils.runOnMainThreadWithDelay(new Runnable() { // from class: net.one97.storefront.view.viewbindings.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                CommonLayoutBindings.eszJ2B0a(context, viewSwitcher);
            }
        }, 250L);
        clickableRVChildViewHolder.sendCustomEventForCommonTabVCta(view, SFConstants.SF_BILL_PENDING_ANIMATION_PLAYED, context);
        animationDataModel.setRightAnimationCount(0);
        Utils.runOnMainThreadWithDelay(returnRunnable(view, viewSwitcher, textView, textView2, animationDataModel), 1000L);
    }

    public static void setViewSwitcherImage(ImageView imageView, String str, String str2, Drawable drawable, CustomAction customAction) {
        ImageUtility.getInstance().loadImageWithPlaceHolder(imageView, str, 0, true, imageView.getContext(), str2, drawable, null, (customAction == null || customAction.getIsfContainerDataProvider() == null || customAction.getIsfContainerDataProvider().getMetaDetails() == null) ? null : customAction.getIsfContainerDataProvider().getMetaDetails());
    }
}
