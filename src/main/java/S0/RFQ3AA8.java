package S0;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.google.zxing.client.android.CaptureActivity;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 extends Handler {
    public final GU39Hcg aXYSYCVY;
    public MY3jR eLbhX59K;
    public final CaptureActivity eszJ2B0a;
    public final U0.N1vNRFSd zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        PREVIEW,
        SUCCESS,
        DONE
    }

    public RFQ3AA8(CaptureActivity captureActivity, Collection collection, Map map, String str, U0.N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = captureActivity;
        GU39Hcg gU39Hcg = new GU39Hcg(captureActivity, collection, map, str, new RkdvoZ(captureActivity.oZ7qYn()));
        this.aXYSYCVY = gU39Hcg;
        gU39Hcg.start();
        this.eLbhX59K = MY3jR.SUCCESS;
        this.zDWsfFRp = n1vNRFSd;
        n1vNRFSd.uYRSwDm();
        aXYSYCVY();
    }

    public final void aXYSYCVY() {
        if (this.eLbhX59K == MY3jR.SUCCESS) {
            this.eLbhX59K = MY3jR.PREVIEW;
            this.zDWsfFRp.zPJpxWz(this.aXYSYCVY.eszJ2B0a(), O5Z56VT6.decode);
            this.eszJ2B0a.ivfTYNl();
        }
    }

    public void eszJ2B0a() {
        this.eLbhX59K = MY3jR.DONE;
        this.zDWsfFRp.yxejkub();
        Message.obtain(this.aXYSYCVY.eszJ2B0a(), O5Z56VT6.quit).sendToTarget();
        try {
            this.aXYSYCVY.join(500L);
        } catch (InterruptedException unused) {
        }
        removeMessages(O5Z56VT6.decode_succeeded);
        removeMessages(O5Z56VT6.decode_failed);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        ActivityInfo activityInfo;
        float f10;
        int i10 = message.what;
        if (i10 == O5Z56VT6.restart_preview) {
            aXYSYCVY();
            return;
        }
        String str = null;
        Bitmap bitmapCopy = null;
        str = null;
        if (i10 == O5Z56VT6.decode_succeeded) {
            this.eLbhX59K = MY3jR.SUCCESS;
            Bundle data = message.getData();
            if (data != null) {
                byte[] byteArray = data.getByteArray("barcode_bitmap");
                bitmapCopy = byteArray != null ? BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, null).copy(Bitmap.Config.ARGB_8888, true) : null;
                f10 = data.getFloat("barcode_scaled_factor");
            } else {
                f10 = 1.0f;
            }
            this.eszJ2B0a.rjljd6i((com.google.zxing.VI3TfJlk) message.obj, bitmapCopy, f10);
            return;
        }
        if (i10 == O5Z56VT6.decode_failed) {
            this.eLbhX59K = MY3jR.PREVIEW;
            this.zDWsfFRp.zPJpxWz(this.aXYSYCVY.eszJ2B0a(), O5Z56VT6.decode);
            return;
        }
        if (i10 == O5Z56VT6.return_scan_result) {
            this.eszJ2B0a.setResult(-1, (Intent) message.obj);
            this.eszJ2B0a.finish();
            return;
        }
        if (i10 == O5Z56VT6.launch_product_query) {
            String str2 = (String) message.obj;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(524288);
            intent.setData(Uri.parse(str2));
            ResolveInfo resolveInfoResolveActivity = this.eszJ2B0a.getPackageManager().resolveActivity(intent, 65536);
            if (resolveInfoResolveActivity != null && (activityInfo = resolveInfoResolveActivity.activityInfo) != null) {
                str = activityInfo.packageName;
            }
            if ("com.android.browser".equals(str) || "com.android.chrome".equals(str)) {
                intent.setPackage(str);
                intent.addFlags(268435456);
                intent.putExtra("com.android.browser.application_id", str);
            }
            try {
                this.eszJ2B0a.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
            }
        }
    }
}
