package net.one97.paytm.sflanding.activity;

import Uc.AAnYcst;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.view.PxxW8Q1;
import androidx.core.view.ZIAa4n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.landingpage.databinding.SfDeeplinkActivityBinding;
import p229he.W7Cnq5;
import p740yc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lnet/one97/paytm/sflanding/activity/SFDeeplinkActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lnet/one97/paytm/landingpage/databinding/SfDeeplinkActivityBinding;", "njNibPNp", "Lnet/one97/paytm/landingpage/databinding/SfDeeplinkActivityBinding;", "binding", "vo5p9AUA", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFDeeplinkActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SfDeeplinkActivityBinding binding;
    public static final int gmzPK = 8;

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        AAnYcst.qLLw0g(this, RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(this));
        super.onCreate(savedInstanceState);
        SfDeeplinkActivityBinding sfDeeplinkActivityBindingInflate = SfDeeplinkActivityBinding.inflate(getLayoutInflater());
        this.binding = sfDeeplinkActivityBindingInflate;
        if (sfDeeplinkActivityBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            sfDeeplinkActivityBindingInflate = null;
        }
        setContentView(sfDeeplinkActivityBindingInflate.getRoot());
        if (Build.VERSION.SDK_INT < 35) {
            getWindow().setBackgroundDrawable(null);
        } else {
            PxxW8Q1 pxxW8Q1AXYSYCVY = ZIAa4n.aXYSYCVY(getWindow(), getWindow().getDecorView());
            pxxW8Q1AXYSYCVY.ivfTYNl(true);
            Intrinsics.checkNotNull(pxxW8Q1AXYSYCVY);
        }
        String stringExtra = getIntent().getStringExtra("sf_deeplink");
        if (stringExtra != null) {
            String queryParameter = Uri.parse(stringExtra).getQueryParameter("title");
            if (queryParameter == null) {
                queryParameter = "";
            }
            String str = queryParameter;
            String queryParameter2 = Uri.parse(stringExtra).getQueryParameter("backbtn");
            boolean z10 = queryParameter2 != null ? Boolean.parseBoolean(queryParameter2) : true;
            String queryParameter3 = Uri.parse(stringExtra).getQueryParameter("vertical");
            if (queryParameter3 == null) {
                queryParameter3 = "generic_storefront";
            }
            getSupportFragmentManager().rtsRj().oyaOvpOs(W7Cnq5.deeplinkActivityContainer, Ym.RFQ3AA8.INSTANCE.eszJ2B0a(stringExtra, str, z10, queryParameter3, Uri.parse(stringExtra).getBooleanQueryParameter("is_right_view_pager", false))).zPJpxWz();
        }
    }
}
