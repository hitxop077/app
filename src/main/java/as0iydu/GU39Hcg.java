package as0iydu;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg extends RFQ3AA8 {
    public static final Handler vo5p9AUA = new Handler(Looper.getMainLooper(), new MY3jR());
    public final VVpVRy njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((GU39Hcg) message.obj).eszJ2B0a();
            return true;
        }
    }

    public GU39Hcg(VVpVRy vVpVRy, int i10, int i11) {
        super(i10, i11);
        this.njNibPNp = vVpVRy;
    }

    public static GU39Hcg aXYSYCVY(VVpVRy vVpVRy, int i10, int i11) {
        return new GU39Hcg(vVpVRy, i10, i11);
    }

    public void eszJ2B0a() {
        this.njNibPNp.osx7Pl0E(this);
    }

    @Override // as0iydu.JQAVH
    public void onResourceReady(Object obj, tef9i2.XbU7b xbU7b) {
        m4vzy.LNd998w request = getRequest();
        if (request == null || !request.oZ7qYn()) {
            return;
        }
        vo5p9AUA.obtainMessage(1, this).sendToTarget();
    }

    @Override // as0iydu.JQAVH
    public void onLoadCleared(Drawable drawable) {
    }
}
