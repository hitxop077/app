package u0o4ehiy;

import android.os.Looper;
import com.google.android.gms.cast.framework.media.widget.ExpandedControllerActivity;
import dklu2j7.ItX6BnZf;
import java.util.TimerTask;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Lx1jI extends TimerTask {
    public final /* synthetic */ uted8rvi.RFQ3AA8 njNibPNp;
    public final /* synthetic */ ExpandedControllerActivity vo5p9AUA;

    public Lx1jI(ExpandedControllerActivity expandedControllerActivity, uted8rvi.RFQ3AA8 rfq3aa8) {
        this.vo5p9AUA = expandedControllerActivity;
        this.njNibPNp = rfq3aa8;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        new ItX6BnZf(Looper.getMainLooper()).post(new JQAVH(this));
    }
}
