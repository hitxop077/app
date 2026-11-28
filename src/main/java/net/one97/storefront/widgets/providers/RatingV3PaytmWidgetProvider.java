package net.one97.storefront.widgets.providers;

import an89d.W7Cnq5;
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
import net.one97.storefront.widgets.component.apprating.PaytmAppRatingV3Widget;
import net.one97.storefront.widgets.component.apprating.RATING_WIDGET_TYPE;
import net.one97.storefront.widgets.component.apprating.RatingEligibilityResolver;
import net.one97.storefront.widgets.factory.SFWidgetFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RatingV3PaytmWidgetProvider extends BaseWidgetProvider {
    private static final long THANK_YOU_DEFAULT_EXPIRE_TIME = 1000;

    public RatingV3PaytmWidgetProvider(View view) {
        super(view);
    }

    private boolean areValidItems(View view) {
        if (view != null && view.getItems() != null && !view.getItems().isEmpty()) {
            for (Item item : view.getItems()) {
                if (item != null) {
                    RATING_WIDGET_TYPE rating_widget_type = RATING_WIDGET_TYPE.CUSTOM;
                    if (rating_widget_type.getType().equalsIgnoreCase(item.getmName())) {
                        return true;
                    }
                    RATING_WIDGET_TYPE rating_widget_type2 = RATING_WIDGET_TYPE.GOOGLE;
                    if (rating_widget_type2.getType().equalsIgnoreCase(item.getmName()) || rating_widget_type.getType().equalsIgnoreCase(item.getItemType()) || rating_widget_type2.getType().equalsIgnoreCase(item.getItemType())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private long getLongValue(String str, long j10) {
        return (SFArtifact.getInstance() == null || SFArtifact.getInstance().getCommunicationListener() == null) ? j10 : SFArtifact.getInstance().getCommunicationListener().getGTMLong(str, j10);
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
        View view = getView();
        return (view == null || W7Cnq5.eszJ2B0a(view.getItems()) || !areValidItems(view)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00e4  */
    @Override // net.one97.storefront.widgets.blueprints.IWidgetProvider
    public SFWidget getWidget(FragmentActivity fragmentActivity, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        String string;
        String string2;
        RATING_WIDGET_TYPE rating_widget_type;
        RATING_WIDGET_TYPE rating_widget_type2;
        String gTMUrl;
        View view = getView();
        if (view != null) {
            try {
                if (!TextUtils.isEmpty(view.getType()) && SFWidgetFactory.TYPE_INAPP_RATING_V3.equalsIgnoreCase(view.getType()) && isValid() && fragmentActivity != null) {
                    RATING_WIDGET_TYPE rating_widget_type3 = RATING_WIDGET_TYPE.NONE;
                    long longValue = getLongValue("app_rating_5_star_time_gap", 0L);
                    long longValue2 = getLongValue("app_rating_less_than_5_star_time_gap", 0L);
                    long longValue3 = getLongValue("app_rating_not_now_time_gap", 0L);
                    long longValue4 = getLongValue(SFGTMConstants.KEY_APP_RATING_VIEWED_TIME_GAP, 0L);
                    long longValue5 = getLongValue("app_rating_thank_you_expire_time", 1000L);
                    if (view.getPropertiesMap() != null) {
                        string2 = view.getPropertiesMap().containsKey(SFGTMConstants.KEY_STORE_RATING_DEEPLINK) ? view.getPropertiesMap().getString(SFGTMConstants.KEY_STORE_RATING_DEEPLINK) : "";
                        string = view.getPropertiesMap().containsKey(SFGTMConstants.KEY_STORE_DEEPLINK) ? view.getPropertiesMap().getString(SFGTMConstants.KEY_STORE_DEEPLINK) : "";
                    } else {
                        string = "";
                        string2 = string;
                    }
                    String str = (SFArtifact.getInstance() == null || SFArtifact.getInstance().getCommunicationListener() == null || (gTMUrl = SFArtifact.getInstance().getCommunicationListener().getGTMUrl(SFConstants.RATING_API_URL)) == null) ? "" : gTMUrl;
                    if (view.getPropertiesMap() != null) {
                        PaytmAppRatingV3Widget.promoteNestedProperties(view.getPropertiesMap());
                    }
                    String str2 = str;
                    long renderDelayMs = RatingEligibilityResolver.getRenderDelayMs(view);
                    if (renderDelayMs > 0) {
                        rating_widget_type = rating_widget_type3;
                    } else {
                        if (RatingEligibilityResolver.shouldOpenGooglePopup(fragmentActivity.getApplicationContext(), view)) {
                            rating_widget_type2 = RATING_WIDGET_TYPE.GOOGLE;
                        } else if (RatingEligibilityResolver.shouldDisplayPaytmRatingWidget(view, fragmentActivity.getApplicationContext(), longValue, longValue2, longValue3, longValue4)) {
                            rating_widget_type2 = RATING_WIDGET_TYPE.CUSTOM;
                        } else {
                            rating_widget_type = rating_widget_type3;
                        }
                        rating_widget_type = rating_widget_type2;
                    }
                    return new PaytmAppRatingV3Widget(fragmentActivity, rating_widget_type, longValue5, str2, view, string2, string, customAction, renderDelayMs);
                }
            } catch (Exception e10) {
                LogUtils.e("RatingV3PaytmWidgetProvider", "Error creating PaytmAppRatingV3Widget", e10);
            }
        }
        return null;
    }
}
