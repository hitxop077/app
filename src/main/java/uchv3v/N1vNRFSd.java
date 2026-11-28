package uchv3v;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.zabx;
import jcwfs78.BcXKTU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd extends XbU7b {
    public static final Object ivfTYNl = new Object();
    public static final N1vNRFSd osx7Pl0E = new N1vNRFSd();
    public static final int zDWsfFRp = XbU7b.eszJ2B0a;
    public String eLbhX59K;

    public static N1vNRFSd jAM6dcNA() {
        return osx7Pl0E;
    }

    public final Dialog bsO5Vo(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(f5zilcb.XR9Xco.eLbhX59K(activity, 18));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        c1pvtY(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final void c1pvtY(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof FragmentActivity) {
                SFMiYa.fNlKEW8(dialog, onCancelListener).show(((FragmentActivity) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        AAnYcst.eszJ2B0a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    @Override // uchv3v.XbU7b
    public final String dUI84(int i10) {
        return super.dUI84(i10);
    }

    public final void eImdmIyv(Context context, int i10, String str, PendingIntent pendingIntent) {
        int i11;
        String str2;
        String.format("GMS core API Availability. ConnectionResult=%s, tag=%s", Integer.valueOf(i10), null);
        new IllegalArgumentException();
        if (i10 == 18) {
            mK94T(context);
            return;
        }
        if (pendingIntent == null) {
            return;
        }
        String strIvfTYNl = f5zilcb.XR9Xco.ivfTYNl(context, i10);
        String strZDWsfFRp = f5zilcb.XR9Xco.zDWsfFRp(context, i10);
        Resources resources = context.getResources();
        NotificationManager notificationManager = (NotificationManager) f5zilcb.VVpVRy.uTIfLNK0(context.getSystemService("notification"));
        ypmo8tp.O5Z56VT6.N1vNRFSd n1vNRFSdCeTXybVl = new ypmo8tp.O5Z56VT6.N1vNRFSd(context).mK94T(true).dUI84(true).yxejkub(strIvfTYNl).ceTXybVl(new ypmo8tp.O5Z56VT6.RFQ3AA8().oZ7qYn(strZDWsfFRp));
        if (an89d.JQAVH.eLbhX59K(context)) {
            f5zilcb.VVpVRy.rJCQt16(an89d.U080F.osx7Pl0E());
            n1vNRFSdCeTXybVl.z3luKc(context.getApplicationInfo().icon).jdF33N(2);
            if (an89d.JQAVH.zDWsfFRp(context)) {
                n1vNRFSdCeTXybVl.eszJ2B0a(tsx2poc.AAnYcst.common_full_open_on_phone, resources.getString(tsx2poc.RFQ3AA8.common_open_on_phone), pendingIntent);
            } else {
                n1vNRFSdCeTXybVl.uTIfLNK0(pendingIntent);
            }
        } else {
            n1vNRFSdCeTXybVl.z3luKc(R.drawable.stat_sys_warning).f4bPf(resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_notification_ticker)).aNB31q(System.currentTimeMillis()).uTIfLNK0(pendingIntent).uYRSwDm(strZDWsfFRp);
        }
        if (an89d.U080F.zPJpxWz()) {
            f5zilcb.VVpVRy.rJCQt16(an89d.U080F.zPJpxWz());
            synchronized (ivfTYNl) {
                str2 = this.eLbhX59K;
            }
            if (str2 == null) {
                str2 = "com.google.android.gms.availability";
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
                String string = context.getResources().getString(tsx2poc.RFQ3AA8.common_google_play_services_notification_channel_name);
                if (notificationChannel == null) {
                    notificationManager.createNotificationChannel(y2bg43qq.W7Cnq5.eszJ2B0a("com.google.android.gms.availability", string, 4));
                } else if (!string.contentEquals(notificationChannel.getName())) {
                    notificationChannel.setName(string);
                    notificationManager.createNotificationChannel(notificationChannel);
                }
            }
            n1vNRFSdCeTXybVl.rjljd6i(str2);
        }
        Notification notificationELbhX59K = n1vNRFSdCeTXybVl.eLbhX59K();
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            JQAVH.aXYSYCVY.set(false);
            i11 = 10436;
        } else {
            i11 = 39789;
        }
        notificationManager.notify(i11, notificationELbhX59K);
    }

    public final boolean eTQUrp(Activity activity, jcwfs78.JQAVH jqavh, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogN84TFkA9 = n84TFkA9(activity, i10, f5zilcb.RkdvoZ.eLbhX59K(jqavh, zDWsfFRp(activity, i10, "d"), 2), onCancelListener, null);
        if (dialogN84TFkA9 == null) {
            return false;
        }
        c1pvtY(activity, dialogN84TFkA9, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    @Override // uchv3v.XbU7b
    public PendingIntent ivfTYNl(Context context, int i10, int i11) {
        return super.ivfTYNl(context, i10, i11);
    }

    public final void mK94T(Context context) {
        new VI3TfJlk(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    public Dialog mTWLV(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        return n84TFkA9(activity, i10, f5zilcb.RkdvoZ.aXYSYCVY(activity, zDWsfFRp(activity, i10, "d"), i11), onCancelListener, null);
    }

    public final Dialog n84TFkA9(Context context, int i10, f5zilcb.RkdvoZ rkdvoZ, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i10 == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(f5zilcb.XR9Xco.eLbhX59K(context, i10));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strAXYSYCVY = f5zilcb.XR9Xco.aXYSYCVY(context, i10);
        DialogInterface.OnClickListener onClickListener2 = rkdvoZ;
        if (strAXYSYCVY != null) {
            if (rkdvoZ == null) {
                onClickListener2 = onClickListener;
            }
            builder.setPositiveButton(strAXYSYCVY, onClickListener2);
        }
        String strOsx7Pl0E = f5zilcb.XR9Xco.osx7Pl0E(context, i10);
        if (strOsx7Pl0E != null) {
            builder.setTitle(strOsx7Pl0E);
        }
        String.format("Creating dialog for Google Play services availability issue. ConnectionResult=%s", Integer.valueOf(i10));
        new IllegalArgumentException();
        return builder.create();
    }

    public final boolean nyeBEo(Context context, ConnectionResult connectionResult, int i10) {
        PendingIntent pendingIntentRJCQt16;
        if (d3ujkzn.MY3jR.eszJ2B0a(context) || (pendingIntentRJCQt16 = rJCQt16(context, connectionResult)) == null) {
            return false;
        }
        eImdmIyv(context, connectionResult.q1ORKN(), null, PendingIntent.getActivity(context, 0, GoogleApiActivity.eszJ2B0a(context, pendingIntentRJCQt16, i10, true), ir9vwy.GU39Hcg.eszJ2B0a | 134217728));
        return true;
    }

    public void oyaOvpOs(Context context, int i10) {
        eImdmIyv(context, i10, null, osx7Pl0E(context, i10, 0, "n"));
    }

    public PendingIntent rJCQt16(Context context, ConnectionResult connectionResult) {
        return connectionResult.fIz14cTt() ? connectionResult.egsKh() : ivfTYNl(context, connectionResult.q1ORKN(), 0);
    }

    @Override // uchv3v.XbU7b
    public int rjljd6i(Context context) {
        return super.rjljd6i(context);
    }

    public boolean rtsRj(Activity activity, int i10, int i11, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogMTWLV = mTWLV(activity, i10, i11, onCancelListener);
        if (dialogMTWLV == null) {
            return false;
        }
        c1pvtY(activity, dialogMTWLV, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final zabx sMxPLer(Context context, BcXKTU bcXKTU) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme(p497q7.SFMiYa.KEY_PACKAGE);
        zabx zabxVar = new zabx(bcXKTU);
        ir9vwy.W7Cnq5.rtsRj(context, zabxVar, intentFilter);
        zabxVar.eszJ2B0a(context);
        if (q1ORKN(context, "com.google.android.gms")) {
            return zabxVar;
        }
        bcXKTU.eszJ2B0a();
        zabxVar.aXYSYCVY();
        return null;
    }

    @Override // uchv3v.XbU7b
    public final boolean uTIfLNK0(int i10) {
        return super.uTIfLNK0(i10);
    }

    public Dialog yxejkub(Activity activity, int i10, int i11) {
        return mTWLV(activity, i10, i11, null);
    }

    @Override // uchv3v.XbU7b
    public Intent zDWsfFRp(Context context, int i10, String str) {
        return super.zDWsfFRp(context, i10, str);
    }

    @Override // uchv3v.XbU7b
    public int zPJpxWz(Context context, int i10) {
        return super.zPJpxWz(context, i10);
    }
}
