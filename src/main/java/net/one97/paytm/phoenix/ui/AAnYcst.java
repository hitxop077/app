package net.one97.paytm.phoenix.ui;

import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.data.PhoenixLoaderUIConfig;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface AAnYcst {

    /* JADX INFO: renamed from: net.one97.paytm.phoenix.ui.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C1840AAnYcst implements AAnYcst {
        public final PhoenixLoaderUIConfig eszJ2B0a;

        public C1840AAnYcst(PhoenixLoaderUIConfig loaderUIConfig) {
            Intrinsics.checkNotNullParameter(loaderUIConfig, "loaderUIConfig");
            this.eszJ2B0a = loaderUIConfig;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C1840AAnYcst) && Intrinsics.areEqual(this.eszJ2B0a, ((C1840AAnYcst) obj).eszJ2B0a);
        }

        public final PhoenixLoaderUIConfig eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Start(loaderUIConfig=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements AAnYcst {
        public final String aXYSYCVY;
        public final PhoenixLoaderUIConfig eLbhX59K;
        public final FileInputStream eszJ2B0a;

        public LNd998w(FileInputStream fileInputStream, String uri, PhoenixLoaderUIConfig loaderUIConfig) {
            Intrinsics.checkNotNullParameter(fileInputStream, "fileInputStream");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(loaderUIConfig, "loaderUIConfig");
            this.eszJ2B0a = fileInputStream;
            this.aXYSYCVY = uri;
            this.eLbhX59K = loaderUIConfig;
        }

        public final PhoenixLoaderUIConfig aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final String eLbhX59K() {
            return this.aXYSYCVY;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LNd998w)) {
                return false;
            }
            LNd998w lNd998w = (LNd998w) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, lNd998w.eLbhX59K);
        }

        public final FileInputStream eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode();
        }

        public String toString() {
            return "TransitionLoader(fileInputStream=" + this.eszJ2B0a + ", uri=" + this.aXYSYCVY + ", loaderUIConfig=" + this.eLbhX59K + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements AAnYcst {
        public final net.one97.paytm.phoenix.error.MY3jR eszJ2B0a;

        public MY3jR(net.one97.paytm.phoenix.error.MY3jR errorData) {
            Intrinsics.checkNotNullParameter(errorData, "errorData");
            this.eszJ2B0a = errorData;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof MY3jR) && Intrinsics.areEqual(this.eszJ2B0a, ((MY3jR) obj).eszJ2B0a);
        }

        public final net.one97.paytm.phoenix.error.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }

        public String toString() {
            return "Error(errorData=" + this.eszJ2B0a + ")";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class RFQ3AA8 implements AAnYcst {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RFQ3AA8);
        }

        public int hashCode() {
            return -1196366779;
        }

        public String toString() {
            return "Stop";
        }
    }
}
