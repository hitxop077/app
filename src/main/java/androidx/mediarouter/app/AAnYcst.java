package androidx.mediarouter.app;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends VVpVRy {
    public androidx.mediarouter.media.XbU7b gmzPK;
    public boolean njNibPNp = false;
    public Dialog vo5p9AUA;

    public AAnYcst() {
        setCancelable(true);
    }

    public void dxmdhl6(boolean z10) {
        if (this.vo5p9AUA != null) {
            throw new IllegalStateException("This must be called before creating dialog");
        }
        this.njNibPNp = z10;
    }

    public final void fNlKEW8() {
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

    public androidx.mediarouter.media.XbU7b k1LND7E1() {
        fNlKEW8();
        return this.gmzPK;
    }

    public W7Cnq5 lF33E(Context context) {
        return new W7Cnq5(context);
    }

    public MY3jR mEx3H(Context context, Bundle bundle) {
        return new MY3jR(context);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Dialog dialog = this.vo5p9AUA;
        if (dialog == null) {
            return;
        }
        if (this.njNibPNp) {
            ((W7Cnq5) dialog).rjljd6i();
        } else {
            ((MY3jR) dialog).rjljd6i();
        }
    }

    @Override // androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.njNibPNp) {
            W7Cnq5 w7Cnq5LF33E = lF33E(getContext());
            this.vo5p9AUA = w7Cnq5LF33E;
            w7Cnq5LF33E.oZ7qYn(k1LND7E1());
        } else {
            MY3jR mY3jRMEx3H = mEx3H(getContext(), bundle);
            this.vo5p9AUA = mY3jRMEx3H;
            mY3jRMEx3H.oZ7qYn(k1LND7E1());
        }
        return this.vo5p9AUA;
    }

    public void wPmIc(androidx.mediarouter.media.XbU7b xbU7b) {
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
        if (dialog != null) {
            if (this.njNibPNp) {
                ((W7Cnq5) dialog).oZ7qYn(xbU7b);
            } else {
                ((MY3jR) dialog).oZ7qYn(xbU7b);
            }
        }
    }
}
