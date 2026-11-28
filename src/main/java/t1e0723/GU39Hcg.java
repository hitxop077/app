package t1e0723;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import jcwfs78.JmXmcSi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends com.google.android.gms.common.api.LNd998w implements yhxg440f.AAnYcst {
    public static final com.google.android.gms.common.api.MY3jR.W7Cnq5 q1ORKN;
    public static final com.google.android.gms.common.api.MY3jR.AbstractC0848MY3jR uTIfLNK0;
    public static final com.google.android.gms.common.api.MY3jR uYRSwDm;
    public final String qLLw0g;

    static {
        com.google.android.gms.common.api.MY3jR.W7Cnq5 w7Cnq5 = new com.google.android.gms.common.api.MY3jR.W7Cnq5();
        q1ORKN = w7Cnq5;
        XbU7b xbU7b = new XbU7b();
        uTIfLNK0 = xbU7b;
        uYRSwDm = new com.google.android.gms.common.api.MY3jR("Auth.Api.Identity.SignIn.API", xbU7b, w7Cnq5);
    }

    public GU39Hcg(Activity activity, yhxg440f.Bv3FS bv3FS) {
        super(activity, uYRSwDm, (com.google.android.gms.common.api.MY3jR.LNd998w) bv3FS, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
        this.qLLw0g = Bv3FS.eszJ2B0a();
    }

    @Override // yhxg440f.AAnYcst
    public final String rjljd6i(Intent intent) throws ApiException {
        if (intent == null) {
            throw new ApiException(Status.pz7TsV);
        }
        Status status = (Status) yp21t1.RFQ3AA8.aXYSYCVY(intent, "status", Status.CREATOR);
        if (status == null) {
            throw new ApiException(Status.i2VlO);
        }
        if (!status.zlPyDfl()) {
            throw new ApiException(status);
        }
        String stringExtra = intent.getStringExtra("phone_number_hint_result");
        if (stringExtra != null) {
            return stringExtra;
        }
        throw new ApiException(Status.pz7TsV);
    }

    public final /* synthetic */ void z3luKc(GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest, HicDZW hicDZW, a4dh7ol.HicDZW hicDZW2) {
        ((LNd998w) hicDZW.ceTXybVl()).jcL6PiUV(new W7Cnq5(this, hicDZW2), getPhoneNumberHintIntentRequest, this.qLLw0g);
    }

    @Override // yhxg440f.AAnYcst
    public final Task zPJpxWz(final GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest) {
        f5zilcb.VVpVRy.uTIfLNK0(getPhoneNumberHintIntentRequest);
        return mTWLV(JmXmcSi.eLbhX59K().zDWsfFRp(Lx1jI.oZ7qYn).aXYSYCVY(new jcwfs78.Gyx10a() { // from class: t1e0723.N1vNRFSd
            @Override // jcwfs78.Gyx10a
            public final void accept(Object obj, Object obj2) {
                this.eszJ2B0a.z3luKc(getPhoneNumberHintIntentRequest, (HicDZW) obj, (a4dh7ol.HicDZW) obj2);
            }
        }).ivfTYNl(1653).eszJ2B0a());
    }

    public GU39Hcg(Context context, yhxg440f.Bv3FS bv3FS) {
        super(context, uYRSwDm, bv3FS, com.google.android.gms.common.api.LNd998w.MY3jR.eLbhX59K);
        this.qLLw0g = Bv3FS.eszJ2B0a();
    }
}
