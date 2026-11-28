package plbwg9;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import pswdyn.Jg4Z0Io9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F implements Handler.Callback {
    public static final AAnYcst fdmP9GD = new MY3jR();
    public final androidx.collection.MY3jR gmzPK = new androidx.collection.MY3jR();
    public volatile com.bumptech.glide.VVpVRy njNibPNp;
    public final AAnYcst vo5p9AUA;
    public final VVpVRy xINpNt2d;
    public final HicDZW zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface AAnYcst {
        com.bumptech.glide.VVpVRy eszJ2B0a(com.bumptech.glide.RFQ3AA8 rfq3aa8, JQAVH jqavh, VI3TfJlk vI3TfJlk, Context context);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements AAnYcst {
        @Override // plbwg9.U080F.AAnYcst
        public com.bumptech.glide.VVpVRy eszJ2B0a(com.bumptech.glide.RFQ3AA8 rfq3aa8, JQAVH jqavh, VI3TfJlk vI3TfJlk, Context context) {
            return new com.bumptech.glide.VVpVRy(rfq3aa8, jqavh, vI3TfJlk, context);
        }
    }

    public U080F(AAnYcst aAnYcst) {
        aAnYcst = aAnYcst == null ? fdmP9GD : aAnYcst;
        this.vo5p9AUA = aAnYcst;
        this.xINpNt2d = new VVpVRy(aAnYcst);
        this.zYD7SXW6 = aXYSYCVY();
    }

    public static HicDZW aXYSYCVY() {
        return (Jg4Z0Io9.osx7Pl0E && Jg4Z0Io9.ivfTYNl) ? new GU39Hcg() : new XbU7b();
    }

    public static boolean dUI84(Context context) {
        Activity activityELbhX59K = eLbhX59K(context);
        return activityELbhX59K == null || !activityELbhX59K.isFinishing();
    }

    public static Activity eLbhX59K(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return eLbhX59K(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void eszJ2B0a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    public com.bumptech.glide.VVpVRy ivfTYNl(FragmentActivity fragmentActivity) {
        if (wjvz9nzo.Bv3FS.rtsRj()) {
            return zDWsfFRp(fragmentActivity.getApplicationContext());
        }
        eszJ2B0a(fragmentActivity);
        this.zYD7SXW6.eszJ2B0a(fragmentActivity);
        boolean zDUI84 = dUI84(fragmentActivity);
        return this.xINpNt2d.aXYSYCVY(fragmentActivity, com.bumptech.glide.RFQ3AA8.eLbhX59K(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zDUI84);
    }

    public final com.bumptech.glide.VVpVRy osx7Pl0E(Context context) {
        if (this.njNibPNp == null) {
            synchronized (this) {
                try {
                    if (this.njNibPNp == null) {
                        this.njNibPNp = this.vo5p9AUA.eszJ2B0a(com.bumptech.glide.RFQ3AA8.eLbhX59K(context.getApplicationContext()), new plbwg9.MY3jR(), new W7Cnq5(), context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.njNibPNp;
    }

    public com.bumptech.glide.VVpVRy zDWsfFRp(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (wjvz9nzo.Bv3FS.oyaOvpOs() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return ivfTYNl((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return zDWsfFRp(contextWrapper.getBaseContext());
                }
            }
        }
        return osx7Pl0E(context);
    }
}
