package com.paytmbank.paymentsBank.activity;

import G8.FOuNY;
import G8.Gyx10a;
import G8.O0DWnU;
import G8.QLaNltKD;
import G8.UjGBKKw;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ZKBAd;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.activity.BlockedActivity;
import com.paytmbank.paymentsBank.pbwrapper.RoboTextViewWrapper;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003¨\u0006\u0014"}, d2 = {"Lcom/paytmbank/paymentsBank/activity/BlockedActivity;", "Lcom/paytmbank/paymentsBank/Z;", "<init>", "()V", "", "j", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "activity", "Landroid/view/ViewGroup;", "z4RQA", "(Landroid/app/Activity;)Landroid/view/ViewGroup;", "", "isSet", "kbvYIwF", "(Z)V", "i", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlockedActivity extends Z {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ZKBAd {
        public MY3jR() {
            super(true);
        }

        @Override // androidx.activity.ZKBAd
        public void handleOnBackPressed() {
            BlockedActivity.this.i();
        }
    }

    private final void j() {
        getOnBackPressedDispatcher().rjljd6i(this, new MY3jR());
    }

    public static final void ldrPnFf5(BlockedActivity blockedActivity, View view) {
        blockedActivity.i();
    }

    public static final void njNibPNp(BlockedActivity blockedActivity, View view) {
        PaymentsBankHelper.getImplListener().checkDeepLinking(blockedActivity, FOuNY.nyeBEo());
    }

    public final void i() {
        PaymentsBankHelper.getImplListener().openLandingActivity(this);
    }

    public final void kbvYIwF(boolean isSet) {
        z4RQA(this).getRootView().setFilterTouchesWhenObscured(isSet);
    }

    @Override // com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        super.onCreate(savedInstanceState);
        j();
        setContentView(QLaNltKD.blocked_user_layout);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        PBUtils pBUtils = PBUtils.INSTANCE;
        String simpleName = Reflection.getOrCreateKotlinClass(BlockedActivity.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        pBUtils.setEvents("screen_opened", simpleName);
        ((RoboTextViewWrapper) findViewById(O0DWnU.btn_got_it)).setOnClickListener(new View.OnClickListener() { // from class: H8.W7Cnq5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlockedActivity.ldrPnFf5(this.njNibPNp, view);
            }
        });
        Intent intent = getIntent();
        if (intent != null && (stringExtra = intent.getStringExtra("message")) != null) {
            ((RoboTextViewWrapper) findViewById(O0DWnU.textView4)).setText(stringExtra);
        }
        findViewById(O0DWnU.block_help).setOnClickListener(new View.OnClickListener() { // from class: H8.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BlockedActivity.njNibPNp(this.njNibPNp, view);
            }
        });
        kbvYIwF(FOuNY.c1pvtY());
    }

    public final ViewGroup z4RQA(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }
}
