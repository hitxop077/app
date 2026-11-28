package org.npci.upi.security.pinactivitycomponent;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import androidx.appcompat.app.AppCompatActivity;
import org.npci.upi.security.pinactivitycomponent.UserAuthInfoActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class UserAuthInfoActivity extends AppCompatActivity {
    public static /* synthetic */ WindowInsets OooO00o(View view, WindowInsets windowInsets) {
        view.setPadding(0, windowInsets.getSystemWindowInsetTop(), 0, windowInsets.getSystemWindowInsetBottom());
        return windowInsets.consumeSystemWindowInsets();
    }

    public final /* synthetic */ void OooO0O0(View view) {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        OooOO0 oooOO0OooO00o = OooOO0.OooO00o(getLayoutInflater());
        setContentView(oooOO0OooO00o.getRoot());
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
        }
        oooOO0OooO00o.getRoot().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: hu.Gyx10a
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return UserAuthInfoActivity.OooO00o(view, windowInsets);
            }
        });
        getWindow().getDecorView().setSystemUiVisibility(8192);
        oooOO0OooO00o.OooOO0.setOnClickListener(new View.OnClickListener() { // from class: hu.NUIvmoc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.OooO00o(view);
            }
        });
        oooOO0OooO00o.OooO0Oo.setOnClickListener(new View.OnClickListener() { // from class: hu.O5Z56VT6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.OooO0O0(view);
            }
        });
    }

    public final /* synthetic */ void OooO00o(View view) {
        startActivity(new Intent("android.settings.SETTINGS"));
    }
}
