package p269io.reactivex.rxjava3.internal.util;

import Qa.VI3TfJlk;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public enum W7Cnq5 {
    COMPLETE;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Throwable f3843e;

        public AAnYcst(Throwable th2) {
            this.f3843e = th2;
        }

        public boolean equals(Object obj) {
            if (obj instanceof AAnYcst) {
                return Objects.equals(this.f3843e, ((AAnYcst) obj).f3843e);
            }
            return false;
        }

        public int hashCode() {
            return this.f3843e.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f3843e + "]";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        final Ra.RFQ3AA8 upstream;

        public MY3jR(Ra.RFQ3AA8 rfq3aa8) {
            this.upstream = rfq3aa8;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.upstream + "]";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        final ju.RFQ3AA8 upstream;

        public RFQ3AA8(ju.RFQ3AA8 rfq3aa8) {
            this.upstream = rfq3aa8;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.upstream + "]";
        }
    }

    public static <T> boolean accept(Object obj, ju.AAnYcst aAnYcst) {
        if (obj == COMPLETE) {
            aAnYcst.onComplete();
            return true;
        }
        if (obj instanceof AAnYcst) {
            aAnYcst.onError(((AAnYcst) obj).f3843e);
            return true;
        }
        aAnYcst.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, ju.AAnYcst aAnYcst) {
        if (obj == COMPLETE) {
            aAnYcst.onComplete();
            return true;
        }
        if (obj instanceof AAnYcst) {
            aAnYcst.onError(((AAnYcst) obj).f3843e);
            return true;
        }
        if (obj instanceof RFQ3AA8) {
            aAnYcst.onSubscribe(((RFQ3AA8) obj).upstream);
            return false;
        }
        aAnYcst.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(Ra.RFQ3AA8 rfq3aa8) {
        return new MY3jR(rfq3aa8);
    }

    public static Object error(Throwable th2) {
        return new AAnYcst(th2);
    }

    public static Ra.RFQ3AA8 getDisposable(Object obj) {
        return ((MY3jR) obj).upstream;
    }

    public static Throwable getError(Object obj) {
        return ((AAnYcst) obj).f3843e;
    }

    public static ju.RFQ3AA8 getSubscription(Object obj) {
        return ((RFQ3AA8) obj).upstream;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof MY3jR;
    }

    public static boolean isError(Object obj) {
        return obj instanceof AAnYcst;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof RFQ3AA8;
    }

    public static Object subscription(ju.RFQ3AA8 rfq3aa8) {
        return new RFQ3AA8(rfq3aa8);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, VI3TfJlk vI3TfJlk) {
        if (obj == COMPLETE) {
            vI3TfJlk.onComplete();
            return true;
        }
        if (obj instanceof AAnYcst) {
            vI3TfJlk.onError(((AAnYcst) obj).f3843e);
            return true;
        }
        vI3TfJlk.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, VI3TfJlk vI3TfJlk) {
        if (obj == COMPLETE) {
            vI3TfJlk.onComplete();
            return true;
        }
        if (obj instanceof AAnYcst) {
            vI3TfJlk.onError(((AAnYcst) obj).f3843e);
            return true;
        }
        if (obj instanceof MY3jR) {
            vI3TfJlk.onSubscribe(((MY3jR) obj).upstream);
            return false;
        }
        vI3TfJlk.onNext(obj);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t10) {
        return t10;
    }
}
