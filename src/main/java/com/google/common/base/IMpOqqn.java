package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class IMpOqqn {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements RkdvoZ {
        public static final RkdvoZ zYD7SXW6 = new RkdvoZ() { // from class: com.google.common.base.PGzD6265
            @Override // com.google.common.base.RkdvoZ
            public final Object get() {
                return IMpOqqn.AAnYcst.eszJ2B0a();
            }
        };
        public Object gmzPK;
        public final Object njNibPNp = new Object();
        public volatile RkdvoZ vo5p9AUA;

        public AAnYcst(RkdvoZ rkdvoZ) {
            this.vo5p9AUA = (RkdvoZ) O5Z56VT6.uYRSwDm(rkdvoZ);
        }

        public static /* synthetic */ Void eszJ2B0a() {
            throw new IllegalStateException();
        }

        @Override // com.google.common.base.RkdvoZ
        public Object get() {
            RkdvoZ rkdvoZ = this.vo5p9AUA;
            RkdvoZ rkdvoZ2 = zYD7SXW6;
            if (rkdvoZ != rkdvoZ2) {
                synchronized (this.njNibPNp) {
                    try {
                        if (this.vo5p9AUA != rkdvoZ2) {
                            Object obj = this.vo5p9AUA.get();
                            this.gmzPK = obj;
                            this.vo5p9AUA = rkdvoZ2;
                            return obj;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return Bv3FS.eszJ2B0a(this.gmzPK);
        }

        public String toString() {
            Object obj = this.vo5p9AUA;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (obj == zYD7SXW6) {
                obj = "<supplier that returned " + this.gmzPK + ">";
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements RkdvoZ, Serializable {
        private static final long serialVersionUID = 0;
        final RkdvoZ delegate;
        volatile transient boolean initialized;
        private transient Object lock = new Object();
        transient Object value;

        public MY3jR(RkdvoZ rkdvoZ) {
            this.delegate = (RkdvoZ) O5Z56VT6.uYRSwDm(rkdvoZ);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.lock = new Object();
        }

        @Override // com.google.common.base.RkdvoZ
        public Object get() {
            if (!this.initialized) {
                synchronized (this.lock) {
                    try {
                        if (!this.initialized) {
                            Object obj = this.delegate.get();
                            this.value = obj;
                            this.initialized = true;
                            return obj;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return Bv3FS.eszJ2B0a(this.value);
        }

        public String toString() {
            Object obj;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Suppliers.memoize(");
            if (this.initialized) {
                obj = "<supplier that returned " + this.value + ">";
            } else {
                obj = this.delegate;
            }
            sb2.append(obj);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements RkdvoZ, Serializable {
        private static final long serialVersionUID = 0;
        final Object instance;

        public RFQ3AA8(Object obj) {
            this.instance = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof RFQ3AA8) {
                return VVpVRy.eszJ2B0a(this.instance, ((RFQ3AA8) obj).instance);
            }
            return false;
        }

        @Override // com.google.common.base.RkdvoZ
        public Object get() {
            return this.instance;
        }

        public int hashCode() {
            return VVpVRy.aXYSYCVY(this.instance);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.instance + ")";
        }
    }

    public static RkdvoZ aXYSYCVY(Object obj) {
        return new RFQ3AA8(obj);
    }

    public static RkdvoZ eszJ2B0a(RkdvoZ rkdvoZ) {
        if ((rkdvoZ instanceof AAnYcst) || (rkdvoZ instanceof MY3jR)) {
            return rkdvoZ;
        }
        return rkdvoZ instanceof Serializable ? new MY3jR(rkdvoZ) : new AAnYcst(rkdvoZ);
    }
}
