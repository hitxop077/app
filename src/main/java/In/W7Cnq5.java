package In;

import En.JmXmcSi;
import En.PropertiesData;
import En.U080F;
import Fn.SFMiYa;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.factory.NonUIDataWidgetFactory;
import net.one97.storefront.widgets.factory.SFWidgetFactory;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final Set aXYSYCVY = SetsKt.setOf((Object[]) new String[]{SFWidgetFactory.TYPE_INTERSTETIAL, SFWidgetFactory.TYPE_HEADER_MENU, SFWidgetFactory.TYPE_CASHBACK_POPUP, "floating-nav", "rating", SFWidgetFactory.TYPE_SLIDER_HEADER, SFWidgetFactory.TYPE_CUSTOM_POPUP, LwAUqfUpxBRxY.BJBjZ, "smart-icon-bottom-nav", SFWidgetFactory.TYPE_INTERSTITIAL_V2, SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING, SFWidgetFactory.TYPE_PAGE_SCROLL_INDICATOR, SFWidgetFactory.TYPE_INAPP_RATING_V2, SFWidgetFactory.TYPE_INVISIBLE_WIDGET, SFWidgetFactory.TYPE_SF_REMINDER_POPUP});
    public static final Set eLbhX59K = SetsKt.setOf((Object[]) new String[]{SFWidgetFactory.TYPE_CASHBACK_POPUP, SFWidgetFactory.TYPE_INTERSTETIAL, SFWidgetFactory.TYPE_OVERLAY_BANNER, SFWidgetFactory.TYPE_CUSTOM_POPUP, LwAUqfUpxBRxY.BJBjZ, SFWidgetFactory.TYPE_INTERSTITIAL_V2, SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING, SFWidgetFactory.TYPE_SF_REMINDER_POPUP});
    public static final Set zDWsfFRp = SetsKt.setOf((Object[]) new String[]{SFWidgetFactory.TYPE_INTERSTETIAL, "floating-nav", SFWidgetFactory.TYPE_PAGE_SCROLL_INDICATOR});

    public final boolean aXYSYCVY(String str) {
        return Intrinsics.areEqual(str, NonUIDataWidgetFactory.APP_DATA_CONFIG_WIDGET);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        if (r2.equals(net.one97.storefront.widgets.factory.SFWidgetFactory.TYPE_INTERSTETIAL) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
    
        if (r2.equals(net.one97.storefront.widgets.factory.SFWidgetFactory.TYPE_BLOCKING_INTERSTITIAL) == false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0084, code lost:
    
        if (r0.isEmpty() != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        if (r1 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008c, code lost:
    
        if (r1.length() != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0090, code lost:
    
        return false;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dUI84(En.JmXmcSi r7) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.List r0 = r7.getItems()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            En.GU39Hcg r1 = (En.ItemData) r1
            if (r1 == 0) goto L16
            java.lang.String r1 = r1.getImageUrl()
            goto L17
        L16:
            r1 = 0
        L17:
            java.lang.String r2 = r7.getType()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L9b
            int r5 = r2.hashCode()
            switch(r5) {
                case -2145176023: goto L91;
                case -2054529596: goto L75;
                case -304867706: goto L5e;
                case 604727084: goto L55;
                case 1229944199: goto L28;
                default: goto L26;
            }
        L26:
            goto L9b
        L28:
            java.lang.String r7 = "interstitial-floating"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L32
            goto L9b
        L32:
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            En.GU39Hcg r7 = (En.ItemData) r7
            if (r7 == 0) goto L54
            java.lang.String r0 = r7.getImageUrl()
            if (r0 == 0) goto L46
            int r0 = r0.length()
            if (r0 != 0) goto L53
        L46:
            java.lang.String r7 = r7.getVideoUrl()
            if (r7 == 0) goto L54
            int r7 = r7.length()
            if (r7 != 0) goto L53
            goto L54
        L53:
            return r3
        L54:
            return r4
        L55:
            java.lang.String r7 = "interstitial"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L7e
            goto L9b
        L5e:
            java.lang.String r1 = "shortcut-menu"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L67
            goto L9b
        L67:
            java.util.List r7 = r7.getSubViews()
            java.util.Collection r7 = (java.util.Collection) r7
            boolean r7 = r7.isEmpty()
            if (r7 != 0) goto L74
            return r3
        L74:
            return r4
        L75:
            java.lang.String r7 = "blocking-interstitial"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L7e
            goto L9b
        L7e:
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto L90
            if (r1 == 0) goto L90
            int r7 = r1.length()
            if (r7 != 0) goto L8f
            goto L90
        L8f:
            return r3
        L90:
            return r4
        L91:
            java.lang.String r7 = "scratchcard-popup"
            boolean r7 = r2.equals(r7)
            if (r7 != 0) goto L9a
            goto L9b
        L9a:
            return r3
        L9b:
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r7 = r0.isEmpty()
            if (r7 != 0) goto La4
            return r3
        La4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: In.W7Cnq5.dUI84(En.JmXmcSi):boolean");
    }

    public final boolean eLbhX59K(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return eszJ2B0a(view.getType()) && SFMiYa.aXYSYCVY(view, SFConstants.OVERRIDE_PDS);
    }

    public final boolean eszJ2B0a(String str) {
        return CollectionsKt.contains(eLbhX59K, str);
    }

    public final boolean ivfTYNl(String str) {
        return CollectionsKt.contains(aXYSYCVY, str);
    }

    public final Integer oZ7qYn(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String type = view.getType();
        if (type == null) {
            return null;
        }
        switch (type.hashCode()) {
            case -2145176023:
                return !type.equals(SFWidgetFactory.TYPE_CASHBACK_POPUP) ? null : 102;
            case -2131316004:
                return !type.equals("floating-nav") ? null : 104;
            case -2054529596:
                return !type.equals(SFWidgetFactory.TYPE_BLOCKING_INTERSTITIAL) ? null : 109;
            case -2045564087:
                return !type.equals(SFWidgetFactory.TYPE_OVERLAY_BANNER) ? null : 103;
            case -1963200323:
                return !type.equals(SFWidgetFactory.TYPE_INTERSTITIAL_V2) ? null : 111;
            case -1484691375:
                if (type.equals("smart-icon-bottom-nav")) {
                    return Integer.valueOf(StringsKt.equals(SFConstants.UI_TYPE_DARK, SFMiYa.eLbhX59K(view, "theme"), true) ? 114 : 110);
                }
                return null;
            case -1408278899:
                return !type.equals(SFWidgetFactory.TYPE_PAGE_SCROLL_INDICATOR) ? null : 113;
            case -1363904949:
                return !type.equals(SFWidgetFactory.TYPE_SF_REMINDER_POPUP) ? null : 117;
            case -1040091036:
                return !type.equals(SFWidgetFactory.TYPE_INVISIBLE_WIDGET) ? null : 116;
            case -938102371:
                if (!type.equals("rating")) {
                    return null;
                }
                break;
            case -703924400:
                return !type.equals(SFWidgetFactory.TYPE_CUSTOM_POPUP) ? null : 108;
            case -304867706:
                return !type.equals(SFWidgetFactory.TYPE_HEADER_MENU) ? null : 100;
            case 191822153:
                return !type.equals(SFWidgetFactory.TYPE_SLIDER_HEADER) ? null : 107;
            case 344507564:
                if (!type.equals(SFWidgetFactory.TYPE_INAPP_RATING_V2)) {
                    return null;
                }
                break;
            case 604727084:
                return !type.equals(SFWidgetFactory.TYPE_INTERSTETIAL) ? null : 101;
            case 1229944199:
                return !type.equals(SFWidgetFactory.TYPE_INTERSTITIAL_FLOATING) ? null : 112;
            default:
                return null;
        }
        return 106;
    }

    public final boolean osx7Pl0E(JmXmcSi view, String containerUiType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(containerUiType, "containerUiType");
        if (!CollectionsKt.contains(zDWsfFRp, view.getType())) {
            return true;
        }
        PropertiesData propertiesDataEszJ2B0a = U080F.eszJ2B0a(view);
        String storefrontUiType = propertiesDataEszJ2B0a != null ? propertiesDataEszJ2B0a.getStorefrontUiType() : null;
        if (storefrontUiType == null || storefrontUiType.length() == 0) {
            return true;
        }
        return StringsKt.equals(containerUiType, storefrontUiType, true);
    }

    public final boolean zDWsfFRp(JmXmcSi view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return eszJ2B0a(view.getType()) && StringsKt.equals(SFConstants.SF_WIDGET_OVERRULE, SFMiYa.eLbhX59K(view, SFConstants.PDS_CATEGORY), true);
    }
}
