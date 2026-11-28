package net.one97.paytm.widget.oswidget;

import Uc.AAnYcst;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.utils.ROakya;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import p229he.GU39Hcg;
import p229he.LNd998w;
import p229he.W7Cnq5;
import p740yc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0016\u0010\u0003J+\u0010\u0019\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lnet/one97/paytm/widget/oswidget/HomeOSWidgetActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "z4RQA", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "", "widgetType", "", "widgetState", "category", "source", "kbvYIwF", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "onDestroy", "deeplink", "dialogState", "nimiGA", "(Ljava/lang/String;Ljava/lang/String;I)V", "Lnet/one97/paytm/widget/oswidget/MY3jR;", "njNibPNp", "Lnet/one97/paytm/widget/oswidget/MY3jR;", "bottomSheet", "vo5p9AUA", "MY3jR", "home_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeOSWidgetActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public MY3jR bottomSheet;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int gmzPK = 8;

    /* JADX INFO: renamed from: net.one97.paytm.widget.oswidget.HomeOSWidgetActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY(HomeOSWidgetActivity homeOSWidgetActivity) {
            if (homeOSWidgetActivity == null) {
                return null;
            }
            Companion companion = HomeOSWidgetActivity.INSTANCE;
            String stringExtra = homeOSWidgetActivity.getIntent().getStringExtra("deeplink");
            if (stringExtra == null) {
                stringExtra = "";
            }
            return companion.eszJ2B0a(stringExtra);
        }

        public final String eszJ2B0a(String deeplink) {
            Intrinsics.checkNotNullParameter(deeplink, "deeplink");
            try {
                Result.Companion companion = Result.INSTANCE;
                String queryParameter = Uri.parse(deeplink).getQueryParameter("source");
                return queryParameter == null ? "" : queryParameter;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
                if (Result.m435isFailureimpl(objM429constructorimpl)) {
                    objM429constructorimpl = null;
                }
                Object obj = (Void) objM429constructorimpl;
                return obj != null ? (String) obj : "";
            }
        }

        public Companion() {
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        super.attachBaseContext(SFArtifact.getInstance().getCommunicationListener().getBaseContext(newBase));
    }

    public final void kbvYIwF(String widgetType, int widgetState, String category, String source) {
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map = new HashMap();
        map.put("event_action", "add_widget");
        map.put("event_label", widgetType);
        map.put("vertical_name", CJRCommonNetworkCall.VerticalId.HOME);
        map.put("screenName", "Widget_Setup_" + widgetState);
        map.put("event_category", category);
        map.put("is_dark", Boolean.valueOf(RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(this)));
        if (!StringUtils.isEmpty(source)) {
            map.put("event_label2", source);
        }
        RFQ3AA8.aXYSYCVY().sendCustomEventWithMap("custom_event", map, this);
    }

    public final void nimiGA(String deeplink, String widgetType, int dialogState) {
        MY3jR mY3jR = new MY3jR();
        Bundle bundle = new Bundle();
        bundle.putString("net.one97.paytm.widget.EXTRA_WIDGET_TYPE", widgetType);
        bundle.putInt("net.one97.paytm.widget.DIALOG_STATE", dialogState);
        if (widgetType == null) {
            bundle.putString("deeplink", deeplink);
            bundle.putInt("net.one97.paytm.widget.DIALOG_STATE", 1);
        }
        mY3jR.setArguments(bundle);
        this.bottomSheet = mY3jR;
        mY3jR.show(getSupportFragmentManager(), "HomeCustomBottomSheet");
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        try {
            AAnYcst.qLLw0g(this, RFQ3AA8.aXYSYCVY().isDarkThemeEnabled(this));
            super.onCreate(savedInstanceState);
            setContentView(GU39Hcg.activity_home_oswidget);
            getWindow().setBackgroundDrawableResource(R.color.transparent);
            ((FrameLayout) findViewById(W7Cnq5.root_view)).setBackgroundColor(ROakya.OVERLAY_STRONG.resolveColor(this, LNd998w.transparent, null));
            String stringExtra = getIntent().getStringExtra("deeplink");
            Intent intent = getIntent();
            String stringExtra2 = intent != null ? intent.getStringExtra("net.one97.paytm.widget.EXTRA_WIDGET_TYPE") : null;
            int intExtra = getIntent().getIntExtra("net.one97.paytm.widget.DIALOG_STATE", 1);
            if (intExtra != 3) {
                nimiGA(stringExtra, stringExtra2, intExtra);
                return;
            }
            Toast.makeText(this, "Widget added to HomeScreen successfully", 0).show();
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            Companion companion = INSTANCE;
            if (stringExtra == null) {
                stringExtra = "";
            }
            kbvYIwF(stringExtra2, 1, "Skip_2_Done_CTA", companion.eszJ2B0a(stringExtra));
            finish();
        } catch (Exception e10) {
            ExceptionsKt.stackTraceToString(e10);
            finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            super.onDestroy();
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void z4RQA() {
        this.bottomSheet = null;
    }
}
