package D1;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w extends ContentObserver {
    public final AudioManager aXYSYCVY;
    public final MY3jR eLbhX59K;
    public final Context eszJ2B0a;
    public float ivfTYNl;
    public final RFQ3AA8 zDWsfFRp;

    public LNd998w(Handler handler, Context context, MY3jR mY3jR, RFQ3AA8 rfq3aa8) {
        super(handler);
        this.eszJ2B0a = context;
        this.aXYSYCVY = (AudioManager) context.getSystemService("audio");
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = rfq3aa8;
    }

    public final boolean aXYSYCVY(float f10) {
        return f10 != this.ivfTYNl;
    }

    public final void eLbhX59K() {
        this.zDWsfFRp.eszJ2B0a(this.ivfTYNl);
    }

    public final float eszJ2B0a() {
        return this.eLbhX59K.eszJ2B0a(this.aXYSYCVY.getStreamVolume(3), this.aXYSYCVY.getStreamMaxVolume(3));
    }

    public void ivfTYNl() {
        this.eszJ2B0a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z10) {
        super.onChange(z10);
        float fEszJ2B0a = eszJ2B0a();
        if (aXYSYCVY(fEszJ2B0a)) {
            this.ivfTYNl = fEszJ2B0a;
            eLbhX59K();
        }
    }

    public void zDWsfFRp() {
        this.ivfTYNl = eszJ2B0a();
        eLbhX59K();
        this.eszJ2B0a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }
}
