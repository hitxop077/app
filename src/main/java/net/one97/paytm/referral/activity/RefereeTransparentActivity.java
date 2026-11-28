package net.one97.paytm.referral.activity;

import Zp.RFQ3AA8;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.v2.features.cashbackoffers.ui.GU39Hcg;
import net.one97.storefront.modal.sfcommon.Item;
import p497q7.SFMiYa;
import p662vm.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/paytm/referral/activity/RefereeTransparentActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "ldrPnFf5", "", "z4RQA", "()Z", "kbvYIwF", "", "nimiGA", "()Ljava/lang/String;", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RefereeTransparentActivity extends PaytmActivity {
    public final boolean kbvYIwF() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("referralAtLast", false);
    }

    public final void ldrPnFf5() {
        GU39Hcg.INSTANCE.eszJ2B0a(RFQ3AA8.AAnYcst.eszJ2B0a.dUI84(), "", nimiGA(), kbvYIwF()).show(getSupportFragmentManager(), "OfferBottomSheet");
    }

    public final String nimiGA() {
        Bundle extras;
        String string;
        Intent intent = getIntent();
        return (intent == null || (extras = intent.getExtras()) == null || (string = extras.getString("offer_type", "")) == null) ? "" : string;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Bundle extras;
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT == 26) {
            setRequestedOrientation(-1);
        } else {
            setRequestedOrientation(1);
        }
        setContentView(Mp.GU39Hcg.referral_empty_layout);
        if (z4RQA()) {
            ldrPnFf5();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            finish();
            return;
        }
        String string = extras.getString(Item.KEY_TAG);
        String str = string == null ? "" : string;
        String string2 = extras.getString(SFMiYa.CONTACT_MSG);
        String str2 = string2 == null ? "" : string2;
        String string3 = extras.getString("verticleName");
        String str3 = string3 == null ? "" : string3;
        String string4 = extras.getString("utm_source");
        String str4 = string4 == null ? "" : string4;
        String string5 = extras.getString("flow");
        String str5 = string5 == null ? "" : string5;
        if (Intrinsics.areEqual(str5, "more")) {
            XbU7b.vo5p9AUA.rtsRj(this, str, str2, str3, str4, str5);
        } else {
            XbU7b.vo5p9AUA.jAM6dcNA(this, str, str2, str3, str4);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (z4RQA()) {
            return;
        }
        finish();
    }

    public final boolean z4RQA() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return false;
        }
        return extras.getBoolean("is_active_offer_bottom_sheet", false);
    }
}
