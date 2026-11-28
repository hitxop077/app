package one97.paytm;

import Lp.RFQ3AA8;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.NUIvmoc;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import com.paytm.eventflux.sdk.HicDZW;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.R;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.eventflux.EventType;
import one97.paytm.PhoenixEventFluxBridgeDemoActivity;
import org.json.JSONException;
import org.json.JSONObject;
import p150er.MY3jR;
import p150er.XbU7b;
import xg1i86h.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0013\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\"\u0010\u0015\u001a\u00020\t8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0014\u0010\u000f¨\u0006\u0016"}, d2 = {"Lone97/paytm/PhoenixEventFluxBridgeDemoActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/widget/Button;", "njNibPNp", "Landroid/widget/Button;", "gmzPK", "()Landroid/widget/Button;", "qLTwSRg", "(Landroid/widget/Button;)V", "subscribeButton", "vo5p9AUA", "ytgMq", "publishButton", "sRtu3PUY", "openDemoButton", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PhoenixEventFluxBridgeDemoActivity extends PaytmActivity {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Button openDemoButton;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Button subscribeButton;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Button publishButton;

    public static final void fdmP9GD(PhoenixEventFluxBridgeDemoActivity phoenixEventFluxBridgeDemoActivity, View view) {
        Object objM429constructorimpl;
        ArrayList arrayList = new ArrayList();
        try {
            Result.Companion companion = Result.INSTANCE;
            HicDZW hicDZWFromValue = EventType.INSTANCE.fromValue(2000);
            objM429constructorimpl = Result.m429constructorimpl(hicDZWFromValue != null ? Boolean.valueOf(arrayList.add(hicDZWFromValue)) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        XbU7b xbU7b = XbU7b.njNibPNp;
        xbU7b.ivfTYNl("Phoenix_Demo_Native_Subscriber");
        xbU7b.osx7Pl0E(arrayList, phoenixEventFluxBridgeDemoActivity);
    }

    public static final void i2VlO(PhoenixEventFluxBridgeDemoActivity phoenixEventFluxBridgeDemoActivity, View view) throws JSONException {
        Object objM429constructorimpl;
        MY3jR mY3jR = MY3jR.njNibPNp;
        mY3jR.aXYSYCVY("Phoenix_Demo_Native_publisher");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", "test");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("brKey", 2000);
        jSONObject2.put("brData", jSONObject);
        try {
            Result.Companion companion = Result.INSTANCE;
            HicDZW hicDZWFromValue = EventType.INSTANCE.fromValue(2000);
            String string = jSONObject2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            mY3jR.eszJ2B0a(hicDZWFromValue, string);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HTDmd xINpNt2d(View v10, HTDmd insets) {
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        N1vNRFSd n1vNRFSdOsx7Pl0E = insets.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        v10.setPadding(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E.zDWsfFRp);
        return insets;
    }

    public static final void xnFvJEz(PhoenixEventFluxBridgeDemoActivity phoenixEventFluxBridgeDemoActivity, View view) {
        String str = RFQ3AA8.eLbhX59K() ? "://mini-app?aId=843b4e700d4b44e4942ba30641214ca2" : "://mini-app?aId=e803ad140837433b830599d522d91c34";
        Gyx10a.MY3jR.qLLw0g(Gyx10a.eszJ2B0a, phoenixEventFluxBridgeDemoActivity, "paytmmp" + str, null, null, 8, null);
    }

    public final Button gmzPK() {
        Button button = this.subscribeButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("subscribeButton");
        return null;
    }

    public final Button njNibPNp() {
        Button button = this.openDemoButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("openDemoButton");
        return null;
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NUIvmoc.eLbhX59K(this, null, null, 3, null);
        setContentView(R.layout.activity_phoenix_event_flux_bridge_demo);
        B7egvu.oG3PNj(findViewById(R.id.main), new RNKsLmd() { // from class: er.W7Cnq5
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return PhoenixEventFluxBridgeDemoActivity.xINpNt2d(view, hTDmd);
            }
        });
        qLTwSRg((Button) findViewById(R.id.subscribe));
        ytgMq((Button) findViewById(R.id.publish));
        sRtu3PUY((Button) findViewById(R.id.open_phoenix));
        gmzPK().setOnClickListener(new View.OnClickListener() { // from class: er.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoenixEventFluxBridgeDemoActivity.fdmP9GD(this.njNibPNp, view);
            }
        });
        vo5p9AUA().setOnClickListener(new View.OnClickListener() { // from class: er.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws JSONException {
                PhoenixEventFluxBridgeDemoActivity.i2VlO(this.njNibPNp, view);
            }
        });
        njNibPNp().setOnClickListener(new View.OnClickListener() { // from class: er.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhoenixEventFluxBridgeDemoActivity.xnFvJEz(this.njNibPNp, view);
            }
        });
    }

    public final void qLTwSRg(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.subscribeButton = button;
    }

    public final void sRtu3PUY(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.openDemoButton = button;
    }

    public final Button vo5p9AUA() {
        Button button = this.publishButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("publishButton");
        return null;
    }

    public final void ytgMq(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.publishButton = button;
    }
}
