package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.databinding.Lyt4xnGridBinding;
import net.one97.storefront.databinding.LytInputCtaBinding;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvV2Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SmartGroupGrid4XNVHV2 extends SmartGroupGrid4XNVH {
    private int MAX_ITERATIONS;
    private boolean firstTimeAnimation;
    private Handler handler;
    private boolean isAnimationInProgress;
    private View mShimmer;
    private int rightAnimationCount;
    public SmartGroupGrid4xnRvV2Binding smartGroupGrid4xnRvV2Binding;

    public SmartGroupGrid4XNVHV2(ViewGroup viewGroup, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10) {
        this(viewGroup, vI3TfJlk, iGAHandlerListener, customAction, i10, z10, false, -1);
    }

    private int defaultLabelColor() {
        return R.color.title_color_regular;
    }

    private int getDefaultBgHeaderColor() {
        return R.color.transparent;
    }

    private void hideV2Header() {
        this.smartGroupGrid4xnRvV2Binding.clColorSupport.setVisibility(8);
        getAccTextRightContainer().setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$returnRunnable$7() {
        this.rightAnimationCount++;
        this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.showNext();
        if (this.rightAnimationCount % 2 == 0) {
            this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setClickable(true);
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setClickable(false);
        } else {
            this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setClickable(false);
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setClickable(true);
        }
        if (!this.firstTimeAnimation && this.rightAnimationCount < this.MAX_ITERATIONS) {
            runnableLeftAnimation();
            return;
        }
        this.firstTimeAnimation = true;
        this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setVisibility(8);
        this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpAnimation$6() {
        Context context = this.context;
        if (context != null) {
            this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setInAnimation(AnimationUtils.loadAnimation(context, R.anim.sf_info_bar_slide_in));
            this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setOutAnimation(AnimationUtils.loadAnimation(this.context, R.anim.sf_info_bar_slide_out));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpViewForAnimatingRightCta$4(net.one97.storefront.modal.sfcommon.View view, View view2) {
        LogUtils.d("4XN-Header", "leftLabelOne clicked");
        handleRedirectionTabVCtaClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpViewForAnimatingRightCta$5(net.one97.storefront.modal.sfcommon.View view, View view2) {
        LogUtils.d("4XN-Header", "leftLabelTwo clicked");
        handleRedirectionTabVCtaClick(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHeader4xn$0(Item item, int i10, View view) {
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), ((SmartGroupGrid4XNVH) this).customAction), item);
        getIgaHandlerListener().onItemClick(item, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateHeader4xn$1(Item item, int i10, View view) {
        handleVPAClick(item, i10);
    }

    private void removeShimmerView(View view, ViewGroup viewGroup) {
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) view.findViewById(R.id.shimmer_parent2);
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.mTWLV();
            viewGroup.removeView(view);
        }
    }

    private Runnable returnRunnable() {
        return new Runnable() { // from class: net.one97.storefront.view.viewholder.BdD6v
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$returnRunnable$7();
            }
        };
    }

    private void runnableLeftAnimation() {
        this.handler.postDelayed(returnRunnable(), 2000L);
    }

    private void setUpAnimation(net.one97.storefront.modal.sfcommon.View view) {
        view.isCacheResponse();
        Objects.toString(this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.getTag());
        if (TextUtils.isEmpty(this.smartGroupGrid4xnRvV2Binding.leftLabelOne.getText()) || TextUtils.isEmpty(this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.getText())) {
            this.handler.removeCallbacksAndMessages(null);
            if (TextUtils.isEmpty(this.smartGroupGrid4xnRvV2Binding.leftLabelOne.getText())) {
                this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setClickable(false);
                this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setVisibility(0);
                this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setClickable(true);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setDisplayedChild(1);
            } else {
                this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setVisibility(0);
                this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setClickable(true);
                this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setClickable(false);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setDisplayedChild(0);
            }
            sendCustomEventForCommonTabVCta(view, SFConstants.SF_BILL_PENDING_STATIC_TEXT, getContext());
            return;
        }
        if (this.isAnimationInProgress) {
            Objects.toString(this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.getTag());
            return;
        }
        Objects.toString(this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.getTag());
        this.isAnimationInProgress = true;
        SmartGroupGrid4xnRvV2Binding smartGroupGrid4xnRvV2Binding = this.smartGroupGrid4xnRvV2Binding;
        if (smartGroupGrid4xnRvV2Binding == null || smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.getTag() == SFConstants.IS_ANIMATING) {
            Objects.toString(this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.getTag());
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setVisibility(8);
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setClickable(false);
            this.isAnimationInProgress = false;
            return;
        }
        Objects.toString(this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.getTag());
        this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setTag(SFConstants.IS_ANIMATING);
        this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setDisplayedChild(0);
        this.handler.postDelayed(new Runnable() { // from class: net.one97.storefront.view.viewholder.UpCEL
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$setUpAnimation$6();
            }
        }, 250L);
        sendCustomEventForCommonTabVCta(view, SFConstants.SF_BILL_PENDING_ANIMATION_PLAYED, getContext());
        this.handler.postDelayed(returnRunnable(), 1000L);
    }

    private void setUpViewForAnimatingRightCta(final net.one97.storefront.modal.sfcommon.View view, String str, String str2, String str3, String str4, String str5) {
        try {
            this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setFilters(new InputFilter[0]);
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setFilters(new InputFilter[0]);
            if (str != null) {
                this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setText(str.toString());
            }
            if (str2 != null) {
                this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setText(str2.toString());
            }
            this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setVisibility(0);
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setVisibility(0);
            this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setVisibility(0);
            this.smartGroupGrid4xnRvV2Binding.viewSwitcherImage.setVisibility(0);
            int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(this.context, defaultLabelColor());
            if (!TextUtils.isEmpty(str3)) {
                iELbhX59K = SFSColorUtils.getParsedColor(str3, this.context, defaultLabelColor());
            }
            this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setTextColor(iELbhX59K);
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setTextColor(iELbhX59K);
            getAccTextRightContainer().setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.BlLMP4ep
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SmartGroupGrid4XNVHV2.sgXstV(view2);
                }
            });
            CommonViewBindings.setViewSwitcherImage(this.smartGroupGrid4xnRvV2Binding.viewSwitcherImage, str4, view.getVerticalName(), WidgetUtil.getFallbackDrawable(this.context, ((SmartGroupGrid4XNVH) this).customAction), ((SmartGroupGrid4XNVH) this).customAction);
            LogUtils.d("4XN-Header", "leftLabelOne and leftLabelTwo setting clickable true");
            this.smartGroupGrid4xnRvV2Binding.viewSwitcherImage.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.VxC6IxVA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SmartGroupGrid4XNVHV2.fIz14cTt(view2);
                }
            });
            this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.IN53Wicu
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.njNibPNp.lambda$setUpViewForAnimatingRightCta$4(view, view2);
                }
            });
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.WU4rYI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.njNibPNp.lambda$setUpViewForAnimatingRightCta$5(view, view2);
                }
            });
            this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setClickable(true);
            this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setClickable(true);
            setUpAnimation(view);
            updateContainerAsPill(false);
        } catch (Exception e10) {
            e10.getMessage();
            try {
                TextView textView = this.smartGroupGrid4xnRvV2Binding.leftLabelOne;
                if (str == null) {
                    str = "";
                }
                textView.setText(str);
                TextView textView2 = this.smartGroupGrid4xnRvV2Binding.leftLabelTwo;
                if (str2 == null) {
                    str2 = "";
                }
                textView2.setText(str2);
            } catch (Exception e11) {
                e11.getMessage();
                this.smartGroupGrid4xnRvV2Binding.leftLabelOne.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.leftLabelTwo.setVisibility(8);
            }
        }
    }

    private void showLeftTab(net.one97.storefront.modal.sfcommon.View view) {
        if (TextUtils.isEmpty(view.getTitle())) {
            hideV2Header();
            return;
        }
        getUiView().setVisibility(0);
        this.smartGroupGrid4xnRvV2Binding.quickMoney.setText(view.getTitle());
        this.smartGroupGrid4xnRvV2Binding.tvLeftTabV2.setVisibility(8);
    }

    private void showRightTabV2(net.one97.storefront.modal.sfcommon.View view, Item item) {
        if (!TextUtils.isEmpty(item.getmImageUrl())) {
            getRecentImage().setVisibility(0);
            ImageUtility.loadImageAsync(getRecentImage(), this.context, item.getmImageUrl(), view.getVerticalName(), (MetaDetails) item.getStateMap().getOrDefault(SFConstants.SF_META_DETAILS, null));
        }
        String str = "";
        if (item.getmName() != null && !TextUtils.isEmpty(item.getmName())) {
            str = "" + item.getmName();
        }
        if (item.getLayout() != null && item.getLayout().getmLabel() != null && !TextUtils.isEmpty(item.getLayout().mLabel)) {
            str = str + item.getLayout().mLabel;
        }
        this.smartGroupGrid4xnRvV2Binding.tvTabV2.setVisibility(0);
        this.smartGroupGrid4xnRvV2Binding.tvTabV2.setTextColor(SFSColorUtils.getParsedColor(item.mLayout.getLabelColor(), getContext(), R.color.blue));
        this.smartGroupGrid4xnRvV2Binding.tvTabV2.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showRightViewTab(net.one97.storefront.modal.sfcommon.View view) {
        Context context = this.context;
        int i10 = R.color.transparent_bg;
        getAccTextRightContainer().setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
        if (view == null || TextUtils.isEmpty(view.getTitle())) {
            getAccTextRightContainer().setVisibility(8);
            return;
        }
        Object metaDetails = null;
        if (isValidAnimatingTextPropertiesData(view)) {
            String tabVText = getTabVText(view, SFConstants.TAB_VTEXT1);
            String tabVText2 = getTabVText(view, SFConstants.TAB_VTEXT2);
            String imageUrl = view.getProperties().getImageUrl();
            if (view.getPropertiesMap().getString(SFConstants.TAB_VCTA) != null && !TextUtils.isEmpty(view.getPropertiesMap().getString(SFConstants.TAB_VCTA))) {
                metaDetails = view.getPropertiesMap().getString(SFConstants.TAB_VCTA);
            }
            setUpViewForAnimatingRightCta(view, tabVText, tabVText2, null, imageUrl, metaDetails);
            this.smartGroupGrid4xnRvV2Binding.tvrecent.setVisibility(8);
            getRecentImage().setVisibility(8);
            this.smartGroupGrid4xnRvV2Binding.tvTabV2.setVisibility(8);
            getCTAImageView().setVisibility(8);
            getAccTextRightContainer().setClickable(false);
        }
        if (view.getViewTab() == null || view.getViewTab().getType() == null) {
            getAccTextRightContainer().setVisibility(8);
            return;
        }
        view.getViewTab().getType();
        getAccTextRightContainer().setVisibility(0);
        CustomAction customAction = ((SmartGroupGrid4XNVH) this).customAction;
        if (customAction != null && customAction.getIsfContainerDataProvider() != null && ((SmartGroupGrid4XNVH) this).customAction.getIsfContainerDataProvider().getMetaDetails() != null) {
            metaDetails = ((SmartGroupGrid4XNVH) this).customAction.getIsfContainerDataProvider().getMetaDetails();
        }
        MetaDetails metaDetails2 = metaDetails;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.resetViewTabCtaImageLayout(getCTAImageView(), 12);
        String lowerCase = view.getViewTab().getType().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        switch (lowerCase) {
            case "text":
                if (TextUtils.isEmpty(view.getViewTab().getLabel())) {
                    getAccTextRightContainer().setVisibility(8);
                } else {
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setVisibility(0);
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setText(view.getViewTab().getLabel());
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setTextSize(1, 12.0f);
                    ExtensionUtils.INSTANCE.setCustomFont(this.smartGroupGrid4xnRvV2Binding.tvrecent, this.context, SFConstants.INTER_SEMIBOLD);
                    if (TextUtils.isEmpty(view.getViewTab().getTextColour())) {
                        this.smartGroupGrid4xnRvV2Binding.tvrecent.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.context, getViewTabFallbackColor()));
                    } else {
                        this.smartGroupGrid4xnRvV2Binding.tvrecent.setTextColor(SFSColorUtils.getParsedColor(view.getViewTab().getTextColour(), this.context, getViewTabFallbackColor()));
                    }
                    if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                        getRecentImage().setVisibility(8);
                    } else {
                        getRecentImage().setVisibility(0);
                        ImageUtility.getInstance().loadImageWithPlaceHolder(getRecentImage(), view.getViewTab().getImageUrl(), 0, true, this.context, view.getVerticalName(), WidgetUtil.getFallbackDrawable(this.context, ((SmartGroupGrid4XNVH) this).customAction), null, metaDetails2);
                        getRecentImage().setContentDescription(fc6oya3h.RFQ3AA8.qLLw0g(this.context, R.string.sf_more_options_accsblty));
                    }
                    int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(this.context, i10);
                    if (!TextUtils.isEmpty(view.getViewTab().getBgColor())) {
                        iELbhX59K = SFSColorUtils.getParsedColor(view.getViewTab().getBgColor(), this.context, defaultPillBgColor());
                    }
                    getAccTextRightContainer().setBackground(widgetUtil.setWidgetBackground(this.context, iELbhX59K, this.widgetBg));
                    if ((getAccTextRightContainer().getBackground() instanceof GradientDrawable) && !TextUtils.isEmpty(view.getViewTab().getBorderColor())) {
                        ((GradientDrawable) getAccTextRightContainer().getBackground()).setStroke(1, SFSColorUtils.getParsedColor(view.getViewTab().getBorderColor(), this.context, R.color.transparent));
                    }
                    if (TextUtils.isEmpty(view.getViewTab().getUrl())) {
                        getAccTextRightContainer().setClickable(false);
                    } else {
                        getAccTextRightContainer().setClickable(true);
                    }
                    if (TextUtils.isEmpty(view.getViewTab().getBgColor()) && TextUtils.isEmpty(view.getViewTab().getBorderColor())) {
                        updateContainerAsPill(false);
                    } else {
                        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(8);
                        int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(8);
                        if (!TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                            iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(4);
                        }
                        getAccTextRightContainer().setPadding(iOsx7Pl0E, getAccTextRightContainer().getPaddingTop(), iOsx7Pl0E2, getAccTextRightContainer().getPaddingBottom());
                        updateContainerAsPill(true);
                    }
                }
                getCTAImageView().setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherImage.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.tvTabV2.setVisibility(8);
                break;
            case "image":
                if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                    getAccTextRightContainer().setVisibility(8);
                } else {
                    getCTAImageView().setVisibility(0);
                    ClickableRVChildViewHolder.setImageUrl(getCTAImageView(), view.getViewTab().getImageUrl(), 0, false, true, R.drawable.picasso_default_placeholder, this.context, false, ((SmartGroupGrid4XNVH) this).customAction, true);
                }
                this.smartGroupGrid4xnRvV2Binding.tvrecent.setVisibility(8);
                getRecentImage().setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherImage.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.tvTabV2.setVisibility(8);
                getAccTextRightContainer().setClickable(false);
                updateContainerAsPill(false);
                break;
            case "static_text":
                if (TextUtils.isEmpty(view.getViewTab().getLabel())) {
                    getAccTextRightContainer().setVisibility(8);
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setVisibility(8);
                    getRecentImage().setVisibility(8);
                } else {
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setVisibility(0);
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setText(view.getViewTab().getLabel());
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setTextSize(1, 10.0f);
                    ExtensionUtils.INSTANCE.setCustomFont(this.smartGroupGrid4xnRvV2Binding.tvrecent, this.context, SFConstants.INTER_REGULAR);
                    if (TextUtils.isEmpty(view.getViewTab().getTextColour())) {
                        this.smartGroupGrid4xnRvV2Binding.tvrecent.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.context, getViewTabFallbackColor()));
                    } else {
                        this.smartGroupGrid4xnRvV2Binding.tvrecent.setTextColor(SFSColorUtils.getParsedColor(view.getViewTab().getTextColour(), this.context, getViewTabFallbackColor()));
                    }
                    if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                        getRecentImage().setVisibility(8);
                    } else {
                        getRecentImage().setVisibility(0);
                        ImageUtility.getInstance().loadImageWithPlaceHolder(getRecentImage(), view.getViewTab().getImageUrl(), 0, true, this.context, view.getVerticalName(), WidgetUtil.getFallbackDrawable(this.context, ((SmartGroupGrid4XNVH) this).customAction), null, metaDetails2);
                    }
                    if (TextUtils.isEmpty(view.getViewTab().getUrl())) {
                        getAccTextRightContainer().setClickable(false);
                    } else {
                        getAccTextRightContainer().setClickable(true);
                    }
                    updateContainerAsPill(false);
                    getAccTextRightContainer().setPadding(0, 0, 0, 0);
                }
                getCTAImageView().setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.tvTabV2.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherImage.setVisibility(8);
                break;
            case "big_image":
                if (TextUtils.isEmpty(view.getViewTab().getImageUrl())) {
                    getAccTextRightContainer().setVisibility(8);
                } else {
                    getCTAImageView().setVisibility(0);
                    widgetUtil.applyViewTabBigImageDimensions(getCTAImageView());
                    ClickableRVChildViewHolder.setImageUrl(getCTAImageView(), view.getViewTab().getImageUrl(), 0, false, true, R.drawable.picasso_default_placeholder, this.context, false, ((SmartGroupGrid4XNVH) this).customAction, true);
                }
                this.smartGroupGrid4xnRvV2Binding.tvrecent.setVisibility(8);
                getRecentImage().setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherLeft.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.viewSwitcherImage.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.tvTabV2.setVisibility(8);
                getAccTextRightContainer().setClickable(false);
                updateContainerAsPill(false);
                break;
            default:
                getAccTextRightContainer().setVisibility(8);
                break;
        }
    }

    private void showV2Header(net.one97.storefront.modal.sfcommon.View view) {
        this.smartGroupGrid4xnRvV2Binding.clColorSupport.setVisibility(0);
        getAccTextRightContainer().setVisibility(0);
    }

    private void updateShimmerColor(ShimmerFrameLayout shimmerFrameLayout) {
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.setBackgroundTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this.context, R.color.color_091326)));
            shimmerFrameLayout.findViewById(R.id.textShimmer2).setBackgroundTintList(ColorStateList.valueOf(fc6oya3h.RFQ3AA8.eLbhX59K(this.context, R.color.color_1F2938)));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        view.getTitle();
        view.setGaData(getGAData());
        setAdapterData(view.getItems(), view);
        if (view.getmMetaLayout() != null) {
            String headerBgColor = !TextUtils.isEmpty(view.getmMetaLayout().getHeaderBgColor()) ? view.getmMetaLayout().getHeaderBgColor() : null;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, this.context);
            GradientDrawable gradientDrawable = (GradientDrawable) this.smartGroupGrid4xnRvV2Binding.clColorSupport.getBackground();
            if (gradientColorArray != null) {
                this.smartGroupGrid4xnRvV2Binding.accLlParent.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, gradientColorArray));
                gradientDrawable.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(this.context, R.color.transparent));
            } else {
                this.smartGroupGrid4xnRvV2Binding.accLlParent.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), this.context, R.color.transparent));
                if ("v2".equals(getStorefrontUIType())) {
                    gradientDrawable.setColor(SFSColorUtils.getParsedColor(headerBgColor, getContext(), getDefaultBgHeaderColor()));
                }
            }
            this.smartGroupGrid4xnRvV2Binding.clColorSupport.setBackground(gradientDrawable);
        } else {
            ConstraintLayout constraintLayout = this.smartGroupGrid4xnRvV2Binding.accLlParent;
            Context context = getContext();
            int i10 = R.color.transparent;
            constraintLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(context, i10));
            GradientDrawable gradientDrawable2 = (GradientDrawable) this.smartGroupGrid4xnRvV2Binding.clColorSupport.getBackground();
            gradientDrawable2.setColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10));
            this.smartGroupGrid4xnRvV2Binding.clColorSupport.setBackground(gradientDrawable2);
        }
        this.smartGroupGrid4xnRvV2Binding.setView(view);
        this.smartGroupGrid4xnRvV2Binding.setHandler(this);
        this.smartGroupGrid4xnRvV2Binding.executePendingBindings();
        this.smartGroupGrid4xnRvV2Binding.getRoot().setVisibility(0);
        handleHeaderContainerAndInputCTA(view);
        updateHeader4xn(view);
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public LinearLayout getAccTextRightContainer() {
        return this.smartGroupGrid4xnRvV2Binding.accTextRightContainer;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public ImageView getCTAImageView() {
        return this.smartGroupGrid4xnRvV2Binding.viewTabImage;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public Guideline getGlTop() {
        return this.smartGroupGrid4xnRvV2Binding.glTop;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public LytInputCtaBinding getInputCTABinding() {
        return this.inputCtaBinding;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public androidx.databinding.Gyx10a getInputCta() {
        return this.smartGroupGrid4xnRvV2Binding.inputCta;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public AppCompatImageView getRecentImage() {
        return this.smartGroupGrid4xnRvV2Binding.recentImage;
    }

    public String getTabVText(net.one97.storefront.modal.sfcommon.View view, String str) {
        return (view.getPropertiesMap() == null || view.getPropertiesMap().getString(str) == null) ? "" : view.getPropertiesMap().getString(str);
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public View getUiView() {
        return this.smartGroupGrid4xnRvV2Binding.quickMoney;
    }

    public void handleVPAClick(Item item, int i10) {
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.binding.getRoot().getContext(), ((SmartGroupGrid4XNVH) this).customAction), item);
        getIgaHandlerListener().onItemClick(item, i10);
    }

    public boolean isValidAnimatingTextPropertiesData(net.one97.storefront.modal.sfcommon.View view) {
        if (view.isCacheResponse() || view.getPropertiesMap() == null) {
            return false;
        }
        return (TextUtils.isEmpty(getTabVText(view, SFConstants.TAB_VTEXT1)) && TextUtils.isEmpty(getTabVText(view, SFConstants.TAB_VTEXT2))) ? false : true;
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public void setGridBinding(int i10, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i11) {
        RecyclerView recyclerView = ((Lyt4xnGridBinding) vI3TfJlk).accGridRv;
        setAdapter4XN(i10, recyclerView, i11);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        setWidgetContainerMargin(recyclerView, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomMarginV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomMarginV2());
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        if (!((Boolean) view.getStateMap().get(SFConstants.SHOW_SHIMMER)).booleanValue()) {
            View view2 = this.mShimmer;
            if (view2 != null) {
                removeShimmerView(view2, (ViewGroup) this.smartGroupGrid4xnRvV2Binding.getRoot());
                return;
            }
            return;
        }
        LogUtils.d("SmartGroupGrid4XNVHV2", "startShimmer v2");
        if (!SFUtils.INSTANCE.isHeader4xnSubViewValid(view)) {
            this.smartGroupGrid4xnRvV2Binding.accHeaderShimmer.setVisibility(8);
            View view3 = this.mShimmer;
            if (view3 != null) {
                removeShimmerView(view3, (ViewGroup) this.smartGroupGrid4xnRvV2Binding.getRoot());
            }
            showV2Header(view);
            return;
        }
        this.smartGroupGrid4xnRvV2Binding.accHeaderShimmer.setVisibility(0);
        this.smartGroupGrid4xnRvV2Binding.accHeaderShimmer.yxejkub();
        View view4 = this.mShimmer;
        if (view4 != null) {
            removeShimmerView(view4, (ViewGroup) this.smartGroupGrid4xnRvV2Binding.getRoot());
        }
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        if (this.binding != null) {
            SmartGroupGrid4xnRvV2Binding smartGroupGrid4xnRvV2Binding = this.smartGroupGrid4xnRvV2Binding;
            if (smartGroupGrid4xnRvV2Binding.accHeaderShimmer != null) {
                View view2 = this.mShimmer;
                if (view2 != null) {
                    removeShimmerView(view2, (ViewGroup) smartGroupGrid4xnRvV2Binding.getRoot());
                }
                view.getStateMap();
                if (view.getStateMap().get(SFConstants.VALID_CONFIG) != null && (view.getStateMap().get(SFConstants.VALID_CONFIG) instanceof Boolean) && !((Boolean) view.getStateMap().get(SFConstants.VALID_CONFIG)).booleanValue() && SFUtils.INSTANCE.isHeader4xnSubViewValid(view)) {
                    this.smartGroupGrid4xnRvV2Binding.tvrecent.setVisibility(8);
                    this.smartGroupGrid4xnRvV2Binding.tvTabV2.setVisibility(8);
                    getRecentImage().setVisibility(8);
                    showLeftTab(view);
                }
                this.smartGroupGrid4xnRvV2Binding.accHeaderShimmer.setVisibility(8);
                this.smartGroupGrid4xnRvV2Binding.accHeaderShimmer.mTWLV();
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public void updateHeader4xn(net.one97.storefront.modal.sfcommon.View view) {
        boolean z10;
        List<Item> list;
        LogUtils.d("SmartGroupGrid4XNVHV2", "updateHeader4xn()");
        if (view.getSubViews() == null || view.getSubViews().size() <= 0) {
            if (TextUtils.isEmpty(view.getTitle())) {
                hideV2Header();
                return;
            }
            showRightViewTab(view);
            showLeftTab(view);
            showV2Header(view);
            return;
        }
        boolean z11 = false;
        if (((Boolean) view.getStateMap().get(SFConstants.SHOW_SHIMMER)).booleanValue()) {
            z10 = false;
        } else {
            boolean z12 = false;
            z10 = false;
            boolean z13 = false;
            for (net.one97.storefront.modal.sfcommon.View view2 : view.getSubViews()) {
                view2.setParentPos(String.valueOf(getAbsoluteAdapterPosition() + 1));
                if (view2.getType().equalsIgnoreCase(SFConstants.HEADER_4XN) && (list = view2.mItems) != null && list.size() > 0) {
                    LogUtils.d("SmartGroupGrid4XNVHV2", " list size " + view2.mItems.size());
                    for (final int i10 = 0; i10 < view2.mItems.size(); i10++) {
                        final Item item = view2.mItems.get(i10);
                        if (SFConstants.UPI_LITE_BALANCE.equalsIgnoreCase(item.getTag()) && item.getLayout() != null && !TextUtils.isEmpty(item.getLayout().mLabel)) {
                            LogUtils.d("SmartGroupGrid4XNVHV2", " item name " + item.getmName());
                            String str = "";
                            if (item.getmName() != null && !TextUtils.isEmpty(item.getmName())) {
                                str = "" + item.getmName();
                            }
                            if (item.getLayout() != null && item.getLayout().getmLabel() != null && !TextUtils.isEmpty(item.getLayout().mLabel)) {
                                str = str + item.getLayout().mLabel;
                            }
                            this.smartGroupGrid4xnRvV2Binding.tvLeftTabV2.setVisibility(0);
                            this.smartGroupGrid4xnRvV2Binding.tvLeftTabV2.setText(str);
                            getUiView().setVisibility(8);
                            LogUtils.d("SmartGroupGrid4XNVHV2", " item label " + item.getLayout().getmLabel());
                            item.setGparentPos(view2.getParentPos());
                            item.setStorefrontUiType(getStorefrontUIType());
                            SFUtils.handleGAImpression(item, i10, getIgaHandlerListener(), "ViewHolder");
                            this.smartGroupGrid4xnRvV2Binding.tvLeftTabV2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.IoNC2g6m
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    this.njNibPNp.lambda$updateHeader4xn$0(item, i10, view3);
                                }
                            });
                            z13 = true;
                        }
                        if (SFConstants.UPI_LITE_PRIMARY_VPA.equalsIgnoreCase(item.getTag()) && !TextUtils.isEmpty(item.getLayout().mLabel)) {
                            LogUtils.d("SmartGroupGrid4XNVHV2", SFConstants.UPI_LITE_PRIMARY_VPA);
                            showRightTabV2(view, item);
                            item.setGparentPos(view2.getParentPos());
                            item.setStorefrontUiType(getStorefrontUIType());
                            SFUtils.handleGAImpression(item, i10, getIgaHandlerListener(), "ViewHolder");
                            this.smartGroupGrid4xnRvV2Binding.tvTabV2.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.KOcix7AQ
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view3) {
                                    this.njNibPNp.lambda$updateHeader4xn$1(item, i10, view3);
                                }
                            });
                        }
                    }
                    if (!z13) {
                        if (TextUtils.isEmpty(view.getTitle())) {
                            z12 = true;
                            z10 = true;
                        } else {
                            this.smartGroupGrid4xnRvV2Binding.tvLeftTabV2.setVisibility(8);
                            getUiView().setVisibility(0);
                            this.smartGroupGrid4xnRvV2Binding.quickMoney.setText(view.getTitle());
                        }
                    }
                    z10 = true;
                }
            }
            z11 = z12;
        }
        if (z11) {
            hideV2Header();
            return;
        }
        if (!z10 && TextUtils.isEmpty(view.getTitle())) {
            hideV2Header();
            return;
        }
        showRightViewTab(view);
        showLeftTab(view);
        showV2Header(view);
    }

    @Override // net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH
    public void updateMarginForInputCta() {
        if (this.smartGroupGrid4xnRvV2Binding.clColorSupport.getVisibility() != 8 || getInputCTABinding() == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getInputCTABinding().accInputCtaHeight.getLayoutParams();
        layoutParams.setMargins(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (int) getContext().getResources().getDimension(R.dimen.dimen_6dp), ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        getInputCTABinding().accInputCtaHeight.setLayoutParams(layoutParams);
    }

    public SmartGroupGrid4XNVHV2(ViewGroup viewGroup, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10, boolean z11, int i11) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.smartGroupGrid4xnRvV2Binding = null;
        this.rightAnimationCount = 0;
        this.MAX_ITERATIONS = 4;
        this.firstTimeAnimation = false;
        this.isAnimationInProgress = false;
        this.handler = new Handler(Looper.getMainLooper());
        this.binding = vI3TfJlk;
        if (vI3TfJlk instanceof SmartGroupGrid4xnRvV2Binding) {
            SmartGroupGrid4xnRvV2Binding smartGroupGrid4xnRvV2Binding = (SmartGroupGrid4xnRvV2Binding) vI3TfJlk;
            this.smartGroupGrid4xnRvV2Binding = smartGroupGrid4xnRvV2Binding;
            this.accExpandGroup = smartGroupGrid4xnRvV2Binding.accExpandGroup;
            widgetInitialization(iGAHandlerListener, customAction, i10, z10, z11, i11, smartGroupGrid4xnRvV2Binding.glTop, smartGroupGrid4xnRvV2Binding.glBottom, smartGroupGrid4xnRvV2Binding.glStart, smartGroupGrid4xnRvV2Binding.glEnd, smartGroupGrid4xnRvV2Binding.accLlParent);
            ExtensionUtils.INSTANCE.setCustomFont(this.smartGroupGrid4xnRvV2Binding.quickMoney, getUiView().getContext(), SFConstants.INTER_SEMIBOLD);
            View view = this.mShimmer;
            if (view != null) {
                removeShimmerView(view, (ViewGroup) this.smartGroupGrid4xnRvV2Binding.getRoot());
            }
        }
    }

    public static /* synthetic */ void fIz14cTt(View view) {
    }

    private void handleAnimatingClick(net.one97.storefront.modal.sfcommon.View view) {
    }

    public static /* synthetic */ void sgXstV(View view) {
    }
}
