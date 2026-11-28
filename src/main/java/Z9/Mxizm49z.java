package Z9;

import android.os.CountDownTimer;
import android.widget.Button;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Mxizm49z extends CountDownTimer {
    public final /* synthetic */ CharSequence aXYSYCVY;
    public final /* synthetic */ Response eLbhX59K;
    public final /* synthetic */ Button eszJ2B0a;
    public final /* synthetic */ Ic4QO zDWsfFRp;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mxizm49z(Button button, CharSequence charSequence, Response response, Ic4QO ic4QO, long j10) {
        super(j10, 100L);
        this.eszJ2B0a = button;
        this.aXYSYCVY = charSequence;
        this.eLbhX59K = response;
        this.zDWsfFRp = ic4QO;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        if (this.eLbhX59K.getClearDataFlag()) {
            this.zDWsfFRp.ivfTYNl(1, this.eLbhX59K);
        } else {
            this.zDWsfFRp.getClass();
            Ic4QO.rJCQt16(null);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j10) {
        this.eszJ2B0a.setEnabled(false);
        this.eszJ2B0a.setText(String.format(Locale.getDefault(), "%s (%d)", this.aXYSYCVY, Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(j10) + 1)));
    }
}
