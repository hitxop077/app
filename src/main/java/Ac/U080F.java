package Ac;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class U080F extends Toast {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            U080F.super.show();
        }
    }

    public U080F(Context context) {
        super(context);
    }

    public static Toast makeText(Context context, CharSequence charSequence, int i10) {
        Toast toastMakeText = Toast.makeText(context, charSequence, i10);
        U080F u080f = new U080F(context);
        u080f.setView(toastMakeText.getView());
        u080f.setDuration(toastMakeText.getDuration());
        return u080f;
    }

    @Override // android.widget.Toast
    public void show() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.show();
        } else {
            new Handler(Looper.getMainLooper()).post(new MY3jR());
        }
    }

    public static Toast makeText(Context context, int i10, int i11) {
        return makeText(context, context.getResources().getText(i10), i11);
    }
}
