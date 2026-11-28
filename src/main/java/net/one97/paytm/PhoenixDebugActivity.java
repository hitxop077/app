package net.one97.paytm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.fragmented.PhoenixFragmentActivity;
import one97.paytm.PhoenixEventFluxBridgeDemoActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lnet/one97/paytm/PhoenixDebugActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "Lnet/one97/paytm/IWl30kg;", "njNibPNp", "Lkotlin/Lazy;", "vo5p9AUA", "()Ljava/util/List;", "settingsList", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixDebugActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy settingsList = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.QKCGraM
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PhoenixDebugActivity.gmzPK(this.njNibPNp);
        }
    });

    public static final Unit fdmP9GD(PhoenixDebugActivity phoenixDebugActivity) {
        String str = Lp.RFQ3AA8.eLbhX59K() ? "://mini-app?aId=843b4e700d4b44e4942ba30641214ca2" : "://mini-app?aId=e803ad140837433b830599d522d91c34";
        net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, phoenixDebugActivity, "paytmmp" + str, null, null, 8, null);
        return Unit.INSTANCE;
    }

    public static final List gmzPK(final PhoenixDebugActivity phoenixDebugActivity) {
        String string = phoenixDebugActivity.getResources().getString(R.string.jr_h5_pulse_events);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        IWl30kg.RFQ3AA8 rfq3aa8 = new IWl30kg.RFQ3AA8(string, net.one97.paytm.phoenix.util.TPlO3.PULSE_STATUS, null, 4, null);
        String string2 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_hawkeye_events);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        IWl30kg.RFQ3AA8 rfq3aa9 = new IWl30kg.RFQ3AA8(string2, net.one97.paytm.phoenix.util.TPlO3.HAWKEYE_STATUS, null, 4, null);
        String string3 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_versionig_warning);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        IWl30kg.RFQ3AA8 rfq3aa10 = new IWl30kg.RFQ3AA8(string3, net.one97.paytm.phoenix.util.TPlO3.VERSIONING_WARNING_STATUS, null, 4, null);
        String string4 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_console_logs);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        IWl30kg.RFQ3AA8 rfq3aa11 = new IWl30kg.RFQ3AA8(string4, net.one97.paytm.phoenix.util.TPlO3.CONSOLE_LOGS_STATUS, null, 4, null);
        String string5 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_unblock_bridges);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        IWl30kg.RFQ3AA8 rfq3aa12 = new IWl30kg.RFQ3AA8(string5, net.one97.paytm.phoenix.util.TPlO3.UNBLOCK_BRIDGES_STATUS, null, 4, null);
        String string6 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_lighthouse_error);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        IWl30kg.RFQ3AA8 rfq3aa13 = new IWl30kg.RFQ3AA8(string6, net.one97.paytm.phoenix.util.TPlO3.HIDE_LIGHTHOUSE_ERROR_STATUS, null, 4, null);
        String string7 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_dns_prefetch_enable);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        IWl30kg.RFQ3AA8 rfq3aa14 = new IWl30kg.RFQ3AA8(string7, net.one97.paytm.phoenix.util.TPlO3.PHOENIX_DNS_PREFETCH_ENABLED, null, 4, null);
        String string8 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_mini_apps_change_domain);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        IWl30kg.AAnYcst aAnYcst = new IWl30kg.AAnYcst(string8, "Set Domain", new Function1() { // from class: net.one97.paytm.WK4bFH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PhoenixDebugActivity.xINpNt2d(this.njNibPNp, (String) obj);
            }
        });
        String string9 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_open_phoenix_demo_app);
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        IWl30kg.MY3jR mY3jR = new IWl30kg.MY3jR(string9, new Function0() { // from class: net.one97.paytm.ZzUok5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixDebugActivity.fdmP9GD(this.njNibPNp);
            }
        });
        String string10 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_open_fragmented_phoenix_demo_app);
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        IWl30kg.MY3jR mY3jR2 = new IWl30kg.MY3jR(string10, new Function0() { // from class: net.one97.paytm.XyHtCm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixDebugActivity.i2VlO(this.njNibPNp);
            }
        });
        String string11 = phoenixDebugActivity.getResources().getString(R.string.jr_h5_open_event_flux_phoenix_demo_app);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        return CollectionsKt.mutableListOf(rfq3aa8, rfq3aa9, rfq3aa10, rfq3aa11, rfq3aa12, rfq3aa13, rfq3aa14, aAnYcst, mY3jR, mY3jR2, new IWl30kg.MY3jR(string11, new Function0() { // from class: net.one97.paytm.NrgHOGN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PhoenixDebugActivity.xnFvJEz(this.njNibPNp);
            }
        }));
    }

    public static final Unit i2VlO(PhoenixDebugActivity phoenixDebugActivity) {
        Intent intent = new Intent(phoenixDebugActivity, (Class<?>) PhoenixFragmentActivity.class);
        intent.putExtra("aid", "e803ad140837433b830599d522d91c34");
        intent.putExtra("url", "https://webappsstatic-stg.paytm.com/h5demooffapp/v1/index.html#/");
        intent.putExtra("deeplink", "paytmmp://mini-app?aId=e803ad140837433b830599d522d91c34");
        phoenixDebugActivity.startActivity(intent);
        return Unit.INSTANCE;
    }

    public static final Unit xINpNt2d(PhoenixDebugActivity phoenixDebugActivity, String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        if (TextUtils.isEmpty(it2)) {
            Toast.makeText(phoenixDebugActivity, "Please enter domain", 1).show();
        } else {
            net.one97.paytm.phoenix.util.SFMiYa sFMiYa = net.one97.paytm.phoenix.util.SFMiYa.eszJ2B0a;
            Context applicationContext = phoenixDebugActivity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            sFMiYa.oyaOvpOs(it2, applicationContext);
            Toast.makeText(phoenixDebugActivity, "Domain update successfully", 1).show();
            phoenixDebugActivity.finish();
        }
        return Unit.INSTANCE;
    }

    public static final Unit xnFvJEz(PhoenixDebugActivity phoenixDebugActivity) {
        phoenixDebugActivity.startActivity(new Intent(phoenixDebugActivity, (Class<?>) PhoenixEventFluxBridgeDemoActivity.class));
        return Unit.INSTANCE;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phoenix_debug);
        if (Lp.RFQ3AA8.eLbhX59K()) {
            List listVo5p9AUA = vo5p9AUA();
            String string = getResources().getString(R.string.jr_h5_mini_apps_backend_config);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            listVo5p9AUA.add(6, new IWl30kg.RFQ3AA8(string, net.one97.paytm.phoenix.util.TPlO3.BACKEND_CONFIG_STATUS, null, 4, null));
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rv_mini_app_settings);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);
        TeLT1 teLT1 = new TeLT1();
        recyclerView.setAdapter(teLT1);
        teLT1.submitList(CollectionsKt.toList(vo5p9AUA()));
    }

    public final List vo5p9AUA() {
        return (List) this.settingsList.getValue();
    }
}
