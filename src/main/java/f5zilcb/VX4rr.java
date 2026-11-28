package f5zilcb;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VX4rr extends com.google.android.gms.internal.common.VI3TfJlk {
    public final /* synthetic */ RFQ3AA8 aXYSYCVY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VX4rr(RFQ3AA8 rfq3aa8, Looper looper) {
        super(looper);
        Objects.requireNonNull(rfq3aa8);
        this.aXYSYCVY = rfq3aa8;
    }

    public static final boolean aXYSYCVY(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    public static final void eszJ2B0a(Message message) {
        ZnYtB8l znYtB8l = (ZnYtB8l) message.obj;
        if (znYtB8l != null) {
            znYtB8l.eLbhX59K();
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        RFQ3AA8 rfq3aa8 = this.aXYSYCVY;
        if (rfq3aa8.hPPIn.get() != message.arg1) {
            if (aXYSYCVY(message)) {
                eszJ2B0a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !rfq3aa8.eImdmIyv()) || message.what == 5)) && !rfq3aa8.ivfTYNl()) {
            eszJ2B0a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            rfq3aa8.qCP0O(new ConnectionResult(message.arg2));
            if (rfq3aa8.pXVfQS() && !rfq3aa8.e13FQ6()) {
                rfq3aa8.oqgjooY(3, null);
                return;
            }
            ConnectionResult connectionResultCn2fu = rfq3aa8.cn2fu() != null ? rfq3aa8.cn2fu() : new ConnectionResult(8);
            rfq3aa8.sRtu3PUY.eszJ2B0a(connectionResultCn2fu);
            rfq3aa8.sVizei(connectionResultCn2fu);
            return;
        }
        if (i11 == 5) {
            ConnectionResult connectionResultCn2fu2 = rfq3aa8.cn2fu() != null ? rfq3aa8.cn2fu() : new ConnectionResult(8);
            rfq3aa8.sRtu3PUY.eszJ2B0a(connectionResultCn2fu2);
            rfq3aa8.sVizei(connectionResultCn2fu2);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            rfq3aa8.sRtu3PUY.eszJ2B0a(connectionResult);
            rfq3aa8.sVizei(connectionResult);
            return;
        }
        if (i11 == 6) {
            rfq3aa8.oqgjooY(5, null);
            if (rfq3aa8.gbFHS2() != null) {
                rfq3aa8.gbFHS2().onConnectionSuspended(message.arg2);
            }
            rfq3aa8.m7KrVcu(message.arg2);
            rfq3aa8.htsFy(5, 1, null);
            return;
        }
        if (i11 == 2 && !rfq3aa8.eszJ2B0a()) {
            eszJ2B0a(message);
        } else if (aXYSYCVY(message)) {
            ((ZnYtB8l) message.obj).aXYSYCVY();
        } else {
            new StringBuilder(String.valueOf(message.what).length() + 34);
            new Exception();
        }
    }
}
