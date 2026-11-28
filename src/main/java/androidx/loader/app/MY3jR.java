package androidx.loader.app;

import android.os.Bundle;
import androidx.lifecycle.RkdvoZ;
import androidx.lifecycle.VaiTyLF;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import pefphh2.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: androidx.loader.app.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public interface InterfaceC0617MY3jR {
        void ax4dV(RFQ3AA8 rfq3aa8, Object obj);

        RFQ3AA8 oG3PNj(int i10, Bundle bundle);

        void pYrsb(RFQ3AA8 rfq3aa8);
    }

    public static MY3jR aXYSYCVY(RkdvoZ rkdvoZ) {
        return new LoaderManagerImpl(rkdvoZ, ((VaiTyLF) rkdvoZ).getViewModelStore());
    }

    public abstract RFQ3AA8 eLbhX59K(int i10);

    public abstract void eszJ2B0a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract void ivfTYNl();

    public abstract RFQ3AA8 osx7Pl0E(int i10, Bundle bundle, InterfaceC0617MY3jR interfaceC0617MY3jR);

    public abstract RFQ3AA8 zDWsfFRp(int i10, Bundle bundle, InterfaceC0617MY3jR interfaceC0617MY3jR);
}
