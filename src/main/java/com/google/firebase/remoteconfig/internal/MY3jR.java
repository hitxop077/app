package com.google.firebase.remoteconfig.internal;

import a4dh7ol.Lx1jI;
import com.google.android.gms.tasks.Task;
import com.paytm.android.chat.managers.connectivity.EK.lLImZ;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import org.json.JSONException;
import org.json.JSONObject;
import p369m0.Bv3FS;
import p369m0.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR {
    public final HttpURLConnection aXYSYCVY;
    public final Random dUI84 = new Random();
    public final RFQ3AA8 eLbhX59K;
    public final Set eszJ2B0a;
    public final p369m0.RFQ3AA8 ivfTYNl;
    public final ScheduledExecutorService osx7Pl0E;
    public final p400n0.N1vNRFSd zDWsfFRp;

    /* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class RunnableC0888MY3jR implements Runnable {
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ long vo5p9AUA;

        public RunnableC0888MY3jR(int i10, long j10) {
            this.njNibPNp = i10;
            this.vo5p9AUA = j10;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            MY3jR.this.zDWsfFRp(this.njNibPNp, this.vo5p9AUA);
        }
    }

    public MY3jR(HttpURLConnection httpURLConnection, RFQ3AA8 rfq3aa8, p400n0.N1vNRFSd n1vNRFSd, Set set, p369m0.RFQ3AA8 rfq3aa9, ScheduledExecutorService scheduledExecutorService) {
        this.aXYSYCVY = httpURLConnection;
        this.eLbhX59K = rfq3aa8;
        this.zDWsfFRp = n1vNRFSd;
        this.eszJ2B0a = set;
        this.ivfTYNl = rfq3aa9;
        this.osx7Pl0E = scheduledExecutorService;
    }

    public static /* synthetic */ Task eszJ2B0a(MY3jR mY3jR, Task task, Task task2, long j10, int i10, Task task3) throws JSONException {
        mY3jR.getClass();
        if (!task.jAM6dcNA()) {
            return Lx1jI.ivfTYNl(new p369m0.Lx1jI("Failed to auto-fetch config update.", task.uTIfLNK0()));
        }
        if (!task2.jAM6dcNA()) {
            return Lx1jI.ivfTYNl(new p369m0.Lx1jI("Failed to get activated config for auto-fetch", task2.uTIfLNK0()));
        }
        RFQ3AA8.MY3jR mY3jR2 = (RFQ3AA8.MY3jR) task.uYRSwDm();
        AAnYcst aAnYcstEszJ2B0a = (AAnYcst) task2.uYRSwDm();
        if (!ivfTYNl(mY3jR2, j10).booleanValue()) {
            mY3jR.aXYSYCVY(i10, j10);
            return Lx1jI.osx7Pl0E(null);
        }
        if (mY3jR2.zDWsfFRp() == null) {
            return Lx1jI.osx7Pl0E(null);
        }
        if (aAnYcstEszJ2B0a == null) {
            aAnYcstEszJ2B0a = AAnYcst.q1ORKN().eszJ2B0a();
        }
        Set setOsx7Pl0E = aAnYcstEszJ2B0a.osx7Pl0E(mY3jR2.zDWsfFRp());
        if (setOsx7Pl0E.isEmpty()) {
            return Lx1jI.osx7Pl0E(null);
        }
        mY3jR.eLbhX59K(p369m0.AAnYcst.eszJ2B0a(setOsx7Pl0E));
        return Lx1jI.osx7Pl0E(null);
    }

    public static Boolean ivfTYNl(RFQ3AA8.MY3jR mY3jR, long j10) {
        if (mY3jR.zDWsfFRp() != null) {
            return Boolean.valueOf(mY3jR.zDWsfFRp().qLLw0g() >= j10);
        }
        return Boolean.valueOf(mY3jR.osx7Pl0E() == 1);
    }

    public final void aXYSYCVY(int i10, long j10) {
        if (i10 == 0) {
            zPJpxWz(new U080F("Unable to fetch the latest version of the template.", Bv3FS.MY3jR.CONFIG_UPDATE_NOT_FETCHED));
        } else {
            this.osx7Pl0E.schedule(new RunnableC0888MY3jR(i10, j10), this.dUI84.nextInt(4), TimeUnit.SECONDS);
        }
    }

    public final synchronized boolean dUI84() {
        return this.eszJ2B0a.isEmpty();
    }

    public final synchronized void eLbhX59K(p369m0.AAnYcst aAnYcst) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((p369m0.RFQ3AA8) it2.next()).eszJ2B0a(aAnYcst);
        }
    }

    public void oZ7qYn() {
        HttpURLConnection httpURLConnection = this.aXYSYCVY;
        if (httpURLConnection == null) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            osx7Pl0E(inputStream);
            inputStream.close();
        } catch (IOException unused) {
        } finally {
            this.aXYSYCVY.disconnect();
        }
    }

    public final String rjljd6i(String str) {
        int iIndexOf = str.indexOf(123);
        int iLastIndexOf = str.lastIndexOf(125);
        return (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? "" : str.substring(iIndexOf, iLastIndexOf + 1);
    }

    public synchronized Task zDWsfFRp(int i10, final long j10) throws Throwable {
        final int i11 = i10 - 1;
        try {
            try {
                final Task taskUYRSwDm = this.eLbhX59K.uYRSwDm(RFQ3AA8.AAnYcst.REALTIME, 3 - i11);
                final Task taskIvfTYNl = this.zDWsfFRp.ivfTYNl();
                return Lx1jI.qLLw0g(taskUYRSwDm, taskIvfTYNl).q1ORKN(this.osx7Pl0E, new a4dh7ol.RFQ3AA8() { // from class: n0.MY3jR
                    @Override // a4dh7ol.RFQ3AA8
                    public final Object eszJ2B0a(Task task) {
                        return com.google.firebase.remoteconfig.internal.MY3jR.eszJ2B0a(this.eszJ2B0a, taskUYRSwDm, taskIvfTYNl, j10, i11, task);
                    }
                });
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final synchronized void zPJpxWz(Bv3FS bv3FS) {
        Iterator it2 = this.eszJ2B0a.iterator();
        while (it2.hasNext()) {
            ((p369m0.RFQ3AA8) it2.next()).aXYSYCVY(bv3FS);
        }
    }

    public final void osx7Pl0E(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Constants.PROTOCOL_CHARSET));
        String str = lLImZ.sxjlQDaQIp;
        loop0: while (true) {
            String strRjljd6i = str;
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break loop0;
                }
                strRjljd6i = strRjljd6i + line;
                if (line.contains("}")) {
                    strRjljd6i = rjljd6i(strRjljd6i);
                    if (strRjljd6i.isEmpty()) {
                    }
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(strRjljd6i);
                if (jSONObject.has("featureDisabled") && jSONObject.getBoolean("featureDisabled")) {
                    this.ivfTYNl.aXYSYCVY(new U080F("The server is temporarily unavailable. Try again in a few minutes.", Bv3FS.MY3jR.CONFIG_UPDATE_UNAVAILABLE));
                    break;
                } else {
                    if (dUI84()) {
                        break;
                    }
                    if (jSONObject.has("latestTemplateVersionNumber")) {
                        long jJAM6dcNA = this.eLbhX59K.jAM6dcNA();
                        long j10 = jSONObject.getLong("latestTemplateVersionNumber");
                        if (j10 > jJAM6dcNA) {
                            aXYSYCVY(3, j10);
                        }
                    }
                }
            } catch (JSONException e10) {
                zPJpxWz(new p369m0.Lx1jI("Unable to parse config update message.", e10.getCause(), Bv3FS.MY3jR.CONFIG_UPDATE_MESSAGE_INVALID));
            }
        }
        bufferedReader.close();
        inputStream.close();
    }
}
