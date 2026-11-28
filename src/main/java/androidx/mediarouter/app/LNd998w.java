package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class LNd998w extends VVpVRy {
    public androidx.mediarouter.media.XbU7b gmzPK;
    public boolean njNibPNp = false;
    public Dialog vo5p9AUA;

    public LNd998w() {
        setCancelable(true);
    }

    private void fNlKEW8() {
        if (this.gmzPK == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.gmzPK = androidx.mediarouter.media.XbU7b.zDWsfFRp(arguments.getBundle("selector"));
            }
            if (this.gmzPK == null) {
                this.gmzPK = androidx.mediarouter.media.XbU7b.eLbhX59K;
            }
        }
    }

    public RFQ3AA8 k1LND7E1(Context context, Bundle bundle) {
        return new RFQ3AA8(context);
    }

    public void lF33E(androidx.mediarouter.media.XbU7b xbU7b) {
        if (xbU7b == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        fNlKEW8();
        if (this.gmzPK.equals(xbU7b)) {
            return;
        }
        this.gmzPK = xbU7b;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBundle("selector", xbU7b.eszJ2B0a());
        setArguments(arguments);
        Dialog dialog = this.vo5p9AUA;
        if (dialog == null || !this.njNibPNp) {
            return;
        }
        ((GU39Hcg) dialog).uYRSwDm(xbU7b);
    }

    public GU39Hcg mEx3H(Context context) {
        return new GU39Hcg(context);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Dialog dialog = this.vo5p9AUA;
        if (dialog != null) {
            if (this.njNibPNp) {
                ((GU39Hcg) dialog).mTWLV();
            } else {
                ((RFQ3AA8) dialog).egsKh();
            }
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.njNibPNp) {
            GU39Hcg gU39HcgMEx3H = mEx3H(getContext());
            this.vo5p9AUA = gU39HcgMEx3H;
            gU39HcgMEx3H.uYRSwDm(this.gmzPK);
        } else {
            this.vo5p9AUA = k1LND7E1(getContext(), bundle);
        }
        return this.vo5p9AUA;
    }

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Dialog dialog = this.vo5p9AUA;
        if (dialog == null || this.njNibPNp) {
            return;
        }
        ((RFQ3AA8) dialog).q1ORKN(false);
    }

    public void wPmIc(boolean z10) {
        if (this.vo5p9AUA != null) {
            throw new IllegalStateException("This must be called before creating dialog");
        }
        this.njNibPNp = z10;
    }
}
