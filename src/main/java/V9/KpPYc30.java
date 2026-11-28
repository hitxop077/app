package V9;

import Z9.Ic4QO;
import android.os.CountDownTimer;
import android.widget.Button;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.main.N5ObrQe;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class KpPYc30 extends CountDownTimer {
    public final /* synthetic */ Response aXYSYCVY;
    public final /* synthetic */ CharSequence eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KpPYc30(CharSequence charSequence, Response response, CuakH3s9 cuakH3s9, long j10) {
        super(j10, 100L);
        this.eszJ2B0a = charSequence;
        this.aXYSYCVY = response;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        if (!this.aXYSYCVY.getClearDataFlag()) {
            CuakH3s9.cNOKsX();
            return;
        }
        Ic4QO ic4QO = N5ObrQe.b21f;
        Intrinsics.checkNotNull(ic4QO);
        ic4QO.ivfTYNl(2, this.aXYSYCVY);
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        Button button = CuakH3s9.yiLiUsMh;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c_blk_btn");
            button = null;
        }
        button.setEnabled(false);
        Button button3 = CuakH3s9.yiLiUsMh;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("c_blk_btn");
        } else {
            button2 = button3;
        }
        button2.setText(String.format(Locale.getDefault(), "%s (%d)", this.eszJ2B0a, Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j10) + 1)));
    }
}
