package aedbszp;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public static MY3jR dUI84;
    public static final Object osx7Pl0E = new Object();
    public final Context eszJ2B0a;
    public final Handler ivfTYNl;
    public final HashMap aXYSYCVY = new HashMap();
    public final HashMap eLbhX59K = new HashMap();
    public final ArrayList zDWsfFRp = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final ArrayList aXYSYCVY;
        public final Intent eszJ2B0a;

        public AAnYcst(Intent intent, ArrayList arrayList) {
            this.eszJ2B0a = intent;
            this.aXYSYCVY = arrayList;
        }
    }

    /* JADX INFO: renamed from: aedbszp.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class HandlerC0272MY3jR extends Handler {
        public HandlerC0272MY3jR(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                MY3jR.this.eszJ2B0a();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final BroadcastReceiver aXYSYCVY;
        public boolean eLbhX59K;
        public final IntentFilter eszJ2B0a;
        public boolean zDWsfFRp;

        public RFQ3AA8(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.eszJ2B0a = intentFilter;
            this.aXYSYCVY = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.aXYSYCVY);
            sb2.append(" filter=");
            sb2.append(this.eszJ2B0a);
            if (this.zDWsfFRp) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    public MY3jR(Context context) {
        this.eszJ2B0a = context;
        this.ivfTYNl = new HandlerC0272MY3jR(context.getMainLooper());
    }

    public static MY3jR aXYSYCVY(Context context) {
        MY3jR mY3jR;
        synchronized (osx7Pl0E) {
            try {
                if (dUI84 == null) {
                    dUI84 = new MY3jR(context.getApplicationContext());
                }
                mY3jR = dUI84;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
    }

    public void eLbhX59K(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.aXYSYCVY) {
            try {
                RFQ3AA8 rfq3aa8 = new RFQ3AA8(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.aXYSYCVY.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.aXYSYCVY.put(broadcastReceiver, arrayList);
                }
                arrayList.add(rfq3aa8);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList arrayList2 = (ArrayList) this.eLbhX59K.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.eLbhX59K.put(action, arrayList2);
                    }
                    arrayList2.add(rfq3aa8);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void eszJ2B0a() {
        int size;
        AAnYcst[] aAnYcstArr;
        while (true) {
            synchronized (this.aXYSYCVY) {
                try {
                    size = this.zDWsfFRp.size();
                    if (size <= 0) {
                        return;
                    }
                    aAnYcstArr = new AAnYcst[size];
                    this.zDWsfFRp.toArray(aAnYcstArr);
                    this.zDWsfFRp.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                AAnYcst aAnYcst = aAnYcstArr[i10];
                int size2 = aAnYcst.aXYSYCVY.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) aAnYcst.aXYSYCVY.get(i11);
                    if (!rfq3aa8.zDWsfFRp) {
                        rfq3aa8.aXYSYCVY.onReceive(this.eszJ2B0a, aAnYcst.eszJ2B0a);
                    }
                }
            }
        }
    }

    public void ivfTYNl(Intent intent) {
        if (zDWsfFRp(intent)) {
            eszJ2B0a();
        }
    }

    public void osx7Pl0E(BroadcastReceiver broadcastReceiver) {
        synchronized (this.aXYSYCVY) {
            try {
                ArrayList arrayList = (ArrayList) this.aXYSYCVY.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    RFQ3AA8 rfq3aa8 = (RFQ3AA8) arrayList.get(size);
                    rfq3aa8.zDWsfFRp = true;
                    for (int i10 = 0; i10 < rfq3aa8.eszJ2B0a.countActions(); i10++) {
                        String action = rfq3aa8.eszJ2B0a.getAction(i10);
                        ArrayList arrayList2 = (ArrayList) this.eLbhX59K.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                RFQ3AA8 rfq3aa9 = (RFQ3AA8) arrayList2.get(size2);
                                if (rfq3aa9.aXYSYCVY == broadcastReceiver) {
                                    rfq3aa9.zDWsfFRp = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.eLbhX59K.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean zDWsfFRp(Intent intent) {
        int iMatch;
        synchronized (this.aXYSYCVY) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.eszJ2B0a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) this.eLbhX59K.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        RFQ3AA8 rfq3aa8 = (RFQ3AA8) arrayList.get(i10);
                        if (z10) {
                            Objects.toString(rfq3aa8.eszJ2B0a);
                        }
                        if (!rfq3aa8.eLbhX59K && (iMatch = rfq3aa8.eszJ2B0a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z10) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(rfq3aa8);
                            rfq3aa8.eLbhX59K = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((RFQ3AA8) arrayList2.get(i11)).eLbhX59K = false;
                        }
                        this.zDWsfFRp.add(new AAnYcst(intent, arrayList2));
                        if (!this.ivfTYNl.hasMessages(1)) {
                            this.ivfTYNl.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
