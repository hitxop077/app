package hirp4pk;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import com.google.common.collect.QeEV5ji;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b {
    public static final Map sMxPLer = QeEV5ji.of("navigate-existing", 1, "focus-existing", 2, "navigate-new", 3, "auto", 0);
    public final int aXYSYCVY;
    public final String bsO5Vo;
    public final int dUI84;
    public final int eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final String jAM6dcNA;
    public final int mTWLV;
    public final String n84TFkA9;
    public final int oZ7qYn;
    public final int osx7Pl0E;
    public final boolean oyaOvpOs;
    public final List q1ORKN;
    public final int qLLw0g;
    public final String rJCQt16;
    public final int rjljd6i;
    public final int rtsRj;
    public final String uTIfLNK0;
    public final y2bg43qq.U080F uYRSwDm;
    public final List yxejkub;
    public final int zDWsfFRp;
    public final String zPJpxWz;

    public XbU7b(Bundle bundle, Resources resources) {
        this.eszJ2B0a = bundle.getString("android.support.customtabs.trusted.DEFAULT_URL");
        int i10 = bundle.getInt("android.support.customtabs.trusted.STATUS_BAR_COLOR", R.color.white);
        this.aXYSYCVY = i10;
        this.eLbhX59K = bundle.getInt("android.support.customtabs.trusted.STATUS_BAR_COLOR_DARK", i10);
        int i11 = bundle.getInt("android.support.customtabs.trusted.NAVIGATION_BAR_COLOR", R.color.white);
        this.zDWsfFRp = i11;
        this.ivfTYNl = bundle.getInt("android.support.customtabs.trusted.NAVIGATION_BAR_COLOR_DARK", i11);
        this.osx7Pl0E = bundle.getInt("androix.browser.trusted.NAVIGATION_BAR_DIVIDER_COLOR", R.color.transparent);
        this.dUI84 = bundle.getInt("androix.browser.trusted.NAVIGATION_BAR_DIVIDER_COLOR_DARK", i11);
        this.oZ7qYn = bundle.getInt("android.support.customtabs.trusted.SPLASH_IMAGE_DRAWABLE", 0);
        this.rjljd6i = bundle.getInt("android.support.customtabs.trusted.SPLASH_SCREEN_BACKGROUND_COLOR", R.color.white);
        this.zPJpxWz = bundle.getString("android.support.customtabs.trusted.FILE_PROVIDER_AUTHORITY");
        this.qLLw0g = bundle.getInt("android.support.customtabs.trusted.SPLASH_SCREEN_FADE_OUT_DURATION", 0);
        if (bundle.containsKey("android.support.customtabs.trusted.ADDITIONAL_TRUSTED_ORIGINS")) {
            this.q1ORKN = Arrays.asList(resources.getStringArray(bundle.getInt("android.support.customtabs.trusted.ADDITIONAL_TRUSTED_ORIGINS")));
        } else {
            this.q1ORKN = null;
        }
        this.uTIfLNK0 = bundle.getString("android.support.customtabs.trusted.FALLBACK_STRATEGY");
        this.uYRSwDm = eszJ2B0a(bundle.getString("android.support.customtabs.trusted.DISPLAY_MODE"), false);
        this.yxejkub = aXYSYCVY(bundle, resources);
        this.mTWLV = zDWsfFRp(bundle.getString("android.support.customtabs.trusted.SCREEN_ORIENTATION"));
        int i12 = bundle.getInt("android.support.customtabs.trusted.METADATA_SHARE_TARGET", 0);
        this.rJCQt16 = i12 != 0 ? resources.getString(i12) : null;
        this.jAM6dcNA = bundle.getString("android.support.customtabs.trusted.FILE_HANDLING_ACTION_URL");
        this.rtsRj = eLbhX59K(bundle.getString("android.support.customtabs.trusted.LAUNCH_HANDLER_CLIENT_MODE"));
        this.oyaOvpOs = bundle.getBoolean("android.support.customtabs.trusted.START_CHROME_BEFORE_ANIMATION_COMPLETE", true);
        this.n84TFkA9 = bundle.getString("android.support.customtabs.trusted.LAUNCHING_BROWSER");
        this.bsO5Vo = bundle.getString("android.support.customtabs.trusted.LAUNCHING_BROWSER_NAME");
    }

    public static List aXYSYCVY(Bundle bundle, Resources resources) {
        if (!bundle.containsKey("android.support.customtabs.trusted.DISPLAY_OVERRIDE")) {
            return new ArrayList();
        }
        String[] stringArray = resources.getStringArray(bundle.getInt("android.support.customtabs.trusted.DISPLAY_OVERRIDE"));
        ArrayList arrayList = new ArrayList();
        for (String str : stringArray) {
            arrayList.add(eszJ2B0a(str, true));
        }
        return arrayList;
    }

    public static y2bg43qq.U080F eszJ2B0a(String str, boolean z10) {
        if ("immersive".equals(str)) {
            return new y2bg43qq.U080F.RFQ3AA8(false, 0);
        }
        if ("sticky-immersive".equals(str)) {
            return new y2bg43qq.U080F.RFQ3AA8(true, 0);
        }
        if ("minimal-ui".equals(str)) {
            return new y2bg43qq.U080F.LNd998w();
        }
        if (p497q7.SFMiYa.ORDER_SUMMARY_TYPE_BROWSER.equals(str)) {
            return new y2bg43qq.U080F.MY3jR();
        }
        if (z10) {
            if ("window-controls-overlay".equals(str)) {
                return new y2bg43qq.U080F.XbU7b();
            }
            if ("tabbed".equals(str)) {
                return new y2bg43qq.U080F.N1vNRFSd();
            }
        }
        return new y2bg43qq.U080F.AAnYcst();
    }

    public static XbU7b ivfTYNl(Context context) {
        Bundle bundle;
        Resources resources = context.getResources();
        Bundle bundle2 = new Bundle();
        try {
            Bundle bundle3 = context.getPackageManager().getActivityInfo(new ComponentName(context, context.getClass()), 128).metaData;
            if (bundle3 != null) {
                bundle2.putAll(bundle3);
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(activity.getComponentName(), 128);
                if (activityInfo.targetActivity != null && (bundle = activityInfo.metaData) != null) {
                    bundle2.putAll(bundle);
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return new XbU7b(bundle2, resources);
    }

    public final int eLbhX59K(String str) {
        Integer num = (Integer) sMxPLer.get(str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final int zDWsfFRp(String str) {
        if (str == null) {
            return 0;
        }
        switch (str) {
            case "portrait-primary":
                return 1;
            case "landscape-secondary":
                return 4;
            case "any":
                return 5;
            case "portrait":
                return 7;
            case "landscape":
                return 6;
            case "natural":
                return 8;
            case "landscape-primary":
                return 3;
            case "portrait-secondary":
                return 2;
            default:
                return 0;
        }
    }
}
