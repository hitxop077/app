package com.google.android.gms.cast.framework;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import dklu2j7.RNKsLmd;
import mo6arccs.AAnYcst;
import n6gcj6.MY3jR;
import n6gcj6.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class ReconnectionService extends Service {
    public static final AAnYcst vo5p9AUA = new AAnYcst("ReconnectionService");
    public O5Z56VT6 njNibPNp;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        O5Z56VT6 o5z56vt6 = this.njNibPNp;
        if (o5z56vt6 != null) {
            try {
                return o5z56vt6.fIz14cTt(intent);
            } catch (RemoteException e10) {
                vo5p9AUA.aXYSYCVY(e10, "Unable to call %s on %s.", "onBind", O5Z56VT6.class.getSimpleName());
            }
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        MY3jR mY3jRELbhX59K = MY3jR.eLbhX59K(this);
        O5Z56VT6 o5z56vt6EszJ2B0a = RNKsLmd.eszJ2B0a(this, mY3jRELbhX59K.aXYSYCVY().osx7Pl0E(), mY3jRELbhX59K.ivfTYNl().eszJ2B0a());
        this.njNibPNp = o5z56vt6EszJ2B0a;
        if (o5z56vt6EszJ2B0a != null) {
            try {
                o5z56vt6EszJ2B0a.ivfTYNl();
            } catch (RemoteException e10) {
                vo5p9AUA.aXYSYCVY(e10, "Unable to call %s on %s.", "onCreate", O5Z56VT6.class.getSimpleName());
            }
            super.onCreate();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        O5Z56VT6 o5z56vt6 = this.njNibPNp;
        if (o5z56vt6 != null) {
            try {
                o5z56vt6.zzh();
            } catch (RemoteException e10) {
                vo5p9AUA.aXYSYCVY(e10, "Unable to call %s on %s.", "onDestroy", O5Z56VT6.class.getSimpleName());
            }
            super.onDestroy();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        O5Z56VT6 o5z56vt6 = this.njNibPNp;
        if (o5z56vt6 != null) {
            try {
                return o5z56vt6.rD35B(intent, i10, i11);
            } catch (RemoteException e10) {
                vo5p9AUA.aXYSYCVY(e10, "Unable to call %s on %s.", "onStartCommand", O5Z56VT6.class.getSimpleName());
            }
        }
        return 2;
    }
}
