package G8;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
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
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class BgOcqi {
    public static boolean aXYSYCVY;
    public static long eLbhX59K;
    public static final BgOcqi eszJ2B0a = new BgOcqi();
    public static Toast zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends FjjWA4N {
        public final /* synthetic */ LksRT6 vo5p9AUA;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Activity activity, LksRT6 lksRT6) {
            super(activity);
            this.vo5p9AUA = lksRT6;
        }

        @Override // G8.FjjWA4N
        public void zDWsfFRp() {
            if (BgOcqi.zDWsfFRp != null) {
                Toast toast = BgOcqi.zDWsfFRp;
                if (toast != null) {
                    toast.cancel();
                }
                BgOcqi.zDWsfFRp = null;
            }
            BgOcqi.aXYSYCVY = false;
            this.vo5p9AUA.a();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ FsJiNjAN gmzPK;
        public boolean njNibPNp;
        public final /* synthetic */ Activity vo5p9AUA;

        public MY3jR(Activity activity, FsJiNjAN fsJiNjAN) {
            this.vo5p9AUA = activity;
            this.gmzPK = fsJiNjAN;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            boolean zQLLw0g = BgOcqi.eszJ2B0a.qLLw0g(this.vo5p9AUA);
            if (zQLLw0g == this.njNibPNp) {
                return;
            }
            this.njNibPNp = zQLLw0g;
            this.gmzPK.a(zQLLw0g);
        }
    }

    public final View aXYSYCVY(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View rootView = dUI84(activity).getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        return rootView;
    }

    public final ViewGroup dUI84(Activity activity) {
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }

    public final LksRT6 eszJ2B0a(Activity activity, FsJiNjAN fsJiNjAN) {
        if (activity == null || fsJiNjAN == null || (activity.getWindow().getAttributes().softInputMode & 48) == 48) {
            return null;
        }
        View viewAXYSYCVY = aXYSYCVY(activity);
        MY3jR mY3jR = new MY3jR(activity, fsJiNjAN);
        viewAXYSYCVY.getViewTreeObserver().addOnGlobalLayoutListener(mY3jR);
        return new W7Cnq5(activity, mY3jR);
    }

    public final void oZ7qYn(Activity activity, FsJiNjAN listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LksRT6 lksRT6EszJ2B0a = eszJ2B0a(activity, listener);
        aXYSYCVY = true;
        if (lksRT6EszJ2B0a != null) {
            activity.getApplication().registerActivityLifecycleCallbacks(new AAnYcst(activity, lksRT6EszJ2B0a));
        }
    }

    public final boolean osx7Pl0E(Context context, boolean z10) {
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
                        LzHtV lzHtV = LzHtV.eszJ2B0a;
                        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext);
                        lzHtV.rjljd6i(applicationContext, "isShownThirdPartyKeyboardAlert", true, true);
                        rjljd6i(true);
                        Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext2);
                        lzHtV.dUI84(applicationContext2, "whenKeyboardAlertShow", System.currentTimeMillis(), true);
                    }
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public final boolean qLLw0g(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Rect rect = new Rect();
        View viewAXYSYCVY = aXYSYCVY(activity);
        viewAXYSYCVY.getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        dUI84(activity).getLocationOnScreen(iArr);
        int height = viewAXYSYCVY.getRootView().getHeight();
        return ((double) ((height - rect.height()) - iArr[1])) > ((double) height) * 0.15d;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009f  */
    public final void rjljd6i(boolean z10) {
        String string;
        if ((aXYSYCVY || !z10) && System.currentTimeMillis() - eLbhX59K >= 10000) {
            eLbhX59K = System.currentTimeMillis();
            Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
            LinearLayout linearLayout = new LinearLayout(applicationContext);
            Intrinsics.checkNotNull(applicationContext);
            linearLayout.setBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(applicationContext, z10 ? UjGBKKw.toast_bg : UjGBKKw.toast_bg_2));
            ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            linearLayout.setPadding(p497q7.Lx1jI.bsO5Vo(15), p497q7.Lx1jI.bsO5Vo(15), p497q7.Lx1jI.bsO5Vo(15), p497q7.Lx1jI.bsO5Vo(15));
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setOrientation(0);
            TextView textView = new TextView(applicationContext);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
            layoutParams2.weight = 1.0f;
            textView.setLayoutParams(layoutParams2);
            textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(applicationContext, z10 ? UjGBKKw.white : UjGBKKw.black));
            textView.setTextSize(2, 15.0f);
            if (z10) {
                Resources resources = applicationContext.getResources();
                if (resources != null) {
                    string = resources.getString(YcaGN.kyc_bank_keyboard_alert);
                } else {
                    string = null;
                }
            } else {
                Resources resources2 = applicationContext.getResources();
                if (resources2 != null) {
                    string = resources2.getString(YcaGN.kyc_unsecured_network_alert);
                } else {
                    string = null;
                }
            }
            textView.setText(string);
            linearLayout.addView(textView);
            Toast toast = new Toast(applicationContext);
            zDWsfFRp = toast;
            toast.setGravity(55, 0, 0);
            Toast toast2 = zDWsfFRp;
            if (toast2 != null) {
                toast2.setDuration(0);
            }
            Toast toast3 = zDWsfFRp;
            if (toast3 != null) {
                toast3.setView(linearLayout);
            }
            Toast toast4 = zDWsfFRp;
            if (toast4 != null) {
                toast4.show();
            }
        }
    }

    public final boolean zPJpxWz() {
        LzHtV lzHtV = LzHtV.eszJ2B0a;
        Context applicationContext = PaymentsBankHelper.getImplListener().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        long jAXYSYCVY = lzHtV.aXYSYCVY(applicationContext, "whenKeyboardAlertShow", 0L, true);
        if (PaymentsBankHelper.getImplListener().getBooleanFromGTM("isBankAndroidKeyBoardCheckEnabled", false)) {
            Context applicationContext2 = PaymentsBankHelper.getImplListener().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext2);
            if (!lzHtV.ivfTYNl(applicationContext2, "isShownThirdPartyKeyboardAlert", false, true) || System.currentTimeMillis() - jAXYSYCVY > Math.pow(10.0d, 9.0d) * 2.592d) {
                return true;
            }
        }
        return false;
    }
}
