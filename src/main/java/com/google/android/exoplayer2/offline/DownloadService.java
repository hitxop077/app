package com.google.android.exoplayer2.offline;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.exoplayer2.scheduler.Requirements;
import java.util.HashMap;
import p497q7.SFMiYa;
import t3jmd7k.ItX6BnZf;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class DownloadService extends Service {
    public static final HashMap i2VlO = new HashMap();
    public boolean dNE3s;
    public boolean fdmP9GD;
    public final int gmzPK;
    public final String njNibPNp;
    public boolean pz7TsV;
    public final int vo5p9AUA;
    public boolean vskcqLTQ;
    public int xINpNt2d;
    public MY3jR zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ h0a2udm.MY3jR eszJ2B0a(MY3jR mY3jR) {
            mY3jR.getClass();
            return null;
        }

        public abstract void aXYSYCVY(DownloadService downloadService);

        public abstract void eLbhX59K(DownloadService downloadService);
    }

    public abstract h0a2udm.MY3jR eszJ2B0a();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    public void onCreate() {
        String str = this.njNibPNp;
        if (str != null) {
            ItX6BnZf.eszJ2B0a(this, str, this.vo5p9AUA, this.gmzPK, 2);
        }
        int i10 = YcaGN.eszJ2B0a;
        eszJ2B0a();
        throw null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.dNE3s = true;
        ((MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6)).eLbhX59K(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        String action;
        String stringExtra;
        byte b10 = 1;
        this.xINpNt2d = i11;
        this.vskcqLTQ = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra(SFMiYa.MOVIE_CONTENT_ID);
            this.fdmP9GD |= intent.getBooleanExtra("foreground", false) || "com.google.android.exoplayer.downloadService.action.RESTART".equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        MY3jR.eszJ2B0a((MY3jR) t3jmd7k.MY3jR.ivfTYNl(this.zYD7SXW6));
        switch (action.hashCode()) {
            case -1931239035:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD") ? (byte) -1 : (byte) 0;
                break;
            case -932047176:
                if (!action.equals("com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS")) {
                    b10 = -1;
                }
                break;
            case -871181424:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.RESTART") ? (byte) -1 : (byte) 2;
                break;
            case -650547439:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS") ? (byte) -1 : (byte) 3;
                break;
            case -119057172:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS") ? (byte) -1 : (byte) 4;
                break;
            case 191112771:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS") ? (byte) -1 : (byte) 5;
                break;
            case 671523141:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.SET_STOP_REASON") ? (byte) -1 : (byte) 6;
                break;
            case 1015676687:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.INIT") ? (byte) -1 : (byte) 7;
                break;
            case 1547520644:
                b10 = !action.equals("com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD") ? (byte) -1 : (byte) 8;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                if (((DownloadRequest) ((Intent) t3jmd7k.MY3jR.ivfTYNl(intent)).getParcelableExtra("download_request")) != null) {
                    intent.getIntExtra("stop_reason", 0);
                    throw null;
                }
                O5Z56VT6.eLbhX59K("DownloadService", "Ignored ADD_DOWNLOAD: Missing download_request extra");
                break;
                break;
            case 1:
                throw null;
            case 2:
            case 7:
                break;
            case 3:
                throw null;
            case 4:
                if (((Requirements) ((Intent) t3jmd7k.MY3jR.ivfTYNl(intent)).getParcelableExtra("requirements")) != null) {
                    throw null;
                }
                O5Z56VT6.eLbhX59K("DownloadService", "Ignored SET_REQUIREMENTS: Missing requirements extra");
                break;
                break;
            case 5:
                throw null;
            case 6:
                if (((Intent) t3jmd7k.MY3jR.ivfTYNl(intent)).hasExtra("stop_reason")) {
                    intent.getIntExtra("stop_reason", 0);
                    throw null;
                }
                O5Z56VT6.eLbhX59K("DownloadService", "Ignored SET_STOP_REASON: Missing stop_reason extra");
                break;
            case 8:
                if (stringExtra != null) {
                    throw null;
                }
                O5Z56VT6.eLbhX59K("DownloadService", "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                break;
                break;
            default:
                O5Z56VT6.eLbhX59K("DownloadService", action.length() != 0 ? "Ignored unrecognized action: ".concat(action) : new String("Ignored unrecognized action: "));
                break;
        }
        int i12 = YcaGN.eszJ2B0a;
        this.pz7TsV = false;
        throw null;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.vskcqLTQ = true;
    }
}
