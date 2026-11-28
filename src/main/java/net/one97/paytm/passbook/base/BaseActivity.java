package net.one97.paytm.passbook.base;

import Ac.HicDZW;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.NUIvmoc;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.UvR31Td;
import net.one97.paytm.utils.XaeRKn;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u0018\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001cJ#\u0010\u0018\u001a\u00020\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u0018\u0010\u001fJ\u0017\u0010!\u001a\u00020\r2\b\b\u0001\u0010 \u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0019J\u000f\u0010\"\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010\u0003J\u001f\u0010%\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010&R\u0018\u0010'\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0011\u00100\u001a\u00020-8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lnet/one97/paytm/passbook/base/BaseActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "customStatusbarEnabled", "()Z", "", "getStatusBarColor", "()I", "getNavBarColor", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Lnet/one97/paytm/utils/XaeRKn;", "getSystemBarInsetMode", "()Lnet/one97/paytm/utils/XaeRKn;", "layoutResID", "setContentView", "(I)V", "Landroid/view/View;", SFConstants.VIEW, "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "color", "setCustomStatusBarColor", "z4RQA", "content", "contentParams", "kbvYIwF", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)Landroid/view/View;", "statusBarView", "Landroid/view/View;", "statusBarColor", "Ljava/lang/Integer;", "statusBarHeight", "I", "Landroidx/core/view/PxxW8Q1;", "getWindowInsetsController", "()Landroidx/core/view/PxxW8Q1;", "windowInsetsController", "passbook_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class BaseActivity extends PaytmActivity {
    public static final int $stable = 8;
    private Integer statusBarColor;
    private int statusBarHeight;
    private View statusBarView;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        try {
            Configuration configuration = new Configuration(newBase.getResources().getConfiguration());
            configuration.fontScale = 1.0f;
            Context contextCreateConfigurationContext = newBase.createConfigurationContext(configuration);
            if (net.one97.paytm.passbook.AAnYcst.dUI84()) {
                super.attachBaseContext(contextCreateConfigurationContext);
            } else {
                super.attachBaseContext(net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getWrapedContextWithRestring(contextCreateConfigurationContext));
            }
        } catch (Exception e10) {
            super.attachBaseContext(newBase);
            HicDZW.zDWsfFRp(e10);
        }
    }

    public boolean customStatusbarEnabled() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public int getNavBarColor() {
        return Bv3FS.surface1;
    }

    public int getStatusBarColor() {
        return Bv3FS.surface1;
    }

    @Override // net.one97.paytm.activity.PaytmActivity
    public XaeRKn getSystemBarInsetMode() {
        return XaeRKn.NAVIGATION_BAR;
    }

    public final PxxW8Q1 getWindowInsetsController() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        return new PxxW8Q1(getWindow(), decorView);
    }

    public final View kbvYIwF(View content, ViewGroup.LayoutParams contentParams) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        View view = new View(this);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, 0));
        this.statusBarView = view;
        linearLayout.addView(view);
        linearLayout.addView(content, contentParams);
        this.statusBarHeight = Ac.XbU7b.eszJ2B0a.eszJ2B0a(this, false);
        View view2 = this.statusBarView;
        ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.height = this.statusBarHeight;
            View view3 = this.statusBarView;
            if (view3 != null) {
                view3.setLayoutParams(layoutParams2);
            }
        }
        ZIAa4n.eLbhX59K(getWindow(), false);
        getWindow().setStatusBarColor(0);
        return linearLayout;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        setTheme(BgOcqi.eszJ2B0a.osx7Pl0E() ? NUIvmoc.PassbookDarkTheme : NUIvmoc.PassbookLightTheme);
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int layoutResID) {
        if (customStatusbarEnabled()) {
            setContentView(getLayoutInflater().inflate(layoutResID, (ViewGroup) null));
        } else {
            super.setContentView(layoutResID);
            z4RQA();
        }
    }

    public final void setCustomStatusBarColor(int color) {
        this.statusBarColor = Integer.valueOf(color);
        if (!customStatusbarEnabled()) {
            getWindow().setStatusBarColor(color);
            return;
        }
        View view = this.statusBarView;
        if (view != null) {
            view.setBackgroundColor(color);
        }
    }

    public final void z4RQA() {
        getWindow().setNavigationBarColor(UvR31Td.dUI84(this, getNavBarColor()));
        getWindowInsetsController().zDWsfFRp(!BgOcqi.eszJ2B0a.osx7Pl0E());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        if (view != null && customStatusbarEnabled()) {
            super.setContentView(kbvYIwF(view, new LinearLayout.LayoutParams(-1, 0, 1.0f)));
        } else {
            super.setContentView(view);
        }
        setCustomStatusBarColor(UvR31Td.dUI84(this, getStatusBarColor()));
        z4RQA();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams params) {
        if (view != null && customStatusbarEnabled()) {
            if (params == null) {
                params = new LinearLayout.LayoutParams(-1, 0, 1.0f);
            }
            super.setContentView(kbvYIwF(view, params));
        } else {
            super.setContentView(view, params);
        }
        setCustomStatusBarColor(UvR31Td.dUI84(this, getStatusBarColor()));
        z4RQA();
    }
}
