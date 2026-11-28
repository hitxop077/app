package com.paytm.android.receivemoney.activity;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.activity.NUIvmoc;
import androidx.activity.UjGBKKw;
import com.paytm.android.pd.base.activities.APDBase;
import com.paytm.android.receivemoney.activity.APDReceiveMoneyLanding;
import com.paytm.android.receivemoney.fragment.W7Cnq5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p760z3.Bv3FS;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/paytm/android/receivemoney/activity/APDReceiveMoneyLanding;", "Lcom/paytm/android/pd/base/activities/APDBase;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "njNibPNp", "MY3jR", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class APDReceiveMoneyLanding extends APDBase {
    public static final boolean njNibPNp(APDReceiveMoneyLanding aPDReceiveMoneyLanding, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDReceiveMoneyLanding.z4RQA();
    }

    public static final boolean vo5p9AUA(APDReceiveMoneyLanding aPDReceiveMoneyLanding, Resources it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return aPDReceiveMoneyLanding.z4RQA();
    }

    @Override // com.paytm.android.pd.base.activities.APDBase, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        UjGBKKw.MY3jR mY3jR = UjGBKKw.ivfTYNl;
        NUIvmoc.aXYSYCVY(this, mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: A4.MY3jR
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDReceiveMoneyLanding.njNibPNp(this.njNibPNp, (Resources) obj));
            }
        }), mY3jR.eszJ2B0a(0, 0, new Function1() { // from class: A4.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(APDReceiveMoneyLanding.vo5p9AUA(this.njNibPNp, (Resources) obj));
            }
        }));
        setContentView(VVpVRy.activity_apdreceive_money_landing);
        W7Cnq5 w7Cnq5 = new W7Cnq5();
        Bundle bundle = new Bundle();
        bundle.putString("deeplink", getIntent().getStringExtra("deeplink"));
        w7Cnq5.setArguments(bundle);
        getSupportFragmentManager().rtsRj().n84TFkA9(Bv3FS.receive_money_container, w7Cnq5, "receive_money").qLLw0g();
    }
}
