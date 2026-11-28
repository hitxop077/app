package com.paytmbank.walletnew.walletaddmoney;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.G3aFYR0;
import com.paytmbank.walletnew.GOEop;
import com.paytmbank.walletnew.IN53Wicu;
import com.paytmbank.walletnew.UpCEL;
import com.paytmbank.walletnew.VxC6IxVA;
import com.paytmbank.walletnew.passbook.base.BaseActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import com.paytmbank.walletnew.utilitycommon.IAddMoneyListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.widgets.MY3jR;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 %2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0018\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyBaseToolbarActivity;", "Lcom/paytmbank/walletnew/passbook/base/BaseActivity;", "<init>", "()V", "Landroid/content/Context;", "newBase", "", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MenuItem;", TooltipItemAddressModel.TYPE_ITEM, "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "getLayoutId", "()I", "getToolbarLayoutId", "Lcom/airbnb/lottie/LottieAnimationView;", SFConstants.VIEW, "flag", "showLoaderProgress", "(Lcom/airbnb/lottie/LottieAnimationView;Z)V", "Landroid/widget/FrameLayout;", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "setContainer", "(Landroid/widget/FrameLayout;)V", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "Companion", "MY3jR", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AddMoneyBaseToolbarActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int NO_TOOLBAR;
    private FrameLayout container;
    private Toolbar toolbar;

    /* JADX INFO: renamed from: com.paytmbank.walletnew.walletaddmoney.AddMoneyBaseToolbarActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            return AddMoneyBaseToolbarActivity.NO_TOOLBAR;
        }

        public Companion() {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        IAddMoneyListener addMoneyListener = AddMoneyListenerProvider.INSTANCE.getAddMoneyListener();
        Intrinsics.checkNotNull(newBase);
        super.attachBaseContext(addMoneyListener.wrapContext(newBase));
    }

    public final FrameLayout getContainer() {
        return this.container;
    }

    public abstract int getLayoutId();

    public abstract int getToolbarLayoutId();

    @Override // com.paytmbank.walletnew.passbook.base.BaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        ActionBar supportActionBar;
        super.onCreate(savedInstanceState);
        setContentView(UpCEL.uam_activity_base_toolbar);
        if (getToolbarLayoutId() != NO_TOOLBAR) {
            setTheme(G3aFYR0.WalletJarvisAppThemeNoActionBar);
            View viewInflate = getLayoutInflater().inflate(getToolbarLayoutId(), (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            View viewFindViewById = findViewById(IN53Wicu.toolbarLayout);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) viewFindViewById).addView(viewInflate);
            Toolbar toolbar = (Toolbar) viewInflate.findViewById(IN53Wicu.toolbar);
            this.toolbar = toolbar;
            setSupportActionBar(toolbar);
            ActionBar supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.wtGiK9b(VxC6IxVA.pb_wallet_arrow_with_tail_left);
            }
            ActionBar supportActionBar3 = getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.eImdmIyv(true);
            }
            ActionBar supportActionBar4 = getSupportActionBar();
            if (supportActionBar4 != null) {
                supportActionBar4.sMxPLer(true);
            }
            ActionBar supportActionBar5 = getSupportActionBar();
            if (supportActionBar5 != null) {
                supportActionBar5.mK94T(false);
            }
            ActionBar supportActionBar6 = getSupportActionBar();
            if (supportActionBar6 != null) {
                supportActionBar6.oyaOvpOs(new ColorDrawable(getResources().getColor(GOEop.white)));
            }
        } else {
            setTheme(G3aFYR0.WalletJarvisAppThemeNoActionBar);
            if (getSupportActionBar() != null && (supportActionBar = getSupportActionBar()) != null) {
                supportActionBar.uTIfLNK0();
            }
        }
        this.container = (FrameLayout) findViewById(IN53Wicu.container_framelayout);
        if (getLayoutId() != 0) {
            View viewInflate2 = getLayoutInflater().inflate(getLayoutId(), (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
            FrameLayout frameLayout = this.container;
            if (frameLayout != null) {
                frameLayout.addView(viewInflate2);
            }
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != IN53Wicu.home) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        return true;
    }

    public final void setContainer(FrameLayout frameLayout) {
        this.container = frameLayout;
    }

    public final void showLoaderProgress(LottieAnimationView view, boolean flag) {
        if (view != null) {
            try {
                MY3jR.aXYSYCVY(view);
                if (flag) {
                    MY3jR.eszJ2B0a(view);
                } else {
                    MY3jR.aXYSYCVY(view);
                }
            } catch (Exception unused) {
            }
        }
    }
}
