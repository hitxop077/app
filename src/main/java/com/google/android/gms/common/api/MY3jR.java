package com.google.android.gms.common.api;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR {
    public final W7Cnq5 aXYSYCVY;
    public final String eLbhX59K;
    public final AbstractC0848MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        public static final C0847MY3jR yxejkub = new C0847MY3jR(null);

        /* JADX INFO: renamed from: com.google.android.gms.common.api.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0847MY3jR implements LNd998w {
            public /* synthetic */ C0847MY3jR(U080F u080f) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.common.api.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AbstractC0848MY3jR extends N1vNRFSd {
        public XbU7b eLbhX59K(Context context, Looper looper, f5zilcb.LNd998w lNd998w, Object obj, com.google.android.gms.common.api.N1vNRFSd.AAnYcst aAnYcst, com.google.android.gms.common.api.N1vNRFSd.RFQ3AA8 rfq3aa8) {
            return zDWsfFRp(context, looper, lNd998w, obj, aAnYcst, rfq3aa8);
        }

        public XbU7b zDWsfFRp(Context context, Looper looper, f5zilcb.LNd998w lNd998w, Object obj, jcwfs78.N1vNRFSd n1vNRFSd, jcwfs78.SFMiYa sFMiYa) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class N1vNRFSd {
        public int aXYSYCVY() {
            return IntCompanionObject.MAX_VALUE;
        }

        public List eszJ2B0a(Object obj) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b extends AAnYcst {
        void aXYSYCVY();

        boolean dUI84();

        boolean eLbhX59K();

        boolean eszJ2B0a();

        boolean ivfTYNl();

        boolean jAM6dcNA();

        String mTWLV();

        String n84TFkA9();

        void oyaOvpOs(f5zilcb.RFQ3AA8.InterfaceC1364RFQ3AA8 interfaceC1364RFQ3AA8);

        int q1ORKN();

        void qLLw0g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        void rJCQt16(f5zilcb.RFQ3AA8.N1vNRFSd n1vNRFSd);

        Set rjljd6i();

        Feature[] rtsRj();

        Intent uYRSwDm();

        void zDWsfFRp(String str);

        void zPJpxWz(com.google.android.gms.common.internal.AAnYcst aAnYcst, Set set);
    }

    public MY3jR(String str, AbstractC0848MY3jR abstractC0848MY3jR, W7Cnq5 w7Cnq5) {
        f5zilcb.VVpVRy.uYRSwDm(abstractC0848MY3jR, "Cannot construct an Api with a null ClientBuilder");
        f5zilcb.VVpVRy.uYRSwDm(w7Cnq5, "Cannot construct an Api with a null ClientKey");
        this.eLbhX59K = str;
        this.eszJ2B0a = abstractC0848MY3jR;
        this.aXYSYCVY = w7Cnq5;
    }

    public final RFQ3AA8 aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final N1vNRFSd eLbhX59K() {
        return this.eszJ2B0a;
    }

    public final AbstractC0848MY3jR eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final String zDWsfFRp() {
        return this.eLbhX59K;
    }
}
