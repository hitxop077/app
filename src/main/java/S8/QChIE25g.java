package S8;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.paytmbank.upgradeKyc.helper.UpgradeKycGTMHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.upgradeKyc.helper.UpgradeKycListener;
import com.paytmbank.upgradeKyc.utils.KycSharedPrefs;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QChIE25g {
    public static final QChIE25g eszJ2B0a = new QChIE25g();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends O5Z56VT6 {
        public final /* synthetic */ JQAVH vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Activity activity, JQAVH jqavh) {
            super(activity);
            this.vo5p9AUA = jqavh;
        }

        @Override // S8.O5Z56VT6
        public void zDWsfFRp() {
            this.vo5p9AUA.a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ UvR31Td gmzPK;
        public boolean njNibPNp;
        public final /* synthetic */ Activity vo5p9AUA;

        public MY3jR(Activity activity, UvR31Td uvR31Td) {
            this.vo5p9AUA = activity;
            this.gmzPK = uvR31Td;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean zOZ7qYn = QChIE25g.eszJ2B0a.oZ7qYn(this.vo5p9AUA);
            if (zOZ7qYn == this.njNibPNp) {
                return;
            }
            this.njNibPNp = zOZ7qYn;
            this.gmzPK.a(zOZ7qYn);
        }
    }

    public final View aXYSYCVY(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View rootView = ivfTYNl(activity).getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        return rootView;
    }

    public final void dUI84(Activity activity, UvR31Td listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        JQAVH jqavhEszJ2B0a = eszJ2B0a(activity, listener);
        if (jqavhEszJ2B0a != null) {
            activity.getApplication().registerActivityLifecycleCallbacks(new AAnYcst(activity, jqavhEszJ2B0a));
        }
    }

    public final boolean eLbhX59K() {
        Context applicationContext;
        UpgradeKycListener upgradeKycListenerForHome = UpgradeKycHelper.INSTANCE.getUpgradeKycListenerForHome();
        if (upgradeKycListenerForHome != null && (applicationContext = upgradeKycListenerForHome.getApplicationContext()) != null) {
            S8.AAnYcst aAnYcst = S8.AAnYcst.eszJ2B0a;
            KycSharedPrefs kycSharedPrefs = KycSharedPrefs.INSTANCE;
            long jAXYSYCVY = aAnYcst.aXYSYCVY(applicationContext, kycSharedPrefs.getKEY_WHEN_KEYBOARD_ALERT_SHOW(), 0L, true);
            UpgradeKycGTMHelper companion = UpgradeKycGTMHelper.INSTANCE.getInstance();
            Boolean boolValueOf = companion != null ? Boolean.valueOf(companion.getBoolean("isKycAndroidKeyBoardCheckEnabled", false)) : null;
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue() && (!aAnYcst.ivfTYNl(applicationContext, kycSharedPrefs.getKEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT(), false, true) || System.currentTimeMillis() - jAXYSYCVY > Math.pow(10.0d, 9.0d) * 2.592d)) {
                return true;
            }
        }
        return false;
    }

    public final JQAVH eszJ2B0a(Activity activity, UvR31Td uvR31Td) {
        if (activity == null || uvR31Td == null || (activity.getWindow().getAttributes().softInputMode & 48) == 48) {
            return null;
        }
        View viewAXYSYCVY = aXYSYCVY(activity);
        MY3jR mY3jR = new MY3jR(activity, uvR31Td);
        viewAXYSYCVY.getViewTreeObserver().addOnGlobalLayoutListener(mY3jR);
        return new XbU7b(activity, mY3jR);
    }

    public final ViewGroup ivfTYNl(Activity activity) {
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }

    public final boolean oZ7qYn(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        View viewAXYSYCVY = aXYSYCVY(activity);
        viewAXYSYCVY.getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        ivfTYNl(activity).getLocationOnScreen(iArr);
        int height = viewAXYSYCVY.getRootView().getHeight();
        return ((double) ((height - rect.height()) - iArr[1])) > ((double) height) * 0.15d;
    }

    public final void osx7Pl0E() {
        Context applicationContext = UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getApplicationContext();
        LinearLayout linearLayout = new LinearLayout(applicationContext);
        linearLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(applicationContext, Bv3FS.toast_bg));
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setPadding(p497q7.Lx1jI.bsO5Vo(15), p497q7.Lx1jI.bsO5Vo(15), p497q7.Lx1jI.bsO5Vo(15), p497q7.Lx1jI.bsO5Vo(15));
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(0);
        TextView textView = new TextView(applicationContext);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 1.0f;
        textView.setLayoutParams(layoutParams2);
        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(applicationContext, Bv3FS.white));
        textView.setTextSize(2, 15.0f);
        textView.setText(applicationContext.getResources().getString(VI3TfJlk.kyc_bank_keyboard_alert));
        linearLayout.addView(textView);
        Toast toast = new Toast(applicationContext);
        toast.setGravity(55, 0, 0);
        toast.setDuration(0);
        toast.setView(linearLayout);
        toast.show();
    }

    public final boolean zDWsfFRp(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        try {
            List<InputMethodInfo> enabledInputMethodList = ((InputMethodManager) systemService).getEnabledInputMethodList();
            Intrinsics.checkNotNullExpressionValue(enabledInputMethodList, "getEnabledInputMethodList(...)");
            int size = enabledInputMethodList.size();
            for (int i10 = 0; i10 < size; i10++) {
                InputMethodInfo inputMethodInfo = enabledInputMethodList.get(i10);
                if (Intrinsics.areEqual(inputMethodInfo.getId(), Settings.Secure.getString(context.getContentResolver(), "default_input_method"))) {
                    if ((inputMethodInfo.getServiceInfo().applicationInfo.flags & 1) == 1) {
                        return false;
                    }
                    if (z10) {
                        S8.AAnYcst aAnYcst = S8.AAnYcst.eszJ2B0a;
                        UpgradeKycHelper.Companion companion = UpgradeKycHelper.INSTANCE;
                        Context applicationContext = companion.getUpgradeKycListener().getApplicationContext();
                        KycSharedPrefs kycSharedPrefs = KycSharedPrefs.INSTANCE;
                        aAnYcst.oZ7qYn(applicationContext, kycSharedPrefs.getKEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT(), true, true);
                        osx7Pl0E();
                        aAnYcst.dUI84(companion.getUpgradeKycListener().getApplicationContext(), kycSharedPrefs.getKEY_WHEN_KEYBOARD_ALERT_SHOW(), System.currentTimeMillis(), true);
                    }
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
