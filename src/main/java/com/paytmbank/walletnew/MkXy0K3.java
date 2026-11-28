package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MkXy0K3 {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends HashMap {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f2708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f2709b;

        public MY3jR(String str, String str2) {
            this.f2708a = str;
            this.f2709b = str2;
            put("screenName", "add-money");
            put(str, str2);
        }
    }

    public static void aXYSYCVY(Context context, String str, String str2, String str3, String str4, String str5) {
        eLbhX59K(context, str, str2, "add-money", str4, str5, "");
    }

    public static void dUI84(String str, Map map, Context context) {
        map.put("VERTICAL_NAME".toLowerCase(), AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
        map.put("screenName", "add-money");
        AddMoneyListenerProvider.getAddMoneyListener().sendCustomEventWithMap(str, map, context);
    }

    public static void eLbhX59K(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            AddMoneyListenerProvider.getAddMoneyListener().sendNewCustomGTMEvents(context.getApplicationContext(), str, str2, str4, str5, str6, "add-money", AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"));
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public static void eszJ2B0a(Context context, String str) {
        try {
            AddMoneyListenerProvider.getAddMoneyListener().sendOpenScreenWithDeviceInfo(str, AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet"), context.getApplicationContext());
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public static void ivfTYNl(Context context, String str, String str2, String str3, ArrayList arrayList, String str4, Map map) {
        String stringfromGTM = AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.getAddMoneyListener();
        if (str3 == null) {
            str3 = "add-money";
        }
        addMoneyListener.sendNewCustomGTMEventsWithMultipleLabel(context, str, str2, arrayList, str4, str3, stringfromGTM, map);
    }

    public static void oZ7qYn(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            String stringfromGTM = AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
            IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.getAddMoneyListener();
            Context applicationContext = context.getApplicationContext();
            if (TextUtils.isEmpty(str3)) {
                str3 = "add-money";
            }
            addMoneyListener.sendNewCustomGTMEvents(applicationContext, str, str2, str4, "", str5, str3, stringfromGTM);
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.printStackTrace();
            }
        }
    }

    public static void osx7Pl0E(String str, String str2, String str3, String str4, Context context) {
        dUI84(str, new MY3jR(str3, str4), context);
    }

    public static void zDWsfFRp(Context context, String str, String str2, String str3, ArrayList arrayList, String str4) {
        String stringfromGTM = AddMoneyListenerProvider.getAddMoneyListener().getStringfromGTM(AddMoneyGTMConstants.AM_VERTICAL_NAME, "wallet");
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.getAddMoneyListener();
        if (str3 == null) {
            str3 = "add-money";
        }
        addMoneyListener.sendNewCustomGTMEventsWithMultipleLabel(context, str, str2, arrayList, str4, str3, stringfromGTM, null);
    }
}
