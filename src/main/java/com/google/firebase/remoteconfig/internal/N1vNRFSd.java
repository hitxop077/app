package com.google.firebase.remoteconfig.internal;

import R.GU39Hcg;
import R.VVpVRy;
import a4dh7ol.Lx1jI;
import an89d.HicDZW;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.internal.N1vNRFSd;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import org.json.JSONObject;
import p183g.W7Cnq5;
import p369m0.Bv3FS;
import p369m0.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd {
    public final ScheduledExecutorService dUI84;
    public int eLbhX59K;
    public final Set eszJ2B0a;
    public final LNd998w mTWLV;
    public final RFQ3AA8 oZ7qYn;
    public final Context q1ORKN;
    public p400n0.N1vNRFSd qLLw0g;
    public final W7Cnq5 rjljd6i;
    public final String uTIfLNK0;
    public final GU39Hcg zPJpxWz;
    public static final int[] rJCQt16 = {2, 4, 8, 16, 32, 64, 128, 256};
    public static final Pattern jAM6dcNA = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    public final int osx7Pl0E = 8;
    public boolean aXYSYCVY = false;
    public final Random uYRSwDm = new Random();
    public final an89d.XbU7b yxejkub = HicDZW.eLbhX59K();
    public boolean zDWsfFRp = false;
    public boolean ivfTYNl = false;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.ivfTYNl();
        }
    }

    public N1vNRFSd(W7Cnq5 w7Cnq5, GU39Hcg gU39Hcg, RFQ3AA8 rfq3aa8, p400n0.N1vNRFSd n1vNRFSd, Context context, String str, Set set, LNd998w lNd998w, ScheduledExecutorService scheduledExecutorService) {
        this.eszJ2B0a = set;
        this.dUI84 = scheduledExecutorService;
        this.eLbhX59K = Math.max(8 - lNd998w.oZ7qYn().aXYSYCVY(), 1);
        this.rjljd6i = w7Cnq5;
        this.oZ7qYn = rfq3aa8;
        this.zPJpxWz = gU39Hcg;
        this.qLLw0g = n1vNRFSd;
        this.q1ORKN = context;
        this.uTIfLNK0 = str;
        this.mTWLV = lNd998w;
    }

    public static /* synthetic */ Task aXYSYCVY(N1vNRFSd n1vNRFSd, Task task, Task task2, Task task3) {
        n1vNRFSd.getClass();
        if (!task.jAM6dcNA()) {
            return Lx1jI.ivfTYNl(new p369m0.Lx1jI("Firebase Installations failed to get installation auth token for config update listener connection.", task.uTIfLNK0()));
        }
        if (!task2.jAM6dcNA()) {
            return Lx1jI.ivfTYNl(new p369m0.Lx1jI("Firebase Installations failed to get installation ID for config update listener connection.", task2.uTIfLNK0()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) n1vNRFSd.yxejkub().openConnection();
            n1vNRFSd.eImdmIyv(httpURLConnection, (String) task2.uYRSwDm(), ((VVpVRy) task.uYRSwDm()).aXYSYCVY());
            return Lx1jI.osx7Pl0E(httpURLConnection);
        } catch (IOException e10) {
            return Lx1jI.ivfTYNl(new p369m0.Lx1jI("Failed to open HTTP stream connection", e10));
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    public static /* synthetic */ Task eszJ2B0a(N1vNRFSd n1vNRFSd, Task task, Task task2) throws Throwable {
        Integer numValueOf;
        Throwable th2;
        HttpURLConnection httpURLConnection;
        U080F u080f;
        n1vNRFSd.getClass();
        boolean z10 = true;
        try {
            if (!task.jAM6dcNA()) {
                throw new IOException(task.uTIfLNK0());
            }
            n1vNRFSd.sMxPLer(true);
            httpURLConnection = (HttpURLConnection) task.uYRSwDm();
            try {
                int responseCode = httpURLConnection.getResponseCode();
                numValueOf = Integer.valueOf(responseCode);
                if (responseCode == 200) {
                    try {
                        n1vNRFSd.oyaOvpOs();
                        n1vNRFSd.mTWLV.zPJpxWz();
                        n1vNRFSd.mK94T(httpURLConnection).oZ7qYn();
                    } catch (IOException unused) {
                        n1vNRFSd.dUI84(httpURLConnection);
                        n1vNRFSd.sMxPLer(false);
                        if (numValueOf != null && !n1vNRFSd.mTWLV(numValueOf.intValue())) {
                            z10 = false;
                        }
                        if (z10) {
                            n1vNRFSd.nyeBEo(new Date(n1vNRFSd.yxejkub.currentTimeMillis()));
                        }
                        if (z10 || numValueOf.intValue() == 200) {
                            n1vNRFSd.n84TFkA9();
                        } else {
                            String strJAM6dcNA = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                            if (numValueOf.intValue() == 403) {
                                strJAM6dcNA = n1vNRFSd.jAM6dcNA(httpURLConnection.getErrorStream());
                            }
                            u080f = new U080F(numValueOf.intValue(), strJAM6dcNA, Bv3FS.MY3jR.CONFIG_UPDATE_STREAM_ERROR);
                        }
                        return Lx1jI.osx7Pl0E(null);
                    } catch (Throwable th3) {
                        th2 = th3;
                        n1vNRFSd.dUI84(httpURLConnection);
                        n1vNRFSd.sMxPLer(false);
                        if (numValueOf != null && !n1vNRFSd.mTWLV(numValueOf.intValue())) {
                            z10 = false;
                        }
                        if (z10) {
                            n1vNRFSd.nyeBEo(new Date(n1vNRFSd.yxejkub.currentTimeMillis()));
                        }
                        if (z10 || numValueOf.intValue() == 200) {
                            n1vNRFSd.n84TFkA9();
                        } else {
                            String strJAM6dcNA2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                            if (numValueOf.intValue() == 403) {
                                strJAM6dcNA2 = n1vNRFSd.jAM6dcNA(httpURLConnection.getErrorStream());
                            }
                            n1vNRFSd.rtsRj(new U080F(numValueOf.intValue(), strJAM6dcNA2, Bv3FS.MY3jR.CONFIG_UPDATE_STREAM_ERROR));
                        }
                        throw th2;
                    }
                }
                n1vNRFSd.dUI84(httpURLConnection);
                n1vNRFSd.sMxPLer(false);
                boolean zMTWLV = n1vNRFSd.mTWLV(responseCode);
                if (zMTWLV) {
                    n1vNRFSd.nyeBEo(new Date(n1vNRFSd.yxejkub.currentTimeMillis()));
                }
                if (zMTWLV || responseCode == 200) {
                    n1vNRFSd.n84TFkA9();
                } else {
                    String strJAM6dcNA3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                    if (responseCode == 403) {
                        strJAM6dcNA3 = n1vNRFSd.jAM6dcNA(httpURLConnection.getErrorStream());
                    }
                    u080f = new U080F(responseCode, strJAM6dcNA3, Bv3FS.MY3jR.CONFIG_UPDATE_STREAM_ERROR);
                    n1vNRFSd.rtsRj(u080f);
                }
            } catch (IOException unused2) {
                numValueOf = null;
            } catch (Throwable th4) {
                numValueOf = null;
                th2 = th4;
            }
            return Lx1jI.osx7Pl0E(null);
        } catch (IOException unused3) {
            httpURLConnection = null;
            numValueOf = null;
        } catch (Throwable th5) {
            numValueOf = null;
            th2 = th5;
            httpURLConnection = null;
        }
    }

    public static String qLLw0g(String str) {
        Matcher matcher = jAM6dcNA.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    public final void bsO5Vo(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.rjljd6i.rJCQt16().aXYSYCVY());
        httpURLConnection.setRequestProperty("X-Android-Package", this.q1ORKN.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", q1ORKN());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
    }

    public void c1pvtY(boolean z10) {
        this.ivfTYNl = z10;
    }

    public void dUI84(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            } catch (IOException unused) {
            }
        }
    }

    public void eImdmIyv(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        httpURLConnection.setRequestMethod("POST");
        bsO5Vo(httpURLConnection, str2);
        byte[] bytes = rjljd6i(str).toString().getBytes(Constants.PROTOCOL_CHARSET);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public void eTQUrp() {
        rJCQt16(0L);
    }

    public void ivfTYNl() {
        if (osx7Pl0E()) {
            if (new Date(this.yxejkub.currentTimeMillis()).before(this.mTWLV.oZ7qYn().eszJ2B0a())) {
                n84TFkA9();
            } else {
                final Task taskOZ7qYn = oZ7qYn();
                Lx1jI.qLLw0g(taskOZ7qYn).qLLw0g(this.dUI84, new a4dh7ol.RFQ3AA8() { // from class: n0.SFMiYa
                    @Override // a4dh7ol.RFQ3AA8
                    public final Object eszJ2B0a(Task task) {
                        return N1vNRFSd.eszJ2B0a(this.eszJ2B0a, taskOZ7qYn, task);
                    }
                });
            }
        }
    }

    public final String jAM6dcNA(InputStream inputStream) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
        } catch (IOException unused) {
            if (sb2.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb2.toString();
    }

    public synchronized com.google.firebase.remoteconfig.internal.MY3jR mK94T(HttpURLConnection httpURLConnection) {
        return new com.google.firebase.remoteconfig.internal.MY3jR(httpURLConnection, this.oZ7qYn, this.qLLw0g, this.eszJ2B0a, new AAnYcst(), this.dUI84);
    }

    public final boolean mTWLV(int i10) {
        return i10 == 408 || i10 == 429 || i10 == 502 || i10 == 503 || i10 == 504;
    }

    public synchronized void n84TFkA9() {
        rJCQt16(Math.max(0L, this.mTWLV.oZ7qYn().eszJ2B0a().getTime() - new Date(this.yxejkub.currentTimeMillis()).getTime()));
    }

    public final void nyeBEo(Date date) {
        int iAXYSYCVY = this.mTWLV.oZ7qYn().aXYSYCVY() + 1;
        this.mTWLV.yxejkub(iAXYSYCVY, new Date(date.getTime() + uTIfLNK0(iAXYSYCVY)));
    }

    public Task oZ7qYn() {
        final Task taskEszJ2B0a = this.zPJpxWz.eszJ2B0a(false);
        final Task id2 = this.zPJpxWz.getId();
        return Lx1jI.qLLw0g(taskEszJ2B0a, id2).q1ORKN(this.dUI84, new a4dh7ol.RFQ3AA8() { // from class: n0.U080F
            @Override // a4dh7ol.RFQ3AA8
            public final Object eszJ2B0a(Task task) {
                return N1vNRFSd.aXYSYCVY(this.eszJ2B0a, taskEszJ2B0a, id2, task);
            }
        });
    }

    public final synchronized boolean osx7Pl0E() {
        return (this.eszJ2B0a.isEmpty() || this.aXYSYCVY || this.zDWsfFRp || this.ivfTYNl) ? false : true;
    }

    public final synchronized void oyaOvpOs() {
        this.eLbhX59K = 8;
    }

    public final String q1ORKN() {
        try {
            Context context = this.q1ORKN;
            byte[] bArrEszJ2B0a = an89d.MY3jR.eszJ2B0a(context, context.getPackageName());
            if (bArrEszJ2B0a != null) {
                return an89d.Lx1jI.aXYSYCVY(bArrEszJ2B0a, false);
            }
            this.q1ORKN.getPackageName();
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            this.q1ORKN.getPackageName();
            return null;
        }
    }

    public final synchronized void rJCQt16(long j10) {
        try {
            if (osx7Pl0E()) {
                int i10 = this.eLbhX59K;
                if (i10 > 0) {
                    this.eLbhX59K = i10 - 1;
                    this.dUI84.schedule(new MY3jR(), j10, TimeUnit.MILLISECONDS);
                } else if (!this.ivfTYNl) {
                    rtsRj(new p369m0.Lx1jI("Unable to connect to the server. Check your connection and try again.", Bv3FS.MY3jR.CONFIG_UPDATE_STREAM_ERROR));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final JSONObject rjljd6i(String str) {
        HashMap map = new HashMap();
        map.put("project", qLLw0g(this.rjljd6i.rJCQt16().eLbhX59K()));
        map.put("namespace", this.uTIfLNK0);
        map.put("lastKnownVersionNumber", Long.toString(this.oZ7qYn.jAM6dcNA()));
        map.put("appId", this.rjljd6i.rJCQt16().eLbhX59K());
        map.put("sdkVersion", "22.0.0");
        map.put("appInstanceId", str);
        return new JSONObject(map);
    }

    public final synchronized void rtsRj(Bv3FS bv3FS) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((p369m0.RFQ3AA8) it2.next()).aXYSYCVY(bv3FS);
        }
    }

    public final synchronized void sMxPLer(boolean z10) {
        this.aXYSYCVY = z10;
    }

    public final long uTIfLNK0(int i10) {
        int[] iArr = rJCQt16;
        int length = iArr.length;
        if (i10 >= length) {
            i10 = length;
        }
        long millis = TimeUnit.MINUTES.toMillis(iArr[i10 - 1]);
        return (millis / 2) + ((long) this.uYRSwDm.nextInt((int) millis));
    }

    public final String uYRSwDm(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", qLLw0g(this.rjljd6i.rJCQt16().eLbhX59K()), str);
    }

    public final URL yxejkub() {
        try {
            return new URL(uYRSwDm(this.uTIfLNK0));
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public final synchronized void zPJpxWz() {
        this.zDWsfFRp = true;
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst implements p369m0.RFQ3AA8 {
        public AAnYcst() {
        }

        @Override // p369m0.RFQ3AA8
        public void aXYSYCVY(Bv3FS bv3FS) {
            N1vNRFSd.this.zPJpxWz();
            N1vNRFSd.this.rtsRj(bv3FS);
        }

        @Override // p369m0.RFQ3AA8
        public void eszJ2B0a(p369m0.AAnYcst aAnYcst) {
        }
    }
}
