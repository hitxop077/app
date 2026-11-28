package p450ol;

import android.os.Bundle;
import com.paytm.notification.models.PushMessage;
import net.one97.paytm.notification.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class MY3jR implements AAnYcst {
    public PushMessage eszJ2B0a;

    public MY3jR(PushMessage pushMessage) {
        this.eszJ2B0a = pushMessage;
    }

    @Override // net.one97.paytm.notification.AAnYcst
    public Bundle aXYSYCVY() {
        PushMessage pushMessage = this.eszJ2B0a;
        return (pushMessage == null || pushMessage.getBundle() == null) ? new Bundle() : this.eszJ2B0a.getBundle();
    }

    @Override // net.one97.paytm.notification.AAnYcst
    public String eszJ2B0a() {
        PushMessage pushMessage = this.eszJ2B0a;
        return (pushMessage == null || pushMessage.getNotification() == null || this.eszJ2B0a.getNotification().getContent() == null || this.eszJ2B0a.getNotification().getContent().getBody() == null) ? "" : this.eszJ2B0a.getNotification().getContent().getBody();
    }
}
