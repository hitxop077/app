package com.google.androidbrowserhelper.trusted;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import hirp4pk.Bv3FS;
import hirp4pk.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NotificationPermissionRequestActivity extends Activity {
    public String njNibPNp;
    public Messenger vo5p9AUA;

    public static void aXYSYCVY(Messenger messenger, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt("permissionStatus", !z10 ? 1 : 0);
        Message messageObtain = Message.obtain();
        messageObtain.setData(bundle);
        try {
            messenger.send(messageObtain);
        } catch (RemoteException e10) {
            e10.printStackTrace();
        }
    }

    public static PendingIntent eszJ2B0a(Context context, String str) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) NotificationPermissionRequestActivity.class);
        intent.putExtra("notificationChannelName", str);
        return PendingIntent.getActivity(context.getApplicationContext(), 0, intent, Build.VERSION.SDK_INT >= 31 ? 33554432 : 0);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.njNibPNp = getIntent().getStringExtra("notificationChannelName");
        Messenger messenger = (Messenger) getIntent().getParcelableExtra("messenger");
        this.vo5p9AUA = messenger;
        if (this.njNibPNp == null || messenger == null) {
            finish();
            return;
        }
        if (Build.VERSION.SDK_INT >= 33 && getApplicationContext().getApplicationInfo().targetSdkVersion < 33) {
            Lx1jI.eLbhX59K(this, this.njNibPNp);
        }
        ypmo8tp.AAnYcst.c1pvtY(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        boolean zEszJ2B0a = false;
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (strArr[i11].equals("android.permission.POST_NOTIFICATIONS")) {
                Bv3FS.eLbhX59K(this);
                if (iArr[i11] != 0) {
                    break;
                }
                zEszJ2B0a = true;
                break;
            }
        }
        if (!zEszJ2B0a) {
            zEszJ2B0a = Lx1jI.eszJ2B0a(this, this.njNibPNp);
        }
        aXYSYCVY(this.vo5p9AUA, zEszJ2B0a);
        finish();
    }
}
