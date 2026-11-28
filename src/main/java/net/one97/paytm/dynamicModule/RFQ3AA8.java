package net.one97.paytm.dynamicModule;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Handler;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import fe6rs.N1vNRFSd;
import fe6rs.XbU7b;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamicModule.RFQ3AA8;
import p197gd.U080F;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class RFQ3AA8 {
    public static RFQ3AA8 qLLw0g;
    public WeakReference dUI84;
    public fe6rs.AAnYcst oZ7qYn;
    public Handler rjljd6i;
    public volatile boolean zDWsfFRp;
    public String eLbhX59K = null;
    public U080F ivfTYNl = null;
    public int zPJpxWz = 5000;
    public Context eszJ2B0a = CJRJarvisApplication.getAppContext();
    public ConcurrentLinkedQueue aXYSYCVY = new ConcurrentLinkedQueue();
    public ArrayDeque osx7Pl0E = new ArrayDeque();

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void jHZuq(String str);

        void lOS5q(String str, EnumC1620RFQ3AA8 enumC1620RFQ3AA8, int i10, String str2);

        void mMP995(String str, int i10);

        void p5ixf7A(String str);

        void pRC4y(String str);

        void vBYu1(String str);

        void wbdsoq(String str);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        INSUFFICIENT_STORAGE,
        INTERNAL_ERROR,
        NETWORK_ERROR,
        MODULE_UNAVAILABLE,
        API_NOT_AVAILABLE,
        ACCESS_DENIED,
        OTHER
    }

    /* JADX INFO: renamed from: net.one97.paytm.dynamicModule.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public enum EnumC1620RFQ3AA8 {
        NETWORK_ERROR(-6),
        INSUFFICIENT_STORAGE(-10),
        SERVICE_DIED(-9),
        ACCESS_DENIED(-7),
        MODULE_UNAVAILABLE(-2),
        API_NOT_AVAILABLE(-5),
        OTHER(6);

        private int splitInstallErrorCode;

        EnumC1620RFQ3AA8(int i10) {
            this.splitInstallErrorCode = i10;
        }

        public int getSplitInstallErrorCode() {
            return this.splitInstallErrorCode;
        }
    }

    public RFQ3AA8() {
        rtsRj();
    }

    public static RFQ3AA8 jAM6dcNA() {
        synchronized (RFQ3AA8.class) {
            try {
                if (qLLw0g == null) {
                    qLLw0g = new RFQ3AA8();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return qLLw0g;
    }

    public void aNB31q(AAnYcst aAnYcst) {
        this.aXYSYCVY.remove(aAnYcst);
    }

    public boolean bsO5Vo(String str) {
        return this.oZ7qYn.oZ7qYn().contains(str);
    }

    public final /* synthetic */ void c1pvtY(N1vNRFSd n1vNRFSd) {
        gA0EO("onStateUpdate: " + n1vNRFSd.toString());
        if (this.ivfTYNl == null || n1vNRFSd.oZ7qYn() != this.ivfTYNl.dUI84()) {
            return;
        }
        switch (n1vNRFSd.rjljd6i()) {
            case 1:
                Iterator it2 = this.aXYSYCVY.iterator();
                while (it2.hasNext()) {
                    ((AAnYcst) it2.next()).p5ixf7A(this.eLbhX59K);
                }
                gA0EO("onStateUpdate: PENDING");
                break;
            case 2:
                int iEszJ2B0a = n1vNRFSd.zPJpxWz() > 0 ? (int) ((n1vNRFSd.eszJ2B0a() * 100) / n1vNRFSd.zPJpxWz()) : 0;
                int i10 = iEszJ2B0a < 100 ? iEszJ2B0a : 100;
                this.ivfTYNl.jAM6dcNA(false);
                this.ivfTYNl.uYRSwDm(i10);
                this.ivfTYNl.bsO5Vo(this.eszJ2B0a.getString(R.string.lbl_downloading));
                for (String str : n1vNRFSd.osx7Pl0E()) {
                    Iterator it3 = this.aXYSYCVY.iterator();
                    while (it3.hasNext()) {
                        ((AAnYcst) it3.next()).mMP995(str, i10);
                    }
                }
                break;
            case 3:
                this.ivfTYNl.bsO5Vo(this.eszJ2B0a.getString(R.string.lbl_installing));
                for (String str2 : n1vNRFSd.osx7Pl0E()) {
                    Iterator it4 = this.aXYSYCVY.iterator();
                    while (it4.hasNext()) {
                        ((AAnYcst) it4.next()).vBYu1(str2);
                    }
                }
                this.ivfTYNl.oyaOvpOs(n1vNRFSd.zPJpxWz());
                this.ivfTYNl.n84TFkA9(3);
                p197gd.N1vNRFSd.oZ7qYn(this.eszJ2B0a, this.ivfTYNl, false);
                break;
            case 5:
                this.ivfTYNl.bsO5Vo(this.eszJ2B0a.getString(R.string.lbl_installed));
                try {
                    this.osx7Pl0E.removeAll(n1vNRFSd.osx7Pl0E());
                } catch (Exception e10) {
                    e10.getMessage();
                }
                for (String str3 : n1vNRFSd.osx7Pl0E()) {
                    Iterator it5 = this.aXYSYCVY.iterator();
                    while (it5.hasNext()) {
                        ((AAnYcst) it5.next()).wbdsoq(str3);
                    }
                    p197gd.N1vNRFSd.rjljd6i(this.eszJ2B0a, str3, 5, -5000, null);
                }
                ceTXybVl();
                break;
            case 6:
                this.ivfTYNl.mTWLV(true);
                if (n1vNRFSd.eLbhX59K() == -6) {
                    myMyVU(EnumC1620RFQ3AA8.NETWORK_ERROR, n1vNRFSd.eLbhX59K(), n1vNRFSd.toString());
                } else if (n1vNRFSd.eLbhX59K() == -10) {
                    myMyVU(EnumC1620RFQ3AA8.INSUFFICIENT_STORAGE, n1vNRFSd.eLbhX59K(), n1vNRFSd.toString());
                } else if (n1vNRFSd.eLbhX59K() == -2) {
                    myMyVU(EnumC1620RFQ3AA8.MODULE_UNAVAILABLE, n1vNRFSd.eLbhX59K(), n1vNRFSd.toString());
                } else if (n1vNRFSd.eLbhX59K() == -5) {
                    myMyVU(EnumC1620RFQ3AA8.API_NOT_AVAILABLE, n1vNRFSd.eLbhX59K(), n1vNRFSd.toString());
                } else if (n1vNRFSd.oZ7qYn() == -1) {
                    d3penA(true);
                    myMyVU(EnumC1620RFQ3AA8.SERVICE_DIED, n1vNRFSd.eLbhX59K(), n1vNRFSd.toString());
                } else {
                    myMyVU(EnumC1620RFQ3AA8.OTHER, n1vNRFSd.eLbhX59K(), n1vNRFSd.toString());
                }
                for (String str4 : n1vNRFSd.osx7Pl0E()) {
                    Iterator it6 = this.aXYSYCVY.iterator();
                    while (it6.hasNext()) {
                        ((AAnYcst) it6.next()).wbdsoq(str4);
                    }
                    p197gd.N1vNRFSd.rjljd6i(this.eszJ2B0a, str4, 6, n1vNRFSd.eLbhX59K(), n1vNRFSd.toString());
                }
                break;
            case 7:
                this.ivfTYNl.mTWLV(true);
                this.ivfTYNl.bsO5Vo(this.eszJ2B0a.getString(R.string.lbl_cancelled));
                for (String str5 : n1vNRFSd.osx7Pl0E()) {
                    Iterator it7 = this.aXYSYCVY.iterator();
                    while (it7.hasNext()) {
                        ((AAnYcst) it7.next()).jHZuq(str5);
                    }
                }
                this.ivfTYNl.n84TFkA9(7);
                this.ivfTYNl.rJCQt16(n1vNRFSd.toString());
                p197gd.N1vNRFSd.oZ7qYn(this.eszJ2B0a, this.ivfTYNl, false);
                this.osx7Pl0E.remove(this.ivfTYNl.osx7Pl0E());
                ceTXybVl();
                break;
            case 8:
                WeakReference weakReference = this.dUI84;
                if (weakReference == null || weakReference.get() == null) {
                    q1ORKN();
                } else {
                    try {
                        this.oZ7qYn.dUI84(n1vNRFSd, (Activity) this.dUI84.get(), 100);
                    } catch (IntentSender.SendIntentException e11) {
                        e11.getMessage();
                    }
                }
                this.ivfTYNl.n84TFkA9(8);
                this.ivfTYNl.rJCQt16(n1vNRFSd.toString());
                p197gd.N1vNRFSd.oZ7qYn(this.eszJ2B0a, this.ivfTYNl, false);
                break;
        }
    }

    public final void ceTXybVl() {
        this.zDWsfFRp = false;
        this.eLbhX59K = null;
        new Handler().postDelayed(new Runnable() { // from class: gd.XR9Xco
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.wtGiK9b();
            }
        }, 1000L);
    }

    public final void d3penA(final boolean z10) {
        try {
            this.oZ7qYn.ivfTYNl().addOnCompleteListener(new OnCompleteListener() { // from class: gd.Jg4Z0Io9
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.njNibPNp.jdF33N(z10, task);
                }
            });
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final /* synthetic */ void eImdmIyv(Integer num) {
        qLLw0g();
        gA0EO("onSuccess");
        this.ivfTYNl.jAM6dcNA(true);
        this.ivfTYNl.rtsRj(num.intValue());
        this.ivfTYNl.bsO5Vo(this.eszJ2B0a.getString(R.string.msg_request_started_but_not_download));
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).pRC4y(this.eLbhX59K);
        }
    }

    public final /* synthetic */ void eTQUrp(Exception exc) {
        qLLw0g();
        int errorCode = exc instanceof fe6rs.MY3jR ? ((fe6rs.MY3jR) exc).getErrorCode() : -5000;
        gA0EO("onFailure:: errorCode: " + errorCode);
        this.ivfTYNl.mTWLV(true);
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        this.ivfTYNl.n84TFkA9(6);
        this.ivfTYNl.yxejkub(errorCode);
        this.ivfTYNl.rJCQt16(stringWriter.toString());
        p197gd.N1vNRFSd.oZ7qYn(this.eszJ2B0a, this.ivfTYNl, true);
        if (errorCode == -10) {
            this.ivfTYNl.bsO5Vo(net.one97.paytm.dynamicModule.LNd998w.eszJ2B0a(this.eszJ2B0a, EnumC1620RFQ3AA8.INSUFFICIENT_STORAGE));
            Iterator it2 = this.aXYSYCVY.iterator();
            while (it2.hasNext()) {
                ((AAnYcst) it2.next()).lOS5q(this.eLbhX59K, EnumC1620RFQ3AA8.INSUFFICIENT_STORAGE, errorCode, stringWriter.toString());
            }
            return;
        }
        if (errorCode != -9) {
            if (errorCode == -7) {
                Iterator it3 = this.aXYSYCVY.iterator();
                while (it3.hasNext()) {
                    ((AAnYcst) it3.next()).lOS5q(this.eLbhX59K, EnumC1620RFQ3AA8.ACCESS_DENIED, errorCode, stringWriter.toString());
                }
                return;
            }
            if (errorCode == -6) {
                this.ivfTYNl.bsO5Vo(net.one97.paytm.dynamicModule.LNd998w.eszJ2B0a(this.eszJ2B0a, EnumC1620RFQ3AA8.NETWORK_ERROR));
                Iterator it4 = this.aXYSYCVY.iterator();
                while (it4.hasNext()) {
                    ((AAnYcst) it4.next()).lOS5q(this.eLbhX59K, EnumC1620RFQ3AA8.NETWORK_ERROR, errorCode, stringWriter.toString());
                }
                return;
            }
            if (errorCode == -5) {
                Iterator it5 = this.aXYSYCVY.iterator();
                while (it5.hasNext()) {
                    ((AAnYcst) it5.next()).lOS5q(this.eLbhX59K, EnumC1620RFQ3AA8.API_NOT_AVAILABLE, errorCode, stringWriter.toString());
                }
            } else if (errorCode == -2) {
                Iterator it6 = this.aXYSYCVY.iterator();
                while (it6.hasNext()) {
                    ((AAnYcst) it6.next()).lOS5q(this.eLbhX59K, EnumC1620RFQ3AA8.MODULE_UNAVAILABLE, errorCode, stringWriter.toString());
                }
            } else if (errorCode == -1) {
                d3penA(false);
                myMyVU(EnumC1620RFQ3AA8.SERVICE_DIED, errorCode, stringWriter.toString());
            } else {
                this.ivfTYNl.bsO5Vo(net.one97.paytm.dynamicModule.LNd998w.eszJ2B0a(this.eszJ2B0a, EnumC1620RFQ3AA8.OTHER));
                Iterator it7 = this.aXYSYCVY.iterator();
                while (it7.hasNext()) {
                    ((AAnYcst) it7.next()).lOS5q(this.eLbhX59K, EnumC1620RFQ3AA8.OTHER, errorCode, stringWriter.toString());
                }
            }
        }
    }

    public void egsKh(AAnYcst aAnYcst) {
        if (this.aXYSYCVY.contains(aAnYcst)) {
            return;
        }
        this.aXYSYCVY.add(aAnYcst);
    }

    public void f4bPf(Context context, String str, int i10, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{"dd.feedback@paytm.com"});
        intent.putExtra("android.intent.extra.SUBJECT", "Error Report for " + str);
        intent.putExtra("android.intent.extra.TEXT", "PS: Please don't change the subject line.\n\nError Details:\nModule: " + str + "\nError code: " + i10 + "\nStorage available: " + p189g5.AAnYcst.ivfTYNl() + "%\nAppVersion: " + Lx1jI.aNB31q(context) + "\nOS Version: " + Lx1jI.wzitIAJ8() + "\nBrand Model :" + p497q7.LNd998w.rtsRj() + "\nException : " + str2 + "\n");
        intent.setType(SFMiYa.EMAIL_TYPE_FOR_INTENT);
        try {
            context.startActivity(Intent.createChooser(intent, "Send email using..."));
        } catch (ActivityNotFoundException e10) {
            e10.getMessage();
        }
    }

    public void fk0tr(Context context) {
        try {
            String packageName = context.getPackageName();
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + packageName)));
            } catch (ActivityNotFoundException unused) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + packageName)));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final /* synthetic */ void jdF33N(boolean z10, Task task) {
        if (task.jAM6dcNA()) {
            for (N1vNRFSd n1vNRFSd : (List) task.uYRSwDm()) {
                if (n1vNRFSd.rjljd6i() == 2) {
                    this.oZ7qYn.zDWsfFRp(n1vNRFSd.oZ7qYn()).oZ7qYn(new MY3jR());
                } else if (z10) {
                    this.oZ7qYn.zDWsfFRp(n1vNRFSd.oZ7qYn());
                }
            }
        }
    }

    public final /* synthetic */ void mK94T(Task task) {
        try {
            gA0EO("onComplete" + task.uYRSwDm());
        } catch (Exception e10) {
            e10.getMessage();
            gA0EO("onComplete" + e10.getMessage());
            gA0EO("exception in oncomplete");
        }
    }

    public ArrayList mTWLV() {
        ArrayList arrayList = new ArrayList();
        for (String str : this.osx7Pl0E) {
            if (!this.eszJ2B0a.getString(R.string.app_name).equalsIgnoreCase(str)) {
                arrayList.add(new U080F(str));
            }
        }
        gA0EO("returning items :; " + arrayList + "returning items size:; " + arrayList.size());
        return arrayList;
    }

    public final void myMyVU(EnumC1620RFQ3AA8 enumC1620RFQ3AA8, int i10, String str) {
        this.ivfTYNl.bsO5Vo(net.one97.paytm.dynamicModule.LNd998w.eszJ2B0a(this.eszJ2B0a, enumC1620RFQ3AA8));
        Iterator it2 = this.aXYSYCVY.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).lOS5q(this.eLbhX59K, enumC1620RFQ3AA8, i10, str);
        }
    }

    /* JADX INFO: renamed from: n84TFkA9, reason: merged with bridge method [inline-methods] */
    public final void wtGiK9b() {
        this.oZ7qYn.ivfTYNl().addOnCompleteListener(new OnCompleteListener() { // from class: gd.Gyx10a
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.njNibPNp.nyeBEo(task);
            }
        });
    }

    public final /* synthetic */ void nyeBEo(Task task) {
        if (!task.jAM6dcNA()) {
            oyaOvpOs();
            return;
        }
        for (N1vNRFSd n1vNRFSd : (List) task.uYRSwDm()) {
            if (n1vNRFSd.rjljd6i() == 2) {
                try {
                    for (String str : n1vNRFSd.osx7Pl0E()) {
                        Iterator it2 = this.aXYSYCVY.iterator();
                        while (it2.hasNext()) {
                            ((AAnYcst) it2.next()).mMP995(str, 0);
                        }
                    }
                    return;
                } catch (Exception e10) {
                    e10.getMessage();
                    return;
                }
            }
        }
        oyaOvpOs();
    }

    public final void oyaOvpOs() {
        gA0EO("mDeque size: " + this.osx7Pl0E.size());
        gA0EO("isAnyActiveSession: " + this.zDWsfFRp);
        if (this.osx7Pl0E.isEmpty() || this.zDWsfFRp) {
            return;
        }
        this.zDWsfFRp = true;
        this.eLbhX59K = (String) this.osx7Pl0E.peek();
        gA0EO("Now Active: " + this.eLbhX59K);
        this.ivfTYNl = new U080F(this.eLbhX59K);
        if (!p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            gA0EO("isNetworkAvailable: false");
            this.ivfTYNl.mTWLV(true);
            this.ivfTYNl.bsO5Vo(net.one97.paytm.dynamicModule.LNd998w.eszJ2B0a(this.eszJ2B0a, EnumC1620RFQ3AA8.NETWORK_ERROR));
            Iterator it2 = this.aXYSYCVY.iterator();
            while (it2.hasNext()) {
                ((AAnYcst) it2.next()).lOS5q(this.eLbhX59K, EnumC1620RFQ3AA8.NETWORK_ERROR, -6, "No Internet Connection...!!!");
            }
            return;
        }
        if (bsO5Vo(this.eLbhX59K)) {
            Iterator it3 = this.aXYSYCVY.iterator();
            while (it3.hasNext()) {
                ((AAnYcst) it3.next()).wbdsoq(this.eLbhX59K);
            }
            gA0EO("Module is already installed returning");
            ceTXybVl();
            return;
        }
        fe6rs.LNd998w.MY3jR mY3jRELbhX59K = fe6rs.LNd998w.eLbhX59K();
        ArrayList<String> arrayListIvfTYNl = p197gd.N1vNRFSd.ivfTYNl(this.eLbhX59K);
        if (arrayListIvfTYNl != null && !arrayListIvfTYNl.isEmpty()) {
            for (String str : arrayListIvfTYNl) {
                if (!bsO5Vo(str)) {
                    mY3jRELbhX59K.eszJ2B0a(str);
                }
            }
        }
        for (String str2 : this.osx7Pl0E) {
            gA0EO("from queue: " + str2);
            if (bsO5Vo(str2)) {
                this.osx7Pl0E.remove(str2);
                Iterator it4 = this.aXYSYCVY.iterator();
                while (it4.hasNext()) {
                    ((AAnYcst) it4.next()).wbdsoq(str2);
                }
            } else {
                mY3jRELbhX59K.eszJ2B0a(str2);
                p197gd.N1vNRFSd.rjljd6i(this.eszJ2B0a, str2, -5000, -5000, null);
                gA0EO("Adding Module queue: " + str2);
            }
        }
        gA0EO("queue size: " + this.osx7Pl0E.size());
        this.oZ7qYn.osx7Pl0E(mY3jRELbhX59K.aXYSYCVY()).oZ7qYn(new OnSuccessListener() { // from class: gd.O5Z56VT6
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                this.eszJ2B0a.eImdmIyv((Integer) obj);
            }
        }).addOnCompleteListener(new OnCompleteListener() { // from class: gd.AXWzg4r
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.njNibPNp.mK94T(task);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: gd.JmXmcSi
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.eszJ2B0a.eTQUrp(exc);
            }
        });
    }

    public final void q1ORKN() {
        gA0EO("checkAndCancelExistingSessions");
        this.oZ7qYn.zDWsfFRp(this.ivfTYNl.dUI84()).oZ7qYn(new OnSuccessListener() { // from class: gd.H8UuVVi
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                RFQ3AA8.oZ7qYn((Void) obj);
            }
        }).ivfTYNl(new OnFailureListener() { // from class: gd.LksRT6
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                this.eszJ2B0a.sMxPLer(exc);
            }
        });
    }

    public final void qLLw0g() {
        Handler handler = this.rjljd6i;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.rjljd6i = null;
        }
    }

    public Set rJCQt16() {
        return this.oZ7qYn.oZ7qYn();
    }

    public final void rtsRj() {
        fe6rs.AAnYcst aAnYcstEszJ2B0a = fe6rs.RFQ3AA8.eszJ2B0a(this.eszJ2B0a);
        this.oZ7qYn = aAnYcstEszJ2B0a;
        aAnYcstEszJ2B0a.eszJ2B0a(new XbU7b() { // from class: gd.NUIvmoc
            @Override // nmla0hp.MY3jR
            public final void eszJ2B0a(Object obj) {
                this.eszJ2B0a.c1pvtY((N1vNRFSd) obj);
            }
        });
    }

    public final /* synthetic */ void sMxPLer(Exception exc) {
        gA0EO("cancelInstall - onFailure: " + exc.getMessage());
        exc.getMessage();
    }

    public void sgXstV(String str, Activity activity) {
        this.dUI84 = new WeakReference(activity);
        zPJpxWz(str, true);
        this.zDWsfFRp = false;
        wtGiK9b();
    }

    public void uTIfLNK0(String str) {
        if (this.oZ7qYn.oZ7qYn().contains(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        this.oZ7qYn.eLbhX59K(arrayList);
    }

    public void uYRSwDm(ArrayList arrayList) {
        this.oZ7qYn.eLbhX59K(arrayList);
    }

    public void ydGaB1bU(ArrayList arrayList, Activity activity) {
        this.dUI84 = new WeakReference(activity);
        if (p497q7.LNd998w.dhljW(this.eszJ2B0a)) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                zPJpxWz((String) it2.next(), false);
            }
            wtGiK9b();
        }
    }

    public void yxejkub(String str) {
        if (this.oZ7qYn.oZ7qYn().contains(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            this.oZ7qYn.aXYSYCVY(arrayList);
        }
    }

    public void z3luKc(Context context) {
        try {
            context.startActivity(new Intent("android.settings.INTERNAL_STORAGE_SETTINGS"));
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public final void zPJpxWz(String str, boolean z10) {
        if (this.oZ7qYn.oZ7qYn().contains(str) || str.equalsIgnoreCase(this.eLbhX59K)) {
            return;
        }
        if (this.osx7Pl0E.contains(str)) {
            if (z10) {
                this.osx7Pl0E.remove(str);
                this.osx7Pl0E.addFirst(str);
                return;
            }
            return;
        }
        if (z10) {
            this.osx7Pl0E.addFirst(str);
        } else {
            this.osx7Pl0E.addLast(str);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements OnSuccessListener {
        public MY3jR() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    public static /* synthetic */ void oZ7qYn(Void r10) {
    }

    public final void gA0EO(String str) {
    }
}
