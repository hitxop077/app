package com.google.gsonhtcfix.internal;

import com.google.gsonhtcfix.U080F;
import com.google.gsonhtcfix.VI3TfJlk;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w implements VI3TfJlk, Cloneable {
    public static final LNd998w vskcqLTQ = new LNd998w();
    public List fdmP9GD;
    public List xINpNt2d;
    public boolean zYD7SXW6;
    public double njNibPNp = -1.0d;
    public int vo5p9AUA = 136;
    public boolean gmzPK = true;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends U080F {
        public final /* synthetic */ boolean aXYSYCVY;
        public final /* synthetic */ boolean eLbhX59K;
        public U080F eszJ2B0a;
        public final /* synthetic */ p641v0.MY3jR ivfTYNl;
        public final /* synthetic */ com.google.gsonhtcfix.LNd998w zDWsfFRp;

        public MY3jR(boolean z10, boolean z11, com.google.gsonhtcfix.LNd998w lNd998w, p641v0.MY3jR mY3jR) {
            this.aXYSYCVY = z10;
            this.eLbhX59K = z11;
            this.zDWsfFRp = lNd998w;
            this.ivfTYNl = mY3jR;
        }

        @Override // com.google.gsonhtcfix.U080F
        public void aXYSYCVY(p670w0.MY3jR mY3jR, Object obj) throws IOException {
            if (this.eLbhX59K) {
                mY3jR.rJCQt16();
            } else {
                eLbhX59K().aXYSYCVY(mY3jR, obj);
            }
        }

        public final U080F eLbhX59K() {
            U080F u080f = this.eszJ2B0a;
            if (u080f != null) {
                return u080f;
            }
            U080F u080fDUI84 = this.zDWsfFRp.dUI84(LNd998w.this, this.ivfTYNl);
            this.eszJ2B0a = u080fDUI84;
            return u080fDUI84;
        }
    }

    public LNd998w() {
        List list = Collections.EMPTY_LIST;
        this.xINpNt2d = list;
        this.fdmP9GD = list;
    }

    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LNd998w clone() {
        try {
            return (LNd998w) super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new AssertionError();
        }
    }

    public boolean eLbhX59K(Class cls, boolean z10) {
        if (this.njNibPNp != -1.0d && !uTIfLNK0((p580t0.RFQ3AA8) cls.getAnnotation(p580t0.RFQ3AA8.class), (p580t0.LNd998w) cls.getAnnotation(p580t0.LNd998w.class))) {
            return true;
        }
        if ((!this.gmzPK && osx7Pl0E(cls)) || ivfTYNl(cls)) {
            return true;
        }
        Iterator it2 = (z10 ? this.xINpNt2d : this.fdmP9GD).iterator();
        if (!it2.hasNext()) {
            return false;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        throw null;
    }

    @Override // com.google.gsonhtcfix.VI3TfJlk
    public U080F eszJ2B0a(com.google.gsonhtcfix.LNd998w lNd998w, p641v0.MY3jR mY3jR) {
        Class clsELbhX59K = mY3jR.eLbhX59K();
        boolean zELbhX59K = eLbhX59K(clsELbhX59K, true);
        boolean zELbhX59K2 = eLbhX59K(clsELbhX59K, false);
        if (zELbhX59K || zELbhX59K2) {
            return new MY3jR(zELbhX59K2, zELbhX59K, lNd998w, mY3jR);
        }
        return null;
    }

    public final boolean ivfTYNl(Class cls) {
        if (Enum.class.isAssignableFrom(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    public final boolean oZ7qYn(Class cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    public final boolean osx7Pl0E(Class cls) {
        return cls.isMemberClass() && !oZ7qYn(cls);
    }

    public final boolean rjljd6i(p580t0.RFQ3AA8 rfq3aa8) {
        return rfq3aa8 == null || rfq3aa8.value() <= this.njNibPNp;
    }

    public final boolean uTIfLNK0(p580t0.RFQ3AA8 rfq3aa8, p580t0.LNd998w lNd998w) {
        return rjljd6i(rfq3aa8) && zPJpxWz(lNd998w);
    }

    public boolean zDWsfFRp(Field field, boolean z10) {
        p580t0.MY3jR mY3jR;
        if ((this.vo5p9AUA & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.njNibPNp != -1.0d && !uTIfLNK0((p580t0.RFQ3AA8) field.getAnnotation(p580t0.RFQ3AA8.class), (p580t0.LNd998w) field.getAnnotation(p580t0.LNd998w.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.zYD7SXW6 && ((mY3jR = (p580t0.MY3jR) field.getAnnotation(p580t0.MY3jR.class)) == null || (!z10 ? mY3jR.deserialize() : mY3jR.serialize()))) {
            return true;
        }
        if ((!this.gmzPK && osx7Pl0E(field.getType())) || ivfTYNl(field.getType())) {
            return true;
        }
        List list = z10 ? this.xINpNt2d : this.fdmP9GD;
        if (list.isEmpty()) {
            return false;
        }
        new com.google.gsonhtcfix.MY3jR(field);
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            return false;
        }
        android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        throw null;
    }

    public final boolean zPJpxWz(p580t0.LNd998w lNd998w) {
        return lNd998w == null || lNd998w.value() > this.njNibPNp;
    }
}
