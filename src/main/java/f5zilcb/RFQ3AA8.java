package f5zilcb;

import Jq.nWf.npHpAFFKC;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.zzj;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RFQ3AA8 {
    public final int aunfN;
    public final Object bBHqyf;
    public volatile String c7YX1WU9;
    public HicDZW cOkM2;
    public final Handler ca3iT;
    public final Looper dNE3s;
    public volatile zzj egwiL;
    public volatile String fdmP9GD;
    public long gmzPK;
    public final AAnYcst gzG2nSGx;
    public AtomicInteger hPPIn;
    public final XbU7b i2VlO;
    public boolean jac3rpKK;
    public int kEFka3;
    public final ArrayList lw3QOa;
    public final String lxTJQA;
    public final MY3jR nhkrxQ;
    public int njNibPNp;
    public final Context pz7TsV;
    public B7egvu qLTwSRg;
    public InterfaceC1364RFQ3AA8 sRtu3PUY;
    public ConnectionResult unpHX;
    public long vo5p9AUA;
    public CPitRVD vskcqLTQ;
    public long xINpNt2d;
    public final Object xnFvJEz;
    public IInterface ytgMq;
    public int zYD7SXW6;
    public final uchv3v.XbU7b zigsCJW;
    public static final Feature[] vzUOf = new Feature[0];
    public static final String[] tEbMphw = {"service_esmobile", "service_googleme"};

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface AAnYcst {
        void onConnectionFailed(ConnectionResult connectionResult);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class LNd998w implements InterfaceC1364RFQ3AA8 {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        public LNd998w(RFQ3AA8 rfq3aa8) {
            Objects.requireNonNull(rfq3aa8);
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8
        public final void eszJ2B0a(ConnectionResult connectionResult) {
            if (connectionResult.zlPyDfl()) {
                RFQ3AA8 rfq3aa8 = this.eszJ2B0a;
                rfq3aa8.zPJpxWz(null, rfq3aa8.egsKh());
            } else {
                RFQ3AA8 rfq3aa9 = this.eszJ2B0a;
                if (rfq3aa9.supclA() != null) {
                    rfq3aa9.supclA().onConnectionFailed(connectionResult);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface MY3jR {
        void onConnected(Bundle bundle);

        void onConnectionSuspended(int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface N1vNRFSd {
        void eszJ2B0a();
    }

    /* JADX INFO: renamed from: f5zilcb.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC1364RFQ3AA8 {
        void eszJ2B0a(ConnectionResult connectionResult);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RFQ3AA8(Context context, Looper looper, int i10, MY3jR mY3jR, AAnYcst aAnYcst, String str) {
        XbU7b xbU7bEszJ2B0a = XbU7b.eszJ2B0a(context);
        uchv3v.XbU7b xbU7bOZ7qYn = uchv3v.XbU7b.oZ7qYn();
        VVpVRy.uTIfLNK0(mY3jR);
        VVpVRy.uTIfLNK0(aAnYcst);
        this(context, looper, xbU7bEszJ2B0a, xbU7bOZ7qYn, i10, mY3jR, aAnYcst, str);
    }

    public boolean aNB31q() {
        return this.egwiL != null;
    }

    public void aXYSYCVY() {
        this.hPPIn.incrementAndGet();
        ArrayList arrayList = this.lw3QOa;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((ZnYtB8l) arrayList.get(i10)).zDWsfFRp();
                }
                arrayList.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.xnFvJEz) {
            this.cOkM2 = null;
        }
        ajI4U(1, null);
    }

    public final void ajI4U(int i10, IInterface iInterface) {
        CPitRVD cPitRVD;
        VVpVRy.eszJ2B0a((i10 == 4) == (iInterface != null));
        synchronized (this.bBHqyf) {
            try {
                this.kEFka3 = i10;
                this.ytgMq = iInterface;
                Bundle bundle = null;
                if (i10 == 1) {
                    B7egvu b7egvu = this.qLTwSRg;
                    if (b7egvu != null) {
                        XbU7b xbU7b = this.i2VlO;
                        String strEszJ2B0a = this.vskcqLTQ.eszJ2B0a();
                        VVpVRy.uTIfLNK0(strEszJ2B0a);
                        xbU7b.zDWsfFRp(strEszJ2B0a, this.vskcqLTQ.aXYSYCVY(), 4225, b7egvu, kOOHmYh(), this.vskcqLTQ.eLbhX59K());
                        this.qLTwSRg = null;
                    }
                } else if (i10 == 2 || i10 == 3) {
                    B7egvu b7egvu2 = this.qLTwSRg;
                    if (b7egvu2 != null && (cPitRVD = this.vskcqLTQ) != null) {
                        new StringBuilder(String.valueOf(cPitRVD.eszJ2B0a()).length() + 70 + String.valueOf(cPitRVD.aXYSYCVY()).length());
                        XbU7b xbU7b2 = this.i2VlO;
                        String strEszJ2B0a2 = this.vskcqLTQ.eszJ2B0a();
                        VVpVRy.uTIfLNK0(strEszJ2B0a2);
                        xbU7b2.zDWsfFRp(strEszJ2B0a2, this.vskcqLTQ.aXYSYCVY(), 4225, b7egvu2, kOOHmYh(), this.vskcqLTQ.eLbhX59K());
                        this.hPPIn.incrementAndGet();
                    }
                    B7egvu b7egvu3 = new B7egvu(this, this.hPPIn.get());
                    this.qLTwSRg = b7egvu3;
                    CPitRVD cPitRVD2 = (this.kEFka3 != 3 || z3luKc() == null) ? new CPitRVD(myMyVU(), f4bPf(), false, 4225, ydGaB1bU()) : new CPitRVD(jdF33N().getPackageName(), z3luKc(), true, 4225, false);
                    this.vskcqLTQ = cPitRVD2;
                    if (cPitRVD2.eLbhX59K() && q1ORKN() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.vskcqLTQ.eszJ2B0a())));
                    }
                    XbU7b xbU7b3 = this.i2VlO;
                    String strEszJ2B0a3 = this.vskcqLTQ.eszJ2B0a();
                    VVpVRy.uTIfLNK0(strEszJ2B0a3);
                    ConnectionResult connectionResultELbhX59K = xbU7b3.eLbhX59K(new KpPYc30(strEszJ2B0a3, this.vskcqLTQ.aXYSYCVY(), 4225, this.vskcqLTQ.eLbhX59K()), b7egvu3, kOOHmYh(), nyeBEo());
                    if (!connectionResultELbhX59K.zlPyDfl()) {
                        new StringBuilder(String.valueOf(this.vskcqLTQ.eszJ2B0a()).length() + 34 + String.valueOf(this.vskcqLTQ.aXYSYCVY()).length());
                        int iQ1ORKN = connectionResultELbhX59K.q1ORKN() == -1 ? 16 : connectionResultELbhX59K.q1ORKN();
                        if (connectionResultELbhX59K.egsKh() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", connectionResultELbhX59K.egsKh());
                        }
                        wZvYQ(iQ1ORKN, bundle, this.hPPIn.get());
                    }
                } else if (i10 == 4) {
                    VVpVRy.uTIfLNK0(iInterface);
                    fIz14cTt(iInterface);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final /* synthetic */ void akPTh9t(zzj zzjVar) {
        this.egwiL = zzjVar;
        if (jNLC3lHE()) {
            ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.zYD7SXW6;
            SFMiYa.aXYSYCVY().eLbhX59K(connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.zlPyDfl());
        }
    }

    public final /* synthetic */ Object baBvqf() {
        return this.xnFvJEz;
    }

    public void bsO5Vo() {
        int iZPJpxWz = this.zigsCJW.zPJpxWz(this.pz7TsV, q1ORKN());
        if (iZPJpxWz == 0) {
            oyaOvpOs(new LNd998w(this));
        } else {
            ajI4U(1, null);
            bzHsCEa(new LNd998w(this), iZPJpxWz, null);
        }
    }

    public abstract IInterface c1pvtY(IBinder iBinder);

    public final IInterface ceTXybVl() {
        IInterface iInterface;
        synchronized (this.bBHqyf) {
            try {
                if (this.kEFka3 == 5) {
                    throw new DeadObjectException();
                }
                sMxPLer();
                IInterface iInterface2 = this.ytgMq;
                VVpVRy.uYRSwDm(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return iInterface;
    }

    public final /* synthetic */ ConnectionResult cn2fu() {
        return this.unpHX;
    }

    public abstract String d3penA();

    public boolean dUI84() {
        return false;
    }

    public final /* synthetic */ void dhljW(int i10) {
        int i11;
        int i12;
        synchronized (this.bBHqyf) {
            i11 = this.kEFka3;
        }
        if (i11 == 3) {
            this.jac3rpKK = true;
            i12 = 5;
        } else {
            i12 = 4;
        }
        Handler handler = this.ca3iT;
        handler.sendMessage(handler.obtainMessage(i12, this.hPPIn.get(), 16));
    }

    public final /* synthetic */ boolean e13FQ6() {
        return this.jac3rpKK;
    }

    public boolean eImdmIyv() {
        return false;
    }

    public boolean eLbhX59K() {
        return false;
    }

    public Feature[] eTQUrp() {
        return vzUOf;
    }

    public Set egsKh() {
        return Collections.EMPTY_SET;
    }

    public boolean eszJ2B0a() {
        boolean z10;
        synchronized (this.bBHqyf) {
            z10 = this.kEFka3 == 4;
        }
        return z10;
    }

    public abstract String f4bPf();

    public void fIz14cTt(IInterface iInterface) {
        this.gmzPK = System.currentTimeMillis();
    }

    public Bundle fk0tr() {
        return new Bundle();
    }

    public int gA0EO() {
        return this.aunfN;
    }

    public void gOqrBax(int i10) {
        int i11 = this.hPPIn.get();
        Handler handler = this.ca3iT;
        handler.sendMessage(handler.obtainMessage(6, i11, i10));
    }

    public final /* synthetic */ MY3jR gbFHS2() {
        return this.nhkrxQ;
    }

    public boolean hOK23P5() {
        return false;
    }

    public final /* synthetic */ boolean htsFy(int i10, int i11, IInterface iInterface) {
        synchronized (this.bBHqyf) {
            try {
                if (this.kEFka3 != i10) {
                    return false;
                }
                ajI4U(i11, iInterface);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean ivfTYNl() {
        boolean z10;
        synchronized (this.bBHqyf) {
            int i10 = this.kEFka3;
            z10 = true;
            if (i10 != 2 && i10 != 3) {
                z10 = false;
            }
        }
        return z10;
    }

    public boolean jAM6dcNA() {
        return true;
    }

    public boolean jNLC3lHE() {
        return false;
    }

    public final Context jdF33N() {
        return this.pz7TsV;
    }

    public final String kOOHmYh() {
        String str = this.lxTJQA;
        return str == null ? this.pz7TsV.getClass().getName() : str;
    }

    public void m7KrVcu(int i10) {
        this.njNibPNp = i10;
        this.vo5p9AUA = System.currentTimeMillis();
    }

    public Account mK94T() {
        return null;
    }

    public String mTWLV() {
        CPitRVD cPitRVD;
        if (!eszJ2B0a() || (cPitRVD = this.vskcqLTQ) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return cPitRVD.aXYSYCVY();
    }

    public String myMyVU() {
        return "com.google.android.gms";
    }

    public String n84TFkA9() {
        return this.fdmP9GD;
    }

    public Executor nyeBEo() {
        return null;
    }

    public final /* synthetic */ ArrayList oFBLnx7() {
        return this.lw3QOa;
    }

    public final /* synthetic */ void oqgjooY(int i10, IInterface iInterface) {
        ajI4U(i10, null);
    }

    public void oyaOvpOs(InterfaceC1364RFQ3AA8 interfaceC1364RFQ3AA8) {
        VVpVRy.uYRSwDm(interfaceC1364RFQ3AA8, "Connection progress callbacks cannot be null.");
        this.sRtu3PUY = interfaceC1364RFQ3AA8;
        ajI4U(2, null);
    }

    public final /* synthetic */ boolean pXVfQS() {
        if (this.jac3rpKK || TextUtils.isEmpty(d3penA()) || TextUtils.isEmpty(z3luKc())) {
            return false;
        }
        try {
            Class.forName(d3penA());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public abstract int q1ORKN();

    public final /* synthetic */ void qCP0O(ConnectionResult connectionResult) {
        this.unpHX = connectionResult;
    }

    public void qLLw0g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int i10;
        IInterface iInterface;
        HicDZW hicDZW;
        synchronized (this.bBHqyf) {
            i10 = this.kEFka3;
            iInterface = this.ytgMq;
        }
        synchronized (this.xnFvJEz) {
            hicDZW = this.cOkM2;
        }
        printWriter.append((CharSequence) str).append("mConnectState=");
        if (i10 == 1) {
            printWriter.print("DISCONNECTED");
        } else if (i10 == 2) {
            printWriter.print("REMOTE_CONNECTING");
        } else if (i10 == 3) {
            printWriter.print("LOCAL_CONNECTING");
        } else if (i10 == 4) {
            printWriter.print("CONNECTED");
        } else if (i10 != 5) {
            printWriter.print("UNKNOWN");
        } else {
            printWriter.print("DISCONNECTING");
        }
        printWriter.append(" mService=");
        if (iInterface == null) {
            printWriter.append(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        } else {
            printWriter.append((CharSequence) d3penA()).append("@").append((CharSequence) Integer.toHexString(System.identityHashCode(iInterface.asBinder())));
        }
        printWriter.append(" mServiceBroker=");
        if (hicDZW == null) {
            printWriter.println(p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        } else {
            printWriter.append("IGmsServiceBroker@").println(Integer.toHexString(System.identityHashCode(hicDZW.asBinder())));
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CJRConstants.BANK_TIME_FORMAT_GENERIC, Locale.US);
        if (this.gmzPK > 0) {
            PrintWriter printWriterAppend = printWriter.append((CharSequence) str).append("lastConnectedTime=");
            long j10 = this.gmzPK;
            String str2 = simpleDateFormat.format(new Date(j10));
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 1 + String.valueOf(str2).length());
            sb2.append(j10);
            sb2.append(" ");
            sb2.append(str2);
            printWriterAppend.println(sb2.toString());
        }
        if (this.vo5p9AUA > r9) {
            printWriter.append((CharSequence) str).append("lastSuspendedCause=");
            int i11 = this.njNibPNp;
            if (i11 == 1) {
                printWriter.append("CAUSE_SERVICE_DISCONNECTED");
            } else if (i11 == 2) {
                printWriter.append("CAUSE_NETWORK_LOST");
            } else if (i11 != 3) {
                printWriter.append((CharSequence) String.valueOf(i11));
            } else {
                printWriter.append("CAUSE_DEAD_OBJECT_EXCEPTION");
            }
            PrintWriter printWriterAppend2 = printWriter.append(" lastSuspendedTime=");
            long j11 = this.vo5p9AUA;
            String str3 = simpleDateFormat.format(new Date(j11));
            StringBuilder sb3 = new StringBuilder(String.valueOf(j11).length() + 1 + String.valueOf(str3).length());
            sb3.append(j11);
            sb3.append(" ");
            sb3.append(str3);
            printWriterAppend2.println(sb3.toString());
        }
        if (this.xINpNt2d > 0) {
            printWriter.append((CharSequence) str).append("lastFailedStatus=").append((CharSequence) com.google.android.gms.common.api.AAnYcst.eszJ2B0a(this.zYD7SXW6));
            PrintWriter printWriterAppend3 = printWriter.append(" lastFailedTime=");
            long j12 = this.xINpNt2d;
            String str4 = simpleDateFormat.format(new Date(j12));
            StringBuilder sb4 = new StringBuilder(String.valueOf(j12).length() + 1 + String.valueOf(str4).length());
            sb4.append(j12);
            sb4.append(" ");
            sb4.append(str4);
            printWriterAppend3.println(sb4.toString());
        }
    }

    public void rJCQt16(N1vNRFSd n1vNRFSd) {
        n1vNRFSd.eszJ2B0a();
    }

    public void rrOpSI(int i10, IBinder iBinder, Bundle bundle, int i11) {
        Db8eU7XV db8eU7XV = new Db8eU7XV(this, i10, iBinder, bundle);
        Handler handler = this.ca3iT;
        handler.sendMessage(handler.obtainMessage(1, i11, -1, db8eU7XV));
    }

    public final Feature[] rtsRj() {
        zzj zzjVar = this.egwiL;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.vo5p9AUA;
    }

    public final void sMxPLer() {
        if (!eszJ2B0a()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    public void sVizei(ConnectionResult connectionResult) {
        this.zYD7SXW6 = connectionResult.q1ORKN();
        this.xINpNt2d = System.currentTimeMillis();
    }

    public ConnectionTelemetryConfiguration sgXstV() {
        zzj zzjVar = this.egwiL;
        if (zzjVar == null) {
            return null;
        }
        return zzjVar.zYD7SXW6;
    }

    public final /* synthetic */ AAnYcst supclA() {
        return this.gzG2nSGx;
    }

    public Intent uYRSwDm() {
        throw new UnsupportedOperationException("Not a sign in API");
    }

    public final void wZvYQ(int i10, Bundle bundle, int i11) {
        TPlO3 tPlO3 = new TPlO3(this, i10, bundle);
        Handler handler = this.ca3iT;
        handler.sendMessage(handler.obtainMessage(7, i11, -1, tPlO3));
    }

    public Bundle wtGiK9b() {
        return null;
    }

    public boolean ydGaB1bU() {
        return q1ORKN() >= 211700000;
    }

    public void yiLiUsMh(String str) {
        this.c7YX1WU9 = str;
    }

    public String z3luKc() {
        return null;
    }

    public void zDWsfFRp(String str) {
        this.fdmP9GD = str;
        aXYSYCVY();
    }

    public void zPJpxWz(com.google.android.gms.common.internal.AAnYcst aAnYcst, Set set) {
        Bundle bundleFk0tr = fk0tr();
        String str = Build.VERSION.SDK_INT < 31 ? this.c7YX1WU9 : this.c7YX1WU9;
        int i10 = this.aunfN;
        int i11 = uchv3v.XbU7b.eszJ2B0a;
        Scope[] scopeArr = GetServiceRequest.cOkM2;
        Bundle bundle = new Bundle();
        Feature[] featureArr = GetServiceRequest.sRtu3PUY;
        GetServiceRequest getServiceRequest = new GetServiceRequest(6, i10, i11, null, null, scopeArr, bundle, null, featureArr, featureArr, true, 0, false, str);
        getServiceRequest.zYD7SXW6 = this.pz7TsV.getPackageName();
        getServiceRequest.vskcqLTQ = bundleFk0tr;
        if (set != null) {
            getServiceRequest.fdmP9GD = (Scope[]) set.toArray(new Scope[0]);
        }
        if (dUI84()) {
            Account accountMK94T = mK94T();
            if (accountMK94T == null) {
                accountMK94T = new Account("<<default account>>", p497q7.SFMiYa.PKG_NAME_GOGGLE);
            }
            getServiceRequest.pz7TsV = accountMK94T;
            if (aAnYcst != null) {
                getServiceRequest.xINpNt2d = aAnYcst.asBinder();
            }
        } else if (hOK23P5()) {
            getServiceRequest.pz7TsV = mK94T();
        }
        getServiceRequest.dNE3s = vzUOf;
        getServiceRequest.i2VlO = eTQUrp();
        if (jNLC3lHE()) {
            getServiceRequest.bBHqyf = true;
        }
        try {
            try {
                synchronized (this.xnFvJEz) {
                    try {
                        HicDZW hicDZW = this.cOkM2;
                        if (hicDZW != null) {
                            hicDZW.eGN7m5(new DrXCNOo9(this, this.hPPIn.get()), getServiceRequest);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } catch (DeadObjectException unused) {
                gOqrBax(3);
            } catch (SecurityException e10) {
                throw e10;
            }
        } catch (RemoteException | RuntimeException unused2) {
            rrOpSI(8, null, null, this.hPPIn.get());
        }
    }

    public final /* synthetic */ void zlPyDfl(HicDZW hicDZW) {
        this.cOkM2 = hicDZW;
    }

    public void bzHsCEa(InterfaceC1364RFQ3AA8 interfaceC1364RFQ3AA8, int i10, PendingIntent pendingIntent) {
        VVpVRy.uYRSwDm(interfaceC1364RFQ3AA8, npHpAFFKC.NzRShCT);
        this.sRtu3PUY = interfaceC1364RFQ3AA8;
        int i11 = this.hPPIn.get();
        Handler handler = this.ca3iT;
        handler.sendMessage(handler.obtainMessage(3, i11, i10, pendingIntent));
    }

    public RFQ3AA8(Context context, Looper looper, XbU7b xbU7b, uchv3v.XbU7b xbU7b2, int i10, MY3jR mY3jR, AAnYcst aAnYcst, String str) {
        this.fdmP9GD = null;
        this.bBHqyf = new Object();
        this.xnFvJEz = new Object();
        this.lw3QOa = new ArrayList();
        this.kEFka3 = 1;
        this.unpHX = null;
        this.jac3rpKK = false;
        this.egwiL = null;
        this.hPPIn = new AtomicInteger(0);
        VVpVRy.uYRSwDm(context, "Context must not be null");
        this.pz7TsV = context;
        VVpVRy.uYRSwDm(looper, "Looper must not be null");
        this.dNE3s = looper;
        VVpVRy.uYRSwDm(xbU7b, "Supervisor must not be null");
        this.i2VlO = xbU7b;
        VVpVRy.uYRSwDm(xbU7b2, "API availability must not be null");
        this.zigsCJW = xbU7b2;
        this.ca3iT = new VX4rr(this, looper);
        this.aunfN = i10;
        this.nhkrxQ = mY3jR;
        this.gzG2nSGx = aAnYcst;
        this.lxTJQA = str;
    }
}
