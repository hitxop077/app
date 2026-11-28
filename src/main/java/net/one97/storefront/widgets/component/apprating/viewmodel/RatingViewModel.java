package net.one97.storefront.widgets.component.apprating.viewmodel;

import android.content.Context;
import androidx.lifecycle.AfGFIA;
import androidx.lifecycle.Q5YIo;
import androidx.lifecycle.ZKBAd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.NetworkManagerUtil;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.RatingData;
import net.one97.storefront.widgets.component.model.RatingL1;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0087\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u0007J\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0007J\u0015\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0007J\u0015\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\u0004\b\u0018\u0010\u0016J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013¢\u0006\u0004\b\u001a\u0010\u0016J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013¢\u0006\u0004\b\u001b\u0010\u0016J\u0013\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013¢\u0006\u0004\b\u001c\u0010\u0016J\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0019¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0019¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0019¢\u0006\u0004\b(\u0010$J\u0015\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020 ¢\u0006\u0004\b+\u0010\u0003J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0014¢\u0006\u0004\b/\u00100J*\u00105\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020 \u0018\u000101¢\u0006\u0004\b5\u00106R(\u00109\u001a\b\u0012\u0004\u0012\u000208078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R(\u0010@\u001a\b\u0012\u0004\u0012\u00020?078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010:\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00170\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010\u0016\"\u0004\bF\u0010GR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00190\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010DR\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00190\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010DR(\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00190\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010D\u001a\u0004\bJ\u0010\u0016\"\u0004\bK\u0010GR$\u0010L\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010R\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010'\"\u0004\bU\u0010VR$\u0010W\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010S\u001a\u0004\bX\u0010'\"\u0004\bY\u0010VR$\u0010Z\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010S\u001a\u0004\b[\u0010'\"\u0004\b\\\u0010VR$\u0010^\u001a\u0004\u0018\u00010]8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010e\u001a\u0004\u0018\u00010d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR$\u0010k\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010S\u001a\u0004\bl\u0010'\"\u0004\bm\u0010VR\u0016\u0010(\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010nR*\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020\u00148\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u00100\"\u0004\bs\u0010tR?\u0010u\u001a\u001f\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020 \u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u00106\"\u0004\bx\u0010yR\"\u0010z\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010n\u001a\u0004\b{\u0010$\"\u0004\b|\u0010*R$\u0010}\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b}\u0010~\u001a\u0004\b\u007f\u0010.\"\u0006\b\u0080\u0001\u0010\u0081\u0001R#\u0010\u0083\u0001\u001a\u000b \u0082\u0001*\u0004\u0018\u00010\u00040\u00048\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010S\u001a\u0005\b\u0084\u0001\u0010'R\"\u0010\u0085\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010D\u001a\u0005\b\u0086\u0001\u0010\u0016¨\u0006\u0088\u0001"}, d2 = {"Lnet/one97/storefront/widgets/component/apprating/viewmodel/RatingViewModel;", "Landroidx/lifecycle/Q5YIo;", "<init>", "()V", "", "fallback", "getRatingSubHeaderTitle", "(Ljava/lang/String;)Ljava/lang/String;", "getRatingTitle", "getRatingSubTitle", "getPlaystoreSubTitle", "getPlaystoreTitle", "getPlaystoreConfirmTitle", "getPlaystoreCancelTitle", "getThankYouTitle", "getThankYouSubTitle", "getFeedbackErrorLabel", "key", "getImageUrl", "Landroidx/lifecycle/AfGFIA;", "", "getUserRating", "()Landroidx/lifecycle/AfGFIA;", "Lnet/one97/storefront/widgets/component/model/RatingL1;", "getSelectedL1Data", "", "checkIsClosing", "getDismissPopup", "isSubmittingForm", "url", "Landroid/content/Context;", "context", "", "fetchData", "(Ljava/lang/String;Landroid/content/Context;)V", "isV2ExperimentEnabled", "()Z", "isShowInAppRatingEnabled", "getInAppRatingDeeplink", "()Ljava/lang/String;", "isPopupShown", "setPopupShown", "(Z)V", "resetForNewDialogSession", "", "consumeInlineRatingRedirectRating", "()I", "consumeInitialRating", "()F", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "submitted", "consumeInlineRatingDismissListener", "()Lkotlin/jvm/functions/Function1;", "Landroidx/lifecycle/ZKBAd;", "Lnet/one97/storefront/widgets/component/model/RatingData;", "data", "Landroidx/lifecycle/ZKBAd;", "getData", "()Landroidx/lifecycle/ZKBAd;", "setData", "(Landroidx/lifecycle/ZKBAd;)V", "", "l1Data", "getL1Data", "setL1Data", "selectedL1", "Landroidx/lifecycle/AfGFIA;", "getSelectedL1", "setSelectedL1", "(Landroidx/lifecycle/AfGFIA;)V", "isClosing", "dimissPopup", "isFormSubmit", "setFormSubmit", "ratingData", "Lnet/one97/storefront/widgets/component/model/RatingData;", "getRatingData", "()Lnet/one97/storefront/widgets/component/model/RatingData;", "setRatingData", "(Lnet/one97/storefront/widgets/component/model/RatingData;)V", "mVertical", "Ljava/lang/String;", "getMVertical", "setMVertical", "(Ljava/lang/String;)V", "mVerticalKey", "getMVerticalKey", "setMVerticalKey", "mTransactionDetail", "getMTransactionDetail", "setMTransactionDetail", "Lnet/one97/storefront/modal/sfcommon/View;", "mView", "Lnet/one97/storefront/modal/sfcommon/View;", "getMView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setMView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "feedbackComment", "getFeedbackComment", "setFeedbackComment", "Z", "value", "initialRating", "F", "getInitialRating", "setInitialRating", "(F)V", "onInlineRatingSheetDismissed", "Lkotlin/jvm/functions/Function1;", "getOnInlineRatingSheetDismissed", "setOnInlineRatingSheetDismissed", "(Lkotlin/jvm/functions/Function1;)V", "inlineRatingSubmitCommitted", "getInlineRatingSubmitCommitted", "setInlineRatingSubmitCommitted", "inlineRatingRedirectRating", "I", "getInlineRatingRedirectRating", "setInlineRatingRedirectRating", "(I)V", "kotlin.jvm.PlatformType", RkpDetection.RKP_TAG, "getTAG", "rating", "getRating", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RatingViewModel extends Q5YIo {
    public static final String DEFAULT_IN_APP_RATING_DEEPLINK = "paytmmp://inapp-rating";
    public static final String KEY_APP_RATING_IMAGE_URL = "rating_image_url";
    public static final String KEY_FEEDBACK_ERROR_LABEL = "feedback_error_label";
    public static final String KEY_FIVE_STAR_IMAGE_URL = "five_star_image_url";
    public static final String KEY_FOUR_STAR_IMAGE_URL = "four_star_image_url";
    public static final String KEY_IMAGES = "images";
    public static final String KEY_ONE_STAR_IMAGE_URL = "one_star_image_url";
    public static final String KEY_PLAYSTORE_CANCEL_TITLE = "playstore_cancel_title";
    public static final String KEY_PLAYSTORE_CONFIRM_TITLE = "playstore_confirm_title";
    public static final String KEY_PLAYSTORE_SUB_TITLE = "playstore_subtitle";
    public static final String KEY_PLAYSTORE_TITLE = "playstore_title";
    public static final String KEY_RATING_SUB_HEADER_TITLE = "rating_sub_header_title";
    public static final String KEY_RATING_SUB_TITLE = "rating_sub_title";
    public static final String KEY_RATING_TITLE = "rating_title";
    public static final String KEY_REDIRECT_PLAYSTORE_IMAGE_URL = "playstore_image_url";
    public static final String KEY_SHOW_IN_APP_RATING = "show_in_app_rating";
    public static final String KEY_THANKYOU_IMAGE_URL = "thank_you_image_url";
    public static final String KEY_THANK_YOU_SUB_TITLE = "thank_you_subtitle";
    public static final String KEY_THANK_YOU_TITLE = "thank_you_title";
    public static final String KEY_THREE_STAR_IMAGE_URL = "three_star_image_url";
    public static final String KEY_TWO_STAR_IMAGE_URL = "two_star_image_url";
    private CustomAction customAction;
    private String feedbackComment;
    private float initialRating;
    private int inlineRatingRedirectRating;
    private boolean inlineRatingSubmitCommitted;
    private boolean isPopupShown;
    private String mTransactionDetail;
    private String mVertical;
    private String mVerticalKey;
    private View mView;
    private Function1<? super Boolean, Unit> onInlineRatingSheetDismissed;
    private RatingData ratingData;
    public static final int $stable = 8;
    private ZKBAd data = new AfGFIA();
    private ZKBAd l1Data = new AfGFIA();
    private AfGFIA selectedL1 = new AfGFIA();
    private AfGFIA isClosing = new AfGFIA();
    private AfGFIA dimissPopup = new AfGFIA();
    private AfGFIA isFormSubmit = new AfGFIA();
    private final String TAG = RatingViewModel.class.getSimpleName();
    private final AfGFIA rating = new AfGFIA();

    /* JADX INFO: renamed from: checkIsClosing, reason: from getter */
    public final AfGFIA getIsClosing() {
        return this.isClosing;
    }

    public final float consumeInitialRating() {
        float f10 = this.initialRating;
        setInitialRating(0.0f);
        return f10;
    }

    public final Function1<Boolean, Unit> consumeInlineRatingDismissListener() {
        Function1 function1 = this.onInlineRatingSheetDismissed;
        this.onInlineRatingSheetDismissed = null;
        return function1;
    }

    public final int consumeInlineRatingRedirectRating() {
        int i10 = this.inlineRatingRedirectRating;
        this.inlineRatingRedirectRating = 0;
        return i10;
    }

    public final void fetchData(String url, Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        if (url.length() == 0) {
            return;
        }
        NetworkManagerUtil.getNetworkBuilder().setContext(context).setVerticalId(CJRCommonNetworkCall.VerticalId.HOME).setType(CJRCommonNetworkCall.MethodType.GET).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName(context.getClass().getSimpleName()).setUrl(url).setModel(new RatingData()).setPaytmCommonApiListener(new PaytmCommonApiListener() { // from class: net.one97.storefront.widgets.component.apprating.viewmodel.RatingViewModel$fetchData$networkCallBuilder$1
            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
                this.this$0.getTAG();
            }

            @Override // com.paytm.network.listener.PaytmCommonApiListener
            public void onApiSuccess(IJRPaytmDataModel model) {
                this.this$0.getTAG();
                Objects.toString(model);
                if (model instanceof RatingData) {
                    this.this$0.getTAG();
                    RatingData ratingData = (RatingData) model;
                    Objects.toString(ratingData.getList());
                    this.this$0.getTAG();
                    List<RatingL1> list = ratingData.getList();
                    if (list != null) {
                        list.size();
                    }
                    this.this$0.setRatingData(ratingData);
                    this.this$0.getTAG();
                }
            }
        }).build().performNetworkRequest();
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final ZKBAd getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: getDismissPopup, reason: from getter */
    public final AfGFIA getDimissPopup() {
        return this.dimissPopup;
    }

    public final String getFeedbackComment() {
        return this.feedbackComment;
    }

    public final String getFeedbackErrorLabel(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_FEEDBACK_ERROR_LABEL)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final String getImageUrl(String key) {
        SFJsonObject propertiesMap;
        SFJsonObject jsonObject;
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        View view = this.mView;
        if (view == null || (propertiesMap = view.getPropertiesMap()) == null || (jsonObject = propertiesMap.getJsonObject(KEY_IMAGES)) == null || (string = jsonObject.getString(key)) == null) {
            return "";
        }
        if (string.length() <= 0) {
            string = null;
        }
        return string == null ? "" : string;
    }

    public final String getInAppRatingDeeplink() {
        SFJsonObject propertiesMap;
        String string;
        View view = this.mView;
        String str = null;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(SFGTMConstants.KEY_STORE_RATING_DEEPLINK)) != null && string.length() > 0) {
            str = string;
        }
        return str == null ? DEFAULT_IN_APP_RATING_DEEPLINK : str;
    }

    public final float getInitialRating() {
        return this.initialRating;
    }

    public final int getInlineRatingRedirectRating() {
        return this.inlineRatingRedirectRating;
    }

    public final boolean getInlineRatingSubmitCommitted() {
        return this.inlineRatingSubmitCommitted;
    }

    public final ZKBAd getL1Data() {
        return this.l1Data;
    }

    public final String getMTransactionDetail() {
        return this.mTransactionDetail;
    }

    public final String getMVertical() {
        return this.mVertical;
    }

    public final String getMVerticalKey() {
        return this.mVerticalKey;
    }

    public final View getMView() {
        return this.mView;
    }

    public final Function1<Boolean, Unit> getOnInlineRatingSheetDismissed() {
        return this.onInlineRatingSheetDismissed;
    }

    public final String getPlaystoreCancelTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_PLAYSTORE_CANCEL_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final String getPlaystoreConfirmTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_PLAYSTORE_CONFIRM_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final String getPlaystoreSubTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_PLAYSTORE_SUB_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final String getPlaystoreTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_PLAYSTORE_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final AfGFIA getRating() {
        return this.rating;
    }

    public final RatingData getRatingData() {
        return this.ratingData;
    }

    public final String getRatingSubHeaderTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_RATING_SUB_HEADER_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final String getRatingSubTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_RATING_SUB_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final String getRatingTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_RATING_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final AfGFIA getSelectedL1() {
        return this.selectedL1;
    }

    public final AfGFIA getSelectedL1Data() {
        return this.selectedL1;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final String getThankYouSubTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_THANK_YOU_SUB_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final String getThankYouTitle(String fallback) {
        SFJsonObject propertiesMap;
        String string;
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        View view = this.mView;
        if (view != null && (propertiesMap = view.getPropertiesMap()) != null && (string = propertiesMap.getString(KEY_THANK_YOU_TITLE)) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return fallback;
    }

    public final AfGFIA getUserRating() {
        return this.rating;
    }

    /* JADX INFO: renamed from: isFormSubmit, reason: from getter */
    public final AfGFIA getIsFormSubmit() {
        return this.isFormSubmit;
    }

    /* JADX INFO: renamed from: isPopupShown, reason: from getter */
    public final boolean getIsPopupShown() {
        return this.isPopupShown;
    }

    public final boolean isShowInAppRatingEnabled() {
        SFJsonObject propertiesMap;
        View view = this.mView;
        boolean zEquals = StringsKt.equals(view != null ? view.getType() : null, SFWidgetFactory.TYPE_INAPP_RATING_V3, true);
        View view2 = this.mView;
        return (view2 == null || (propertiesMap = view2.getPropertiesMap()) == null) ? zEquals : propertiesMap.getBooleanWithDefValue(KEY_SHOW_IN_APP_RATING, zEquals);
    }

    public final AfGFIA isSubmittingForm() {
        return this.isFormSubmit;
    }

    public final boolean isV2ExperimentEnabled() {
        View view = this.mView;
        return !Intrinsics.areEqual(view != null ? view.getType() : null, "rating");
    }

    public final void resetForNewDialogSession() {
        AfGFIA afGFIA = this.isClosing;
        Boolean bool = Boolean.FALSE;
        afGFIA.setValue(bool);
        this.dimissPopup.setValue(bool);
        this.isFormSubmit.setValue(bool);
        this.rating.setValue(null);
        setInitialRating(0.0f);
        this.inlineRatingRedirectRating = 0;
        this.inlineRatingSubmitCommitted = false;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setData(ZKBAd zKBAd) {
        Intrinsics.checkNotNullParameter(zKBAd, "<set-?>");
        this.data = zKBAd;
    }

    public final void setFeedbackComment(String str) {
        this.feedbackComment = str;
    }

    public final void setFormSubmit(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.isFormSubmit = afGFIA;
    }

    public final void setInitialRating(float f10) {
        this.initialRating = RangesKt.coerceIn(f10, 0.0f, 5.0f);
    }

    public final void setInlineRatingRedirectRating(int i10) {
        this.inlineRatingRedirectRating = i10;
    }

    public final void setInlineRatingSubmitCommitted(boolean z10) {
        this.inlineRatingSubmitCommitted = z10;
    }

    public final void setL1Data(ZKBAd zKBAd) {
        Intrinsics.checkNotNullParameter(zKBAd, "<set-?>");
        this.l1Data = zKBAd;
    }

    public final void setMTransactionDetail(String str) {
        this.mTransactionDetail = str;
    }

    public final void setMVertical(String str) {
        this.mVertical = str;
    }

    public final void setMVerticalKey(String str) {
        this.mVerticalKey = str;
    }

    public final void setMView(View view) {
        this.mView = view;
    }

    public final void setOnInlineRatingSheetDismissed(Function1<? super Boolean, Unit> function1) {
        this.onInlineRatingSheetDismissed = function1;
    }

    public final void setPopupShown(boolean isPopupShown) {
        this.isPopupShown = isPopupShown;
    }

    public final void setRatingData(RatingData ratingData) {
        this.ratingData = ratingData;
    }

    public final void setSelectedL1(AfGFIA afGFIA) {
        Intrinsics.checkNotNullParameter(afGFIA, "<set-?>");
        this.selectedL1 = afGFIA;
    }
}
