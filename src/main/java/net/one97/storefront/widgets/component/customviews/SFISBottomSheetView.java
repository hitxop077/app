package net.one97.storefront.widgets.component.customviews;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.KpPYc30;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.threading.Task;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionContract;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDecision;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDecisionKt;
import net.one97.storefront.view.fragment.InterstitialBottomSheetFragment;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.component.interstitial.InterstitialRenderDelay;
import net.one97.storefront.widgets.component.interstitial.InterstitialUniqueness;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import net.one97.storefront.widgets.viewmodel.InterStitialSharedViewModel;
import org.json.JSONObject;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ0\u0010\u0012\u001a\u00020\u00132&\u0010\u0014\u001a\"\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015j\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0016\u0018\u0001`\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\u0012\u0010\u001a\u001a\u00020\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\tH\u0002J\b\u0010\u001f\u001a\u00020\u0007H\u0002J\b\u0010 \u001a\u00020\u0007H\u0002J\b\u0010!\u001a\u00020\u0007H\u0002J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lnet/one97/storefront/widgets/component/customviews/SFISBottomSheetView;", "Lnet/one97/storefront/widgets/blueprints/SFWidget;", "activity", "Landroidx/fragment/app/FragmentActivity;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "shouldFireCacheImpression", "", "metaLayoutBgColor", "", "renderDelayMs", "", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lnet/one97/storefront/modal/sfcommon/Item;ZLjava/lang/String;J)V", "dismissListener", "Lnet/one97/storefront/widgets/blueprints/SFWidget$DismissListener;", "interstitialRenderDelay", "Lnet/one97/storefront/widgets/component/interstitial/InterstitialRenderDelay;", "showWidget", "", "queryMap", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "showBottomSheetIfEligible", "launchBottomSheetWhenResumed", "setOnDismissListener", "dismissWidget", "setItemId", "sendCustomEvent", "eventAction", "isAlreadyActivated", "isTimeBased", "isExpiredBeyondThreshold", "isStoredExpiryBlocking", "json", "Lorg/json/JSONObject;", "itemTag", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFISBottomSheetView implements SFWidget {
    private static final int MINIMUM_THRESHOLD_FOR_DISMISS = 2;
    private static final String TAG = "SFISBottomSheet";
    private final FragmentActivity activity;
    private SFWidget.DismissListener dismissListener;
    private final InterstitialRenderDelay interstitialRenderDelay;
    private final Item item;
    private final String metaLayoutBgColor;
    private final long renderDelayMs;
    private final boolean shouldFireCacheImpression;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFISBottomSheetView(FragmentActivity activity, Item item) {
        this(activity, item, false, null, 0L, 28, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    private final boolean isAlreadyActivated() {
        Object objM429constructorimpl;
        String str = this.item.getmTag();
        if (str != null && str.length() != 0) {
            SFJsonObject customProperties = this.item.getCustomProperties();
            String string = customProperties != null ? customProperties.getString("pref_activate_tag") : null;
            if (string != null && string.length() != 0) {
                try {
                    C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
                    Context applicationContext = this.activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    String strBsO5Vo = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo(string, "", false);
                    LogUtils.d(TAG, "isAlreadyActivated: prefKey=" + string + ", storedJson=" + strBsO5Vo);
                    if (strBsO5Vo != null && strBsO5Vo.length() != 0) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(new JSONObject(strBsO5Vo));
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                            LogUtils.d(TAG, "isAlreadyActivated: malformed JSON in pref, treating as empty");
                            objM429constructorimpl = new JSONObject();
                        }
                        if (SFUtils.INSTANCE.parseObject(((JSONObject) objM429constructorimpl).optString(str, ""))) {
                            LogUtils.d(TAG, "isAlreadyActivated: tag=" + str + " is activated under prefKey=" + string);
                            return true;
                        }
                    }
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                }
            }
        }
        return false;
    }

    private final boolean isExpiredBeyondThreshold() {
        String string;
        Object objM429constructorimpl;
        if (!isTimeBased()) {
            LogUtils.d(TAG, "isExpiredBeyondThreshold: item " + this.item.getmId() + " is not time-based, skipping threshold gate");
            return false;
        }
        try {
            SFJsonObject customProperties = this.item.getCustomProperties();
            if (customProperties == null || (string = customProperties.getString("pref_tag")) == null) {
                string = SFConstants.INTERSTITIAL_BS_EXPIRY_PREFIX;
            }
            String str = this.item.getmTag();
            C6.AAnYcst.MY3jR mY3jR = C6.AAnYcst.aXYSYCVY;
            Context applicationContext = this.activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String strBsO5Vo = mY3jR.dUI84(applicationContext, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo(string, "", false);
            LogUtils.d(TAG, "isExpiredBeyondThreshold: prefKey=" + string + ", storedJson=" + strBsO5Vo);
            if (strBsO5Vo == null || strBsO5Vo.length() == 0) {
                LogUtils.d(TAG, "isExpiredBeyondThreshold: no stored pref for prefKey=" + string + ", first launch — allowing");
                return false;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(new JSONObject(strBsO5Vo));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m432exceptionOrNullimpl(objM429constructorimpl) != null) {
                LogUtils.d(TAG, "isExpiredBeyondThreshold: malformed JSON in pref, treating as empty");
                objM429constructorimpl = new JSONObject();
            }
            Intrinsics.checkNotNull(str);
            return isStoredExpiryBlocking((JSONObject) objM429constructorimpl, str);
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return false;
        }
    }

    private final boolean isStoredExpiryBlocking(JSONObject json, String itemTag) {
        long jOptLong = json.optLong(itemTag, 0L);
        if (jOptLong <= 0) {
            LogUtils.d(TAG, "isStoredExpiryBlocking: no stored expiry for tag=" + itemTag + " — allowing");
            return false;
        }
        Long currentTimerBasedOnSFResponse = SFArtifact.getInstance().getCurrentTimerBasedOnSFResponse();
        SFJsonObject customProperties = this.item.getCustomProperties();
        boolean z10 = customProperties != null ? customProperties.getBoolean("ext_enabled") : false;
        SFJsonObject customProperties2 = this.item.getCustomProperties();
        int i10 = customProperties2 != null ? customProperties2.getInt("ext_days") : 0;
        SFJsonObject customProperties3 = this.item.getCustomProperties();
        int i11 = customProperties3 != null ? customProperties3.getInt("ext_count") : 0;
        SFJsonObject customProperties4 = this.item.getCustomProperties();
        BonusExtensionContract bonusExtensionContract = BonusExtensionDecisionKt.parseBonusExtensionContract(z10, i10, i11, customProperties4 != null ? customProperties4.getInt("ext_before_exp_hrs") : 0);
        int grantedCount = BonusExtensionDecisionKt.readGrantedCount(json, itemTag);
        Intrinsics.checkNotNull(currentTimerBasedOnSFResponse);
        BonusExtensionDecision bonusExtensionDecisionEvaluateBonusExtension = BonusExtensionDecisionKt.evaluateBonusExtension(bonusExtensionContract, grantedCount, jOptLong, currentTimerBasedOnSFResponse.longValue());
        if (bonusExtensionDecisionEvaluateBonusExtension.getShouldExtend()) {
            LogUtils.d(TAG, "isStoredExpiryBlocking: extension eligible (" + bonusExtensionDecisionEvaluateBonusExtension + ") — allowing");
            return false;
        }
        long jLongValue = (jOptLong - currentTimerBasedOnSFResponse.longValue()) / ((long) 1000);
        SFJsonObject customProperties5 = this.item.getCustomProperties();
        int iMax = Math.max(2, customProperties5 != null ? customProperties5.getInt("expiryThresholdinSec") : 0);
        long j10 = iMax;
        LogUtils.d(TAG, "isStoredExpiryBlocking: itemTag=" + itemTag + ", remainingSec=" + jLongValue + ", thresholdSec=" + iMax + ", blocked=" + (jLongValue <= j10));
        return jLongValue <= j10;
    }

    private final boolean isTimeBased() {
        SFJsonObject customProperties;
        String str = this.item.getmTag();
        if (str == null || str.length() == 0 || (customProperties = this.item.getCustomProperties()) == null) {
            return false;
        }
        return customProperties.getInt("expiryTimeinMins") > 0 || customProperties.getInt("expiryTimeinHours") > 0;
    }

    private final void launchBottomSheetWhenResumed() {
        if (InterstitialUniqueness.isUniqueWidget(this.activity, this.item.getmId())) {
            SFUtils.INSTANCE.launchWhenResumed(this.activity, new Function0() { // from class: net.one97.storefront.widgets.component.customviews.MY3jR
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SFISBottomSheetView.launchBottomSheetWhenResumed$lambda$2(this.njNibPNp);
                }
            });
        } else {
            this.interstitialRenderDelay.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchBottomSheetWhenResumed$lambda$2(final SFISBottomSheetView sFISBottomSheetView) {
        if (ImageUtility.isActivitydestroyed(sFISBottomSheetView.activity)) {
            SFUtils.INSTANCE.fireCustomEventForSFPopup(sFISBottomSheetView.item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.ACTIVITY_DESTROYED);
        } else {
            sFISBottomSheetView.setItemId();
            InterstitialBottomSheetFragment.INSTANCE.show(sFISBottomSheetView.activity, sFISBottomSheetView.item, sFISBottomSheetView.shouldFireCacheImpression, sFISBottomSheetView.metaLayoutBgColor, new Function0() { // from class: net.one97.storefront.widgets.component.customviews.AAnYcst
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SFISBottomSheetView.launchBottomSheetWhenResumed$lambda$2$lambda$1(this.njNibPNp);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit launchBottomSheetWhenResumed$lambda$2$lambda$1(SFISBottomSheetView sFISBottomSheetView) {
        SFWidget.DismissListener dismissListener = sFISBottomSheetView.dismissListener;
        if (dismissListener != null) {
            dismissListener.onDismiss();
        }
        return Unit.INSTANCE;
    }

    private final void sendCustomEvent(final String eventAction) {
        Task.runOnIOThread(new Runnable() { // from class: net.one97.storefront.widgets.component.customviews.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                SFISBottomSheetView.sendCustomEvent$lambda$5(this.njNibPNp, eventAction);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendCustomEvent$lambda$5(SFISBottomSheetView sFISBottomSheetView, String str) {
        ISFCommunicationListener communicationListener;
        HashMap<String, Object> map = new HashMap<>();
        map.put(GAUtil.EVENT, "custom_event");
        String verticalName = sFISBottomSheetView.item.getVerticalName();
        if (verticalName == null) {
            verticalName = "";
        }
        map.put("vertical_name", verticalName);
        String screenName = sFISBottomSheetView.item.getScreenName();
        if (screenName == null) {
            screenName = "";
        }
        map.put("screenName", screenName);
        map.put("event_action", str);
        String ctCampaignId = sFISBottomSheetView.item.getCtCampaignId();
        if (ctCampaignId == null) {
            ctCampaignId = "";
        }
        map.put("event_label", ctCampaignId);
        String str2 = sFISBottomSheetView.item.getmId();
        if (str2 == null) {
            str2 = "";
        }
        map.put("event_label2", str2);
        String tag = sFISBottomSheetView.item.getTag();
        if (tag != null && tag.length() != 0) {
            String tag2 = sFISBottomSheetView.item.getTag();
            map.put("event_label3", tag2 != null ? tag2 : "");
        }
        SFArtifact sFArtifact = SFArtifact.getInstance();
        map.put("is_dark", Boolean.valueOf((sFArtifact == null || (communicationListener = sFArtifact.getCommunicationListener()) == null) ? false : communicationListener.isDarkThemeEnabled(sFISBottomSheetView.activity.getApplicationContext())));
        map.toString();
        Context context = SFArtifact.getInstance().getContext();
        if (context != null) {
            SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, context);
        }
    }

    private final void setItemId() {
        ((InterStitialSharedViewModel) new KpPYc30(this.activity).eszJ2B0a(InterStitialSharedViewModel.class)).setItemId(this.item.getmId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBottomSheetIfEligible() {
        if (isAlreadyActivated()) {
            LogUtils.d(TAG, "showWidget: blocked after delay — campaign already activated for itemId=" + this.item.getmId() + ", tag=" + this.item.getmTag());
            sendCustomEvent(SFConstants.CAMPAIGN_ALREADY_ACTIVATED);
            this.interstitialRenderDelay.cancel();
            return;
        }
        if (!isExpiredBeyondThreshold()) {
            if (!this.activity.isFinishing() && !this.activity.isDestroyed()) {
                this.interstitialRenderDelay.complete();
                launchBottomSheetWhenResumed();
                return;
            } else {
                SFUtils sFUtils = SFUtils.INSTANCE;
                sFUtils.logEventToHawkeye(this.item, "Failure Reason : Parent Activity is destroyed or finishing");
                sFUtils.fireCustomEventForSFPopup(this.item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.ACTIVITY_DESTROYED);
                this.interstitialRenderDelay.cancel();
                return;
            }
        }
        LogUtils.d(TAG, "showWidget: blocked after delay by expiry threshold for itemId=" + this.item.getmId() + " tag = " + this.item.getTag());
        sendCustomEvent(SFConstants.ACTIVATION_TIMER_EXPIRED);
        this.interstitialRenderDelay.cancel();
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void dismissWidget() {
        this.interstitialRenderDelay.cancel();
        if (this.activity.isFinishing() || this.activity.isDestroyed()) {
            return;
        }
        Fragment fragmentIQPti = this.activity.getSupportFragmentManager().iQPti(InterstitialBottomSheetFragment.TAG);
        if (fragmentIQPti instanceof InterstitialBottomSheetFragment) {
            ((InterstitialBottomSheetFragment) fragmentIQPti).dismissAllowingStateLoss();
        }
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void setOnDismissListener(SFWidget.DismissListener dismissListener) {
        this.dismissListener = dismissListener;
    }

    @Override // net.one97.storefront.widgets.blueprints.SFWidget
    public void showWidget(HashMap<String, Object> queryMap) {
        if (isAlreadyActivated()) {
            LogUtils.d(TAG, "showWidget: blocked — campaign already activated for itemId=" + this.item.getmId() + ", tag=" + this.item.getmTag());
            sendCustomEvent(SFConstants.CAMPAIGN_ALREADY_ACTIVATED);
            return;
        }
        if (isExpiredBeyondThreshold()) {
            LogUtils.d(TAG, "showWidget: blocked by expiry threshold for itemId=" + this.item.getmId() + " tag = " + this.item.getTag());
            sendCustomEvent(SFConstants.ACTIVATION_TIMER_EXPIRED);
            return;
        }
        if (this.activity.isFinishing() || this.activity.isDestroyed()) {
            SFUtils sFUtils = SFUtils.INSTANCE;
            sFUtils.logEventToHawkeye(this.item, "Failure Reason : Parent Activity is destroyed or finishing");
            sFUtils.fireCustomEventForSFPopup(this.item, SFConstants.INTERSTITIAL_IMPRESSION_DROPPED, SFConstants.ACTIVITY_DESTROYED);
        } else if (this.renderDelayMs <= 0) {
            launchBottomSheetWhenResumed();
        } else {
            if (this.interstitialRenderDelay.getPending()) {
                return;
            }
            this.interstitialRenderDelay.schedule(this.activity, this.renderDelayMs, new Runnable() { // from class: net.one97.storefront.widgets.component.customviews.RFQ3AA8
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.showBottomSheetIfEligible();
                }
            });
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFISBottomSheetView(FragmentActivity activity, Item item, boolean z10) {
        this(activity, item, z10, null, 0L, 24, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SFISBottomSheetView(FragmentActivity activity, Item item, boolean z10, String str) {
        this(activity, item, z10, str, 0L, 16, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public SFISBottomSheetView(FragmentActivity activity, Item item, boolean z10, String str, long j10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(item, "item");
        this.activity = activity;
        this.item = item;
        this.shouldFireCacheImpression = z10;
        this.metaLayoutBgColor = str;
        this.renderDelayMs = j10;
        this.interstitialRenderDelay = new InterstitialRenderDelay();
    }

    public /* synthetic */ SFISBottomSheetView(FragmentActivity fragmentActivity, Item item, boolean z10, String str, long j10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragmentActivity, item, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? 0L : j10);
    }
}
