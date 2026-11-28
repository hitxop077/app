package p119dr;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;
import p090cr.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VVpVRy extends RFQ3AA8 {
    public final Socket rJCQt16;

    public VVpVRy(Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.rJCQt16 = socket;
    }

    @Override // p090cr.RFQ3AA8
    public void eTQUrp() {
        try {
            this.rJCQt16.close();
        } catch (AssertionError e10) {
            if (!AXWzg4r.aXYSYCVY(e10)) {
                throw e10;
            }
            AXWzg4r.eszJ2B0a.log(Level.WARNING, "Failed to close timed out socket " + this.rJCQt16, (Throwable) e10);
        } catch (Exception e11) {
            AXWzg4r.eszJ2B0a.log(Level.WARNING, "Failed to close timed out socket " + this.rJCQt16, (Throwable) e11);
        }
    }

    @Override // p090cr.RFQ3AA8
    public IOException sMxPLer(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
