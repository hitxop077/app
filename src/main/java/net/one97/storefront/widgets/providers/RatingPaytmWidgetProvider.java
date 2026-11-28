package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFGTMConstants;
import net.one97.storefront.widgets.blueprints.SFWidget;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.apprating.PaytmAppRatingWidget;
import net.one97.storefront.widgets.component.apprating.RATING_WIDGET_TYPE;
import net.one97.storefront.widgets.component.apprating.RatingEligibilityResolver;
import net.one97.storefront.widgets.component.interstitial.RenderDelay;
import net.one97.storefront.widgets.factory.SFWidgetFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RatingPaytmWidgetProvider extends BaseWidgetProvider {
    public static final String KEY_ON_DEMAND = "on_demand";
    public static final String KEY_VERTICAL_PROPERTIES = "vertical_properties";
    private static final long THANK_YOU_DEFAULT_EXPIRE_TIME = 1000;
    private String TAG;

    public RatingPaytmWidgetProvider(View view) {
        super(view);
        this.TAG = RatingPaytmWidgetProvider.class.getName();
    }

    private boolean areValidItems(View view) {
        if (view == null || view.getItems() == null || view.getItems().size() <= 0) {
            return false;
        }
        for (Item item : view.getItems()) {
            if (item != null) {
                RATING_WIDGET_TYPE rating_widget_type = RATING_WIDGET_TYPE.CUSTOM;
                if (rating_widget_type.getType().equalsIgnoreCase(item.getmName())) {
                    return true;
                }
                RATING_WIDGET_TYPE rating_widget_type2 = RATING_WIDGET_TYPE.GOOGLE;
                if (rating_widget_type2.getType().equalsIgnoreCase(item.getmName()) || rating_widget_type2.getType().equalsIgnoreCase(item.getItemType()) || rating_widget_type.getType().equalsIgnoreCase(item.getItemType())) {
                    return true;
                }
            }
        }
        return false;
    }

    private long getLongValue(String str, long j10) {
        return SFArtifact.getInstance().getCommunicationListener().getGTMLong(str, j10);
    }

    public static long getRenderDelayMs(View view) {
        return RenderDelay.getRenderDelayMs(view);
    }

    public static boolean isOnDemand(View view) {
        return RatingEligibilityResolver.isOnDemand(view);
    }

    public static RATING_WIDGET_TYPE resolveWidgetType(FragmentActivity fragmentActivity, View view) {
        return new RatingPaytmWidgetProvider(view).resolveWidgetType(fragmentActivity);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener) {
        return getWidget(fragmentActivity, iGAHandlerListener, null);
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public int getWidgetType() {
        return 106;
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public boolean isValid() {
        return !W7Cnq5.eszJ2B0a(getView().getItems()) && areValidItems(getView());
    }

    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        String string;
        String string2;
        View view = getView();
        if (view != null) {
            try {
                if (!TextUtils.isEmpty(view.getType()) && (view.getType().equalsIgnoreCase("rating") || SFWidgetFactory.TYPE_INAPP_RATING_V2.equalsIgnoreCase(view.getType()))) {
                    if (isValid() && fragmentActivity != null) {
                        RATING_WIDGET_TYPE rating_widget_type = RATING_WIDGET_TYPE.NONE;
                        long longValue = getLongValue("app_rating_5_star_time_gap", 0L);
                        long longValue2 = getLongValue("app_rating_less_than_5_star_time_gap", 0L);
                        long longValue3 = getLongValue("app_rating_not_now_time_gap", 0L);
                        long longValue4 = getLongValue(SFGTMConstants.KEY_APP_RATING_VIEWED_TIME_GAP, 0L);
                        long longValue5 = getLongValue("app_rating_thank_you_expire_time", 1000L);
                        if (view.getPropertiesMap() == null || view.getPropertiesMap() == null) {
                            string = "";
                            string2 = string;
                        } else {
                            string = view.getPropertiesMap().containsKey(SFGTMConstants.KEY_STORE_RATING_DEEPLINK) ? view.getPropertiesMap().getString(SFGTMConstants.KEY_STORE_RATING_DEEPLINK) : "";
                            string2 = view.getPropertiesMap().containsKey(SFGTMConstants.KEY_STORE_DEEPLINK) ? view.getPropertiesMap().getString(SFGTMConstants.KEY_STORE_DEEPLINK) : "";
                        }
                        String gTMUrl = SFArtifact.getInstance().getCommunicationListener().getGTMUrl(SFConstants.RATING_API_URL);
                        long renderDelayMs = getRenderDelayMs(view);
                        if (renderDelayMs <= 0) {
                            if (RatingEligibilityResolver.shouldOpenGooglePopup(fragmentActivity.getApplicationContext(), getView())) {
                                rating_widget_type = RATING_WIDGET_TYPE.GOOGLE;
                            } else if (RatingEligibilityResolver.shouldDisplayPaytmRatingWidget(getView(), fragmentActivity.getApplicationContext(), longValue, longValue2, longValue3, longValue4)) {
                                rating_widget_type = RATING_WIDGET_TYPE.CUSTOM;
                            }
                        }
                        return new PaytmAppRatingWidget(fragmentActivity, rating_widget_type, longValue5, gTMUrl, getView(), string, string2, customAction, renderDelayMs);
                    }
                }
            } catch (Exception e10) {
                LogUtils.e("RatingPaytmWidgetProvider", "Error creating PaytmAppRatingWidget", e10);
            }
        }
        return null;
    }

    public RATING_WIDGET_TYPE resolveWidgetType(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null || getView() == null) {
            return RATING_WIDGET_TYPE.NONE;
        }
        Context applicationContext = fragmentActivity.getApplicationContext();
        long longValue = getLongValue("app_rating_5_star_time_gap", 0L);
        long longValue2 = getLongValue("app_rating_less_than_5_star_time_gap", 0L);
        long longValue3 = getLongValue("app_rating_not_now_time_gap", 0L);
        long longValue4 = getLongValue(SFGTMConstants.KEY_APP_RATING_VIEWED_TIME_GAP, 0L);
        if (RatingEligibilityResolver.shouldOpenGooglePopup(applicationContext, getView())) {
            return RATING_WIDGET_TYPE.GOOGLE;
        }
        return RatingEligibilityResolver.shouldDisplayPaytmRatingWidget(getView(), applicationContext, longValue, longValue2, longValue3, longValue4) ? RATING_WIDGET_TYPE.CUSTOM : RATING_WIDGET_TYPE.NONE;
    }
}
