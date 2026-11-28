package net.one97.paytm;

import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.app.ActionBar;
import com.google.android.material.switchmaterial.SwitchMaterial;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010&\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lnet/one97/paytm/AJRScreenRecordingActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "", "init", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "onPause", "vo5p9AUA", "", "millis", "gmzPK", "(J)V", "ytgMq", "nhkrxQ", "", "sRtu3PUY", "()Z", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "njNibPNp", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "getSecurityToggleButton", "()Lcom/google/android/material/switchmaterial/SwitchMaterial;", "setSecurityToggleButton", "(Lcom/google/android/material/switchmaterial/SwitchMaterial;)V", "securityToggleButton", "LC6/AAnYcst;", "Lkotlin/Lazy;", "fdmP9GD", "()LC6/AAnYcst;", "sharedPreferences", "Lnet/one97/paytm/O4dWSEah;", "xINpNt2d", "()Lnet/one97/paytm/O4dWSEah;", "bottomSheet", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRScreenRecordingActivity extends PaytmActivity {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public SwitchMaterial securityToggleButton;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy sharedPreferences = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.QChIE25g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AJRScreenRecordingActivity.qLTwSRg(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy bottomSheet = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AJRScreenRecordingActivity.njNibPNp();
        }
    });

    public static final void i2VlO(AJRScreenRecordingActivity aJRScreenRecordingActivity, CompoundButton compoundButton, boolean z10) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        net.one97.paytm.gtm.LNd998w.tV9jQB5(aJRScreenRecordingActivity, "allow_screen_recording", "toggle_clicked", String.valueOf(z10), "", "", "");
        if (z10) {
            aJRScreenRecordingActivity.nhkrxQ();
        } else {
            aJRScreenRecordingActivity.vo5p9AUA();
        }
    }

    private final void init() {
        SwitchMaterial switchMaterial = this.securityToggleButton;
        if (switchMaterial != null) {
            switchMaterial.setChecked(!sRtu3PUY());
        }
        SwitchMaterial switchMaterial2 = this.securityToggleButton;
        if (switchMaterial2 != null && switchMaterial2.isChecked()) {
            ytgMq();
        }
        SwitchMaterial switchMaterial3 = this.securityToggleButton;
        if (switchMaterial3 != null) {
            switchMaterial3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: net.one97.paytm.I1KGSb0S
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    AJRScreenRecordingActivity.i2VlO(this.njNibPNp, compoundButton, z10);
                }
            });
        }
        ((ImageView) findViewById(R.id.back_image)).setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.UjGBKKw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AJRScreenRecordingActivity.xnFvJEz(this.njNibPNp, view);
            }
        });
    }

    public static final O4dWSEah njNibPNp() {
        return new O4dWSEah();
    }

    public static final C6.AAnYcst qLTwSRg(AJRScreenRecordingActivity aJRScreenRecordingActivity) {
        net.one97.paytm.utils.CPitRVD.MY3jR mY3jR = net.one97.paytm.utils.CPitRVD.eszJ2B0a;
        Context applicationContext = aJRScreenRecordingActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.aXYSYCVY(applicationContext);
    }

    public static final void xnFvJEz(AJRScreenRecordingActivity aJRScreenRecordingActivity, View view) {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(aJRScreenRecordingActivity, "allow_screen_recording", "back_clicked", "", "", "", "");
        aJRScreenRecordingActivity.onBackPressed();
    }

    public final C6.AAnYcst fdmP9GD() {
        return (C6.AAnYcst) this.sharedPreferences.getValue();
    }

    public final void gmzPK(long millis) {
        new MY3jR(millis, this).start();
    }

    public final void nhkrxQ() {
        xINpNt2d().show(getSupportFragmentManager().rtsRj(), O4dWSEah.class.getName());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        net.one97.paytm.gtm.LNd998w.tV9jQB5(this, "allow_screen_recording", "back_clicked", "", "", "", "");
        super.onBackPressed();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_settings_screen_recorder);
        this.securityToggleButton = (SwitchMaterial) findViewById(R.id.security_toggle_button);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.uTIfLNK0();
        }
        init();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        if (xINpNt2d().isVisible()) {
            SwitchMaterial switchMaterial = this.securityToggleButton;
            if (switchMaterial != null) {
                switchMaterial.setChecked(false);
            }
            xINpNt2d().dismiss();
        }
        super.onPause();
    }

    public final boolean sRtu3PUY() {
        return fdmP9GD().qLLw0g(p497q7.SFMiYa.SCREEN_DISABLE_RECORDING, true, true);
    }

    public final void vo5p9AUA() {
        C6.AAnYcst aAnYcstFdmP9GD = fdmP9GD();
        aAnYcstFdmP9GD.eImdmIyv(p497q7.SFMiYa.SCREEN_DISABLE_RECORDING, true, true);
        aAnYcstFdmP9GD.nyeBEo(p497q7.SFMiYa.SCREEN_ENABLE_TIME, -1L, true);
        SwitchMaterial switchMaterial = this.securityToggleButton;
        if (switchMaterial != null) {
            switchMaterial.setChecked(false);
        }
        xINpNt2d().dxmdhl6(false);
    }

    public final O4dWSEah xINpNt2d() {
        return (O4dWSEah) this.bottomSheet.getValue();
    }

    public final void ytgMq() {
        long jRtsRj = fdmP9GD().rtsRj(p497q7.SFMiYa.SCREEN_ENABLE_TIME, -1L, true);
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        long j10 = ((long) 1800000) + jRtsRj;
        if (jRtsRj != -1 && timeInMillis >= j10) {
            vo5p9AUA();
        } else {
            if (jRtsRj == -1 || timeInMillis > j10) {
                return;
            }
            gmzPK(j10 - timeInMillis);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends CountDownTimer {
        public final /* synthetic */ AJRScreenRecordingActivity eszJ2B0a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(long j10, AJRScreenRecordingActivity aJRScreenRecordingActivity) {
            super(j10, 1000L);
            this.eszJ2B0a = aJRScreenRecordingActivity;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.eszJ2B0a.vo5p9AUA();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
        }
    }
}
