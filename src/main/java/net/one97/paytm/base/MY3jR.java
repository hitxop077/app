package net.one97.paytm.base;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.postpaymentsdk.util.constants.PostPaymentConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface MY3jR {

    /* JADX INFO: renamed from: net.one97.paytm.base.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1594MY3jR {
        public static void aXYSYCVY(MY3jR mY3jR, Context context, String eventCategory, String event_action, String event_value, String screenName, ArrayList labels, Map customMap) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(event_action, "event_action");
            Intrinsics.checkNotNullParameter(event_value, "event_value");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            Intrinsics.checkNotNullParameter(labels, "labels");
            Intrinsics.checkNotNullParameter(customMap, "customMap");
            p454op.AAnYcst.zDWsfFRp().sendNewCustomGTMEventsWithMultipleLabelAndCustomValues(context, eventCategory, event_action, labels, event_value, screenName, PostPaymentConstants.OFFLINE_PAYMENTS, customMap);
        }

        public static void eLbhX59K(MY3jR mY3jR, String eventCategory, String event_action, String event_label, String event_value, Context context, String screenName) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(event_action, "event_action");
            Intrinsics.checkNotNullParameter(event_label, "event_label");
            Intrinsics.checkNotNullParameter(event_value, "event_value");
            Intrinsics.checkNotNullParameter(screenName, "screenName");
            p454op.AAnYcst.zDWsfFRp().sendCustomGTMEvents(eventCategory, event_action, event_label, (String) null, context, screenName, screenName);
        }

        public static boolean eszJ2B0a(MY3jR mY3jR) {
            boolean zHasContactPermissionAskedBefore = net.one97.paytm.common.utils.LNd998w.hasContactPermissionAskedBefore(p454op.AAnYcst.eLbhX59K());
            net.one97.paytm.common.utils.LNd998w.setHasContactPermissionAskedBefore(p454op.AAnYcst.eLbhX59K());
            return zHasContactPermissionAskedBefore;
        }
    }
}
