package com.paytmbank.paymentsBank.activity;

import G8.FOuNY;
import G8.Gyx10a;
import G8.O0DWnU;
import G8.QLaNltKD;
import G8.UjGBKKw;
import G8.YcaGN;
import android.R;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.paytmbank.paymentsBank.Z;
import com.paytmbank.paymentsBank.activity.RootedDeviceActivity;
import com.paytmbank.paymentsBank.pbwrapper.RoboTextViewWrapper;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/paytmbank/paymentsBank/activity/RootedDeviceActivity;", "Lcom/paytmbank/paymentsBank/Z;", "<init>", "()V", "", "isSet", "", "kbvYIwF", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Activity;", "activity", "Landroid/view/ViewGroup;", "z4RQA", "(Landroid/app/Activity;)Landroid/view/ViewGroup;", "", "njNibPNp", "I", "screenFor", "vo5p9AUA", "MY3jR", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootedDeviceActivity extends Z {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int screenFor;

    private final void kbvYIwF(boolean isSet) {
        z4RQA(this).getRootView().setFilterTouchesWhenObscured(isSet);
    }

    public static final void nimiGA(RootedDeviceActivity rootedDeviceActivity, View view) {
        rootedDeviceActivity.finish();
    }

    @Override // com.paytmbank.paymentsBank.Z, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(QLaNltKD.rooted_device_layout);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        RoboTextViewWrapper roboTextViewWrapper = (RoboTextViewWrapper) findViewById(O0DWnU.btn_got_it);
        roboTextViewWrapper.setOnClickListener(new View.OnClickListener() { // from class: H8.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RootedDeviceActivity.nimiGA(this.njNibPNp, view);
            }
        });
        if (getIntent() != null && getIntent().hasExtra("screenFor")) {
            Intent intent = getIntent();
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("screenFor", 0)) : null;
            Intrinsics.checkNotNull(numValueOf);
            this.screenFor = numValueOf.intValue();
        }
        if (this.screenFor == 1) {
            ((RoboTextViewWrapper) findViewById(O0DWnU.textView2)).setText(getString(YcaGN.suspecious_activity_detected));
            ((RoboTextViewWrapper) findViewById(O0DWnU.textView4)).setText(getString(YcaGN.text_for_relogin));
            roboTextViewWrapper.setText(getString(YcaGN.go_to_home));
        }
        kbvYIwF(FOuNY.c1pvtY());
    }

    public final ViewGroup z4RQA(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewFindViewById = activity.findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        return (ViewGroup) viewFindViewById;
    }
}
