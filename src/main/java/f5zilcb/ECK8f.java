package f5zilcb;

import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ECK8f extends Exception {
    public final ConnectionResult zza;

    public ECK8f(ConnectionResult connectionResult) {
        VVpVRy.aXYSYCVY(connectionResult.fIz14cTt(), "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.zza = connectionResult;
    }
}
