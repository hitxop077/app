package net.one97.paytm;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J-\u0010\u0014\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lnet/one97/paytm/AJRUpdateMessage;", "Lnet/one97/paytm/CJRActionBarBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "", "onPrepareOptionsMenu", "(Landroid/view/Menu;)Z", "tsE7SX", "sKXAQ1t", "", "message", "showButton", "title", "gYrer6", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/widget/TextView;", "pLwVUFgf", "Landroid/widget/TextView;", "mUpdateMessageText", "Landroid/widget/Button;", "x7Pg0Y", "Landroid/widget/Button;", "mUpdateBtn", "lMYBjm1Z", "Ljava/lang/String;", "mUrlType", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRUpdateMessage extends CJRActionBarBaseActivity {

    /* JADX INFO: renamed from: lMYBjm1Z, reason: from kotlin metadata */
    public String mUrlType;

    /* JADX INFO: renamed from: pLwVUFgf, reason: from kotlin metadata */
    public TextView mUpdateMessageText;

    /* JADX INFO: renamed from: x7Pg0Y, reason: from kotlin metadata */
    public Button mUpdateBtn;

    public static final void nQhc4EwB(AJRUpdateMessage aJRUpdateMessage, View view) {
        String packageName = aJRUpdateMessage.getPackageName();
        try {
            aJRUpdateMessage.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
        } catch (ActivityNotFoundException unused) {
            aJRUpdateMessage.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + packageName)));
        }
    }

    public final void gYrer6(String message, String showButton, String title) {
        TextView textView = this.mUpdateMessageText;
        Button button = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUpdateMessageText");
            textView = null;
        }
        textView.setText(message);
        setTitle(title);
        if (showButton == null || !StringsKt.equals(showButton, "true", true)) {
            Button button2 = this.mUpdateBtn;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUpdateBtn");
            } else {
                button = button2;
            }
            button.setVisibility(8);
            return;
        }
        Button button3 = this.mUpdateBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUpdateBtn");
        } else {
            button = button3;
        }
        button.setVisibility(0);
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Uc.AAnYcst.dUI84(this, CJRJarvisApplication.INSTANCE.osx7Pl0E());
        super.onCreate(savedInstanceState);
        View viewFindViewById = findViewById(R.id.content_frame);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById;
        this.dNE3s = frameLayout;
        Button button = null;
        frameLayout.addView(getLayoutInflater().inflate(R.layout.update_message_activity, (ViewGroup) null));
        sRtu3PUY();
        setTitle(getString(R.string.app_upgrade_required));
        utI2b6(false);
        qfNLGfG(true);
        DrawerLayout drawerLayout = this.sRtu3PUY;
        if (drawerLayout != null) {
            drawerLayout.setDrawerLockMode(1);
        }
        View viewFindViewById2 = findViewById(R.id.update_message);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.mUpdateMessageText = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.update_app_btn);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.Button");
        Button button2 = (Button) viewFindViewById3;
        this.mUpdateBtn = button2;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUpdateBtn");
            button2 = null;
        }
        p497q7.Lx1jI.ahGz5t(this, button2, 0);
        this.mUrlType = getIntent().getStringExtra("url_type");
        Button button3 = this.mUpdateBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUpdateBtn");
        } else {
            button = button3;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.O0DWnU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJRUpdateMessage.nQhc4EwB(this.njNibPNp, view);
            }
        });
        sKXAQ1t();
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity, android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        setSearchButtonVisibility(false);
        setEditViewVisibility(false);
        setNotificationViewVisibility(false);
        return super.onPrepareOptionsMenu(menu);
    }

    public final void sKXAQ1t() {
        try {
            Map mapHOufK = GTMLoader.pGHyP().hOufK();
            if (mapHOufK != null) {
                if (mapHOufK.containsKey(this.mUrlType)) {
                    Map map = (Map) mapHOufK.get(this.mUrlType);
                    if (map != null) {
                        gYrer6((String) map.get("message"), (String) map.get("show_update"), (String) map.get("title"));
                        return;
                    }
                    return;
                }
                Map map2 = (Map) mapHOufK.get("default");
                if (map2 != null) {
                    gYrer6((String) map2.get("message"), (String) map2.get("show_update"), (String) map2.get("title"));
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // net.one97.paytm.CJRActionBarBaseActivity
    public void tsE7SX() {
    }
}
