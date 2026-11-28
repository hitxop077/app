package net.one97.paytm.base;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.IMpOqqn;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0005J\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\b2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J#\u0010$\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lnet/one97/paytm/base/BaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lnet/one97/paytm/base/XbU7b;", "Lnet/one97/paytm/base/MY3jR;", "<init>", "()V", "Landroid/content/Context;", "newBase", "", "attachBaseContext", "(Landroid/content/Context;)V", "", Item.KEY_TAG, "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "onReLogin", "(Ljava/lang/String;Landroid/os/Bundle;)V", "", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "level", "onTrimMemory", "(I)V", "setLightStatusBar", "Landroid/app/Activity;", "activity", "callLoginActivity", "(Landroid/app/Activity;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "enableHideKeyboardOnListScroll", "(Landroidx/recyclerview/widget/RecyclerView;)V", "z4RQA", "scannpay_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseActivity extends PaytmActivity implements XbU7b, net.one97.paytm.base.MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends RecyclerView.AXWzg4r {
        public MY3jR() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AXWzg4r
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrolled(recyclerView, i10, i11);
            if (i11 > 30 || i11 < -30) {
                Lx1jI.mO2eijT(BaseActivity.this);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(Ec.MY3jR.eszJ2B0a().wrapContextByRestring(newBase));
    }

    public final void callLoginActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.startActivityForResult(new Intent(activity, (Class<?>) Ec.MY3jR.eszJ2B0a().getAuthActivityClass()), 4);
    }

    public final void enableHideKeyboardOnListScroll(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.addOnScrollListener(new MY3jR());
    }

    public boolean hasContactPermissionAskedBefore() {
        return net.one97.paytm.base.MY3jR.C1594MY3jR.eszJ2B0a(this);
    }

    public void hideProgressDialog(LottieAnimationView lottieAnimationView) {
        XbU7b.MY3jR.aXYSYCVY(this, lottieAnimationView);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 3 && resultCode == -1) {
            Bundle extras = data != null ? data.getExtras() : null;
            String string = extras != null ? extras.getString(ScanNPayPaymentsConstants.KEY_RELOGIN_TAG) : null;
            if (extras != null ? extras.getBoolean(ScanNPayPaymentsConstants.KEY_IS_FROM_FRAGMENT) : false) {
                z4RQA(string, extras);
            } else {
                onReLogin(string, extras);
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        super.onTrimMemory(level);
        LNd998w.eszJ2B0a.eszJ2B0a(level, IMpOqqn.eszJ2B0a(this));
    }

    public void runIfTextNotNullAndEmpty(String str, Function1<? super String, Unit> function1) {
        XbU7b.MY3jR.eLbhX59K(this, str, function1);
    }

    public void sendGAEventsWithMultipleLabels(Context context, String str, String str2, String str3, String str4, ArrayList<String> arrayList, Map<String, String> map) {
        net.one97.paytm.base.MY3jR.C1594MY3jR.aXYSYCVY(this, context, str, str2, str3, str4, arrayList, map);
    }

    public void sendGATags(String str, String str2, String str3, String str4, Context context, String str5) {
        net.one97.paytm.base.MY3jR.C1594MY3jR.eLbhX59K(this, str, str2, str3, str4, context, str5);
    }

    public final void setLightStatusBar() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
        getWindow().setStatusBarColor(-1);
    }

    public void showDialog(Context context, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
        XbU7b.MY3jR.zDWsfFRp(this, context, str, str2, str3, onClickListener);
    }

    public void showProgressDialog(LottieAnimationView lottieAnimationView) {
        XbU7b.MY3jR.osx7Pl0E(this, lottieAnimationView);
    }

    public final void z4RQA(String tag, Bundle bundle) {
        Intent intent = new Intent(ScanNPayPaymentsConstants.ACTION_RELOGIN_BROADCAST);
        if (bundle != null) {
            intent.putExtra("extra_data", bundle);
        }
        if (tag != null) {
            intent.putExtra(ScanNPayPaymentsConstants.KEY_RELOGIN_TAG, tag);
        }
        aedbszp.MY3jR mY3jRAXYSYCVY = aedbszp.MY3jR.aXYSYCVY(this);
        Intrinsics.checkNotNullExpressionValue(mY3jRAXYSYCVY, "getInstance(...)");
        mY3jRAXYSYCVY.zDWsfFRp(intent);
    }

    public void onReLogin(String tag, Bundle bundle) {
    }
}
